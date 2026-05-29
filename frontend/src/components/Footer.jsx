import React from 'react';

function Footer() {
  const year = new Date().getFullYear();

  return (
    <footer className="footer" role="contentinfo">
      <div className="container footer__inner">
        <div className="footer__brand">
          <span className="footer__logo" aria-hidden="true">🚗</span>
          <span className="footer__name">AI Vehicle Advisor</span>
        </div>

        <p className="footer__tagline">
          Powered by Spring Boot · React · PostgreSQL
        </p>

        <div className="footer__links">
          <a
            href="https://github.com"
            target="_blank"
            rel="noopener noreferrer"
            className="footer__link"
          >
            GitHub
          </a>
          <span className="footer__divider" aria-hidden="true">·</span>
          <a href="#recommend" className="footer__link">Find a Car</a>
          <span className="footer__divider" aria-hidden="true">·</span>
          <a
            href="/api/health"
            target="_blank"
            rel="noopener noreferrer"
            className="footer__link"
          >
            API Health
          </a>
        </div>

        <p className="footer__copy">
          © {year} AI Vehicle Advisor. Built for demonstration purposes.
        </p>
      </div>
    </footer>
  );
}

export default Footer;
