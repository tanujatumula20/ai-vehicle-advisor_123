import React from 'react';
import VehicleCard from './VehicleCard.jsx';
import LoadingSpinner from './LoadingSpinner.jsx';

function EmptyState() {
  return (
    <div className="empty-state" role="status" aria-live="polite">
      <div className="empty-state__icon" aria-hidden="true">🔍</div>
      <h3 className="empty-state__title">No vehicles found</h3>
      <p className="empty-state__text">
        Try adjusting your filters or click "Show All Vehicles" to browse the full catalogue.
      </p>
    </div>
  );
}

function ErrorState({ message }) {
  return (
    <div className="error-state" role="alert" aria-live="assertive">
      <div className="error-state__icon" aria-hidden="true">⚠️</div>
      <h3 className="error-state__title">Something went wrong</h3>
      <p className="error-state__text">{message}</p>
      <p className="error-state__hint">
        Make sure the backend is running and your API URL is configured correctly.
      </p>
    </div>
  );
}

function VehicleGrid({ vehicles, loading, error, hasSearched }) {
  if (loading) return (
    <section className="results-section" id="results" aria-label="Loading results">
      <div className="container">
        <LoadingSpinner />
      </div>
    </section>
  );

  if (error) return (
    <section className="results-section" id="results" aria-label="Error">
      <div className="container">
        <ErrorState message={error} />
      </div>
    </section>
  );

  if (!hasSearched) return null;

  return (
    <section className="results-section" id="results" aria-labelledby="results-heading">
      <div className="container">
        <div className="section-header">
          <h2 className="section-title" id="results-heading">
            {vehicles.length > 0 ? (
              <>
                <span className="gradient-text">{vehicles.length}</span> Vehicle
                {vehicles.length !== 1 ? 's' : ''} Found
              </>
            ) : (
              'Search Results'
            )}
          </h2>
          {vehicles.length > 0 && (
            <p className="section-subtitle">
              Sorted by safety rating and price for the best value.
            </p>
          )}
        </div>

        {vehicles.length === 0 ? (
          <EmptyState />
        ) : (
          <div
            className="vehicle-grid"
            role="list"
            aria-label={`${vehicles.length} vehicle results`}
          >
            {vehicles.map((vehicle) => (
              <div key={vehicle.id} role="listitem">
                <VehicleCard vehicle={vehicle} />
              </div>
            ))}
          </div>
        )}
      </div>
    </section>
  );
}

export default VehicleGrid;
