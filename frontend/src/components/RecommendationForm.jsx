import React, { useState } from 'react';

// ── Static option lists ────────────────────────────────────────────────────
const VEHICLE_TYPES   = ['', 'SUV', 'Sedan', 'Hatchback', 'MUV', 'Truck', 'Coupe', 'Van'];
const FUEL_TYPES      = ['', 'Petrol', 'Diesel', 'Electric', 'Hybrid', 'CNG'];
const SEAT_OPTIONS    = ['', '2', '4', '5', '6', '7', '8'];
const MARKETS         = ['', 'India', 'Global'];
const TRANSMISSIONS   = ['', 'Manual', 'Automatic', 'AMT'];

const USAGE_OPTIONS = [
  { value: '',           label: 'Any Purpose',      icon: '🚗' },
  { value: 'commute',    label: 'Daily Commute',     icon: '🏙️' },
  { value: 'family',     label: 'Family Trips',      icon: '👨‍👩‍👧‍👦' },
  { value: 'offroad',    label: 'Off-Road / Adventure', icon: '🏔️' },
  { value: 'highway',    label: 'Highway / Long Drive', icon: '🛣️' },
  { value: 'business',   label: 'Business / Premium',   icon: '💼' },
];

const PRIORITY_OPTIONS = [
  { value: '',            label: 'No Preference',    icon: '⚖️' },
  { value: 'efficiency',  label: 'Fuel Efficiency',  icon: '⛽' },
  { value: 'safety',      label: 'Safety First',     icon: '🛡️' },
  { value: 'performance', label: 'Performance',      icon: '⚡' },
  { value: 'comfort',     label: 'Comfort & Space',  icon: '🛋️' },
  { value: 'value',       label: 'Best Value',       icon: '💰' },
];

const MILEAGE_OPTIONS = [
  { value: '',       label: 'Any',                  icon: '📍' },
  { value: 'low',    label: 'Low  (<10k km/yr)',    icon: '🐢' },
  { value: 'medium', label: 'Medium (10–25k km/yr)',icon: '🚶' },
  { value: 'high',   label: 'High  (>25k km/yr)',   icon: '🚀' },
];

const FAMILY_SIZE_OPTIONS = [
  { value: '',  label: 'Any',        seats: '' },
  { value: '2', label: '1–2 people', seats: '2' },
  { value: '4', label: '3–4 people', seats: '4' },
  { value: '5', label: '5 people',   seats: '5' },
  { value: '7', label: '6–7 people', seats: '7' },
];

// Budget presets in INR
const BUDGET_PRESETS = [
  { label: 'Under ₹5L',  max: 500000 },
  { label: '₹5L–10L',    min: 500000,  max: 1000000 },
  { label: '₹10L–20L',   min: 1000000, max: 2000000 },
  { label: '₹20L–35L',   min: 2000000, max: 3500000 },
  { label: 'Above ₹35L', min: 3500000 },
];

// ── Smart suggestions: usage → vehicleType / fuelType hints ───────────────
const USAGE_HINTS = {
  commute:  { fuelHint: 'CNG',      typeHint: 'Hatchback', note: 'CNG hatchbacks give the lowest running cost for daily city use.' },
  family:   { fuelHint: '',         typeHint: 'MUV',       note: '7-seater MUVs / SUVs are ideal for family trips.' },
  offroad:  { fuelHint: 'Diesel',   typeHint: 'SUV',       note: 'Diesel SUVs with high ground clearance handle rough terrain best.' },
  highway:  { fuelHint: 'Diesel',   typeHint: 'Sedan',     note: 'Diesel sedans deliver the best highway fuel economy.' },
  business: { fuelHint: '',         typeHint: 'Sedan',     note: 'Premium sedans project a professional image.' },
};

const MILEAGE_FUEL_HINTS = {
  low:    { fuelHint: 'Petrol',   note: 'Low annual mileage — petrol is cost-effective.' },
  medium: { fuelHint: 'CNG',      note: 'Medium mileage — CNG or petrol both work well.' },
  high:   { fuelHint: 'Diesel',   note: 'High mileage — diesel pays off with lower per-km cost.' },
};

const PRIORITY_SORT = {
  efficiency:  (a, b) => b.mileage - a.mileage,
  safety:      (a, b) => b.safetyRating - a.safetyRating,
  performance: (a, b) => (b.horsepower || 0) - (a.horsepower || 0),
  comfort:     (a, b) => (b.seatingCapacity - a.seatingCapacity) || (b.bootSpaceLitres || 0) - (a.bootSpaceLitres || 0),
  value:       (a, b) => (b.bestPickScore || 0) - (a.bestPickScore || 0),
};

