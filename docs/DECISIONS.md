# Why Phosphor Link is built the way it is

Each decision, what was chosen, and why. Newest last within each section. The computer's
side of these decisions is in [Phosphor's DECISIONS.md](https://github.com/The-Cate-Tech/phosphor/blob/main/docs/DECISIONS.md).

## What the app is

**A thin client: the phone asks, the computer answers (0.17.0).** The models, the tools
and the chats are all on the computer. The phone holds one thing: the key to it. A lost
or wiped phone loses no conversation, the computer's `/chats` reads the same ones, and
the app stays small (about 25 MB). Running models on the phone is a different app,
[Phosphor U](https://github.com/The-Cate-Tech/phosphor-u), so neither has to compromise
for the other.

**A chat app, not an instrument panel (0.17.0).** The desktop's CRT panel shows
everything at once; a phone screen can't. The look is Phosphor's Simple view: a chat
list, bubbles, a model chip and a thinking chip above the input, tool steps as small
lines. MODERN's colours, so the two feel like one product.

**Rebuilt from its design (0.17.0).** The first version of the app (pairing, a QR reader,
the key in the Keystore) was built in a workspace that was later cleared and never
pushed. Only its design survived. That loss is why every line of the app has lived in a
public repository since: first inside Phosphor's, now here.

## Connecting

**Tailscale only, by construction.** The computer's side binds to its Tailscale address,
so it's unreachable from the LAN even with a firewall open, and it rejects any peer
outside Tailscale's ranges. The app does the same from its side: `Pairing.kt` refuses
any address that isn't `100.64.0.0/10`, `fd7a:115c:a1e0::/48` or a `*.ts.net` name, and
the app never goes through a proxy. Nothing else on the internet can be reached by it.

**Plain HTTP inside WireGuard, not TLS on top.** Tailscale's tunnel already encrypts and
authenticates both ends. TLS on top would mean self-signed certificates, and the usual
answer to those is turning verification off, which is worse than not having it.

**The key in the Android Keystore.** A 256-bit random token, sealed with a key the
Keystore holds and never hands out. Android's backup is off for the app, so the token
never leaves the phone in a backup either.

**The pairing code carries the name too (0.17.0).** Tailscale addresses change when a
computer joins a new tailnet or logs in again; its name usually doesn't. The code holds
both, and the app tries the name when the address stops answering. Re-pairing after a
re-login was the most common way to lose the app before.

**Pair by typing a short code (0.18.0).** Not every phone can scan the screen it's
pointed at (the computer may be across the room, or the phone is the one showing it). A
code like `K7QM-4XRP` works once, for ten minutes; five wrong tries cancel it; the app
only sends it to an address Tailscale gave the name.

**Read inverted QR codes, and paste codes with line breaks (0.18.0).** Found pairing on a
real phone: Phosphor drew its code light-on-dark, which ZXing doesn't read, and a code
copied from a wrapped line carried the break. The computer now draws it dark-on-light,
and the app reads both and drops whitespace, so old and new computers both pair.

**ZXing, not Google's scanner.** Google's code scanner comes through Google Play
services, which GrapheneOS phones don't have by default. ZXing is Apache-2.0 and runs
entirely inside the app.

**Every address tried, and why each failed (0.18.1).** The first "can't reach" error
showed only the last failure: "Unable to resolve host", when the real problem was the
address timing out first. The app now keeps every attempt and shows them all when you tap
"not connected".

**A connect failure and a read failure are different (0.18.1).** If the computer accepted
the request and then went quiet, trying the next address would send the message a second
time. So only a failure to connect moves on to the next address; a failure while reading
is reported, never resent. The connect timeout is 10 seconds: long enough for a sleeping
phone's radio, short enough to move on.

**Quiet when the computer is away (0.18.3).** An error popping up every few seconds
while the computer slept was noise. The top line says "not connected, retrying" and the
app catches up by itself. It stops polling entirely while it's in the background.

## Chats and answers

**Tools run on the computer (0.17.0).** Searches leave from the computer (through the
user's own SearXNG when it's set), pictures are drawn by its CH6, and the answer loop is
the same code as the desktop's. A copy on the phone would drift; one loop means a fix
reaches both.

**Streamed as it happens.** Thinking, the answer, each tool step and its result, and
pictures arrive as server-sent events, so the phone shows the answer as it's written.

**Nothing lost when the phone loses signal.** The answer finishes on the computer and is
saved; the app finds it when it opens the chat again.

**One answer at a time.** Two at once would fight over the same graphics card. A second
message gets a plain "already answering". Loading or unloading a model while answering
is refused the same way (0.18.3): it used to cut the answer off mid-sentence.

**Thinking levels say what they do.** llama.cpp takes a thinking level per request and
hands it to the model's template; whether Low, Medium and High mean anything depends on
the model. The computer says which, and the app greys out the levels that would silently
do nothing, with the reason. Off always works, except on models that can't stop
thinking (gpt-oss), which get the lowest level instead (0.18.3).

**Pictures have their own button (0.18.1).** 🖼 sends what you type straight to the
picture engine, even with no chat model loaded. Asking a chat model to call a picture
tool wasted a model load and sometimes drew twice. When the computer can't draw, the
button says why before you type. A phone newer than its computer says to update the
computer, instead of showing a raw 404 (0.18.2).

**Picture models in the model list (0.18.2).** Tapping a picture model used to be
treated as loading a chat model, and waited up to 15 minutes for one that never came.
They have their own section now and choose what 🖼 draws with.

## Characters and stories

**The computer's character library, on the phone (0.18.0).** Role-play, co-writing and
screenplays use the same cards as the desktop. Each chat gets its own copy of the card,
so the same character can be in several stories, each with its own "story so far".

**Save through Android's file picker.** No storage permission: Android's own picker
asks where to save, and the app writes only that one file.

**Markdown for the story, Fountain for a screenplay (0.18.4).** Markdown opens on any
device and Phosphor loads it back to continue. Fountain is the plain-text screenplay
standard: screenwriting apps lay it out to the industry format, which is their job, not
a chat app's.

## Reliability and privacy

**A crash stays on the phone (0.18.1).** No crash reporting service. The app keeps the
last crash and shows it at the next start with a Copy button, for a bug report if you
choose to send one.

**No Google Play services, no analytics, no account.** It works on GrapheneOS out of the
box, and the only network traffic is to your own computer.

## Its own repository (0.18.6)

**Moved out of Phosphor's repository, with its whole history.** Until 0.18.5 the app was
`android/` inside Phosphor. It moved here because:

- **Its own releases.** An app fix no longer needs a Phosphor release, and the
  release page lists only the app.
- **Its own issues and history.** `git log` here is the app's story alone.
- **A smaller clone.** Building the app no longer means downloading Phosphor's
  screenshots and history.

The history came with it (`git subtree split`), so every commit since the first is
still here, with its message. Phosphor's README links here.

**The version continues from Phosphor's (0.18.6).** Android refuses an update whose
`versionCode` is lower than the installed one, and installed copies are 1805 (0.18.5).
Starting over at 0.1 would have broken every update. From here the app's version moves at
its own pace; the API version it speaks (`api` in `GET /v1/link`) is what ties it to
Phosphor.

**The same package name and release key.** `org.catetech.phosphor.link`, signed with
the same key: installed copies update in place and keep their pairing.

**The release is the tag.** `scripts/tag-release.sh` refuses to tag without a CHANGELOG
entry, with uncommitted changes, or when main isn't pushed, and the build refuses a tag
that doesn't match `versionName`. A release can't be published that doesn't match its
source.

**No key, no release.** Without the release key in the repository's secrets, a tag
fails loudly. An APK signed with a throwaway key installs once and can never be updated.

**Screenshots drawn from the code (0.18.6).** There's no KVM where the app is built, so
no emulator. Paparazzi draws the real Compose screens on the JVM with Android's own
layout library, from sample data in `Screenshots.kt`. The pictures can't show a private
chat or address, and `scripts/screenshots.sh` redraws them after a change to the
screens. Photos from a real phone can sit beside them.

**Fixed-name downloads.** Each release carries `Phosphor-Link.apk` as well as
`Phosphor-Link-X.Y.Z.apk`, so `/releases/latest/download/Phosphor-Link.apk` is always
the newest and can be shared as one link.
