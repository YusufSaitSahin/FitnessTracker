# Fitness Tracker

JavaFX ile geliştirdiğim bu masaüstü uygulamasında antrenmanlarımı set, tekrar ve ağırlık bazında kaydedebiliyor, bir egzersizde son kullandığım ağırlığı görebiliyorum. Proje geliştirme aşamasında.

## Özellikler

- Egzersizleri ada göre filtreleme, hedef kas grubunu ve hareket ipuçlarını görüntüleme
- Antrenman sırasında setleri kaydetme ve aynı egzersizin son kaydına bakma
- Antrenman sonunda toplam set sayısını ve hacmi hesaplama (her set için tekrar × ağırlık değerlerinin toplamı)
- Seçilen tarihteki antrenmanları listeleme ve günlük takviye kullanımını kaydetme

## Kurulum

1. JDK 25, JavaFX SDK 26 ve MySQL 8 kurun. MySQL Connector/J sürücüsü proje içindeki `lib/` dizininde bulunur.
2. Yerel MySQL sunucusunda (localhost, 3306) boş bir `training_app` veritabanı oluşturun. MySQL Workbench üzerinden bu şemayı seçip `database.sql` dosyasını çalıştırın. **Bu betik mevcut tabloları silip yeniden oluşturur.** Mevcut bir kurulumu çalıştırırken bu adımı atlayın.
3. Uygulama için yalnızca gerekli izinleri olan bir MySQL kullanıcısı tercih edin. Uygulama `exercises`, `workout_sessions` ve `workout_details` tablolarını okur. `workout_sessions`, `workout_details` ve `supplement_log` tablolarına kayıt ekler.
4. Eclipse üzerinde projeyi içe aktarın. JavaFX SDK içindeki `lib` dizinini modül yoluna ekleyin. Çalıştırma yapılandırmasında VM arguments alanına kendi SDK yolunuzla aşağıdaki seçenekleri yazın.

    ~~~text
    --module-path "C:\javafx-sdk-26\lib" --add-modules javafx.controls,javafx.fxml --enable-native-access=javafx.graphics
    ~~~

5. Uygulamayı başlatan işlemin ortamında `FITNESS_DB_USER` ve `FITNESS_DB_PASSWORD` değişkenlerini tanımlayın. Eclipse kullanıyorsanız Run Configurations → Java Application → Environment bölümünü kullanabilirsiniz. Yapılandırmayı yerel tutun, parola içeren bir .launch dosyasını paylaşmayın. Uygulama .env dosyasını otomatik okumaz.
6. `src/application/Main.java` sınıfını çalıştırın. Bağlantıyı kontrol etmek için egzersiz listesini açın.

## Kod yapısı

- `src/views` ve `src/controllers` ekranları ve kullanıcı etkileşimlerini içerir.
- `src/models` antrenman, set ve takviye kayıtlarını temsil eder.
- `src/utils/DatabaseConnection.java` JDBC bağlantısını açar. Kullanıcı adı veya parola eksikse ilgili değişkenin adını bildirir.
- Antrenman geçmişi `workout_sessions` ve `workout_details` tablolarının `session_id` üzerinden birleştirilmesiyle oluşturulur.
