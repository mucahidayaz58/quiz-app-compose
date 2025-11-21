# === Genel Gerekli Ayarlar ===
-keepattributes *Annotation*
-keepattributes SourceFile,LineNumberTable
-renamesourcefileattribute SourceFile

# === Android Temel Sınıfları (Gerekli) ===
-keep public class * extends android.app.Activity
-keep public class * extends android.app.Application
-keep class * extends android.app.Service
-keep class * extends android.content.BroadcastReceiver
-keep class * extends android.content.ContentProvider

# === View Constructorları ===
-keepclassmembers class * {
    public <init>(android.content.Context);
    public <init>(android.content.Context, android.util.AttributeSet);
    public <init>(android.content.Context, android.util.AttributeSet, int);
}

# === Parcelable ve Serializable ===
-keepclassmembers class * implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator *;
}

-keep class * implements java.io.Serializable {
    static final long serialVersionUID;
    private static final java.io.ObjectStreamField[] serialPersistentFields;
    private void writeObject(java.io.ObjectOutputStream);
    private void readObject(java.io.ObjectInputStream);
    java.lang.Object writeReplace();
    java.lang.Object readResolve();
}

# === GSON / JSON ===
-keep class com.google.gson.** { *; }
-dontwarn com.google.gson.**

# === Picasso ===
-keep class com.squareup.picasso.** { *; }
-dontwarn com.squareup.okhttp.**

# === Compose (varsa) ===
-keep class androidx.compose.** { *; }
-dontwarn androidx.compose.**

# === AndroidX / Multidex ===
-keep class androidx.** { *; }
-dontwarn androidx.**

# === OkHttp ve Okio (network) ===
-dontwarn javax.annotation.**
-dontwarn okhttp3.internal.platform.**
-dontwarn org.conscrypt.**
-dontwarn org.bouncycastle.**
-dontwarn org.openjsse.**
-dontwarn org.codehaus.mojo.animal_sniffer.*

# === Google SDK ===
-keep class com.google.android.gms.** { *; }
-dontwarn com.google.android.gms.**

# === AdMob ===
-keep class com.google.android.gms.ads.** { *; }
-dontwarn com.google.android.gms.ads.**

# === TopOn / AnyThink ===
-keep class com.anythink.** { *; }
-dontwarn com.anythink.**
-keep interface com.anythink.** { *; }
-keep class com.topon.** { *; }
-dontwarn com.topon.**
-keep class com.thinkup.** { *; }

# === Network Adaptörleri ===
-keep class com.anythink.network.** { *; }
-dontwarn com.anythink.network.**

# === Facebook Audience Network ===
-keep class com.facebook.ads.** { *; }
-dontwarn com.facebook.ads.**

# === Vungle ===
-keep class com.vungle.ads.** { *; }
-dontwarn com.vungle.ads.**

# === Chartboost ===
-keep class com.chartboost.** { *; }

# === Moat (Görüntüleme Takibi) ===
-keep class com.moat.** { *; }
-dontwarn com.moat.**

# === IAB (Reklam SDK Uyum) ===
-keep class com.iab.** { *; }
-dontwarn com.iab.**

# === MBridge ===
-keep class com.mbridge.** { *; }
-dontwarn com.mbridge.**
-keep class androidx.viewpager.widget.PagerAdapter { *; }
-keep class androidx.viewpager.widget.ViewPager$OnPageChangeListener { *; }

# === IronSource (JS arayüz) ===
-dontwarn com.ironsource.sdk.controller.IronSourceWebView$JSInterface

# === Protobuf ===
-keep class * extends com.google.protobuf.GeneratedMessageLite { *; }
-dontwarn com.google.protobuf.**
-keepclassmembers class com.google.protobuf.** { *; }
