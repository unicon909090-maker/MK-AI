import os
from fastapi import FastAPI, HTTPException
from fastapi.middleware.cors import CORSMiddleware
from pydantic import BaseModel
import httpx
from dotenv import load_dotenv

load_dotenv()
app = FastAPI(title="MK AI API")
app.add_middleware(
    CORSMiddleware,
    allow_origins=["*"],  # Development only; restrict this for production.
    allow_credentials=False,
    allow_methods=["GET", "POST"],
    allow_headers=["*"],
)

class ChatRequest(BaseModel):
    message: str

@app.get("/health")
def health():
    return {"status": "ok", "service": "MK AI"}

@app.post("/chat")
async def chat(body: ChatRequest):
    key = os.getenv("GEMINI_API_KEY")
    model = os.getenv("GEMINI_MODEL", "gemini-2.5-flash")
    if not key:
        raise HTTPException(status_code=503, detail="Server API key is not configured")
    url = f"https://generativelanguage.googleapis.com/v1beta/models/{model}:generateContent"
    payload = {"contents": [{"parts": [{"text": body.message}]}]}
    async with httpx.AsyncClient(timeout=60) as client:
        response = await client.post(url, params={"key": key}, json=payload)
    if response.is_error:
        raise HTTPException(status_code=502, detail="AI provider request failed")
    data = response.json()
    try:
        answer = data["candidates"][0]["content"]["parts"][0]["text"]
    except (KeyError, IndexError, TypeError):
        raise HTTPException(status_code=502, detail="Unexpected AI provider response")
    return {"reply": answer}