const INITIAL = {
  market: 'India', vehicleType: '', fuelType: '', minSeats: '',
  minPrice: '', maxPrice: '', transmission: '',
  // new fields (frontend-only analysis)
  usagePurpose: '', priority: '', annualMileage: '', familySize: '',
};

// ── Component ──────────────────────────────────────────────────────────────
function RecommendationForm({ onRecommend, onShowAll, loading }) {
  const [filters,   setFilters]   = useState(INITIAL);
  const [errors,    setErrors]    = useState({});
  const [showAdv,   setShowAdv]   = useState(false);   // advanced section toggle

  // Derived smart hints
  const usageHint   = USAGE_HINTS[filters.usagePurpose]   || null;
  const mileageHint = MILEAGE_FUEL_HINTS[filters.annualMileage] || null;

  const handleChange = (e) => {
    const { name, value } = e.target;
    setFilters(prev => ({ ...prev, [name]: value }));
    if (errors[name]) setErrors(prev => ({ ...prev, [name]: '' }));
  };

  // Apply a usage preset — auto-fill vehicleType / fuelType if user hasn't set them
  const applyUsage = (value) => {
    const hint = USAGE_HINTS[value];
    setFilters(prev => ({
      ...prev,
      usagePurpose: value,
      vehicleType: prev.vehicleType || (hint?.typeHint || ''),
      fuelType:    prev.fuelType    || (hint?.fuelHint || ''),
    }));
  };

  // Apply mileage preset — auto-fill fuelType if user hasn't set it
  const applyMileage = (value) => {
    const hint = MILEAGE_FUEL_HINTS[value];
    setFilters(prev => ({
      ...prev,
      annualMileage: value,
      fuelType: prev.fuelType || (hint?.fuelHint || ''),
    }));
  };

  // Apply family size — maps to minSeats
  const applyFamilySize = (opt) => {
    setFilters(prev => ({ ...prev, familySize: opt.value, minSeats: opt.seats }));
  };

  const applyPreset = (preset) => {
    setFilters(prev => ({
      ...prev,
      minPrice: preset.min ? String(preset.min) : '',
      maxPrice: preset.max ? String(preset.max) : '',
    }));
  };

  const validate = () => {
    const errs = {};
    const min = parseFloat(filters.minPrice);
    const max = parseFloat(filters.maxPrice);
    if (filters.minPrice && isNaN(min)) errs.minPrice = 'Enter a valid number';
    if (filters.maxPrice && isNaN(max)) errs.maxPrice = 'Enter a valid number';
    if (!isNaN(min) && !isNaN(max) && min > max) errs.maxPrice = 'Max must be greater than min';
    return errs;
  };

  const handleSubmit = (e) => {
    e.preventDefault();
    const errs = validate();
    if (Object.keys(errs).length > 0) { setErrors(errs); return; }

    // Build API payload (only hard filters go to backend)
    const payload = {};
    if (filters.vehicleType)  payload.vehicleType  = filters.vehicleType;
    if (filters.fuelType)     payload.fuelType     = filters.fuelType;
    if (filters.minSeats)     payload.minSeats     = parseInt(filters.minSeats, 10);
    if (filters.minPrice)     payload.minPrice     = parseFloat(filters.minPrice);
    if (filters.maxPrice)     payload.maxPrice     = parseFloat(filters.maxPrice);
    if (filters.market)       payload.market       = filters.market;
    if (filters.transmission) payload.transmission = filters.transmission;

    // Attach priority sort function so App can re-sort results client-side
    if (filters.priority && PRIORITY_SORT[filters.priority]) {
      payload._sortFn = PRIORITY_SORT[filters.priority];
    }

    onRecommend(payload);
  };

  const handleReset = () => { setFilters(INITIAL); setErrors({}); };

  // Active hint to show (usage takes precedence over mileage)
  const activeHint = usageHint?.note || mileageHint?.note || null;

  return (
    <section className="form-section" id="recommend" aria-labelledby="form-heading">
      <div className="container">
        <div className="section-header">
          <h2 className="section-title" id="form-heading">
            Find Your <span className="gradient-text">Perfect Car</span>
          </h2>
          <p className="section-subtitle">
            Tell us about yourself — our AI engine analyses your needs and finds the best match.
          </p>
        </div>

        {/* ── Step 1: Usage Purpose ── */}
        <div className="rf-step">
          <p className="rf-step__label">
            <span className="rf-step__num">1</span> What will you mainly use it for?
          </p>
          <div className="rf-chip-row">
            {USAGE_OPTIONS.map(opt => (
              <button
                key={opt.value}
                type="button"
                className={`rf-chip${filters.usagePurpose === opt.value ? ' rf-chip--active' : ''}`}
                onClick={() => applyUsage(opt.value)}
              >
                <span>{opt.icon}</span> {opt.label}
              </button>
            ))}
          </div>
        </div>

        {/* ── Step 2: Family Size ── */}
        <div className="rf-step">
          <p className="rf-step__label">
            <span className="rf-step__num">2</span> How many people will ride regularly?
          </p>
          <div className="rf-chip-row">
            {FAMILY_SIZE_OPTIONS.map(opt => (
              <button
                key={opt.value}
                type="button"
                className={`rf-chip${filters.familySize === opt.value ? ' rf-chip--active' : ''}`}
                onClick={() => applyFamilySize(opt)}
              >
                👥 {opt.label}
              </button>
            ))}
          </div>
        </div>

        {/* ── Step 3: Annual Mileage ── */}
        <div className="rf-step">
          <p className="rf-step__label">
            <span className="rf-step__num">3</span> How much do you drive per year?
          </p>
          <div className="rf-chip-row">
            {MILEAGE_OPTIONS.map(opt => (
              <button
                key={opt.value}
                type="button"
                className={`rf-chip${filters.annualMileage === opt.value ? ' rf-chip--active' : ''}`}
                onClick={() => applyMileage(opt.value)}
              >
                <span>{opt.icon}</span> {opt.label}
              </button>
            ))}
          </div>
        </div>

        {/* ── Step 4: Priority ── */}
        <div className="rf-step">
          <p className="rf-step__label">
            <span className="rf-step__num">4</span> What matters most to you?
          </p>
          <div className="rf-chip-row">
            {PRIORITY_OPTIONS.map(opt => (
              <button
                key={opt.value}
                type="button"
                className={`rf-chip${filters.priority === opt.value ? ' rf-chip--active' : ''}`}
                onClick={() => setFilters(prev => ({ ...prev, priority: opt.value }))}
              >
                <span>{opt.icon}</span> {opt.label}
              </button>
            ))}
          </div>
        </div>

        {/* ── Smart Hint Banner ── */}
        {activeHint && (
          <div className="rf-hint" role="status" aria-live="polite">
            <span className="rf-hint__icon">💡</span>
            <span>{activeHint}</span>
          </div>
        )}

        {/* ── Budget Presets ── */}
        <div className="budget-presets">
          <span className="budget-presets__label">Quick Budget:</span>
          {BUDGET_PRESETS.map(p => (
            <button key={p.label} type="button" className="budget-chip" onClick={() => applyPreset(p)}>
              {p.label}
            </button>
          ))}
        </div>

        {/* ── Main Filter Form ── */}
        <form className="rec-form" onSubmit={handleSubmit} noValidate>
          <div className="rec-form__grid">

            <div className="form-group">
              <label className="form-label" htmlFor="market">
                <span className="form-label__icon">🌏</span> Market
              </label>
              <select id="market" name="market" className="form-select"
                value={filters.market} onChange={handleChange}>
                {MARKETS.map(m => <option key={m} value={m}>{m || 'All Markets'}</option>)}
              </select>
            </div>

            <div className="form-group">
              <label className="form-label" htmlFor="vehicleType">
                <span className="form-label__icon">🚙</span> Vehicle Type
              </label>
              <select id="vehicleType" name="vehicleType" className="form-select"
                value={filters.vehicleType} onChange={handleChange}>
                {VEHICLE_TYPES.map(t => <option key={t} value={t}>{t || 'Any Type'}</option>)}
              </select>
            </div>

            <div className="form-group">
              <label className="form-label" htmlFor="fuelType">
                <span className="form-label__icon">⛽</span> Fuel Type
              </label>
              <select id="fuelType" name="fuelType" className="form-select"
                value={filters.fuelType} onChange={handleChange}>
                {FUEL_TYPES.map(f => <option key={f} value={f}>{f || 'Any Fuel'}</option>)}
              </select>
            </div>

            <div className="form-group">
              <label className="form-label" htmlFor="minSeats">
                <span className="form-label__icon">👥</span> Min. Seating
              </label>
              <select id="minSeats" name="minSeats" className="form-select"
                value={filters.minSeats} onChange={handleChange}>
                {SEAT_OPTIONS.map(s => <option key={s} value={s}>{s ? `${s}+ seats` : 'Any'}</option>)}
              </select>
            </div>

            <div className="form-group">
              <label className="form-label" htmlFor="minPrice">
                <span className="form-label__icon">💵</span> Min. Budget (₹)
              </label>
              <input id="minPrice" name="minPrice" type="number"
                className={`form-input${errors.minPrice ? ' form-input--error' : ''}`}
                placeholder="e.g. 500000" value={filters.minPrice} onChange={handleChange} min="0" />
              {errors.minPrice && <span className="form-error">{errors.minPrice}</span>}
            </div>

            <div className="form-group">
              <label className="form-label" htmlFor="maxPrice">
                <span className="form-label__icon">💰</span> Max. Budget (₹)
              </label>
              <input id="maxPrice" name="maxPrice" type="number"
                className={`form-input${errors.maxPrice ? ' form-input--error' : ''}`}
                placeholder="e.g. 2000000" value={filters.maxPrice} onChange={handleChange} min="0" />
              {errors.maxPrice && <span className="form-error">{errors.maxPrice}</span>}
            </div>

          </div>

          {/* ── Advanced Filters Toggle ── */}
          <button
            type="button"
            className="rf-adv-toggle"
            onClick={() => setShowAdv(v => !v)}
            aria-expanded={showAdv}
          >
            <span>{showAdv ? '▲' : '▼'}</span>
            {showAdv ? 'Hide' : 'Show'} Advanced Filters
          </button>

          {showAdv && (
            <div className="rec-form__grid rf-adv-grid">
              <div className="form-group">
                <label className="form-label" htmlFor="transmission">
                  <span className="form-label__icon">⚙️</span> Transmission
                </label>
                <select id="transmission" name="transmission" className="form-select"
                  value={filters.transmission} onChange={handleChange}>
                  {TRANSMISSIONS.map(t => <option key={t} value={t}>{t || 'Any Transmission'}</option>)}
                </select>
              </div>
            </div>
          )}

          {/* ── Active Filters Summary ── */}
          <ActiveFiltersSummary filters={filters} onClear={handleReset} />

          <div className="rec-form__actions">
            <button type="submit" className="btn btn--primary btn--lg" disabled={loading} aria-busy={loading}>
              {loading
                ? <><span className="spinner" />&nbsp;Analysing...</>
                : <><span>🔍</span> Find My Car</>}
            </button>
            <button type="button" className="btn btn--secondary btn--lg" onClick={onShowAll} disabled={loading}>
              <span>📋</span> Show All Cars
            </button>
            <button type="button" className="btn btn--ghost btn--lg" onClick={handleReset} disabled={loading}>
              Reset
            </button>
          </div>
        </form>
      </div>
    </section>
  );
}

