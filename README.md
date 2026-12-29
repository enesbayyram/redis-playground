# Redis Playground

Spring Boot uygulamasını yerel ortamda çalıştırmak için JDK 25 ve Docker Desktop gerekir.

## Başlatma

Proje klasöründe PowerShell açıp servisleri başlatın:

```powershell
docker compose up -d
.\mvnw.cmd spring-boot:run
```

Uygulama varsayılan olarak `http://localhost:8080` adresinde açılır. 8080 başka bir uygulama tarafından kullanılıyorsa ikinci komutta portu değiştirin:

```powershell
.\mvnw.cmd spring-boot:run "-Dspring-boot.run.arguments=--server.port=8081"
```

PostgreSQL ve Redis Docker Compose ile başlatılır. PostgreSQL `5433`, Redis `6380` portunda dinler; bu portlar `application.yaml` varsayılanlarıyla eşleşir. PostgreSQL verisi `postgres_data` isimli kalıcı Docker volume'unda tutulur. İlk başlatmada `redis` şeması otomatik oluşturulur.

Testleri çalıştırmak için:

```powershell
.\mvnw.cmd test
```

Servisleri durdurmak için:

```powershell
docker compose down
```

Compose dosyasındaki veritabanı kullanıcı adı ve şifresi yalnızca yerel geliştirme için varsayılan değerlerdir. Paylaşılan veya canlı ortamlarda `DB_URL`, `DB_USERNAME`, `DB_PASSWORD`, `REDIS_HOST` ve `REDIS_PORT` ortam değişkenlerini güvenli değerlerle tanımlayın.
