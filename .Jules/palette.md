## 2025-05-14 - [State Management in Search UX]
**Learning:** When adding a loading state to a search interface, failing to clear previous results or errors can lead to stale data being displayed if the subsequent search fails or returns no results. This is especially true when using compound visibility logic in DataBinding.
**Action:** Always clear result and error LiveData at the beginning of a search operation.

## 2025-05-14 - [Accessibility for Status Indicators]
**Learning:** Non-textual status indicators like `ProgressBar` are invisible to screen readers unless they have a `contentDescription`.
**Action:** Always provide an `android:contentDescription` for `ProgressBar` components.
