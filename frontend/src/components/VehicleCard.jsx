import React, { useState } from 'react';
import EmiCalculator from './EmiCalculator.jsx';

const FUEL_ICONS = { Electric: '⚡', Hybrid: '🌿', Petrol: '⛽', Diesel: '🛢️', CNG: '🟢' };
const TYPE_ICONS = { SUV: '🚙', Sedan: '🚗', Truck: '🛻', Hatchback: '🚘', Coupe: '🏎️', Van: '🚐', MUV: '🚌' };
const VARIANT_COLORS = { Base: '#64748b', Mid: '#6366f1', Top: '#f59e0b' };

function formatINR(amount) {
  if (!amount) return '—';
  if (amount >= 10000000) return `₹${(amount / 10000000).toFixed(2)} Cr`;
  if (amount >= 100000)   return `₹${(amount / 100000).toFixed(2)} L`;
  return `₹${amount.toLocaleString('en-IN')}`;
}

function quickEmi(price, downPct = 20, rate = 8.75, months = 60) {
  const p = price * (1 - downPct / 100);
  const r = rate / 12 / 100;
  const f = Math.pow(1 + r, months);
  return Math.round(p * r * f / (f - 1));
}

function StarRating({ rating, max = 5 }) {
  return (
    <div className="star-rating" aria-label={`Safety: ${rating}/${max}`}>
      {Array.from({ length: max }, (_, i) => (
        <span key={i} className={`star${i < rating ? ' star--filled' : ''}`} aria-hidden="true">★</span>
      ))}
    </div>
  );
}

function FeatureList({ text }) {
  if (!text) return <p className="feat-empty">Not specified</p>;
  return (
    <ul className="feat-list">
      {text.split(',').map((f, i) => (
        <li key={i} className="feat-item">
          <span className="feat-dot" aria-hidden="true">✓</span>
          {f.trim()}
        </li>
      ))}
    </ul>
  );
}

