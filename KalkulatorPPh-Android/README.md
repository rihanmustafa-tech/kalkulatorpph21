# Kalkulator PPh Orang Pribadi — Aplikasi Android

Aplikasi Android untuk menghitung PPh terutang orang pribadi: PTKP, biaya jabatan, PKP, tarif Pasal 17 UU HPP, PPh Final UMKM 0,5%, kredit pajak, serta status kurang/lebih bayar SPT Tahunan. Berjalan tanpa internet.

APK dibangun otomatis oleh GitHub Actions setiap kali kode di branch `main` berubah. Unduh APK terbaru di halaman **Releases**.

## Struktur

```
.github/workflows/build-apk.yml    resep pembangunan APK di GitHub Actions
app/build.gradle.kts               pengaturan aplikasi (nama paket, versi, tanda tangan)
app/pajakop.keystore               kunci tanda tangan APK
app/src/main/AndroidManifest.xml
app/src/main/java/.../MainActivity.java   pembungkus WebView
app/src/main/assets/index.html     kalkulator (ubah di sini)
app/src/main/res/                  ikon, nama, tema
```

## Mengubah kalkulator

Edit `app/src/main/assets/index.html` lalu commit. APK versi baru otomatis muncul di Releases dan bisa dipasang menimpa versi lama.

## Catatan keamanan

Kunci `pajakop.keystore` dan kata sandinya tersimpan di repository supaya mudah. Untuk dipasarkan di Google Play, buat kunci baru dan simpan sebagai GitHub Secrets.

Alat bantu simulasi dan pembelajaran, bukan pengganti penghitungan resmi di Coretax.
