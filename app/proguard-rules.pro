# Project code/proguard rules

-keep class com.awais.smartshoppinglist.database.** { *; }
-keep class com.awais.smartshoppinglist.repository.** { *; }
-keep class com.awais.smartshoppinglist.viewmodel.** { *; }
-keep class com.awais.smartshoppinglist.ui.** { *; }

-keepnames class * extends android.app.Application
-keepnames class * extends android.app.Activity
-keepnames class * extends android.app.Fragment
-keepnames class * extends androidx.appcompat.app.AppCompatActivity
-keepnames class * extends androidx.fragment.app.Fragment

-keepclassmembers class ** {
    @androidx.room.* <methods>;
}
