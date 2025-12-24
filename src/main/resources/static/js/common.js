// Tailwind 설정
if (typeof tailwind !== 'undefined') {
  tailwind.config = {
    darkMode: 'class',
  }
}

// 테마 관리 로직
document.addEventListener('DOMContentLoaded', () => {
  const themeToggle = document.getElementById('themeToggle');
  const themeIcon = document.getElementById('themeIcon');
  const html = document.documentElement;

  // 초기 테마 설정 (localStorage 또는 시스템 설정 확인)
  const savedTheme = localStorage.getItem('theme');
  const prefersDark = window.matchMedia('(prefers-color-scheme: dark)').matches;

  if (savedTheme === 'dark' || (!savedTheme && prefersDark)) {
    html.classList.add('dark');
    if (themeIcon) themeIcon.innerText = '☀️';
  } else {
    html.classList.remove('dark');
    if (themeIcon) themeIcon.innerText = '🌙';
  }

  // 테마 토글 이벤트 바인딩
  if (themeToggle) {
    themeToggle.addEventListener('click', () => {
      if (html.classList.contains('dark')) {
        html.classList.remove('dark');
        localStorage.setItem('theme', 'light');
        if (themeIcon) themeIcon.innerText = '🌙';
      } else {
        html.classList.add('dark');
        localStorage.setItem('theme', 'dark');
        if (themeIcon) themeIcon.innerText = '☀️';
      }
    });
  }
});
