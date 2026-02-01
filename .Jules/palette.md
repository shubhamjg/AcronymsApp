## 2023-11-21 - [Improving Input UX with TextInputLayout]
**Learning:** Using `TextInputLayout` with `app:endIconMode="clear_text"` provides a standard, accessible, and user-friendly way to manage text input in Android, especially for search fields. Additionally, hiding stale data during loading states prevents user confusion.
**Action:** Always prefer `TextInputLayout` over plain `EditText` for primary user inputs and ensure `isLoading` state correctly manages the visibility of result and error containers.
