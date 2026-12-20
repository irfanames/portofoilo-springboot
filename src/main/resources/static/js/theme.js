const themeButtons = document.querySelectorAll('.theme-toggle');
const savedTheme = window.localStorage.getItem('irfan-portfolio-theme');

const applyTheme = (theme, animate = false) => {
  const lightMode = theme === 'light';
  document.documentElement.classList.toggle('is-light-theme', lightMode);
  themeButtons.forEach((button) => {
    button.setAttribute('aria-pressed', String(lightMode));
    button.setAttribute('aria-label', lightMode ? 'Aktifkan tema gelap' : 'Aktifkan tema terang');
    button.classList.toggle('is-light', lightMode);
    if (animate) {
      button.classList.remove('is-spinning');
      void button.offsetWidth;
      button.classList.add('is-spinning');
      window.setTimeout(() => button.classList.remove('is-spinning'), 650);
    }
  });
};

applyTheme(savedTheme === 'light' ? 'light' : 'dark');
themeButtons.forEach((button) => {
  button.addEventListener('click', () => {
    const nextTheme = button.getAttribute('aria-pressed') === 'true' ? 'dark' : 'light';
    window.localStorage.setItem('irfan-portfolio-theme', nextTheme);
    applyTheme(nextTheme, true);
  });
});
