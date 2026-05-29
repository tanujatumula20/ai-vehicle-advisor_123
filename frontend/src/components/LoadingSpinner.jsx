import React from 'react';

function LoadingSpinner() {
  return (
    <div className="loading-container" role="status" aria-live="polite" aria-label="Loading vehicles">
      <div className="loading-spinner" aria-hidden="true">
        <div className="loading-spinner__ring" />
        <div className="loading-spinner__ring loading-spinner__ring--2" />
        <div className="loading-spinner__ring loading-spinner__ring--3" />
      </div>
      <p className="loading-text">Finding your perfect vehicle...</p>
      <div className="loading-dots" aria-hidden="true">
        <span className="loading-dot" />
        <span className="loading-dot" />
        <span className="loading-dot" />
      </div>
    </div>
  );
}

export default LoadingSpinner;
