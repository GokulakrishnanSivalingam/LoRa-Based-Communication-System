# 📡 LoRa Communication App (Android — Java)

![Tech Stack](https://img.shields.io/badge/Built%20With-Java%20%7C%20Android%20Studio%20%7C%20LoRa-0e76a8?style=for-the-badge&logo=android&logoColor=white)

This Android application (Java) demonstrates a **LoRa-based messaging system** in Android Studio.  
👉 It is a **software simulation project only** — no real LoRa hardware is required.  

The project mimics how an Android app would communicate with a **LoRa gateway** (ESP32/Arduino + LoRa module) over **Bluetooth/USB**, providing UI flows for **sending/receiving messages, configuring parameters, and logging packets**.

---

## ✨ Features

- 🔁 Simulated **send & receive** of LoRa packets (text & hex)  
- 📶 Configure LoRa parameters (frequency, SF, bandwidth, coding rate, Tx power)  
- 📡 Virtual gateway pairing (Bluetooth/USB-OTG mocked)  
- 🛰️ Node addressing & ACK behavior simulated  
- 🧾 Packet log (with dummy RSSI & SNR values)  
- 🔒 Optional AES-128 payload encryption (mocked)  
- ⚙️ Presets for regional frequencies (EU868, US915, AS923, etc.)  

---

## 🧰 Tech Stack

| Tech | Role |
|------|------|
| ![Java](https://img.shields.io/badge/Java-ED8B00?style=flat-square&logo=java&logoColor=white) | App logic |
| ![Android Studio](https://img.shields.io/badge/Android%20Studio-3DDC84?style=flat-square&logo=android-studio&logoColor=white) | IDE |
| ![XML](https://img.shields.io/badge/XML%20Layouts-42A5F5?style=flat-square&logo=html5&logoColor=white) | UI layouts |
| ![Gradle](https://img.shields.io/badge/Gradle-02303A?style=flat-square&logo=gradle&logoColor=white) | Build system |
| ![Git](https://img.shields.io/badge/Git-F05032?style=flat-square&logo=git&logoColor=white) | Version control |

<p align="center">
  <img src="https://skillicons.dev/icons?i=java,androidstudio,git,gradle" alt="Tech Stack Icons" />
</p>

---

## 🧩 Hardware Requirements

⚠️ This is a **software-only project**.  
- No physical LoRa, ESP32, or Arduino hardware is needed.  
- All LoRa transmissions, signals (RSSI/SNR), and node interactions are **mocked/simulated** within the app.  

The goal is to provide **learning and prototyping experience** for Android LoRa communication flows before integrating with actual hardware.

---
## 📊 Tech Stack
```mermaid
pie title Tech Stack Breakdown
   "XML (Layouts)" : 25
    "Java" : 60
    "Gradle" : 10
    "Other (Configs)" : 5
```

## 📦 Installation

Follow these steps to set up and run the project:

```bash
# 1. Clone the Repository
git clone https://github.com/GokulakrishnaSivalingam/LoRa-Based-Communication-System
.git

# 2. Open the project in Android Studio
# File > Open > Select the cloned folder

# 3. Build & Sync
# Let Gradle sync all dependencies

# 4. Run the App
# Choose an emulator or physical device and click ▶️ Run
```
## 👤 Contact

- **Name:** Gokulakrishnan S  
- **Email:** [sivalingamgokulakrishnan@gmail.com](mailto:sivalingamgokulakrishnan@gmail.com)  
- **Website:** 🌐 [www.gokulakrishnan.online](http://www.gokulakrishnan.online)


---




