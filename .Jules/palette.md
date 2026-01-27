# Palette UX/Accessibility Journal

## Acronyms App Improvements

### 1. Search Debounce
- **What:** Implemented a 300ms delay before triggering the network request after the user stops typing.
- **Why:** Reduces unnecessary network traffic and prevents the UI from flickering or showing outdated results due to race conditions when multiple requests are launched in rapid succession.
- **Accessibility:** Provides a smoother experience for users who may type slowly or use assistive technologies, as the results don't change constantly while they are still inputting.

### 2. Input Validation
- **What:** Added a minimum character limit (2 characters) for searching.
- **Why:** Prevents very broad or meaningless searches that often return error states or too many results. Shows a helpful hint (`R.string.type_more`) when the input is too short.
- **Accessibility:** Informs the user about the application's expectations, reducing frustration and making the interface more predictable.

### 3. Loading Indicator
- **What:** Added a `ProgressBar` that is visible during network requests.
- **Why:** Provides immediate visual feedback that the application is working on the user's request.
- **Accessibility:** Essential for users to know that an action is in progress, especially in network-dependent applications. Screen readers will also be able to announce the presence of the loading state if properly configured (though standard ProgressBar already helps).

### 4. Keyboard Management
- **What:** Automatically hide the soft keyboard when the user presses the "Done" action.
- **Why:** Clears the screen so the user can see the results immediately without having to manually dismiss the keyboard.
- **Accessibility:** Reduces the number of interactions needed to achieve the goal, improving the flow for all users, including those with motor impairments.

### 5. Layout Refinement
- **What:** Added padding to the root layout and improved constraints for better spacing.
- **Why:** Makes the UI feel less cramped and more professional.
- **Accessibility:** Better spacing improves readability and makes touch targets (like the search field) easier to interact with.
