import React, { useState } from 'react';
import Header from './components/Header.jsx';
import Hero from './components/Hero.jsx';
import RecommendationForm from './components/RecommendationForm.jsx';
import VehicleGrid from './components/VehicleGrid.jsx';
import Footer from './components/Footer.jsx';
import { recommendVehicles, getAllVehicles } from './services/vehicleService.js';

function App() {
  const [vehicles, setVehicles]     = useState([]);
  const [loading, setLoading]       = useState(false);
  const [error, setError]           = useState(null);
  const [hasSearched, setHasSearched] = useState(false);

  const handleRecommend = async (filters) => {
    setLoading(true);
    setError(null);
    setHasSearched(true);

    // Extract client-side sort function before sending to API
    const { _sortFn, ...apiFilters } = filters;

    try {
      let data = await recommendVehicles(apiFilters);
      // Apply priority-based client-side sort if provided
      if (_sortFn && data.length > 0) {
        data = [...data].sort(_sortFn);
      }
      setVehicles(data);
    } catch (err) {
      setError(err.message || 'Failed to fetch recommendations. Please try again.');
      setVehicles([]);
    } finally {
      setLoading(false);
    }
  };

  const handleShowAll = async () => {
    setLoading(true);
    setError(null);
    setHasSearched(true);

    try {
      const data = await getAllVehicles();
      setVehicles(data);
    } catch (err) {
      setError(err.message || 'Failed to fetch vehicles. Please try again.');
      setVehicles([]);
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="app">
      <Header />
      <main>
        <Hero />
        <RecommendationForm onRecommend={handleRecommend} onShowAll={handleShowAll} loading={loading} />
        <VehicleGrid vehicles={vehicles} loading={loading} error={error} hasSearched={hasSearched} />
      </main>
      <Footer />
    </div>
  );
}

export default App;
