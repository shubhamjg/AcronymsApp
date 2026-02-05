## 2026-02-05 - [Search Debouncing and State Management]
**Learning:** In Android apps with rapid user input (like search), it is critical to cancel existing coroutine jobs before launching new ones to avoid race conditions and stale data overwriting newer results. Using a Job reference and `searchJob?.cancel()` is a simple, effective pattern.
**Action:** Always implement job cancellation for search/filter functionalities.

## 2026-02-05 - [Material Input UX]
**Learning:** Upgrading standard `EditText` to `TextInputLayout` with `clear_text` mode significantly improves the "reset" experience for users, which is a major accessibility and usability win.
**Action:** Prefer `TextInputLayout` for all search inputs.
