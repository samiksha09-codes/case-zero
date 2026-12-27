(function() {
  function updateTimer() {
    const end = parseInt(sessionStorage.getItem('caseTimer'));
    if (!end) return;
    const remaining = end - Date.now();
    const el = document.getElementById('timerDisplay');
    if (!el) return;

    if (remaining <= 0) {
      el.textContent = '⏱ TIME UP';
      el.style.color = '#ff3333';
      return;
    }

    const mins = Math.floor(remaining / 60000);
    const secs = Math.floor((remaining % 60000) / 1000);
    el.textContent = `⏱ ${String(mins).padStart(2,'0')}:${String(secs).padStart(2,'0')}`;

    if (remaining < 120000) {
      el.style.color = '#ff4444';
      el.style.animation = 'timerPulse 1s infinite';
    }
  }

  updateTimer();
  setInterval(updateTimer, 1000);
})();