# Tugas
Nama  : M. IRFAN\n
Nim   : 202515035

## Cara Run

Persyaratan: Java 25

```powershell
.\mvnw.cmd spring-boot:run
```

Buka `http://localhost:8080`. Login admin tersedia di `/shea`; akun demo awal `admin@portfolio.local` dengan password `change-me`. Nilai ini dapat diganti melalui `PORTFOLIO_ADMIN_USERNAME` dan `PORTFOLIO_ADMIN_PASSWORD`.

## Data dan aset

--

## Endpoint REST

| Metode | Endpoint | Hasil |
|---|---|---|
| GET | `/api/profile` | Data profil JSON |
| GET | `/api/skills` | Daftar keahlian JSON |
| GET | `/api/projects` | Daftar proyek JSON |
| GET | `/api/projects/{id}` | Detail proyek, `404` jika tidak ditemukan |
| POST | `/api/projects` | Tambah proyek, `201` atau `400` |
| PUT | `/api/projects/{id}` | Ubah proyek, `200`, `400`, atau `404` |
| DELETE | `/api/projects/{id}` | Hapus proyek, `204` atau `404` |
| POST | `/api/contact` | Terima pesan kontak JSON, `201` atau `400` |

## Contoh HTTPie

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


=======
# portofoilo-springboot
>>>>>>> origin/main
