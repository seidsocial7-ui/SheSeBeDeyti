# ሸ ሰ በዴይቲ — Android APK Build Guide

## 1. ያለ ኮምፒውተር (GitHub Actions - ነጻ)
1. በ GitHub ላይ አዲስ Repository ይፍጠሩ።
2. የዚህን ፕሮጀክት ፋይሎች ይስቀሉ (`.github/workflows/build-apk.yml` አብሮ አለ)።
3. ወደ **Actions** ትር ይሂዱ → **Build She Se Be Deyti APK** → **Run workflow**።
4. ሲጠናቀቅ ከ **Artifacts** ውስጥ `app-debug.apk` አውርደው በስልክዎ ላይ Install ያድርጉ።

## 2. በኮምፒውተር (Android Studio)
1. ፕሮጀክቱን በ Android Studio ይክፈቱ።
2. **Build → Build Bundle(s) / APK(s) → Build APK(s)** ይጫኑ።
3. `app/build/outputs/apk/debug/app-debug.apk` ይወጣል።
