<<<<<<< HEAD
# Portofolio M. Irfan - Spring Boot

## Identitas dan tugas

| Keterangan | Detail |
|---|---|
| Nama | M. IRFAN |
| NIM | 202515035 |
| Program Studi | Teknologi Rekayasa Perangkat Lunak |
| Tugas | Tugas Portofolio SpringBoot |
| Mata Kuliah | Pemrograman Terapan (Semester 3) |
| Dosen Pengampu | Ahmad Rizal, S.T., M.M.S.I. |

Aplikasi portofolio pribadi yang dirender dengan Spring Boot dan Thymeleaf. Aplikasi menyediakan halaman publik, REST API JSON, form kontak, serta dashboard admin untuk mengelola proyek dan sertifikat.

## Menjalankan aplikasi

Persyaratan: Java 17 atau lebih baru dan Maven Wrapper.
=======
# Tugas
Nama  : M. IRFAN
Nim   : 202515035

## Cara Run

Persyaratan: Java 25
>>>>>>> 198a5440f0a78b517606c0df9d8df1d6210666a4

```powershell
.\mvnw.cmd spring-boot:run
```

Buka `http://localhost:8080`. Halaman login admin ada di `/shea`. Kredensial demo bawaan: `admin@portfolio.local` / `change-me`. Atur `PORTFOLIO_ADMIN_USERNAME` dan `PORTFOLIO_ADMIN_PASSWORD` melalui environment variable bila ingin menggantinya.

## Struktur proyek

<<<<<<< HEAD
```text
src/main/java/com/example/demo/
â”œâ”€â”€ controller/   # Halaman, REST API, dan admin
â”œâ”€â”€ model/        # Profile, Skill, Project, Certificate, ContactMessage
â””â”€â”€ service/      # Data portofolio dalam memori
src/main/resources/
â”œâ”€â”€ templates/    # Template Thymeleaf
â””â”€â”€ static/       # CSS, JavaScript, dan gambar
```

Data proyek, sertifikat, dan profil disimpan dalam memori oleh `PortfolioService`. Perubahan dari dashboard akan kembali ke data awal saat aplikasi dimulai ulang.
=======
--
>>>>>>> 198a5440f0a78b517606c0df9d8df1d6210666a4

## Endpoint REST

| Metode | Endpoint | Hasil |
|---|---|---|
| GET | `/api/profile` | Data profil dalam JSON, `200` |
| GET | `/api/skills` | Daftar keahlian dan persentase, `200` |
| GET | `/api/projects` | Daftar proyek, `200` |
| GET | `/api/projects/{id}` | Detail proyek, `200` atau `404` |
| POST | `/api/projects` | Menambah proyek, `201` atau `400` |
| PUT | `/api/projects/{id}` | Mengubah proyek, `200`, `400`, atau `404` |
| DELETE | `/api/projects/{id}` | Menghapus proyek, `204` atau `404` |
| POST | `/api/contact` | Menerima pesan kontak, `201` atau `400` |

## Contoh pengujian HTTPie

Jalankan aplikasi terlebih dahulu, lalu gunakan HTTPie CLI:

```powershell
http --print=hb GET :8080/
http GET :8080/api/profile
http GET :8080/api/skills
http GET :8080/api/projects
http GET :8080/api/projects/1
http POST :8080/api/projects name="Portfolio Spring" description="Aplikasi portofolio" technology="Java, Spring Boot, Thymeleaf" category="Web App"
http PUT :8080/api/projects/1 name="Portfolio Spring" description="Aplikasi portofolio" technology="Java, Spring Boot" category="Web App"
http DELETE :8080/api/projects/1
http POST :8080/api/contact name="Budi" email="budi@example.com" message="Halo"
```

Untuk kasus gagal, coba `http GET :8080/api/projects/999` dan `http POST :8080/api/contact name="" email="salah" message=""`. Simpan screenshot hasil HTTPie dan halaman browser untuk disertakan dalam laporan tugas.

## 6. Sumber referensi, aset, dan bantuan AI

- **Referensi desain antarmuka:** [EkiZR/Portofolio_V5](https://github.com/EkiZR/Portofolio_V5) digunakan sebagai referensi desain dan interaksi. Implementasi portofolio ini disusun ulang menggunakan Spring Boot, Thymeleaf, CSS, dan JavaScript.
- **Dokumentasi teknis:** [Spring Boot](https://spring.io/projects/spring-boot), [Thymeleaf](https://www.thymeleaf.org/), [Jakarta Bean Validation](https://jakarta.ee/specifications/bean-validation/), dan [HTTPie CLI](https://httpie.io/docs/cli).
- **Ikon:** Ikon SVG pada kartu statistik, tab portofolio, dan tautan sosial dibuat sebagai SVG inline dengan gaya yang merujuk pada [Lucide](https://lucide.dev/). Tidak ada paket ikon eksternal yang diperlukan aplikasi.
- **Data dan aset pribadi:** Informasi profil dilengkapi dari [halaman Google Sites Muhammad Irfan](https://sites.google.com/view/irfanames/halaman-muka). Data proyek mengacu pada repositori [GitHub irfanames](https://github.com/irfanames), sedangkan data sertifikat berasal dari BISA AI Academy dan E-TIME 2026, Politeknik Negeri Jakarta. Berkas sertifikat E-TIME ditautkan melalui Google Drive di data aplikasi. Foto profil disediakan oleh pemilik portofolio dan disimpan di `src/main/resources/static`.
- **Bantuan AI:** Antigravity dan OpenAI Codex/ChatGPT digunakan sebagai alat bantu untuk meninjau kesesuaian proyek dengan spesifikasi tugas, merapikan ikon SVG dan CSS responsif, menyusun endpoint REST, menambahkan tautan Google Drive untuk sertifikat, serta membantu dokumentasi. Kode yang dibantu AI perlu ditinjau, diuji, dan dipahami mahasiswa sebelum demonstrasi.
