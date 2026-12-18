# Keep exp4j mathematical expression evaluation library
-keep class net.objecthunter.exp4j.** { *; }
-dontwarn net.objecthunter.exp4j.**

# Keep Kotlinx Serialization for Navigation Compose and JSON persistence
-keepattributes *Annotation*, Signature, InnerClasses, EnclosingMethod

-keepclassmembers class * {
    *** Companion;
}

-keepclasseswithmembers class * {
    public static *** companion(...);
}

-keepclassmembers class * {
    *** INSTANCE;
    *** serializer(...);
}

-keep @kotlinx.serialization.Serializable class * { *; }
-keepclassmembers class * {
    @kotlinx.serialization.Serializable *;
}
-keep class * implements kotlinx.serialization.KSerializer { *; }
-keepclassmembers class * implements kotlinx.serialization.KSerializer {
    *** INSTANCE;
}

# Keep app-specific serializable navigation targets and models
-keep class dev.eledrissi.composedcalc.Screen { *; }
#-keep class dev.eledrissi.composedcalc.History { *; }
-keep class dev.eledrissi.composedcalc.modules.HistoryItem { *; }
-keep @androidx.annotation.Keep class * { *; }
