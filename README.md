# GLOBAL CHAT — Android başlangıç arayüzü

Bu paket, Android Studio'da Jetpack Compose kullanan bir projeye aktarılabilecek başlangıç arayüz kodunu içerir.

## Şu an çalışanlar
- Koyu lacivert / altın renkli giriş ekranı
- E-posta ve parola alanları (şimdilik yerel demo kontrolü)
- Örnek mesajlarla sohbet ekranı
- Mesaj yazıp ekrana yerel olarak ekleme
- Örnek çevrimiçi kullanıcı sayısı

## Henüz bağlı olmayanlar
- Gerçek Supabase e-posta kaydı ve oturum açma
- E-posta doğrulaması
- İnternetteki tüm kullanıcılara ortak gerçek zamanlı mesaj gönderme
- Kalıcı kullanıcı profili, çevrimiçi durumu ve moderasyon

## Android Studio'ya ekleme
1. Android Studio'da New Project > Empty Activity (Jetpack Compose) oluşturun.
2. Package adını `com.globalchat.app` yapın (veya MainActivity.kt dosyasındaki package satırını projenize göre değiştirin).
3. `app/src/main/java/com/globalchat/app/MainActivity.kt` dosyasını projedeki aynı konuma kopyalayın.
4. Projede Jetpack Compose ve Material 3 etkin olmalı.
5. AndroidManifest.xml içine `<uses-permission android:name="android.permission.INTERNET" />` ekleyin; Supabase bağlanınca gerekecek.

## Önemli
Bu bir başlangıç UI demosudur; henüz gerçek sohbet servisi değildir. Gerçek kullanıcı hesapları ve mesajlar için Supabase Auth, Postgres, Realtime ve Row Level Security yapılandırılmalıdır. Supabase'in resmi Kotlin quickstart'ı: https://supabase.com/docs/guides/getting-started/quickstarts/kotlin
