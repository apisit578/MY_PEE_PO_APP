# 🍬 MyPeepoApp (Peepo Jelly Studio)

แอพทดลองบิวต์ Android ด้วย **Jetpack Compose + Material 3** ดีไซน์การแกะฝาปีโป้แบบ 3D Canvas สดใส พร้อมโครงสร้างระบบที่เตรียมไว้สำหรับการเรียนรู้และทำ **CI/CD (Continuous Integration / Continuous Delivery)** เต็มรูปแบบ 🚀

---

## 📌 สิ่งที่เราได้ทำไปแล้ว (What We Have Built)

### 1. โครงสร้างแอพและ UI/UX (App Architecture & Features)
- **Peepo 3D Canvas Visualizer (`PeepoCupView.kt`)**: วาดรูปถ้วยปีโป้พร้อมฝาฟอยล์อะลูมิเนียมเปิดฝาได้ มีแอนิเมชันเด้งดึ๋งเมื่อกดแกะฝา
- **5 รสชาติยอดฮิต (`PeepoFlavor.kt`)**: สตรอเบอร์รี่, แอปเปิ้ลเขียว, สับปะรด, องุ่น, ส้ม พร้อมค่าความหวาน/เปรี้ยว และคำคมประจำรสชาติ
- **ระบบสุ่มรสชาติ (Randomizer)**: กดปุ่มสุ่มปีโป้ทานเพลินๆ
- **ระบบสรุปสถิติ (`PeepoStatsDialog.kt`)**: สรุปจำนวนปีโป้ที่แกะทานไปทั้งหมด และคำนวณรสชาติสุดโปรด (Favorite Flavor)
- **MVVM Architecture (`PeepoViewModel.kt`)**: แยก Logic ออกจาก UI อย่างชัดเจน รองรับการเขียน Unit Test

### 2. ระบบทดสอบอัตโนมัติ (Automated Unit Testing)
- **`PeepoViewModelTest.kt`**: ครอบคลุมการรัน Unit Test 6 กรณีศึกษา (ผ่าน 100%) เพื่อให้ CI/CD ดักจับบั๊กก่อนการบิวต์ APK

### 3. คอนฟิก GitHub Actions CI/CD (`.github/workflows/android-ci.yml`)
- ระบบรันอัตโนมัติเมื่อกด `git push` หรือสร้าง `Pull Request`
- แยก Job ชัดเจนระหว่าง **🧪 Run Unit Tests** และ **📦 Build Debug APK**
- ส่งออกไฟล์ไฟล์บิวต์ **`app-debug.apk`** ให้ดาวน์โหลดไปติดตั้งในโทรศัพท์ได้ทันทีจาก GitHub Actions!

---

## 🚀 ขั้นตอนการเริ่มใช้งานและนำขึ้น GitHub เพื่อรัน CI/CD

### ขั้นตอนที่ 1: สร้าง Git Repository ในเครื่อง
เปิด Terminal ใน Android Studio หรือในเครื่องของคุณ แล้วพิมพ์คำสั่ง:
```bash
git init
git add .
git commit -m "feat: initial PeepoApp with Compose UI and CI/CD workflow"
```

