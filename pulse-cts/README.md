# Pulse CTS

Circle to Search as it stands in Pulse (xUmutKx/Pulse, commit b95ffa7), kept here apart from this app's own code.

- `java/com/umutk/pulse/extras/cts/` — the CTS sources
- `res/` — the CTS drawables, animations, xml and strings
- `manifest-entries.xml` — the CTS activities, services and receivers from Pulse's manifest

These files use Pulse's own classes (looks, settings rows, OCR, keyboard guard and more), so this folder is not built into the app on this branch; the app here builds as before.

What changed in Pulse's CTS:
- a photo opens as it is stored (no guessed turn, no straightening); the camera preview is upright in every screen turn
- photos open at 4 MP; their words are read before the code search
- an opened photo is not searched by itself
- Pulse AI and Gemini are gone; the AI box is Google's AI answer, titled "AI answer"; ChatGPT and DeepSeek are off and can be switched on in the settings
- text held and dragged opens the panel the moment the finger lifts; a quick tap opens nothing; a double tap opens the whole picture
