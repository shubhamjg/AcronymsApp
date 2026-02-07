## 2025-05-14 - [Search Input and Loading UX]
**Learning:** Upgrading standard `EditText` to `TextInputLayout` with `clear_text` and adding an `isLoading` state in the ViewModel provides a significant micro-UX boost. Explicitly clearing state and canceling previous jobs prevents stale data and race conditions.
**Action:** Always consider `TextInputLayout` for search fields and ensure `isLoading` states are properly managed in ViewModels to drive progress indicators.