### ขั้นตอนที่ 2: ผูกกับ GitHub Repository
1. ไปที่เว็บไซต์ [GitHub.com](https://github.com) -> กด **New repository** 
2. ตั้งชื่อคลังโค้ด เช่น `MyPeepoApp` (เลือกเป็น Public หรือ Private ก็ได้)
3. คัดลอกคำสั่งเชื่อม repo แล้วรันใน Terminal:
```bash
git branch -M main
git remote add origin https://github.com/<YOUR_USERNAME>/MyPeepoApp.git
git push -u origin main
```

### ขั้นตอนที่ 3: ตรวจสอบการทำงานของ CI/CD บน GitHub
1. เปิดหน้าเว็บ Repository บน GitHub
2. คลิกที่แท็บ **Actions** ด้านบน
3. คุณจะเห็น Workflow **"Android CI/CD Pipeline"** กำลังทำงานโดยอัตโนมัติ ⚡
4. เมื่อสถานะขึ้นเครื่องหมายถูกสีเขียว (Passed 🟢):
   - คลิกเข้าไปใน Workflow Run
   - เลื่อนลงมาที่หัวข้อ **Artifacts** 
   - สามารถกดดาวน์โหลดไฟล์ **`MyPeepoApp-Debug-APK`** เพื่อนำไปติดตั้งในมือถือได้เลย!

---

## 💡 สิ่งที่สามารถเพิ่มเพิ่มเติมในระบบ CI/CD ได้อีก (Future Enhancements)

หากต้องการฝึกทำ CI/CD เพิ่มเติม สามารถขยายความสามารถของ Pipeline ได้ดังนี้ครับ:

### 1. 🔍 เพิ่ม Static Code Analysis (ตรวจสอบคุณภาพโค้ดอัตโนมัติ)
- **Detekt** หรือ **Ktlint**: ตรวจสอบ Format โค้ด Kotlin ให้เป็นไปตามมาตรฐานก่อนสั่งบิวต์
- เพิ่มขั้นตอนใน `.github/workflows/android-ci.yml`:
  ```yaml
  - name: Run Android Lint
    run: ./gradlew lint
  ```

### 2. 🔑 เพิ่มการเซ็นลายเซ็นสร้าง Release APK (Keystore Signing)
- สร้าง Keystore สำหรับสร้างไฟล์ APK หรือ AAB ที่พร้อมอัปโหลดขึ้น Google Play Store
- นำไฟล์ Keystore และรหัสผ่านไปเก็บไว้ใน **GitHub Secrets** (`Settings -> Secrets and variables -> Actions`)
- ใช้ Action `r3d-bucked/signed-build-action` หรือปรับแต่งใน `build.gradle.kts` เพื่อให้ CI สร้างไฟล์ Release APK แบบอัตโนมัติ

### 3. 📲 แจกจ่ายแอพให้นักทดสอบอัตโนมัติ (Firebase App Distribution)
- ตั้งค่าให้ CI/CD ส่งไฟล์ APK เข้า **Firebase App Distribution** หรือ **TestFlight** ทันทีที่บิวต์เสร็จ
- ช่วยให้ทีมทดสอบ (QA) หรือเพื่อนๆ ได้รับอีเมลและดาวน์โหลดแอพเวอร์ชันใหม่ไปลองได้ทันที โดยไม่ต้องส่งไฟล์ทางแชท

### 4. 🔔 แจ้งเตือนสถานะบิวต์เข้า Slack / Discord / Telegram
- เพิ่ม Step การแจ้งเตือนเมื่อ CI/CD บิวต์ผ่านหรือบิวต์ล้มเหลว เข้าช่องแชตกลุ่มของทีมพัฒนา

---

## 📁 โครงสร้างไฟล์ในโปรเจกต์ (Project Structure)
```
MyPeepoApp/
├── .github/workflows/
│   └── android-ci.yml          # คอนฟิก GitHub Actions CI/CD
├── app/
│   ├── src/
│   │   ├── main/java/com/example/mypeepoapp/
│   │   │   ├── model/PeepoFlavor.kt          # ข้อมูลรสชาติปีโป้
│   │   │   ├── viewmodel/PeepoViewModel.kt   # State & Logic
│   │   │   ├── ui/
│   │   │   │   ├── PeepoHomeScreen.kt        # หน้า UI หลัก
│   │   │   │   └── components/               # Canvas ถ้วยปีโป้ การ์ด สถิติ
│   │   │   └── MainActivity.kt               # Activity หลัก
│   │   └── test/java/com/example/mypeepoapp/
│   │       └── PeepoViewModelTest.kt         # Unit Test 6 กรณีศึกษา
│   └── build.gradle.kts
└── README.md
```
