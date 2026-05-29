import React, { useState } from 'react';
import { calculateEmi } from '../services/vehicleService.js';

const TENURES = [12, 24, 36, 48, 60, 72, 84];

function formatINR(amount) {
  return new Intl.NumberFormat('en-IN', {
    style: 'currency', currency: 'INR', maximumFractionDigits: 0,
  }).format(amount);
}

function EmiCalculator({ vehicle, onClose }) {
  const defaultDown = Math.round(vehicle.price * (vehicle.minDownPaymentPct || 20) / 100);
  const defaultRate = vehicle.loanInterestRate || 8.75;

  const [downPayment,   setDownPayment]   = useState(defaultDown);
  const [interestRate,  setInterestRate]  = useState(defaultRate);
  const [tenureMonths,  setTenureMonths]  = useState(60);
  const [result,        setResult]        = useState(null);
  const [loading,       setLoading]       = useState(false);
  const [error,         setError]         = useState('');

  const loanAmount = vehicle.price - downPayment;
  const downPct    = ((downPayment / vehicle.price) * 100).toFixed(1);

  const handleCalculate = async () => {
    if (downPayment >= vehicle.price) { setError('Down payment cannot exceed vehicle price.'); return; }
    if (downPayment < 0)              { setError('Down payment cannot be negative.'); return; }
    setError('');
    setLoading(true);
    try {
      const data = await calculateEmi(vehicle.price, downPayment, interestRate, tenureMonths);
      setResult(data);
    } catch {
      setError('Failed to calculate EMI. Please try again.');
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="emi-overlay" role="dialog" aria-modal="true" aria-label="EMI Calculator">
      <div className="emi-modal">
        <div className="emi-modal__header">
          <div>
            <h2 className="emi-modal__title">💳 EMI Calculator</h2>
            <p className="emi-modal__subtitle">{vehicle.make} {vehicle.model} {vehicle.year}</p>
          </div>
          <button className="emi-modal__close" onClick={onClose} aria-label="Close">✕</button>
        </div>

        <div className="emi-modal__price-row">
          <span className="emi-modal__price-label">On-Road Price</span>
          <span className="emi-modal__price-value">{formatINR(vehicle.price)}</span>
        </div>

        <div className="emi-modal__body">
          {/* Down Payment */}
          <div className="emi-field">
            <label className="emi-label">
              Down Payment
              <span className="emi-label__pct">({downPct}%)</span>
            </label>
            <input
              type="range"
              className="emi-slider"
              min={Math.round(vehicle.price * 0.1)}
              max={Math.round(vehicle.price * 0.9)}
              step={10000}
              value={downPayment}
              onChange={e => setDownPayment(Number(e.target.value))}
            />
            <div className="emi-field__row">
              <span className="emi-field__hint">Min: {formatINR(vehicle.price * 0.1)}</span>
              <input
                type="number"
                className="emi-input"
                value={downPayment}
                onChange={e => setDownPayment(Number(e.target.value))}
                min={0}
                max={vehicle.price}
                step={10000}
              />
              <span className="emi-field__hint">Max: {formatINR(vehicle.price * 0.9)}</span>
            </div>
            <p className="emi-loan-amount">Loan Amount: <strong>{formatINR(loanAmount)}</strong></p>
          </div>

          {/* Interest Rate */}
          <div className="emi-field">
            <label className="emi-label">
              Interest Rate (% per annum)
              <span className="emi-label__pct">Bank rate: {defaultRate}%</span>
            </label>
            <input
              type="range"
              className="emi-slider"
              min={6} max={18} step={0.25}
              value={interestRate}
              onChange={e => setInterestRate(Number(e.target.value))}
            />
            <div className="emi-field__row">
              <span className="emi-field__hint">6%</span>
              <input
                type="number"
                className="emi-input emi-input--sm"
                value={interestRate}
                onChange={e => setInterestRate(Number(e.target.value))}
                min={6} max={18} step={0.25}
              />
              <span className="emi-field__hint">18%</span>
            </div>
          </div>

          {/* Tenure */}
          <div className="emi-field">
            <label className="emi-label">Loan Tenure</label>
            <div className="tenure-chips">
              {TENURES.map(t => (
                <button
                  key={t}
                  type="button"
                  className={`tenure-chip${tenureMonths === t ? ' tenure-chip--active' : ''}`}
                  onClick={() => setTenureMonths(t)}
                >
                  {t < 12 ? `${t}m` : `${t / 12}yr`}
                </button>
              ))}
            </div>
          </div>

          {error && <p className="emi-error">{error}</p>}

          <button
            className="btn btn--primary btn--lg emi-calc-btn"
            onClick={handleCalculate}
            disabled={loading}
          >
            {loading ? <><span className="spinner" /> Calculating...</> : '📊 Calculate EMI'}
          </button>

          {/* Result */}
          {result && (
            <div className="emi-result">
              <div className="emi-result__hero">
                <span className="emi-result__label">Monthly EMI</span>
                <span className="emi-result__emi">{formatINR(result.emi)}</span>
                <span className="emi-result__tenure">for {result.tenureMonths} months</span>
              </div>

              <div className="emi-result__breakdown">
                <div className="emi-result__row">
                  <span>Loan Amount</span>
                  <span>{formatINR(result.loanAmount)}</span>
                </div>
                <div className="emi-result__row">
                  <span>Down Payment</span>
                  <span>{formatINR(result.downPayment)}</span>
                </div>
                <div className="emi-result__row">
                  <span>Total Interest</span>
                  <span className="emi-result__interest">{formatINR(result.totalInterest)}</span>
                </div>
                <div className="emi-result__row emi-result__row--total">
                  <span>Total Amount Payable</span>
                  <span>{formatINR(result.totalAmount)}</span>
                </div>
              </div>

              {/* Visual bar */}
              <div className="emi-bar">
                <div
                  className="emi-bar__principal"
                  style={{ width: `${(result.loanAmount / result.totalAmount * 100).toFixed(1)}%` }}
                  title="Principal"
                />
                <div className="emi-bar__interest" title="Interest" />
              </div>
              <div className="emi-bar__legend">
                <span><span className="dot dot--principal" /> Principal {(result.loanAmount / result.totalAmount * 100).toFixed(1)}%</span>
                <span><span className="dot dot--interest" /> Interest {(result.totalInterest / result.totalAmount * 100).toFixed(1)}%</span>
              </div>

              <p className="emi-disclaimer">
                * EMI is indicative. Actual rate may vary by bank and credit profile.
                Processing fee (0.5–2%) not included.
              </p>
            </div>
          )}
        </div>
      </div>
    </div>
  );
}

export default EmiCalculator;
