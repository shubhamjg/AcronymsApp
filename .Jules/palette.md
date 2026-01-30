## 2025-01-30 - [Material Search Input & Loading State]
**Learning:** Using `TextInputLayout` with `endIconMode="clear_text"` provides a native, accessible way to clear search input, which is a frequent user action. Combining this with a `ProgressBar` linked to the ViewModel's loading state significantly reduces perceived latency and prevents users from feeling "stuck" during network operations.
**Action:** Always prefer `TextInputLayout` over plain `EditText` for search fields in Material-themed apps, and ensure every asynchronous operation has a corresponding visual loading indicator.
