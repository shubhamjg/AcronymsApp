## 2025-05-14 - [Stale Data Management during Loading]
**Learning:** In search-based interfaces, showing stale results or previous error messages while a new request is in flight can confuse users. Explicitly hiding these components when `isLoading` is true improves clarity and perceived responsiveness.
**Action:** Always link the visibility of result containers and error labels to both the data presence and the loading state (`!isLoading && hasData`).
