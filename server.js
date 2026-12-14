require("dotenv").config();
const express = require("express");
const app = express();
app.use(express.json());

app.get("/health", (_req, res) => res.json({ ok: true, service: "live-ai-interactive" }));

app.post("/reply", async (req, res) => {
  const comment = String(req.body?.comment || "").slice(0, 500);
  if (!comment) return res.status(400).json({ error: "comment is required" });
  // TODO: call Gemini using GEMINI_API_KEY, then synthesize with ElevenLabs.
  // Keep both credentials on this server. Never return API keys to the Android client.
  res.json({
    reply: `Komentar diterima: ${comment}. Sambungkan Gemini dan ElevenLabs untuk mengaktifkan jawaban suara.`,
    audioUrl: null,
    integration: "placeholder"
  });
});

const port = process.env.PORT || 3000;
app.listen(port, () => console.log(`LIVE AI backend listening on ${port}`));
