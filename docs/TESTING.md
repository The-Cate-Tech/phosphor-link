# Testing

## Run the tests

```sh
./gradlew testDebugUnitTest assembleDebug
```

## On every push (GitHub, `.github/workflows/build.yml`, Ubuntu 24.04)

1. `scripts/check-licences.py`: every component's licence is on the list.
2. Unit tests and a debug build.
3. On a tag only: a signed release APK and the release page. The build stops
   if the release key isn't in the repository's secrets.

## The unit tests

| File | What it checks |
|---|---|
| `LinkApiTest.kt` (13) | a picture streams back without the chat model; a computer that is slow to answer is not asked again elsewhere; status with fields from a newer phosphor ignored; chats list and create; an answer streams event by event; characters chats with one the story so far and export; pairing with the computers name and the short code; pictures and stop; the computers own words come back on an error; an unreachable computer says so; only tailscale unless a test says otherwise; ids and picture paths are checked; sse splits on blank lines and skips junk |
| `PairingTest.kt` (6) | reads the code phosphor shows; a code copied off a wrapped screen still pairs; an older code without the name still works; ipv6 tailscale addresses; refuses anything that isnt tailscale; the tailnet rule |
| `QrTest.kt` (2) | the code phosphor draws now scans as is; the old inverted code only scans when the scanner also tries inverted |
| `RealServerTest.kt` (1) | a real chat with a real model |
| `Screenshots.kt` (4) | pairing; chats; a chat with thinking and a tool; a role play |

`RealServerTest` talks to a real Phosphor with a real model when one is
available; elsewhere it's skipped. `Screenshots.kt` draws the README
screenshots from made-up chats, so they contain nothing personal.

## By hand, before a release (phone + Petra)

1. Pair by scanning the code Phosphor shows, and again by typing the short code.
2. A non-Tailscale address is refused.
3. Chat with a thinking level and a tool (web search); the answer streams.
4. A role-play chat with a character; export the story.
5. Ask for a picture (CH6); then stop the computer's model mid-answer: the
   computer's own error words come back.
6. Turn Tailscale off on the phone: the app says why it can't connect.
