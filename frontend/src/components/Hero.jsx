import React from 'react';

function Hero() {
  return (
    <section className="hero" aria-label="Hero section">
      <div className="hero__bg" aria-hidden="true">
        <div className="hero__orb hero__orb--1" />
        <div className="hero__orb hero__orb--2" />
        <div className="hero__orb hero__orb--3" />
        <div className="hero__grid" />
      </div>

      <div className="container hero__content">
        <div className="hero__badge">
          <span className="hero__badge-dot" aria-hidden="true" />
          AI-Powered Recommendations
        </div>

        <h1 className="hero__title">
          Find Your <span className="gradient-text">Perfect Vehicle</span>
          <br />with AI Intelligence
        </h1>

        <p className="hero__subtitle">
          Tell us your budget, preferences, and lifestyle — our AI engine
          matches you with the ideal vehicle from our curated database of
          top-rated cars, trucks, and SUVs.
        </p>

        <div className="hero__stats" role="list">
          <div className="hero__stat" role="listitem">
            <span className="hero__stat-value">20+</span>
            <span className="hero__stat-label">Vehicles</span>
          </div>
          <div className="hero__stat-divider" aria-hidden="true" />
          <div className="hero__stat" role="listitem">
            <span className="hero__stat-value">6</span>
            <span className="hero__stat-label">Categories</span>
          </div>
          <div className="hero__stat-divider" aria-hidden="true" />
          <div className="hero__stat" role="listitem">
            <span className="hero__stat-value">4</span>
            <span className="hero__stat-label">Fuel Types</span>
          </div>
          <div className="hero__stat-divider" aria-hidden="true" />
          <div className="hero__stat" role="listitem">
            <span className="hero__stat-value">100%</span>
            <span className="hero__stat-label">Free</span>
          </div>
        </div>

        <a href="#recommend" className="btn btn--primary btn--lg hero__cta">
          Get Recommendations
          <span aria-hidden="true">→</span>
        </a>
      </div>
    </section>
  );
}

export default Hero;
