📘 Ringkasan Modul Praktikum Sistem Operasi Linux
Dokumen ini berisi ringkasan poin-poin penting dari Praktikum Sistem Operasi Linux yang diimplementasikan dalam file praktikum_so.sh. Materi mencakup Bab 1 sampai Bab 5.

🧩 Bab 1: Perintah Dasar
Tujuan: Mengenal identitas sistem dan pembuatan objek dasar.

Informasi Sistem: uname -a (kernel), date (waktu), whoami (user aktif).

Operasi Dasar: touch (buat file), mkdir (buat folder), ls -l (list detail).

🗂️ Bab 2: Sistem File
Tujuan: Navigasi dan manajemen struktur direktori.

Navigasi: pwd (posisi saat ini), cd (pindah folder).

Manipulasi: cp (salin), mv (pindah/ubah nama), rm (hapus).

Link: ln (hardlink) dan ln -s (shortcut/softlink).

⚙️ Bab 3: Konfigurasi Linux
Tujuan: Mengetahui lokasi kritikal pengaturan sistem.

File Utama: /etc/issue (banner login), /etc/update-motd.d/ (pesan hari ini), /boot/grub/grub.cfg (konfigurasi bootloader).

📦 Bab 4: Utilitas Linux
Tujuan: Penggunaan alat bantu kompresi dan pencarian data.

Arsip: gzip (kompres file), tar (menggabungkan folder menjadi satu file).

Pencarian: find (cari file berdasarkan kriteria), whereis (cari lokasi binary perintah).

🔁 Bab 5: Input & Output
Tujuan: Memahami aliran data dalam Linux.

Redirection: > (mengalihkan output ke file), < (mengambil input dari file).

Pipeline (|): Menghubungkan output satu perintah sebagai input perintah lain. Contoh: ls | sort | wc -l.