// ── Active Filters Summary pill row ───────────────────────────────────────
function ActiveFiltersSummary({ filters, onClear }) {
  const pills = [];
  if (filters.usagePurpose)  pills.push({ key: 'usage',    label: `Purpose: ${USAGE_OPTIONS.find(o => o.value === filters.usagePurpose)?.label}` });
  if (filters.familySize)    pills.push({ key: 'family',   label: `Family: ${FAMILY_SIZE_OPTIONS.find(o => o.value === filters.familySize)?.label}` });
  if (filters.annualMileage) pills.push({ key: 'mileage',  label: `Mileage: ${MILEAGE_OPTIONS.find(o => o.value === filters.annualMileage)?.label}` });
  if (filters.priority)      pills.push({ key: 'priority', label: `Priority: ${PRIORITY_OPTIONS.find(o => o.value === filters.priority)?.label}` });
  if (filters.vehicleType)   pills.push({ key: 'type',     label: `Type: ${filters.vehicleType}` });
  if (filters.fuelType)      pills.push({ key: 'fuel',     label: `Fuel: ${filters.fuelType}` });
  if (filters.transmission)  pills.push({ key: 'trans',    label: `Transmission: ${filters.transmission}` });
  if (filters.minSeats)      pills.push({ key: 'seats',    label: `${filters.minSeats}+ seats` });
  if (filters.minPrice)      pills.push({ key: 'minp',     label: `Min ₹${Number(filters.minPrice).toLocaleString('en-IN')}` });
  if (filters.maxPrice)      pills.push({ key: 'maxp',     label: `Max ₹${Number(filters.maxPrice).toLocaleString('en-IN')}` });

  if (pills.length === 0) return null;

  return (
    <div className="rf-active-filters" aria-label="Active filters">
      <span className="rf-active-filters__label">Active:</span>
      {pills.map(p => (
        <span key={p.key} className="rf-active-pill">{p.label}</span>
      ))}
      <button type="button" className="rf-active-clear" onClick={onClear} aria-label="Clear all filters">
        ✕ Clear all
      </button>
    </div>
  );
}

export default RecommendationForm;
