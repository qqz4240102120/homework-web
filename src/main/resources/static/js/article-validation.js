// Frontend validation for article form
document.addEventListener('DOMContentLoaded', function() {
    const form = document.getElementById('articleForm');
    if (!form) return;

    form.addEventListener('submit', function(event) {
        let isValid = true;
        const titleInput = form.querySelector('input[name="title"]');
        const contentInput = form.querySelector('textarea[name="content"]');
        const titleError = document.getElementById('titleError');
        const contentError = document.getElementById('contentError');

        // Clear previous error messages
        titleError.textContent = '';
        contentError.textContent = '';

        // Title validation: minimum 3 characters
        if (titleInput.value.trim().length < 3) {
            titleError.textContent = 'Title must be at least 3 characters long.';
            isValid = false;
        }

        // Content validation: minimum 10 characters
        if (contentInput.value.trim().length < 10) {
            contentError.textContent = 'Content must be at least 10 characters long.';
            isValid = false;
        }

        if (!isValid) {
            event.preventDefault();
        }
    });
});
