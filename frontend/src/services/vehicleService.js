const API_BASE = import.meta.env.VITE_API_BASE_URL || '/api';

async function apiFetch(path, options = {}) {
  const response = await fetch(`${API_BASE}${path}`, {
    headers: { 'Content-Type': 'application/json' },
    ...options,
  });
  if (!response.ok) {
    const text = await response.text().catch(() => 'Unknown error');
    throw new Error(`API error ${response.status}: ${text}`);
  }
  return response.json();
}

export async function getAllVehicles() {
  return apiFetch('/vehicles');
}

export async function getVehicleById(id) {
  return apiFetch(`/vehicles/${id}`);
}

export async function recommendVehicles(filters = {}) {
  const params = new URLSearchParams();
  if (filters.vehicleType)  params.append('vehicleType',  filters.vehicleType);
  if (filters.fuelType)     params.append('fuelType',     filters.fuelType);
  if (filters.minSeats)     params.append('minSeats',     filters.minSeats);
  if (filters.minPrice)     params.append('minPrice',     filters.minPrice);
  if (filters.maxPrice)     params.append('maxPrice',     filters.maxPrice);
  if (filters.market)       params.append('market',       filters.market);
  if (filters.transmission) params.append('transmission', filters.transmission);
  const query = params.toString();
  return apiFetch(`/vehicles/recommend${query ? `?${query}` : ''}`);
}

/**
 * Calculate EMI from the backend.
 * @param {number} vehiclePrice  - on-road price in INR
 * @param {number} downPayment   - down payment in INR
 * @param {number} interestRate  - annual rate %
 * @param {number} tenureMonths  - loan tenure in months
 */
export async function calculateEmi(vehiclePrice, downPayment, interestRate, tenureMonths) {
  const params = new URLSearchParams({
    vehiclePrice, downPayment, interestRate, tenureMonths,
  });
  return apiFetch(`/vehicles/emi?${params}`);
}

export async function getHealth() {
  return apiFetch('/health');
}
