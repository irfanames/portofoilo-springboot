document.documentElement.classList.add('js-ready');

const welcomeScreen = document.querySelector('.welcome-screen');
window.setTimeout(() => welcomeScreen?.classList.add('dismissed'), window.matchMedia('(prefers-reduced-motion: reduce)').matches ? 0 : 2800);

const nav = document.querySelector('.nav-links');
const navToggle = document.querySelector('.nav-toggle');
navToggle?.addEventListener('click', () => {
  const open = navToggle.getAttribute('aria-expanded') !== 'true';
  navToggle.setAttribute('aria-expanded', String(open));
  nav?.classList.toggle('open', open);
});
nav?.querySelectorAll('a').forEach((link) => link.addEventListener('click', () => {
  nav.classList.remove('open');
  navToggle?.setAttribute('aria-expanded', 'false');
}));

const topbar = document.querySelector('.topbar');
const navItems = [...document.querySelectorAll('.nav-links a')];
const navSections = navItems.map((item) => document.querySelector(item.getAttribute('href'))).filter(Boolean);
const updateNavigation = () => topbar?.classList.toggle('scrolled', window.scrollY > 20);
updateNavigation();
window.addEventListener('scroll', updateNavigation, { passive: true });
if ('IntersectionObserver' in window) {
  const sectionObserver = new IntersectionObserver((entries) => {
    entries.forEach((entry) => {
      if (!entry.isIntersecting) return;
      navItems.forEach((item) => item.classList.toggle('active', item.getAttribute('href') === `#${entry.target.id}`));
    });
  }, { rootMargin: '-35% 0px -55% 0px' });
  navSections.forEach((section) => sectionObserver.observe(section));
}

const roleElement = document.querySelector('.typed-role');
const motionReduced = window.matchMedia('(prefers-reduced-motion: reduce)').matches;
if (roleElement && !motionReduced) {
  const words = (roleElement.dataset.words || '').split('|').filter(Boolean);
  let word = 0;
  let index = words[0]?.length || 0;
  let deleting = true;
  const type = () => {
    const current = words[word];
    if (!current) return;
    index += deleting ? -1 : 1;
    roleElement.textContent = current.slice(0, index);
    let delay = deleting ? 48 : 95;
    if (!deleting && index >= current.length) { deleting = true; delay = 1900; }
    if (deleting && index <= 0) { deleting = false; word = (word + 1) % words.length; delay = 300; }
    window.setTimeout(type, delay);
  };
  window.setTimeout(type, 1600);
}

const tabs = [...document.querySelectorAll('.portfolio-tab')];
tabs.forEach((tab) => tab.addEventListener('click', () => {
  tabs.forEach((item) => {
    const active = item === tab;
    item.classList.toggle('active', active);
    item.setAttribute('aria-selected', String(active));
    const panel = document.getElementById(`${item.dataset.panel}-panel`);
    if (panel) panel.hidden = !active;
  });
  document.querySelectorAll(`#${tab.dataset.panel}-panel .reveal-on-scroll`).forEach((target) => target.classList.add('revealed'));
}));

const portfolioShell = document.querySelector('.portfolio-shell');
let touchStartX = 0;
portfolioShell?.addEventListener('touchstart', (event) => { touchStartX = event.changedTouches[0].clientX; }, { passive: true });
portfolioShell?.addEventListener('touchend', (event) => {
  const delta = event.changedTouches[0].clientX - touchStartX;
  if (Math.abs(delta) < 55) return;
  const activeIndex = tabs.findIndex((tab) => tab.classList.contains('active'));
  const nextIndex = Math.max(0, Math.min(tabs.length - 1, activeIndex + (delta < 0 ? 1 : -1)));
  tabs[nextIndex]?.click();
}, { passive: true });

const revealTargets = document.querySelectorAll('.section-title,.portrait-wrap,.about-copy,.portfolio-shell,.project-card,.contact-card,.social-connect-card');
if ('IntersectionObserver' in window && !motionReduced) {
  let previousScrollY = window.scrollY;
  let scrollDirection = 'down';
  let revealObserver;
  window.addEventListener('scroll', () => {
    const currentScrollY = window.scrollY;
    if (currentScrollY !== previousScrollY) scrollDirection = currentScrollY > previousScrollY ? 'down' : 'up';
    previousScrollY = currentScrollY;
    if (scrollDirection === 'up' && currentScrollY <= 2) {
      revealTargets.forEach((target) => {
        target.classList.add('reveal-no-transition');
        target.classList.remove('revealed');
      });
      requestAnimationFrame(() => {
        revealTargets.forEach((target) => {
          target.classList.remove('reveal-no-transition');
          revealObserver?.unobserve(target);
          revealObserver?.observe(target);
        });
      });
    }
  }, { passive: true });

  const showImmediately = (target, revealed) => {
    target.classList.add('reveal-no-transition');
    target.classList.toggle('revealed', revealed);
    requestAnimationFrame(() => target.classList.remove('reveal-no-transition'));
  };

  revealObserver = new IntersectionObserver((entries) => {
    entries.forEach((entry) => {
      if (entry.isIntersecting) {
        if (scrollDirection === 'down') entry.target.classList.add('revealed');
        else showImmediately(entry.target, true);
        return;
      }

      const leftAboveViewport = entry.boundingClientRect.bottom <= 0;
      const leftBelowViewport = entry.boundingClientRect.top >= window.innerHeight;
      const shouldReset = (scrollDirection === 'down' && leftAboveViewport)
        || (scrollDirection === 'up' && leftBelowViewport);
      if (shouldReset) showImmediately(entry.target, false);
    });
  }, { threshold: 0.12 });
  revealTargets.forEach((target) => { target.classList.add('reveal-on-scroll'); revealObserver.observe(target); });
} else {
  revealTargets.forEach((target) => target.classList.add('revealed'));
}

document.querySelectorAll('[data-show-more]').forEach((button) => {
  const cards = [...document.querySelectorAll(`#${button.dataset.showMore}-panel .${button.dataset.showMore === 'projects' ? 'project-card' : 'certificate-card'}`)];
  const visibleCount = window.matchMedia('(max-width: 620px)').matches ? 4 : 6;
  if (cards.length <= visibleCount) return;
  button.hidden = false;
  cards.forEach((card, index) => { if (index >= visibleCount) card.classList.add('card-hidden'); });
  button.addEventListener('click', () => {
    const expanded = button.getAttribute('aria-expanded') === 'true';
    button.setAttribute('aria-expanded', String(!expanded));
    cards.forEach((card, index) => { if (index >= visibleCount) card.classList.toggle('card-hidden', expanded); });
    button.innerHTML = expanded ? 'See More <span>⌄</span>' : 'See Less <span>⌃</span>';
  });
});