function VehicleCard({ vehicle }) {
  const [imgError,   setImgError]   = useState(false);
  const [logoError,  setLogoError]  = useState(false);
  const [showEmi,    setShowEmi]    = useState(false);
  const [activeTab,  setActiveTab]  = useState('overview');

  const {
    make, model, year, vehicleType, fuelType, price,
    seatingCapacity, mileage, safetyRating, description,
    imageUrl, brandLogoUrl, transmission, horsepower, color,
    market, loanInterestRate, minDownPaymentPct, engineCC,
    popular, torqueNm, bootSpaceLitres, groundClearanceMm,
    warrantyYears, variantLevel, variantName,
    baseVariantName, midVariantName, topVariantName,
    basePrice, midPrice, topPrice,
    keyFeatures, safetyFeatures, comfortFeatures, techFeatures,
  } = vehicle;

  const isElectric = fuelType === 'Electric';
  const isIndian   = market === 'India';
  const emiEst     = quickEmi(price, minDownPaymentPct || 20, loanInterestRate || 8.75, 60);

  const tabs = [
    { id: 'overview',  label: '📋 Overview' },
    { id: 'features',  label: '⭐ Features' },
    { id: 'safety',    label: '🛡️ Safety' },
    { id: 'tech',      label: '📱 Tech' },
    { id: 'variants',  label: '🏷️ Variants' },
  ];

  return (
    <>
      <article className="vehicle-card" aria-label={`${year} ${make} ${model}`}>

        {/* ── Image ── */}
        <div className="vehicle-card__image-wrap">
          {!imgError && imageUrl ? (
            <img src={imageUrl} alt={`${year} ${make} ${model}`}
              className="vehicle-card__image" loading="lazy"
              onError={() => setImgError(true)} />
          ) : (
            <div className="vehicle-card__image-placeholder" aria-hidden="true">
              <span className="vehicle-card__image-icon">{TYPE_ICONS[vehicleType] || '🚗'}</span>
            </div>
          )}

          {/* Brand logo overlay */}
          {brandLogoUrl && !logoError && (
            <div className="vehicle-card__brand-logo">
              <img src={brandLogoUrl} alt={`${make} logo`}
                className="brand-logo-img"
                onError={() => setLogoError(true)} />
            </div>
          )}

          <div className="vehicle-card__badges">
            <span className="badge badge--type">{TYPE_ICONS[vehicleType] || '🚗'} {vehicleType}</span>
            <span className={`badge badge--fuel badge--fuel-${fuelType.toLowerCase()}`}>
              {FUEL_ICONS[fuelType] || '⛽'} {fuelType}
            </span>
            {popular && <span className="badge badge--popular">🔥 Popular</span>}
            {isIndian && <span className="badge badge--india">🇮🇳</span>}
          </div>

          {variantLevel && (
            <div className="vehicle-card__variant-badge"
              style={{ background: VARIANT_COLORS[variantLevel] || '#6366f1' }}>
              {variantLevel} · {variantName}
            </div>
          )}
        </div>

        {/* ── Header ── */}
        <div className="vehicle-card__body">
          <div className="vehicle-card__header">
            <div>
              <h3 className="vehicle-card__title">{make} {model}</h3>
              <p className="vehicle-card__year">
                {year} · {transmission}{engineCC > 0 ? ` · ${engineCC}cc` : ''}
                {torqueNm ? ` · ${torqueNm} Nm` : ''}
              </p>
            </div>
            <div className="vehicle-card__price-block">
              <div className="vehicle-card__price">{formatINR(price)}</div>
              {isIndian && <div className="vehicle-card__price-note">ex-showroom</div>}
            </div>
          </div>

          {/* ── Tabs ── */}
          <div className="vc-tabs" role="tablist">
            {tabs.map(t => (
              <button key={t.id} role="tab"
                className={`vc-tab${activeTab === t.id ? ' vc-tab--active' : ''}`}
                onClick={() => setActiveTab(t.id)}
                aria-selected={activeTab === t.id}>
                {t.label}
              </button>
            ))}
          </div>

          {/* ── Tab: Overview ── */}
          {activeTab === 'overview' && (
            <div className="vc-panel">
              <p className="vehicle-card__description">{description}</p>
              <div className="vehicle-card__stats">
                <div className="vehicle-card__stat">
                  <span className="vehicle-card__stat-icon">{isElectric ? '🔋' : '⛽'}</span>
                  <span className="vehicle-card__stat-value">{mileage}</span>
                  <span className="vehicle-card__stat-label">{isElectric ? 'km range' : 'km/l'}</span>
                </div>
                <div className="vehicle-card__stat">
                  <span className="vehicle-card__stat-icon">👥</span>
                  <span className="vehicle-card__stat-value">{seatingCapacity}</span>
                  <span className="vehicle-card__stat-label">Seats</span>
                </div>
                {horsepower > 0 && (
                  <div className="vehicle-card__stat">
                    <span className="vehicle-card__stat-icon">⚡</span>
                    <span className="vehicle-card__stat-value">{horsepower}</span>
                    <span className="vehicle-card__stat-label">BHP</span>
                  </div>
                )}
                <div className="vehicle-card__stat">
                  <span className="vehicle-card__stat-icon">🛡️</span>
                  <span className="vehicle-card__stat-value">{safetyRating}/5</span>
                  <span className="vehicle-card__stat-label">Safety</span>
                </div>
              </div>
              <div className="vc-specs-grid">
                {bootSpaceLitres > 0 && <div className="vc-spec"><span>🧳 Boot</span><strong>{bootSpaceLitres}L</strong></div>}
                {groundClearanceMm > 0 && <div className="vc-spec"><span>📐 GC</span><strong>{groundClearanceMm}mm</strong></div>}
                {warrantyYears > 0 && <div className="vc-spec"><span>🔧 Warranty</span><strong>{warrantyYears} yrs</strong></div>}
                {torqueNm > 0 && <div className="vc-spec"><span>💪 Torque</span><strong>{torqueNm} Nm</strong></div>}
              </div>
              <div className="vehicle-card__safety">
                <StarRating rating={safetyRating} />
                <span className="vehicle-card__safety-label">Safety Rating</span>
              </div>
            </div>
          )}

          {/* ── Tab: Features ── */}
          {activeTab === 'features' && (
            <div className="vc-panel">
              <p className="vc-feat-heading">🌟 Key Highlights</p>
              <FeatureList text={keyFeatures} />
              <p className="vc-feat-heading" style={{marginTop:'12px'}}>🛋️ Comfort & Convenience</p>
              <FeatureList text={comfortFeatures} />
            </div>
          )}

          {/* ── Tab: Safety ── */}
          {activeTab === 'safety' && (
            <div className="vc-panel">
              <div className="vc-safety-hero">
                <StarRating rating={safetyRating} />
                <span className="vc-safety-score">{safetyRating}/5 Stars</span>
              </div>
              <FeatureList text={safetyFeatures} />
            </div>
          )}

          {/* ── Tab: Tech ── */}
          {activeTab === 'tech' && (
            <div className="vc-panel">
              <FeatureList text={techFeatures} />
            </div>
          )}

          {/* ── Tab: Variants ── */}
          {activeTab === 'variants' && (
            <div className="vc-panel">
              <div className="variants-grid">
                {baseVariantName && (
                  <div className="variant-card variant-card--base">
                    <div className="variant-card__level">Base</div>
                    <div className="variant-card__name">{baseVariantName}</div>
                    {basePrice && <div className="variant-card__price">{formatINR(basePrice)}</div>}
                    <div className="variant-card__tag">Entry Level</div>
                  </div>
                )}
                {midVariantName && (
                  <div className="variant-card variant-card--mid">
                    <div className="variant-card__level">Mid</div>
                    <div className="variant-card__name">{midVariantName}</div>
                    {midPrice && <div className="variant-card__price">{formatINR(midPrice)}</div>}
                    <div className="variant-card__tag">Best Value ⭐</div>
                  </div>
                )}
                {topVariantName && (
                  <div className="variant-card variant-card--top">
                    <div className="variant-card__level">Top</div>
                    <div className="variant-card__name">{topVariantName}</div>
                    {topPrice && <div className="variant-card__price">{formatINR(topPrice)}</div>}
                    <div className="variant-card__tag">Fully Loaded 👑</div>
                  </div>
                )}
              </div>
              {color && <p className="vehicle-card__color" style={{marginTop:'12px'}}><span>🎨</span> Available in: {color}</p>}
            </div>
          )}

          {/* ── EMI Teaser ── */}
          <div className="vehicle-card__emi-teaser">
            <div className="emi-teaser__info">
              <span className="emi-teaser__label">EMI starts at</span>
              <span className="emi-teaser__value">
                {formatINR(emiEst)}<span className="emi-teaser__mo">/mo</span>
              </span>
              <span className="emi-teaser__note">
                {minDownPaymentPct || 20}% down · {loanInterestRate || 8.75}% p.a. · 5yr
              </span>
            </div>
            <button className="btn btn--primary btn--sm emi-teaser__btn"
              onClick={() => setShowEmi(true)}>
              💳 Calculate EMI
            </button>
          </div>
        </div>
      </article>

      {showEmi && <EmiCalculator vehicle={vehicle} onClose={() => setShowEmi(false)} />}
    </>
  );
}

export default VehicleCard;
