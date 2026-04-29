**Seminar Registration App** 🎓



Aplikasi pendaftaran seminar berbasis Android yang dikembangkan menggunakan **Kotlin**. Aplikasi ini memiliki alur lengkap mulai dari autentikasi pengguna hingga manajemen pendaftaran seminar dengan penyimpanan data lokal menggunakan *Shared Preferences*.



✨ **Fitur Utama**



\- **Autentikasi Pengguna**:

&#x20;   - **Register**: Pendaftaran akun baru dengan validasi data real-time (Email, No HP, Password).

&#x20;   - **Login**: Masuk menggunakan Email atau Nomor HP yang sudah terdaftar.

\- **Validasi Real-time**: Menggunakan `TextWatcher` untuk memberikan feedback instan jika input tidak sesuai (misal: format email salah atau password kurang dari 6 karakter).

\- **Manajemen Data**:

&#x20;   - Penyimpanan data kredensial menggunakan *Shared Preferences*.

&#x20;   - Pengiriman data antar halaman menggunakan *Intent Extra*.

\- **User Interface (UI)**:

&#x20;   - Desain modern menggunakan *MaterialCardView* dan *MaterialButton*.

&#x20;   - Tata letak responsif yang diposisikan di tengah layar untuk estetika yang lebih baik.

\- **Form Pendaftaran**: Pilihan seminar menggunakan *Spinner* dengan validasi pilihan default.



🛠️ **Teknologi yang Digunakan**



\- **Language**: \[Kotlin](https://kotlinlang.org/)

\- **IDE**: Android Studio

\- **UI Components**: Material Design Components, CardView, ConstraintLayout, LinearLayout.

\- **Data Storage**: Shared Preferences (Local Storage).



Video Penjelasan Kode dan Tampilan: https://youtu.be/GAkD0hnlrSA





