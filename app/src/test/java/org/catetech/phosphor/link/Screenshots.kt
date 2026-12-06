// SPDX-License-Identifier: GPL-3.0-or-later
// Copyright (C) 2026 Dennis Godowsky
package org.catetech.phosphor.link

import android.app.Application
import androidx.activity.OnBackPressedDispatcher
import androidx.activity.OnBackPressedDispatcherOwner
import androidx.activity.compose.LocalActivityResultRegistryOwner
import androidx.activity.compose.LocalOnBackPressedDispatcherOwner
import androidx.activity.result.ActivityResultRegistry
import androidx.activity.result.ActivityResultRegistryOwner
import androidx.activity.result.contract.ActivityResultContract
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.core.app.ActivityOptionsCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.LifecycleRegistry
import app.cash.paparazzi.DeviceConfig
import app.cash.paparazzi.Paparazzi
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.buildJsonObject
import org.catetech.phosphor.link.data.CharacterInfo
import org.catetech.phosphor.link.data.Chat
import org.catetech.phosphor.link.data.ChatCharacter
import org.catetech.phosphor.link.data.ChatSummary
import org.catetech.phosphor.link.data.LoadedModel
import org.catetech.phosphor.link.data.Message
import org.catetech.phosphor.link.data.Pairing
import org.catetech.phosphor.link.data.Status
import org.catetech.phosphor.link.data.Thinking
import org.catetech.phosphor.link.data.ToolInfo
import org.catetech.phosphor.link.data.ToolStep
import org.catetech.phosphor.link.ui.ChatListScreen
import org.catetech.phosphor.link.ui.ChatScreen
import org.catetech.phosphor.link.ui.Modern
import org.catetech.phosphor.link.ui.PairScreen
import org.catetech.phosphor.link.ui.PhosphorTheme
import org.junit.Rule
import org.junit.Test

/** The README's screenshots: the real screens, drawn on a computer with sample data
 *  (no phone, no computer, nobody's chats). ./gradlew recordPaparazziDebug writes them to
 *  src/test/snapshots/images/; scripts/screenshots.sh copies them to docs/screenshots/. */
class Screenshots {
    @get:Rule
    val paparazzi = Paparazzi(deviceConfig = DeviceConfig.PIXEL_6_PRO.copy(softButtons = false),
                              theme = "android:Theme.Material.NoActionBar", showSystemUi = false)

    private val pairing = Pairing("100.101.102.103", 8765, "sample", "desktop", "desktop.tail1234.ts.net")
    private val status = Status(app = "phosphor", version = "0.18.5", name = "desktop", api = 2,
        model = LoadedModel("Qwen3-30B-A3B-Q4_K_M", "llamacpp", ready = true, context = 32768),
        thinking = Thinking(can_think = true, can_turn_off = true, levels = true),
        tools = listOf(ToolInfo("web_search", "web search"), ToolInfo("wikipedia", "Wikipedia"),
                       ToolInfo("vatican", "Vatican documents"), ToolInfo("read_page", "read web pages")),
        pictures = true)
    private val now = 1_765_000_000.0

    @Composable
    private fun Host(content: @Composable () -> Unit) {
        val owner = object : LifecycleOwner, OnBackPressedDispatcherOwner, ActivityResultRegistryOwner {
            private val reg = LifecycleRegistry.createUnsafe(this).apply { currentState = Lifecycle.State.RESUMED }
            override val lifecycle: Lifecycle get() = reg
            override val onBackPressedDispatcher = OnBackPressedDispatcher()
            override val activityResultRegistry = object : ActivityResultRegistry() {
                override fun <I, O> onLaunch(requestCode: Int, contract: ActivityResultContract<I, O>,
                                             input: I, options: ActivityOptionsCompat?) = Unit
            }
        }
        CompositionLocalProvider(LocalOnBackPressedDispatcherOwner provides owner,
                                 LocalActivityResultRegistryOwner provides owner) {
            PhosphorTheme { Box(Modifier.fillMaxSize().background(Modern.bg)) { content() } }
        }
    }

    private fun vm(s: UiState) = AppViewModel(Application(), s)

    @Test fun pairing() {
        val s = UiState()
        paparazzi.snapshot("1-pair") { Host { PairScreen(vm(s)) } }
    }

    @Test fun chats() {
        val s = UiState(pairing = pairing, status = status, online = true, chats = listOf(
            ChatSummary("a1", "How Tailscale finds a path", now - 600, messages = 4,
                        preview = "It tries a direct connection first, then a relay…"),
            ChatSummary("a2", "Night Shift: the diner", now - 7200, messages = 12,
                        preview = "INT. DINER - NIGHT", character = "Lena"),
            ChatSummary("a3", "Summarise Laudato si'", now - 86400, messages = 2,
                        preview = "Pope Francis's 2015 encyclical on care for…"),
            ChatSummary("a4", "Bash: find big files", now - 3 * 86400, messages = 6,
                        preview = "du -ah ~ | sort -rh | head -20")))
        paparazzi.snapshot("2-chats") { Host { ChatListScreen(vm(s), s) } }
    }

    @Test fun aChatWithThinkingAndATool() {
        val chat = Chat("c1", "What is the Cyrix 6x86?", model = status.model.id, messages = listOf(
            Message("user", "What was the Cyrix 6x86, and why did people build PCs around it?", time = now),
            Message("assistant", thought = "The user asks about a mid-90s CPU. Check the details " +
                "on Wikipedia, then explain the PR rating and the FPU trade-off.",
                tools = listOf(ToolStep("wikipedia", buildJsonObject { put("query", JsonPrimitive("Cyrix 6x86")) },
                                        "Cyrix 6x86: a sixth-generation x86 processor…", true)),
                content = "The Cyrix 6x86 was a 1996 processor that ran on Pentium motherboards. " +
                    "Its integer speed beat a Pentium at the same clock, so Cyrix sold it with a " +
                    "\"PR\" rating (a 6x86 P166+ ran at 133 MHz). Builders liked it for the price; " +
                    "its weaker floating-point unit showed in Quake, which is where it lost fans.",
                model = status.model.id, thinking = "medium", time = now + 9)))
        val s = UiState(pairing = pairing, status = status, online = true, chat = chat)
        paparazzi.snapshot("3-chat") { Host { ChatScreen(vm(s), s) } }
    }

    @Test fun aRolePlay() {
        val chat = Chat("c2", "Ana Ruiz: interrogation", thinking = "off", model = status.model.id,
            character = ChatCharacter("Ana Ruiz", "roleplay", "Marcus Hale",
                                      scene = "The interrogation room, 3 a.m."),
            messages = listOf(
                Message("assistant", "Ana drops a file on the table. \"Sit.\"", time = now),
                Message("user", "I sit down slowly. \"I didn't do anything. I just keep their books.\"", time = now + 5),
                Message("assistant", "Ana doesn't sit. She turns the file around so the photograph " +
                    "faces him: a Buick, trunk open, under the sodium lights of the Delgado " +
                    "warehouse.\n\n\"You keep their books, friend. Then you know whose car that is.\"",
                    model = status.model.id, thinking = "off", time = now + 14)))
        val s = UiState(pairing = pairing, status = status, online = true, chat = chat, thinking = "off",
                        characters = listOf(CharacterInfo("ana-ruiz", "Ana Ruiz", "roleplay", "role-play")))
        paparazzi.snapshot("4-roleplay") { Host { ChatScreen(vm(s), s) } }
    }
}
