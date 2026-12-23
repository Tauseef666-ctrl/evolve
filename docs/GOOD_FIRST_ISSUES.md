# Good First Issues

Five starter tasks grounded in the current codebase. Each is small, self-contained, and can be verified on the emulator or with `./gradlew assembleDebug` (and `./gradlew testDebugUnitTest` for tests). Open an issue using the repo's templates or reference the relevant lines in a pull request.

---

## 1. Add a Monthly Report entry point

**What:** The monthly report is already implemented, but nothing opens it.

**Where:**

- `app/src/main/java/com/evolve/todo/MainActivity.kt:280-282` — only `binding.weeklyStatsBtn` is wired (`showStatsDialog(isWeekly = true)`).
- `app/src/main/java/com/evolve/todo/MainActivity.kt:382-414` — `showStatsDialog(isWeekly)` already has an `else` branch that renders the monthly report.
- `app/src/main/java/com/evolve/todo/DataManager.kt:191-220` — `getMonthlyReport(data)` computes totals, average, best week, and category breakdown.
- `app/src/main/res/layout/activity_main.xml:137-147` — single `weeklyStatsBtn`.
- `app/src/main/res/values/strings.xml` — `weekly_report` and `monthly_report` strings already exist.
- `app/src/main/res/layout/dialog_stats.xml:54-61` — the row label is hard-coded as `Best Day`, while the monthly branch sets `report.bestWeekStart` (`Week N`) and best-week count.

**Suggested approach:** Add a "Monthly Report" button next to "Weekly Report" (or a chooser dialog from one button), call `showStatsDialog(isWeekly = false)`, and make the "Best Day / Best Week" label match the selected report type.

**Done when:**

- Both Weekly and Monthly reports can be opened from the main screen.
- The monthly dialog shows totals, average, best week, and category breakdown without crashing when there is no data (empty breakdown shows "No data yet").
- Labels match the data shown.

---

## 2. Give tasks a real category when "All" is selected

**What:** Adding a task while the **All** filter is active saves the task with `category = "All"`.

**Where:**

- `app/src/main/java/com/evolve/todo/MainActivity.kt:28` — `filteredCategory` defaults to `TodoItem.CATEGORY_ALL`.
- `app/src/main/java/com/evolve/todo/MainActivity.kt:214-229` — `addTask()` uses `category = filteredCategory`.
- `app/src/main/java/com/evolve/todo/TodoAdapter.kt:33-38` — the category chip is hidden when `category == TodoItem.CATEGORY_ALL`.
- `app/src/main/java/com/evolve/todo/MainActivity.kt:290-301` — category filters never match `All`.
- `app/src/main/java/com/evolve/todo/DataManager.kt:133-138` — completion stats record `item.category`, so "All" can end up as a category in weekly/monthly breakdowns.

**Suggested approach:** Keep the filter (`All`) separate from a task's category. When `All` is selected, either assign a sensible default category or ask the user to pick one before saving.

**Done when:**

- A task added from the **All** view receives one of Mental / Physical / Social / Study.
- The task shows its category chip, appears under that category filter, and is recorded under that category in reports.

---

## 3. Add JVM unit tests for XP and progress logic

**What:** Test dependencies are declared, but the repository has no test source directories yet.

**Where:**

- `app/build.gradle:81-84` — `junit:junit:4.13.2` and AndroidX test dependencies are declared.
- `app/src/main/java/com/evolve/todo/TodoItem.kt:26-31` — pure `xpForDifficulty()` mapping (10 / 25 / 50).
- `app/src/main/java/com/evolve/todo/DataManager.kt:116-220` — streak updates, completion recording, weekly and monthly report calculations; these currently call `Calendar`/`Date` directly and hold a `Context`.
- `app/src/main/java/com/evolve/todo/MainActivity.kt:305-314` — level-up threshold (`level * 50`) lives in a private Activity method, harder to test.

**Suggested approach:** Start with `app/src/test/java/com/evolve/todo/` and tests for `TodoItem.xpForDifficulty` and difficulty constants. If useful, extract the date/streak/report math from `DataManager` into pure functions that accept a date or `Calendar` so they can be tested without Android.

**Done when:**

- `./gradlew testDebugUnitTest` runs and passes with meaningful assertions for XP values and any extracted logic.
- No new third-party test framework is required unless discussed in the issue.

---

## 4. Improve accessibility of task row controls

**What:** Task row buttons are small and have static content descriptions.

**Where:**

- `app/src/main/res/layout/item_todo.xml:11-18, 59-69` — check and delete `ImageView`s are 24dp × 24dp (below the 48dp touch-target guideline), with hard-coded `contentDescription="Complete"` / `"Delete"`.
- `app/src/main/java/com/evolve/todo/TodoAdapter.kt:56-78` — the check icon changes drawable and toggles `item.completed`, but the content description never changes and does not mention the task text.
- `app/src/main/res/layout/activity_main.xml:54-64, 187-200` — the share button is 32dp and the difficulty badge is a clickable `TextView` with only a generic "Difficulty" description.
- `app/src/main/res/values/strings.xml` — UI strings are centralized here; reuse them instead of inline XML text.

**Suggested approach:** Increase touch targets (padding/`minWidth`/`minHeight` or `TouchDelegate`), move descriptions to `strings.xml`, set per-item content/state descriptions in `TodoAdapter.onBindViewHolder` (e.g., "Complete task: <text>" / "Task completed: <text>"), and give clickable controls an appropriate accessibility role/state.

**Done when:**

- Check, delete, share, and difficulty controls have at least 48dp touch targets.
- TalkBack reads the action and task text/state instead of a generic label.
- Layout still renders correctly on the emulator.

---

## 5. Make the progress bar match its label

**What:** The bar under "Today's Progress" is actually XP progress toward the next level.

**Where:**

- `app/src/main/res/values/strings.xml` — `daily_progress` is `Today's Progress`.
- `app/src/main/res/layout/activity_main.xml:78-122` — label, task count, track, and fill.
- `app/src/main/java/com/evolve/todo/MainActivity.kt:317-351` — `updateProgressDisplay()` computes `progress = xp / (level * 50)` and sets the fill width from it.

**Suggested approach:** Pick the intended meaning and make both agree: either relabel the bar as level/XP progress (keeping `level × 50` semantics) or make it track tasks completed today against a daily target. Also note the fill width is clamped with `.coerceAtLeast(8)`, so the bar shows a small fill even at zero progress.

**Done when:**

- The label and the value driving the bar describe the same thing.
- Progress is clamped to 0..1 and zero progress renders as empty (or the minimum is intentional and documented).
- The bar updates after adding/completing tasks and on app restart.
