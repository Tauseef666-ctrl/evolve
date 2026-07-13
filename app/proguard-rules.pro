# Proguard rules for Evolve

-keepattributes *Annotation*

# Keep all app classes (prevents R8 from stripping/renaming custom Views, Activities, etc.)
-keep class com.evolve.todo.** { *; }

# Keep data classes
-keep class com.evolve.todo.TodoItem { *; }
-keep class com.evolve.todo.TodoItem$* { *; }
-keep class com.evolve.todo.DataManager$DayStats { *; }
-keep class com.evolve.todo.DataManager$SavedData { *; }
-keep class com.evolve.todo.DataManager$WeekReport { *; }
-keep class com.evolve.todo.DataManager$MonthReport { *; }
-keep class com.evolve.todo.QuoteManager$Quote { *; }

# Keep custom Views referenced in XML
-keep class com.evolve.todo.ConfettiView { *; }
-keep class com.evolve.todo.SoundManager { *; }

# Keep View Binding
-keep class com.evolve.todo.databinding.** { *; }

# Material Design
-keep class com.google.android.material.** { *; }

# AndroidX
-keep class androidx.** { *; }

# Keep org.json usage
-keep class org.json.** { *; }
