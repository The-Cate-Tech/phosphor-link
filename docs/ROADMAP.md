# Roadmap

## Planned

- **Voice.** Talking to the computer's model from the phone. The computer's
  side (Phosphor) already has the endpoints; the phone side isn't built yet.

## Kept as is

- **Tailscale only.** Link refuses any address outside `100.64.0.0/10` (and
  Tailscale's IPv6 range). No port forwarding, no relay server, no account
  with anyone but Tailscale.
- **The computer does the work.** Models, tools and pictures run on Phosphor;
  the phone shows them. Running models on the phone is Phosphor U's job.
