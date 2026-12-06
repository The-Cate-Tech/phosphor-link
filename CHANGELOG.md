# Changelog

Phosphor Link's own changes. Until 0.18.5 the app was released with Phosphor, from
Phosphor's repository; those entries are the app's parts of Phosphor's changelog. The
computer's side of each change is in [Phosphor's changelog](https://github.com/The-Cate-Tech/phosphor/blob/main/CHANGELOG.md).

## 0.18.6 (2026-12-06): its own repository

- **Phosphor Link has its own repository**, moved from Phosphor's `android/` with its
  whole history. Releases are published here now:
  [Phosphor-Link.apk](https://github.com/The-Cate-Tech/phosphor-link/releases/latest/download/Phosphor-Link.apk)
  is always the newest. Same package and signing key, so it updates over 0.18.5 and
  keeps the pairing. Why: [docs/DECISIONS.md](https://github.com/The-Cate-Tech/phosphor-link/blob/main/docs/DECISIONS.md#its-own-repository-0186).
- **Screenshots in the README**, drawn from the real screens with sample data
  (Paparazzi, no phone or emulator); `scripts/screenshots.sh` redraws them.
- **Its own build and release**: every push runs the tests, the licence check and a debug
  build; `scripts/tag-release.sh` tags a release, and GitHub builds, signs and publishes
  it with `SHA256SUMS`, its notes taken from this file.
- The app's notices point to this repository for its source.

## 0.18.4 (2026-12-05): stories and screenplays

- **Save as a screenplay** in a chat's ⋮ menu: Fountain, the plain-text screenplay
  standard, tidied on the way (names in capitals, action out of parentheses).

## 0.18.3 (2026-12-05): a pass over the app

- No more error popping up every few seconds while the computer is out of reach: the top
  line says "not connected, retrying" quietly (tap for why) and catches up by itself.
- No polling while the app is in the background.
- Loading or unloading a model while a chat is answering no longer cuts the answer off;
  the computer says to stop it or wait.
- A chat set to Off on gpt-oss (which can't stop thinking) gets the lowest level instead.
- **The app carries its licences**: the GPL text, where its source is, and every licence
  and notice its parts ask for, on a Licences screen (⋮ → About & licences).
- `Phosphor-Link.apk` without the version in its name on every release, so one link is
  always the newest.

## 0.18.2 (2026-12-05): picture models from the phone

- **Picture models in the ⌬ list**, in their own section: tap one to choose what 🖼 draws
  with. Before, it was treated as a chat model and waited for one that never came.
- One picture per request, at most three per answer.
- A phone newer than its computer says to update Phosphor, instead of a raw 404.

## 0.18.1 (2026-12-05): fixes, and pictures from the phone

- **After Unload, nothing could be loaded again**: the model still showed as loaded. Fixed.
- **🖼 pictures**: a button beside the message box (or `/image ...`) draws what you type
  with the computer's picture engine, even with no chat model loaded.
- **"Can't reach" lists every address tried** and why each failed, with a 10-second
  connect timeout. A read that fails is never resent to the next address.
- **A crash report** is kept on the phone and shown at the next start, with Copy.

## 0.18.0 (2026-12-05): characters and stories

- **Characters**: *New chat* offers the computer's character library (role-play,
  co-writing, screenplays). The chat keeps its own copy of the card. Its menu updates the
  story so far, shows it, and saves the chat as one Markdown file through Android's file
  picker (no storage permission).
- **Pairing works**: the app reads inverted QR codes (older Phosphor drew them that way),
  and a pasted code with line breaks in it is accepted.
- **Pair by typing** the computer's name and a short code like `K7QM-4XRP`.

## 0.17.0 (2026-12-05): chats, answered by your computer

- **The app, rebuilt as a chat app** (Kotlin, Jetpack Compose): pair by scanning or
  pasting `/link pair`'s code; a chat list; bubbles with the answer streaming in, the
  thinking folded, each tool step a line you can open, pictures inline; a model chip
  (load, unload) and a thinking chip (levels the model can't use are greyed out, with the
  reason). MODERN's colours and Phosphor's icon.
- The key is sealed in the Android Keystore; the app talks to Tailscale addresses and
  names only, never through a proxy, and keeps no backups. No Google Play services.
- The pairing code carries the computer's Tailscale name, tried when the address stops
  answering, so a new tailnet doesn't mean pairing again.
- Stop from the phone; an answer interrupted by lost signal finishes on the computer and
  is there when the app comes back.
