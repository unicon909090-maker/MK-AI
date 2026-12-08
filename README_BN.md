# MK AI — Starter Project

এটি MK AI-এর প্রাথমিক source project। এটি এখনো build/test করা APK নয়।

## GitHub-এ আপলোড
ZIP extract করে ভেতরের সব ফাইল ও folder GitHub repository-তে upload করবে। ZIP ফাইলটি নিজে upload করলে GitHub Actions workflow চলবে না।

## APK build
GitHub repository-তে `.github/workflows/android-apk.yml` রাখা হলে Actions tab থেকে build চালানো যাবে। Build সফল হলে workflow artifact হিসেবে APK পাওয়া যাবে।

## Backend
`backend` folder-এ FastAPI server আছে। নিজের কম্পিউটার/বিশ্বস্ত hosting-এ চালাতে:
1. Python 3.10+ install করো
2. `pip install -r requirements.txt`
3. `.env.example` কপি করে `.env` বানাও
4. নিজের Gemini API key `.env`-এ বসাও
5. `uvicorn app:app --host 0.0.0.0 --port 8000`

API key কখনো GitHub-এ commit বা chat-এ share করবে না। Production-এ HTTPS, authentication এবং rate limiting যোগ করতে হবে।

## সীমাবদ্ধতা
এটি starter MVP: স্থায়ী chat memory, YouTube OAuth/upload, video generation এবং production security এখনো নেই. Android app-এর backend URL-ও নিজের hosted HTTPS URL দিয়ে configure করতে হবে.
