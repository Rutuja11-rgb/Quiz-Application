const apiUrl = "http://localhost:8080/api/questions/sql";
let questions = [];
let currentQuestion = 0;
let score = 0;
let timer;
let timeLeft = 20;

window.onload = function () {
  fetch(apiUrl)
    .then((response) => response.json())
    .then((data) => {
      questions = data;
      displayQuestion();
      startTimer();
    })
    .catch((error) => {
      console.error("Error fetching questions:", error);
    });
};

function displayQuestion() {
  if (currentQuestion < questions.length) {
    const q = questions[currentQuestion];
    document.getElementById("question").innerText = q.question;
    document.getElementById("option1").innerText = q.option1;
    document.getElementById("option2").innerText = q.option2;
    document.getElementById("option3").innerText = q.option3;
    document.getElementById("option4").innerText = q.option4;
    document.getElementById("questionNumber").innerText = `Question ${currentQuestion + 1} of ${questions.length}`;
    resetTimer();
  } else {
    localStorage.setItem("score", score);
    window.location.href = "result.html";
  }
}

function checkAnswer(option) {
  const q = questions[currentQuestion];
  if (q.answer === option) {
    score++;
  }
  currentQuestion++;
  displayQuestion();
}

function nextQuestion() {
  currentQuestion++;
  displayQuestion();
}

function startTimer() {
  timer = setInterval(() => {
    timeLeft--;
    document.getElementById("timer").innerText = `Time: ${timeLeft}`;
    if (timeLeft === 0) {
      clearInterval(timer);
      currentQuestion++;
      displayQuestion();
    }
  }, 1000);
}

function resetTimer() {
  clearInterval(timer);
  timeLeft = 20;
  document.getElementById("timer").innerText = `Time: ${timeLeft}`;
  startTimer();
}
