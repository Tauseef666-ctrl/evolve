# Proguard rules for Evolve

# Keep Kotlin metadata
-keepattributes *Annotation*

# Keep data classes
-keep class com.evolve.todo.TodoItem { *; }
-keep class com.evolve.todo.DataManager$DayStats { *; }
-keep class com.evolve.todo.DataManager$SavedData { *; }
-keep class com.evolve.todo.QuoteManager$Quote { *; }

# Keep View Binding
-keep class com.evolve.todo.databinding.** { *; }

# Material Design
-keep class com.google.android.material.** { *; }

# AndroidX
-keep class androidx.** { *; }
