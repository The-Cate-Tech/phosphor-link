# Phosphor Link

**A chat app for the models on your own computer.** Your phone asks; [Phosphor](https://github.com/The-Cate-Tech/phosphor)
on your computer answers, with its own tools (web search through your SearXNG or
DuckDuckGo, Wikipedia, reading a page, pictures through CH6) and the thinking level you
pick. The chats live on the computer. The phone keeps only the key to it, sealed in
Android's Keystore.

Works on GrapheneOS and any Android 10 or newer. No Google Play services, no account, no
analytics, no crash reporting sent anywhere. It talks to one thing: your computer, over
Tailscale. It refuses any address that isn't Tailscale's (`100.64.0.0/10`,
`fd7a:115c:a1e0::/48`, `*.ts.net`).

<p>
<img src="docs/screenshots/2-chats.png" width="24%" alt="The chat list: the computer's name and its loaded model at the top, four chats below">
<img src="docs/screenshots/3-chat.png" width="24%" alt="A chat: the question, the folded thought, a Wikipedia lookup line, and the answer">
<img src="docs/screenshots/4-roleplay.png" width="24%" alt="A role-play chat with a character from the computer's library">
<img src="docs/screenshots/1-pair.png" width="24%" alt="Pairing: scan the code, type the computer and code, or paste the whole code">
</p>

*The real screens, drawn from the app's code with sample data (see [Screenshots](#screenshots)).*

| | |
|---|---|
| **Download** | **[Phosphor-Link.apk](https://github.com/The-Cate-Tech/phosphor-link/releases/latest/download/Phosphor-Link.apk)**, always the newest (about 25 MB). Every version: [releases](https://github.com/The-Cate-Tech/phosphor-link/releases) |
| **Needs** | [Phosphor](https://github.com/The-Cate-Tech/phosphor) 0.18 or newer on a computer, and Tailscale on both |
| **The other app** | [Phosphor U](https://github.com/The-Cate-Tech/phosphor-u): models on the phone itself, no computer |
| **Licence** | GPL-3.0-or-later. Copyright Dennis Godowsky. Everything inside the app and its licence: ⋮ → About & licences, and [docs/LICENSING.md](docs/LICENSING.md) |
| **Why it's built this way** | [docs/DECISIONS.md](docs/DECISIONS.md) |
| **What changed** | [CHANGELOG.md](CHANGELOG.md) |

## Install

1. Open the download link above on the phone.
2. Tap the file when it's done. Android asks once to allow your browser (or file manager)
   to install apps; allow it.
3. Open Phosphor Link and pair it (below).

Updates install over the old version, keeping the pairing: every release is signed with
the same key. To check a download on a computer first:

```bash
curl -fsSLO https://github.com/The-Cate-Tech/phosphor-link/releases/latest/download/SHA256SUMS
sha256sum -c SHA256SUMS --ignore-missing
```

## Pairing

1. On the computer, in Phosphor: `/link on`, then `/link pair`. A QR code appears.
2. On the phone: Tailscale on, open Phosphor Link, and either
   - **Scan the code**, or
   - type the **computer** and the **code** that `/link pair` shows underneath (like
     `desktop` and `K7QM-4XRP`; the code works once, for ten minutes), or
   - paste the whole `phosphor+link://...` code (it's on the computer's clipboard after
     `/link pair`).

The code holds the computer's Tailscale address and its Tailscale name. When the address
changes (a new tailnet, a re-login), the app tries the name, so you don't pair again.
`/link new-token` on the computer unpairs every phone.

## Using it

- **New chat**, then ask. The answer streams in. Tool steps show as small lines
  ("⚙ wikipedia: Cyrix 6x86 ✓"): tap one to see what came back. "Thought (N words)"
  opens the model's thinking.
- **⌬ model chip**: the models on the computer. Tap one to load it; **Unload** frees the
  computer's memory for a game or Resolve.
- **Thinking chip**: Off, Low, Medium, High. Levels the loaded model can't use are greyed
  out, with a sentence saying why.
- **🖼** beside the message box: what you type next is drawn as a picture by the
  computer's picture engine (CH6), even with no chat model loaded. `/image a lighthouse`
  does the same. When the computer can't draw right now, tapping 🖼 says why. The ⌬ list
  has a *Picture models* section: tap one to choose what 🖼 draws with.
- **■** stops the answer. Lose signal mid-answer and it still finishes on the computer;
  open the chat again and it's there.
- Long-press a chat to rename or delete it (deleting removes it from the computer).
- **Characters**: *New chat* offers the characters from the computer's library, for
  role-play, co-writing or screenplays. The chat keeps its own copy of the card. Its ⋮
  menu: *Update the story so far* (the model writes what has happened), *The story so
  far*, *Save as a file* (one Markdown document: the card, the story so far and the whole
  conversation; Phosphor loads it back with `/story load`) and *Save as a screenplay*
  (Fountain, which Beat, Highland, Fade In and WriterSolo lay out to the industry format).
- **Not connected?** The top line says "not connected, retrying" and catches up by itself
  when the computer is back. Tap it for every address tried and why each failed.
- **A crash** is kept on the phone and shown at the next start, with a Copy button for a
  bug report. Nothing is sent anywhere.

Voice (talking to it) isn't in this version; the computer's side already has the
endpoints for it.

## What's where

| Path | What it is |
|---|---|
| `app/src/main/java/org/catetech/phosphor/link/data/LinkApi.kt` | talks to the computer ([Phosphor's LINK-API.md](https://github.com/The-Cate-Tech/phosphor/blob/main/docs/LINK-API.md)); tries the address, then the name, and keeps every failure for the "why" |
| `.../link/data/Pairing.kt` | reads a pairing code; refuses anything that isn't Tailscale |
| `.../link/data/TokenStore.kt` | seals the key in the Android Keystore |
| `.../link/data/Models.kt` | the API's JSON, as Kotlin classes |
| `.../link/AppViewModel.kt` | the app's state: polling, streaming an answer, loading models |
| `.../link/ui/Screens.kt`, `ui/Licences.kt`, `ui/Theme.kt` | the screens, the licences screen, MODERN's colours |
| `.../link/CrashLog.kt` | keeps the last crash on the phone for the next start |
| `app/src/main/assets/licenses/` | the licence texts the app carries and shows |
| `app/src/test/` | unit tests (pairing, the API, the QR reader) and `Screenshots.kt` |
| `docs/screenshots/` | the README's pictures, from `scripts/screenshots.sh` |
| `scripts/check-licences.py` | fails the build when a dependency has no licence in the app |
| `scripts/tag-release.sh`, `scripts/release_notes.py` | making a release (below) |
| `.github/workflows/build.yml` | tests every push; builds, signs and publishes a tagged release |

The computer's side is in Phosphor: `phosphor/link.py`, `phosphor/linkhost.py` and
`phosphor/link_chats.py`.

## Building

Needs JDK 17 or newer and the Android SDK (platform 35, build-tools 35).

```bash
git clone https://github.com/The-Cate-Tech/phosphor-link.git
cd phosphor-link
echo "sdk.dir=$HOME/Android/Sdk" > local.properties   # where your SDK is
./gradlew testDebugUnitTest assembleDebug
```

The APK is `app/build/outputs/apk/debug/app-debug.apk`. A debug build is signed with your
own debug key, so it installs beside nothing: uninstall the released app first, or keep
using releases.

## Screenshots

`scripts/screenshots.sh` redraws `docs/screenshots/` from the real screens, on the
computer, with no phone and no emulator: [Paparazzi](https://github.com/cashapp/paparazzi)
runs Compose with Android's own layout library on the JVM. The sample data is in
`app/src/test/java/org/catetech/phosphor/link/Screenshots.kt`: made-up chats, a made-up
computer (`desktop`, `100.101.102.103`). `AppViewModel` takes that state directly; nothing
on a phone is read or written and nothing is polled.

## Releases and signing

Android installs an update only when it's signed with the same key as the version already
installed, so every release is signed with one key, kept off GitHub except as encrypted
secrets.

**Making a release:** raise `versionCode` and `versionName` in `app/build.gradle.kts`,
add a `## X.Y.Z (date): ...` entry to CHANGELOG.md, commit and push, then:

```bash
scripts/tag-release.sh
```

It checks that the CHANGELOG has the entry, that nothing is uncommitted and that main is
pushed, then pushes the tag `vX.Y.Z`. GitHub runs the tests, checks the tag matches
`versionName`, builds and signs the APK, and publishes the release with
`Phosphor-Link-X.Y.Z.apk`, `Phosphor-Link.apk` and `SHA256SUMS`, its notes taken from the
CHANGELOG entry.

**The key** (once; Phosphor Link and Phosphor U share it):

```bash
keytool -genkeypair -v -keystore ~/phosphor-link-release.jks -alias phosphor-link \
  -keyalg RSA -keysize 4096 -validity 36500 -dname "CN=Cate-Tech"
```

Lose it, and every phone has to uninstall and reinstall. For GitHub, four repository
secrets (Settings → Secrets and variables → Actions): `PHOSPHOR_KEYSTORE_B64` (the output
of `base64 -w0` on the keystore), `PHOSPHOR_KEYSTORE_PASSWORD`, `PHOSPHOR_KEY_ALIAS` and
`PHOSPHOR_KEY_PASSWORD`. Without them a tag fails loudly rather than publishing an APK
signed with a throwaway key.

To sign on your own computer instead, write `keystore.properties` (in `.gitignore`;
never commit it):

```
storeFile=/home/you/phosphor-link-release.jks
storePassword=...
keyAlias=phosphor-link
keyPassword=...
```

then `./gradlew assembleRelease`.

## Docs

[Decisions](docs/DECISIONS.md) · [Licensing](docs/LICENSING.md) · [Testing](docs/TESTING.md) ·
[Roadmap](docs/ROADMAP.md) · [Changelog](CHANGELOG.md)

## History

Until 0.18.5 the app lived in Phosphor's repository, as `android/`. It moved here with its
whole history (`git log` reaches back to its first commit); the reasons are in
[docs/DECISIONS.md](docs/DECISIONS.md#its-own-repository-0186).

## Third-party code

AndroidX and Jetpack Compose, Kotlin, kotlinx.coroutines and kotlinx.serialization,
ZXing and zxing-android-embedded: all Apache-2.0, all compatible with the GPL-3.0. The
full list, with what each is for, is in [docs/LICENSING.md](docs/LICENSING.md).
