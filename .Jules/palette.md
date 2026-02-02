## 2024-12-16 - Prevent Stale Data Confusion
**Learning:** In search-as-you-type interfaces, showing previous results or errors while a new request is in progress can confuse users. It's better to hide the result container and show a clear loading indicator.
**Action:** Always bind the visibility of result and error containers to the inverse of the loading state (`!isLoading`) during active searches.
