import React, { useState, useEffect } from 'react';

function Header() {
  const [scrolled, setScrolled] = useState(false);

  useEffect(() => {
    const onScroll = () => setScrolled(window.scrollY > 20);
    window.addEventListener('scroll', onScroll);
    return () => window.removeEventListener('scroll', onScroll);
  }, []);

  return (
    <header className={`header${scrolled ? ' header--scrolled' : ''}`}>
      <div className="header__inner container">
        <div className="header__logo">
          <span className="header__logo-icon" aria-hidden="true">🚗</span>
          <span className="header__logo-text">
            AI <span className="gradient-text">Vehicle</span> Advisor
          </span>
        </div>
        <nav className="header__nav" aria-label="Main navigation">
          <a href="#recommend" className="header__nav-link">Find a Car</a>
          <a href="#results"   className="header__nav-link">Results</a>
          <a
            href="https://github.com"
            target="_blank"
            rel="noopener noreferrer"
            className="btn btn--outline btn--sm"
          >
            GitHub
          </a>
        </nav>
      </div>
    </header>
  );
}

export default Header;
