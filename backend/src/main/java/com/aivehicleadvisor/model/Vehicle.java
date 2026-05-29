package com.aivehicleadvisor.model;

import jakarta.persistence.*;

@Entity
@Table(name = "vehicles")
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String make;

    @Column(nullable = false)
    private String model;

    @Column(nullable = false)
    private Integer year;

    @Column(nullable = false)
    private String vehicleType;

    @Column(nullable = false)
    private String fuelType;

    @Column(nullable = false)
    private Double price;

    @Column(nullable = false)
    private Integer seatingCapacity;

    @Column(nullable = false)
    private Double mileage;

    @Column(nullable = false)
    private Integer safetyRating;

    @Column(length = 800)
    private String description;

    @Column
    private String imageUrl;

    /** Official brand logo URL */
    @Column
    private String brandLogoUrl;

    @Column
    private String transmission;

    @Column
    private Integer horsepower;

    @Column
    private String color;

    @Column
    private String market;

    @Column
    private Double loanInterestRate;

    @Column
    private Integer minDownPaymentPct;

    @Column
    private Integer engineCC;

    @Column
    private Boolean popular;

    /** AI best-pick score 0-100 */
    @Column
    private Integer bestPickScore;

    /** Why this vehicle is the best pick */
    @Column(length = 400)
    private String bestPickReason;

    /** Variant level: Base / Mid / Top */
    @Column
    private String variantLevel;

    /** Variant name e.g. "LXi", "VXi", "ZXi+" */
    @Column
    private String variantName;

    /** Base variant price */
    @Column
    private Double basePrice;

    /** Mid variant price */
    @Column
    private Double midPrice;

    /** Top variant price */
    @Column
    private Double topPrice;

    /** Base variant name */
    @Column
    private String baseVariantName;

    /** Mid variant name */
    @Column
    private String midVariantName;

    /** Top variant name */
    @Column
    private String topVariantName;

    /** Comma-separated key features */
    @Column(length = 1200)
    private String keyFeatures;

    /** Safety features */
    @Column(length = 600)
    private String safetyFeatures;

    /** Comfort & convenience features */
    @Column(length = 600)
    private String comfortFeatures;

    /** Technology features */
    @Column(length = 600)
    private String techFeatures;

    /** Torque in Nm */
    @Column
    private Integer torqueNm;

    /** Boot space in litres */
    @Column
    private Integer bootSpaceLitres;

    /** Ground clearance in mm */
    @Column
    private Integer groundClearanceMm;

    /** Warranty years */
    @Column
    private Integer warrantyYears;

    public Vehicle() {}

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private Long id;
        private String make, model, vehicleType, fuelType, description;
        private String imageUrl, brandLogoUrl, transmission, color, market;
        private String variantLevel, variantName;
        private String baseVariantName, midVariantName, topVariantName;
        private String keyFeatures, safetyFeatures, comfortFeatures, techFeatures;
        private Integer year, seatingCapacity, safetyRating, horsepower;
        private Integer minDownPaymentPct, engineCC, torqueNm;
        private Integer bootSpaceLitres, groundClearanceMm, warrantyYears;
        private Double price, mileage, loanInterestRate;
        private Double basePrice, midPrice, topPrice;
        private Boolean popular;
        private Integer bestPickScore;
        private String bestPickReason;

        public Builder id(Long id)                          { this.id = id; return this; }
        public Builder make(String v)                       { this.make = v; return this; }
        public Builder model(String v)                      { this.model = v; return this; }
        public Builder year(Integer v)                      { this.year = v; return this; }
        public Builder vehicleType(String v)                { this.vehicleType = v; return this; }
        public Builder fuelType(String v)                   { this.fuelType = v; return this; }
        public Builder price(Double v)                      { this.price = v; return this; }
        public Builder seatingCapacity(Integer v)           { this.seatingCapacity = v; return this; }
        public Builder mileage(Double v)                    { this.mileage = v; return this; }
        public Builder safetyRating(Integer v)              { this.safetyRating = v; return this; }
        public Builder description(String v)                { this.description = v; return this; }
        public Builder imageUrl(String v)                   { this.imageUrl = v; return this; }
        public Builder brandLogoUrl(String v)               { this.brandLogoUrl = v; return this; }
        public Builder transmission(String v)               { this.transmission = v; return this; }
        public Builder horsepower(Integer v)                { this.horsepower = v; return this; }
        public Builder color(String v)                      { this.color = v; return this; }
        public Builder market(String v)                     { this.market = v; return this; }
        public Builder loanInterestRate(Double v)           { this.loanInterestRate = v; return this; }
        public Builder minDownPaymentPct(Integer v)         { this.minDownPaymentPct = v; return this; }
        public Builder engineCC(Integer v)                  { this.engineCC = v; return this; }
        public Builder popular(Boolean v)                   { this.popular = v; return this; }
        public Builder bestPickScore(Integer v)              { this.bestPickScore = v; return this; }
        public Builder bestPickReason(String v)              { this.bestPickReason = v; return this; }
        public Builder variantLevel(String v)                { this.variantLevel = v; return this; }
        public Builder variantName(String v)                { this.variantName = v; return this; }
        public Builder basePrice(Double v)                  { this.basePrice = v; return this; }
        public Builder midPrice(Double v)                   { this.midPrice = v; return this; }
        public Builder topPrice(Double v)                   { this.topPrice = v; return this; }
        public Builder baseVariantName(String v)            { this.baseVariantName = v; return this; }
        public Builder midVariantName(String v)             { this.midVariantName = v; return this; }
        public Builder topVariantName(String v)             { this.topVariantName = v; return this; }
        public Builder keyFeatures(String v)                { this.keyFeatures = v; return this; }
        public Builder safetyFeatures(String v)             { this.safetyFeatures = v; return this; }
        public Builder comfortFeatures(String v)            { this.comfortFeatures = v; return this; }
        public Builder techFeatures(String v)               { this.techFeatures = v; return this; }
        public Builder torqueNm(Integer v)                  { this.torqueNm = v; return this; }
        public Builder bootSpaceLitres(Integer v)           { this.bootSpaceLitres = v; return this; }
        public Builder groundClearanceMm(Integer v)         { this.groundClearanceMm = v; return this; }
        public Builder warrantyYears(Integer v)             { this.warrantyYears = v; return this; }

        public Vehicle build() {
            Vehicle v = new Vehicle();
            v.id = id; v.make = make; v.model = model; v.year = year;
            v.vehicleType = vehicleType; v.fuelType = fuelType; v.price = price;
            v.seatingCapacity = seatingCapacity; v.mileage = mileage;
            v.safetyRating = safetyRating; v.description = description;
            v.imageUrl = imageUrl; v.brandLogoUrl = brandLogoUrl;
            v.transmission = transmission; v.horsepower = horsepower;
            v.color = color; v.market = market;
            v.loanInterestRate = loanInterestRate;
            v.minDownPaymentPct = minDownPaymentPct;
            v.engineCC = engineCC; v.popular = popular;
            v.bestPickScore = bestPickScore; v.bestPickReason = bestPickReason;
            v.variantLevel = variantLevel; v.variantName = variantName;
            v.basePrice = basePrice; v.midPrice = midPrice; v.topPrice = topPrice;
            v.baseVariantName = baseVariantName; v.midVariantName = midVariantName;
            v.topVariantName = topVariantName;
            v.keyFeatures = keyFeatures; v.safetyFeatures = safetyFeatures;
            v.comfortFeatures = comfortFeatures; v.techFeatures = techFeatures;
            v.torqueNm = torqueNm; v.bootSpaceLitres = bootSpaceLitres;
            v.groundClearanceMm = groundClearanceMm; v.warrantyYears = warrantyYears;
            return v;
        }
    }

    // ── Getters & Setters ─────────────────────────────────────────────────────
    public Long getId()                              { return id; }
    public void setId(Long id)                       { this.id = id; }
    public String getMake()                          { return make; }
    public void setMake(String v)                    { this.make = v; }
    public String getModel()                         { return model; }
    public void setModel(String v)                   { this.model = v; }
    public Integer getYear()                         { return year; }
    public void setYear(Integer v)                   { this.year = v; }
    public String getVehicleType()                   { return vehicleType; }
    public void setVehicleType(String v)             { this.vehicleType = v; }
    public String getFuelType()                      { return fuelType; }
    public void setFuelType(String v)                { this.fuelType = v; }
    public Double getPrice()                         { return price; }
    public void setPrice(Double v)                   { this.price = v; }
    public Integer getSeatingCapacity()              { return seatingCapacity; }
    public void setSeatingCapacity(Integer v)        { this.seatingCapacity = v; }
    public Double getMileage()                       { return mileage; }
    public void setMileage(Double v)                 { this.mileage = v; }
    public Integer getSafetyRating()                 { return safetyRating; }
    public void setSafetyRating(Integer v)           { this.safetyRating = v; }
    public String getDescription()                   { return description; }
    public void setDescription(String v)             { this.description = v; }
    public String getImageUrl()                      { return imageUrl; }
    public void setImageUrl(String v)                { this.imageUrl = v; }
    public String getBrandLogoUrl()                  { return brandLogoUrl; }
    public void setBrandLogoUrl(String v)            { this.brandLogoUrl = v; }
    public String getTransmission()                  { return transmission; }
    public void setTransmission(String v)            { this.transmission = v; }
    public Integer getHorsepower()                   { return horsepower; }
    public void setHorsepower(Integer v)             { this.horsepower = v; }
    public String getColor()                         { return color; }
    public void setColor(String v)                   { this.color = v; }
    public String getMarket()                        { return market; }
    public void setMarket(String v)                  { this.market = v; }
    public Double getLoanInterestRate()              { return loanInterestRate; }
    public void setLoanInterestRate(Double v)        { this.loanInterestRate = v; }
    public Integer getMinDownPaymentPct()            { return minDownPaymentPct; }
    public void setMinDownPaymentPct(Integer v)      { this.minDownPaymentPct = v; }
    public Integer getEngineCC()                     { return engineCC; }
    public void setEngineCC(Integer v)               { this.engineCC = v; }
    public Boolean getPopular()                      { return popular; }
    public void setPopular(Boolean v)                { this.popular = v; }
    public Integer getBestPickScore()                { return bestPickScore; }
    public void setBestPickScore(Integer v)          { this.bestPickScore = v; }
    public String getBestPickReason()                { return bestPickReason; }
    public void setBestPickReason(String v)          { this.bestPickReason = v; }
    public String getVariantLevel()                  { return variantLevel; }
    public void setVariantLevel(String v)            { this.variantLevel = v; }
    public String getVariantName()                   { return variantName; }
    public void setVariantName(String v)             { this.variantName = v; }
    public Double getBasePrice()                     { return basePrice; }
    public void setBasePrice(Double v)               { this.basePrice = v; }
    public Double getMidPrice()                      { return midPrice; }
    public void setMidPrice(Double v)                { this.midPrice = v; }
    public Double getTopPrice()                      { return topPrice; }
    public void setTopPrice(Double v)                { this.topPrice = v; }
    public String getBaseVariantName()               { return baseVariantName; }
    public void setBaseVariantName(String v)         { this.baseVariantName = v; }
    public String getMidVariantName()                { return midVariantName; }
    public void setMidVariantName(String v)          { this.midVariantName = v; }
    public String getTopVariantName()                { return topVariantName; }
    public void setTopVariantName(String v)          { this.topVariantName = v; }
    public String getKeyFeatures()                   { return keyFeatures; }
    public void setKeyFeatures(String v)             { this.keyFeatures = v; }
    public String getSafetyFeatures()                { return safetyFeatures; }
    public void setSafetyFeatures(String v)          { this.safetyFeatures = v; }
    public String getComfortFeatures()               { return comfortFeatures; }
    public void setComfortFeatures(String v)         { this.comfortFeatures = v; }
    public String getTechFeatures()                  { return techFeatures; }
    public void setTechFeatures(String v)            { this.techFeatures = v; }
    public Integer getTorqueNm()                     { return torqueNm; }
    public void setTorqueNm(Integer v)               { this.torqueNm = v; }
    public Integer getBootSpaceLitres()              { return bootSpaceLitres; }
    public void setBootSpaceLitres(Integer v)        { this.bootSpaceLitres = v; }
    public Integer getGroundClearanceMm()            { return groundClearanceMm; }
    public void setGroundClearanceMm(Integer v)      { this.groundClearanceMm = v; }
    public Integer getWarrantyYears()                { return warrantyYears; }
    public void setWarrantyYears(Integer v)          { this.warrantyYears = v; }
}
