// JavaScript for Participant Management System

document.addEventListener('DOMContentLoaded', function() {
    // Get DOM elements
    const participantForm = document.getElementById('participantForm');
    const loadingDiv = document.getElementById('loading');
    const resultDiv = document.getElementById('result');
    const participantsList = document.getElementById('participantsList');
    const refreshListBtn = document.getElementById('refreshList');
    const testConnectionBtn = document.getElementById('testConnection');
    const submitBtn = document.getElementById('submitBtn');

    // Initialize the application
    init();

    function init() {
        // Load participants on page load
        loadParticipants();
        
        // Test database connection
        testDatabaseConnection();
        
        // Set up event listeners
        setupEventListeners();
    }

    function setupEventListeners() {
        // Form submission
        participantForm.addEventListener('submit', handleFormSubmit);
        
        // Refresh participants list
        refreshListBtn.addEventListener('click', loadParticipants);
        
        // Test database connection
        testConnectionBtn.addEventListener('click', testDatabaseConnection);
        
        // Form reset
        participantForm.addEventListener('reset', function() {
            hideResult();
        });

        // Real-time validation
        const inputs = participantForm.querySelectorAll('input, select');
        inputs.forEach(input => {
            input.addEventListener('input', validateField);
            input.addEventListener('blur', validateField);
        });
    }

    async function handleFormSubmit(e) {
        e.preventDefault();
        
        // Validate form
        if (!validateForm()) {
            return;
        }
        
        // Get form data
        const formData = new FormData(participantForm);
        const participantData = {
            name: formData.get('name').trim(),
            theoryMark1: parseInt(formData.get('theoryMark1')),
            theoryMark2: parseInt(formData.get('theoryMark2')),
            practicalMark1: parseInt(formData.get('practicalMark1')),
            practicalMark2: parseInt(formData.get('practicalMark2')),
            sportsQuotaPresent: formData.get('sportsQuotaPresent')
        };
        
        // Show loading
        showLoading();
        hideResult();
        submitBtn.disabled = true;
        
        try {
            const response = await fetch('/api/participant/add', {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json'
                },
                body: JSON.stringify(participantData)
            });
            
            const result = await response.json();
            
            if (result.success) {
                showResult(`✅ Success! ${result.fullResult}`, 'success');
                participantForm.reset();
                loadParticipants(); // Refresh the list
            } else {
                showResult(`❌ ${result.message}`, 'error');
            }
            
        } catch (error) {
            console.error('Error adding participant:', error);
            showResult('❌ Network error. Please check your connection and try again.', 'error');
        } finally {
            hideLoading();
            submitBtn.disabled = false;
        }
    }

    async function loadParticipants() {
        try {
            const response = await fetch('/api/participants');
            const result = await response.json();
            
            if (result.success) {
                displayParticipants(result.participants);
            } else {
                console.error('Failed to load participants:', result.message);
                displayEmptyState();
            }
            
        } catch (error) {
            console.error('Error loading participants:', error);
            displayEmptyState();
        }
    }

    function displayParticipants(participants) {
        if (!participants || participants.length === 0) {
            displayEmptyState();
            return;
        }
        
        const participantsHTML = participants.map(participant => `
            <div class="participant-card">
                <div class="participant-header">
                    <div class="participant-name">${escapeHtml(participant.name)}</div>
                    <div class="participant-id">${escapeHtml(participant.id)}</div>
                </div>
                <div class="participant-details">
                    <div class="detail-item">
                        <div class="detail-label">Theory Marks</div>
                        <div class="detail-value">${participant.theoryMark1}, ${participant.theoryMark2}</div>
                    </div>
                    <div class="detail-item">
                        <div class="detail-label">Practical Marks</div>
                        <div class="detail-value">${participant.practicalMark1}, ${participant.practicalMark2}</div>
                    </div>
                    <div class="detail-item">
                        <div class="detail-label">Sports Quota</div>
                        <div class="detail-value">${participant.sportsQuotaPresent}</div>
                    </div>
                    <div class="detail-item">
                        <div class="detail-label">Total Score</div>
                        <div class="detail-value">${participant.total}</div>
                    </div>
                </div>
                <div class="participant-result ${participant.result.toLowerCase()}">
                    ${participant.result}
                </div>
            </div>
        `).join('');
        
        participantsList.innerHTML = participantsHTML;
    }

    function displayEmptyState() {
        participantsList.innerHTML = `
            <div class="empty-state">
                <p>No participants registered yet. Add the first participant above!</p>
            </div>
        `;
    }

    async function testDatabaseConnection() {
        testConnectionBtn.disabled = true;
        testConnectionBtn.textContent = 'Testing...';
        
        try {
            const response = await fetch('/api/test-connection');
            const result = await response.json();
            
            if (result.success) {
                showResult('✅ Database connection successful!', 'success');
            } else {
                showResult('❌ Database connection failed. Please check PostgreSQL is running.', 'error');
            }
            
        } catch (error) {
            console.error('Error testing connection:', error);
            showResult('❌ Failed to test database connection.', 'error');
        } finally {
            testConnectionBtn.disabled = false;
            testConnectionBtn.textContent = 'Test DB Connection';
        }
    }

    function validateForm() {
        let isValid = true;
        const inputs = participantForm.querySelectorAll('input[required], select[required]');
        
        inputs.forEach(input => {
            if (!validateField({ target: input })) {
                isValid = false;
            }
        });
        
        return isValid;
    }

    function validateField(e) {
        const field = e.target;
        const value = field.value.trim();
        let isValid = true;
        let errorMessage = '';
        
        // Remove existing error styling
        field.classList.remove('error');
        
        // Validate based on field type
        switch (field.name) {
            case 'name':
                if (!value || value.length < 2) {
                    errorMessage = 'Name must be at least 2 characters long';
                    isValid = false;
                }
                break;
                
            case 'theoryMark1':
            case 'theoryMark2':
                const theoryValue = parseInt(value);
                if (isNaN(theoryValue) || theoryValue < 0 || theoryValue > 50) {
                    errorMessage = 'Theory marks must be between 0 and 50';
                    isValid = false;
                }
                break;
                
            case 'practicalMark1':
            case 'practicalMark2':
                const practicalValue = parseInt(value);
                if (isNaN(practicalValue) || practicalValue < 0 || practicalValue > 100) {
                    errorMessage = 'Practical marks must be between 0 and 100';
                    isValid = false;
                }
                break;
                
            case 'sportsQuotaPresent':
                if (!value || (value !== 'Yes' && value !== 'No')) {
                    errorMessage = 'Please select sports quota status';
                    isValid = false;
                }
                break;
        }
        
        // Show/hide error
        if (!isValid) {
            field.classList.add('error');
            showFieldError(field, errorMessage);
        } else {
            hideFieldError(field);
        }
        
        return isValid;
    }

    function showFieldError(field, message) {
        // Remove existing error message
        hideFieldError(field);
        
        // Create error element
        const errorElement = document.createElement('div');
        errorElement.className = 'field-error';
        errorElement.textContent = message;
        
        // Insert after the field
        field.parentNode.insertBefore(errorElement, field.nextSibling);
    }

    function hideFieldError(field) {
        const errorElement = field.parentNode.querySelector('.field-error');
        if (errorElement) {
            errorElement.remove();
        }
    }

    function showLoading() {
        loadingDiv.classList.remove('hidden');
    }

    function hideLoading() {
        loadingDiv.classList.add('hidden');
    }

    function showResult(message, type) {
        resultDiv.textContent = message;
        resultDiv.className = `result ${type}`;
        resultDiv.classList.remove('hidden');
        
        // Auto-hide success messages after 5 seconds
        if (type === 'success') {
            setTimeout(() => {
                hideResult();
            }, 5000);
        }
    }

    function hideResult() {
        resultDiv.classList.add('hidden');
    }

    function escapeHtml(text) {
        const map = {
            '&': '&amp;',
            '<': '&lt;',
            '>': '&gt;',
            '"': '&quot;',
            "'": '&#039;'
        };
        return text.replace(/[&<>"']/g, function(m) { return map[m]; });
    }

    // Global functions for test cases
    window.fillTestCase1 = function() {
        document.getElementById('name').value = 'Veena';
        document.getElementById('theoryMark1').value = '30';
        document.getElementById('theoryMark2').value = '20';
        document.getElementById('practicalMark1').value = '40';
        document.getElementById('practicalMark2').value = '60';
        document.getElementById('sportsQuotaPresent').value = 'No';
        hideResult();
    };

    window.fillTestCase2 = function() {
        document.getElementById('name').value = '';
        document.getElementById('theoryMark1').value = '30';
        document.getElementById('theoryMark2').value = '20';
        document.getElementById('practicalMark1').value = '40';
        document.getElementById('practicalMark2').value = '60';
        document.getElementById('sportsQuotaPresent').value = 'Yes';
        hideResult();
    };

    window.fillTestCase3 = function() {
        document.getElementById('name').value = 'Arjun';
        document.getElementById('theoryMark1').value = '35';
        document.getElementById('theoryMark2').value = '40';
        document.getElementById('practicalMark1').value = '55';
        document.getElementById('practicalMark2').value = '60';
        document.getElementById('sportsQuotaPresent').value = 'Yes';
        hideResult();
    };
});

// Add CSS for field errors
const style = document.createElement('style');
style.textContent = `
    .form-group input.error,
    .form-group select.error {
        border-color: #e53e3e !important;
        background-color: #fed7d7 !important;
    }
    
    .field-error {
        color: #e53e3e;
        font-size: 0.875rem;
        margin-top: 5px;
        font-weight: 500;
    }
`;
document.head.appendChild(style);
