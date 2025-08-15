let currentQuestionIndex = 0;
let questions = [];
let correctAnswers = 0;
let totalQuestions = 0;

// ✅ Extract subject from URL query parameters
function getSubjectFromURL() {
    const params = new URLSearchParams(window.location.search);
    return params.get('subject') || 'Java'; // default to Java if not provided
}

// ✅ Fetch questions based on subject
async function fetchQuestions() {
    const subject = getSubjectFromURL(); // dynamically get subject
    const apiUrl = `http://localhost:8080/api/questions/${subject}`;

    try {
        const response = await fetch(apiUrl);
        if (!response.ok) {
            throw new Error('Network response was not ok');
        }
        questions = await response.json();
        totalQuestions = questions.length;
        document.getElementById('total-questions').textContent = totalQuestions;
        displayQuestion();
    } catch (error) {
        console.error('Error fetching questions:', error);
        document.getElementById('question-text').textContent = "Failed to load questions. Please try again.";
    }
}

function displayQuestion() {
    if (questions.length === 0) return;

    const questionText = document.getElementById('question-text');
    const optionsContainer = document.getElementById('options-container');
    const currentQuestion = questions[currentQuestionIndex];

    questionText.textContent = currentQuestion.question;
    optionsContainer.innerHTML = '';

    // ✅ Handle case when options are missing or empty
    const options = currentQuestion.options && currentQuestion.options.length > 0
        ? currentQuestion.options
        : generateDummyOptions(currentQuestion.correctAnswer);

    options.forEach(option => {
        const button = document.createElement('button');
        button.textContent = option;
        button.className = 'option';
        button.onclick = () => checkAnswer(option);
        optionsContainer.appendChild(button);
    });

    document.getElementById('current-question').textContent = currentQuestionIndex + 1;
}

// ✅ Fallback: Generate dummy options if options list is empty
function generateDummyOptions(correctAnswer) {
    const allOptions = [correctAnswer, "Wrong A", "Wrong B", "Wrong C"];
    return shuffleArray(allOptions);
}

// ✅ Shuffle array to randomize dummy options
function shuffleArray(arr) {
    return arr.sort(() => Math.random() - 0.5);
}

function checkAnswer(selectedOption) {
    const currentQuestion = questions[currentQuestionIndex];
    if (selectedOption === currentQuestion.correctAnswer) {
        correctAnswers++;
    }
    nextQuestion();
}

function nextQuestion() {
    if (currentQuestionIndex < questions.length - 1) {
        currentQuestionIndex++;
        displayQuestion();
    } else {
        localStorage.setItem('quizScore', correctAnswers);
        localStorage.setItem('totalQuestions', totalQuestions);
        window.location.href = 'result.html';
    }
}

window.onload = fetchQuestions;
