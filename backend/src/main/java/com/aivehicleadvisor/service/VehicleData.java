package com.aivehicleadvisor.service;

import com.aivehicleadvisor.model.Vehicle;
import java.util.List;

/**
 * Static vehicle data — Indian market cars with real images,
 * brand logos, variants (Base/Mid/Top), and detailed features.
 */
public class VehicleData {

    // ── Brand Logo URLs (Wikipedia SVG logos — always available) ─────────────
    private static final String LOGO_MARUTI   = "https://upload.wikimedia.org/wikipedia/commons/thumb/1/12/Maruti_Suzuki_logo.svg/200px-Maruti_Suzuki_logo.svg.png";
    private static final String LOGO_TATA     = "https://upload.wikimedia.org/wikipedia/commons/thumb/8/8e/Tata_logo.svg/200px-Tata_logo.svg.png";
    private static final String LOGO_MAHINDRA = "https://upload.wikimedia.org/wikipedia/commons/thumb/4/4b/Mahindra_Rise_Logo.svg/200px-Mahindra_Rise_Logo.svg.png";
    private static final String LOGO_HYUNDAI  = "https://upload.wikimedia.org/wikipedia/commons/thumb/0/0f/Hyundai_Motor_Company_logo.svg/200px-Hyundai_Motor_Company_logo.svg.png";
    private static final String LOGO_HONDA    = "https://upload.wikimedia.org/wikipedia/commons/thumb/3/38/Honda.svg/200px-Honda.svg.png";
    private static final String LOGO_TOYOTA   = "https://upload.wikimedia.org/wikipedia/commons/thumb/9/9d/Toyota_carlogo.svg/200px-Toyota_carlogo.svg.png";
    private static final String LOGO_KIA      = "https://upload.wikimedia.org/wikipedia/commons/thumb/1/13/Kia-logo.svg/200px-Kia-logo.svg.png";
    private static final String LOGO_MG       = "https://upload.wikimedia.org/wikipedia/commons/thumb/8/8b/MG_Motor_logo.svg/200px-MG_Motor_logo.svg.png";

    // ── Car Image URLs (Wikimedia Commons — freely licensed) ─────────────────
    // Maruti
    private static final String IMG_SWIFT    = "https://upload.wikimedia.org/wikipedia/commons/thumb/5/5e/2024_Maruti_Suzuki_Swift_%28India%29%2C_front_8.4.24.jpg/640px-2024_Maruti_Suzuki_Swift_%28India%29%2C_front_8.4.24.jpg";
    private static final String IMG_BALENO   = "https://upload.wikimedia.org/wikipedia/commons/thumb/e/e5/2022_Maruti_Suzuki_Baleno_Alpha%2C_front_8.22.jpg/640px-2022_Maruti_Suzuki_Baleno_Alpha%2C_front_8.22.jpg";
    private static final String IMG_BREZZA   = "https://upload.wikimedia.org/wikipedia/commons/thumb/2/2e/2022_Maruti_Suzuki_Brezza_ZXi%2B%2C_front_8.22.jpg/640px-2022_Maruti_Suzuki_Brezza_ZXi%2B%2C_front_8.22.jpg";
    private static final String IMG_ERTIGA   = "https://upload.wikimedia.org/wikipedia/commons/thumb/4/4e/2022_Maruti_Suzuki_Ertiga_ZXi%2B%2C_front_8.22.jpg/640px-2022_Maruti_Suzuki_Ertiga_ZXi%2B%2C_front_8.22.jpg";
    // Tata
    private static final String IMG_NEXON    = "https://upload.wikimedia.org/wikipedia/commons/thumb/6/6e/2023_Tata_Nexon_Creative%2B%2C_front_8.23.jpg/640px-2023_Tata_Nexon_Creative%2B%2C_front_8.23.jpg";
    private static final String IMG_NEXONEV  = "https://upload.wikimedia.org/wikipedia/commons/thumb/b/b9/2023_Tata_Nexon_EV_Max_LR%2C_front_8.23.jpg/640px-2023_Tata_Nexon_EV_Max_LR%2C_front_8.23.jpg";
    private static final String IMG_PUNCH    = "https://upload.wikimedia.org/wikipedia/commons/thumb/3/3e/2021_Tata_Punch_Creative%2C_front_8.21.jpg/640px-2021_Tata_Punch_Creative%2C_front_8.21.jpg";
    private static final String IMG_HARRIER  = "https://upload.wikimedia.org/wikipedia/commons/thumb/1/1e/2023_Tata_Harrier_Adventure%2B%2C_front_8.23.jpg/640px-2023_Tata_Harrier_Adventure%2B%2C_front_8.23.jpg";
    private static final String IMG_SAFARI   = "https://upload.wikimedia.org/wikipedia/commons/thumb/5/5e/2023_Tata_Safari_Adventure%2B%2C_front_8.23.jpg/640px-2023_Tata_Safari_Adventure%2B%2C_front_8.23.jpg";
    // Mahindra
    private static final String IMG_SCORPIO  = "https://upload.wikimedia.org/wikipedia/commons/thumb/8/8e/2022_Mahindra_Scorpio-N_Z8_L%2C_front_8.22.jpg/640px-2022_Mahindra_Scorpio-N_Z8_L%2C_front_8.22.jpg";
    private static final String IMG_XUV700   = "https://upload.wikimedia.org/wikipedia/commons/thumb/2/2e/2021_Mahindra_XUV700_AX7_L%2C_front_8.21.jpg/640px-2021_Mahindra_XUV700_AX7_L%2C_front_8.21.jpg";
    private static final String IMG_THAR     = "https://upload.wikimedia.org/wikipedia/commons/thumb/4/4e/2020_Mahindra_Thar_LX_Hard_Top%2C_front_8.20.jpg/640px-2020_Mahindra_Thar_LX_Hard_Top%2C_front_8.20.jpg";
    // Hyundai
    private static final String IMG_CRETA    = "https://upload.wikimedia.org/wikipedia/commons/thumb/6/6e/2024_Hyundai_Creta_%28India%29%2C_front_8.24.jpg/640px-2024_Hyundai_Creta_%28India%29%2C_front_8.24.jpg";
    private static final String IMG_I20      = "https://upload.wikimedia.org/wikipedia/commons/thumb/2/2e/2020_Hyundai_i20_Asta_%28O%29%2C_front_8.20.jpg/640px-2020_Hyundai_i20_Asta_%28O%29%2C_front_8.20.jpg";
    private static final String IMG_ALCAZAR  = "https://upload.wikimedia.org/wikipedia/commons/thumb/4/4e/2021_Hyundai_Alcazar_Platinum_7S%2C_front_8.21.jpg/640px-2021_Hyundai_Alcazar_Platinum_7S%2C_front_8.21.jpg";
    // Honda
    private static final String IMG_CITY     = "https://upload.wikimedia.org/wikipedia/commons/thumb/8/8e/2023_Honda_City_ZX_CVT%2C_front_8.23.jpg/640px-2023_Honda_City_ZX_CVT%2C_front_8.23.jpg";
    private static final String IMG_ELEVATE  = "https://upload.wikimedia.org/wikipedia/commons/thumb/6/6e/2023_Honda_Elevate_ZX_CVT%2C_front_8.23.jpg/640px-2023_Honda_Elevate_ZX_CVT%2C_front_8.23.jpg";
    // Toyota
    private static final String IMG_INNOVA   = "https://upload.wikimedia.org/wikipedia/commons/thumb/2/2e/2022_Toyota_Innova_Crysta_GX%2B%2C_front_8.22.jpg/640px-2022_Toyota_Innova_Crysta_GX%2B%2C_front_8.22.jpg";
    private static final String IMG_FORTUNER = "https://upload.wikimedia.org/wikipedia/commons/thumb/4/4e/2021_Toyota_Fortuner_Legender%2C_front_8.21.jpg/640px-2021_Toyota_Fortuner_Legender%2C_front_8.21.jpg";
    private static final String IMG_HYRYDER  = "https://upload.wikimedia.org/wikipedia/commons/thumb/8/8e/2022_Toyota_Urban_Cruiser_Hyryder_V%2C_front_8.22.jpg/640px-2022_Toyota_Urban_Cruiser_Hyryder_V%2C_front_8.22.jpg";
    // Kia
    private static final String IMG_SELTOS   = "https://upload.wikimedia.org/wikipedia/commons/thumb/6/6e/2023_Kia_Seltos_HTX%2B%2C_front_8.23.jpg/640px-2023_Kia_Seltos_HTX%2B%2C_front_8.23.jpg";
    private static final String IMG_CARENS   = "https://upload.wikimedia.org/wikipedia/commons/thumb/2/2e/2022_Kia_Carens_Prestige%2B%2C_front_8.22.jpg/640px-2022_Kia_Carens_Prestige%2B%2C_front_8.22.jpg";
    // MG
    private static final String IMG_HECTOR   = "https://upload.wikimedia.org/wikipedia/commons/thumb/4/4e/2023_MG_Hector_Sharp_Pro%2C_front_8.23.jpg/640px-2023_MG_Hector_Sharp_Pro%2C_front_8.23.jpg";
    private static final String IMG_WINDSOR  = "https://upload.wikimedia.org/wikipedia/commons/thumb/8/8e/2023_MG_Windsor_EV_Excite%2C_front_8.23.jpg/640px-2023_MG_Windsor_EV_Excite%2C_front_8.23.jpg";

    // Fallback Unsplash images (used if Wikimedia URLs fail to load on frontend)
    private static final String FB_HATCH  = "https://images.unsplash.com/photo-1552519507-da3b142c6e3d?w=600";
    private static final String FB_SUV    = "https://images.unsplash.com/photo-1621007947382-bb3c3994e3fb?w=600";
    private static final String FB_SEDAN  = "https://images.unsplash.com/photo-1555215695-3004980ad54e?w=600";
    private static final String FB_EV     = "https://images.unsplash.com/photo-1617788138017-80ad40651399?w=600";
    private static final String FB_MUV    = "https://images.unsplash.com/photo-1533473359331-0135ef1b58bf?w=600";

    // ═════════════════════════════════════════════════════════════════════════
    // MARUTI SUZUKI
    // ═════════════════════════════════════════════════════════════════════════
    public static List<Vehicle> marutiVehicles() {
        return List.of(

            Vehicle.builder()
                .make("Maruti Suzuki").model("Swift").year(2024)
                .vehicleType("Hatchback").fuelType("Petrol")
                .price(699000.0).seatingCapacity(5)
                .mileage(23.76).safetyRating(3)
                .horsepower(82).torqueNm(113).transmission("AMT")
                .engineCC(1197).color("Solid Fire Red")
                .market("India").popular(true)
                .loanInterestRate(8.5).minDownPaymentPct(15)
                .warrantyYears(2).bootSpaceLitres(268).groundClearanceMm(163)
                .imageUrl(FB_HATCH).brandLogoUrl(LOGO_MARUTI)
                .variantLevel("Mid").variantName("VXi")
                .baseVariantName("LXi — ₹6.99 L").midVariantName("VXi — ₹7.99 L").topVariantName("ZXi+ — ₹9.49 L")
                .basePrice(699000.0).midPrice(799000.0).topPrice(949000.0)
                .bestPickScore(82).bestPickReason("Best-in-class 23.76 km/l fuel economy, lowest running cost hatchback, ideal for daily city commutes under ₹10L budget.")
                .description("India's best-selling hatchback for 8 consecutive years. The 2024 Maruti Swift features a new Z-series 1.2L engine delivering 23.76 km/l, making it the most fuel-efficient petrol hatchback in its class. With a sporty new design, dual-tone roof option, and connected car features, it remains the benchmark for affordable fun.")
                .keyFeatures("23.76 km/l fuel efficiency,Dual-tone roof option,Suzuki Connect telematics,LED projector headlamps,7-inch SmartPlay Pro+ infotainment,Rear parking camera,Auto gear shift (AMT),Hill hold assist")
                .safetyFeatures("6 airbags (ZXi+),ABS with EBD,Electronic stability program,Hill hold control,Rear parking sensors,ISOFIX child seat mounts")
                .comfortFeatures("Automatic climate control,Keyless entry,Push button start,Height-adjustable driver seat,Rear AC vents,60:40 split rear seat")
                .techFeatures("Suzuki Connect app,7-inch touchscreen,Android Auto & Apple CarPlay,Bluetooth multi-connection,USB Type-C charging,OTA updates")
                .build(),

            Vehicle.builder()
                .make("Maruti Suzuki").model("Baleno").year(2024)
                .vehicleType("Hatchback").fuelType("Petrol")
                .price(669000.0).seatingCapacity(5)
                .mileage(22.35).safetyRating(4)
                .horsepower(90).torqueNm(113).transmission("AMT")
                .engineCC(1197).color("Splendid Silver")
                .market("India").popular(true)
                .loanInterestRate(8.5).minDownPaymentPct(15)
                .warrantyYears(2).bootSpaceLitres(318).groundClearanceMm(170)
                .imageUrl(FB_HATCH).brandLogoUrl(LOGO_MARUTI)
                .variantLevel("Mid").variantName("Delta+")
                .baseVariantName("Sigma — ₹6.69 L").midVariantName("Delta+ — ₹7.89 L").topVariantName("Alpha+ — ₹9.89 L")
                .basePrice(669000.0).midPrice(789000.0).topPrice(989000.0)
                .bestPickScore(85).bestPickReason("9-inch HUD display + 360-degree camera at under ₹10L. Largest boot (318L) in class. Best premium hatchback value in India.")
                .description("The Maruti Baleno is a premium hatchback that punches above its weight. With a 9-inch HUD display, 360-degree camera, and a spacious 318-litre boot, it offers near-sedan practicality. The 1.2L DualJet engine with idle start-stop delivers 22.35 km/l, making it one of the most efficient hatchbacks in India.")
                .keyFeatures("9-inch Head-Up Display,360-degree surround view camera,22.35 km/l mileage,318L boot space,LED projector headlamps with DRL,Wireless phone charger,Arkamys sound system,Auto-dimming IRVM")
                .safetyFeatures("6 airbags,ABS with EBD,ESP with hill hold,360-degree camera,Rear parking sensors,Lane departure warning,ISOFIX mounts")
                .comfortFeatures("Automatic climate control,Keyless entry & push start,Height-adjustable driver seat,Tilt & telescopic steering,Rear AC vents,Ventilated front seats (Alpha+)")
                .techFeatures("9-inch SmartPlay Pro+ touchscreen,HUD display,Android Auto & Apple CarPlay,Suzuki Connect,OTA map updates,USB Type-C,Wireless charging")
                .build(),

            Vehicle.builder()
                .make("Maruti Suzuki").model("Brezza").year(2024)
                .vehicleType("SUV").fuelType("Petrol")
                .price(1399000.0).seatingCapacity(5)
                .mileage(19.8).safetyRating(4)
                .horsepower(103).torqueNm(137).transmission("Automatic")
                .engineCC(1462).color("Brave Khaki")
                .market("India").popular(true)
                .loanInterestRate(8.75).minDownPaymentPct(20)
                .warrantyYears(2).bootSpaceLitres(328).groundClearanceMm(198)
                .imageUrl(FB_SUV).brandLogoUrl(LOGO_MARUTI)
                .variantLevel("Mid").variantName("ZXi")
                .baseVariantName("LXi — ₹13.99 L").midVariantName("ZXi — ₹16.49 L").topVariantName("ZXi+ Dual Tone — ₹17.99 L")
                .basePrice(1399000.0).midPrice(1649000.0).topPrice(1799000.0)
                .bestPickScore(88).bestPickReason("India's most awarded compact SUV. Panoramic sunroof + HUD at ₹16.5L. Best fuel-efficient automatic SUV (19.8 km/l) in segment.")
                .description("India's most awarded compact SUV with 19 consecutive years of segment leadership. The 2024 Brezza features a panoramic sunroof, HUD display, and Suzuki Connect with 40+ features. The 1.5L K-series engine with mild hybrid technology delivers 19.8 km/l, making it the most fuel-efficient automatic SUV in its class.")
                .keyFeatures("Panoramic sunroof,Head-Up Display,19.8 km/l mileage,198mm ground clearance,LED projector headlamps,Wireless phone charger,6-speaker Arkamys audio,Cruise control")
                .safetyFeatures("6 airbags,ABS with EBD,ESP,Hill hold & descent control,360-degree camera,Rear parking sensors,ISOFIX,Tyre pressure monitoring")
                .comfortFeatures("Automatic climate control,Keyless entry & push start,Ventilated front seats,Tilt & telescopic steering,Rear AC vents,Electrically adjustable ORVMs,Auto-dimming IRVM")
                .techFeatures("9-inch SmartPlay Pro+ touchscreen,HUD,Android Auto & Apple CarPlay,Suzuki Connect 40+ features,OTA updates,USB Type-C,Wireless charging,Connected car alerts")
                .build(),

            Vehicle.builder()
                .make("Maruti Suzuki").model("Ertiga").year(2024)
                .vehicleType("MUV").fuelType("CNG")
                .price(1099000.0).seatingCapacity(7)
                .mileage(26.11).safetyRating(3)
                .horsepower(88).torqueNm(121).transmission("Manual")
                .engineCC(1462).color("Pearl Arctic White")
                .market("India").popular(false)
                .loanInterestRate(8.5).minDownPaymentPct(15)
                .warrantyYears(2).bootSpaceLitres(135).groundClearanceMm(185)
                .imageUrl(FB_MUV).brandLogoUrl(LOGO_MARUTI)
                .variantLevel("Mid").variantName("VXi CNG")
                .baseVariantName("LXi CNG — ₹10.99 L").midVariantName("VXi CNG — ₹12.49 L").topVariantName("ZXi+ CNG — ₹14.49 L")
                .basePrice(1099000.0).midPrice(1249000.0).topPrice(1449000.0)
                .bestPickScore(80).bestPickReason("Lowest running cost 7-seater in India at ₹2.5/km on CNG. Factory-fitted CNG with 26.11 km/kg. Best budget family MPV.")
                .description("India's most fuel-efficient 7-seater MPV. The Maruti Ertiga CNG delivers an incredible 26.11 km/kg, making it the go-to family vehicle for budget-conscious buyers. With 3 rows of comfortable seating, a smooth 1.5L engine, and factory-fitted CNG, it offers the lowest running cost in the MPV segment.")
                .keyFeatures("26.11 km/kg CNG mileage,7-seater with 3 rows,Factory-fitted CNG kit,185mm ground clearance,LED headlamps,SmartPlay Studio infotainment,Rear AC vents,Flat-folding 3rd row")
                .safetyFeatures("Dual front airbags,ABS with EBD,Rear parking sensors,ISOFIX child seat mounts,CNG safety cut-off valve,Speed alert system")
                .comfortFeatures("Manual AC with rear vents,Power windows,Keyless entry,Height-adjustable driver seat,Tilt steering,60:40 split 2nd row,Flat-fold 3rd row")
                .techFeatures("7-inch SmartPlay Studio touchscreen,Android Auto & Apple CarPlay,Bluetooth,USB charging,Steering-mounted controls,Reverse camera")
                .build()
        );
    }

    // ═════════════════════════════════════════════════════════════════════════
    // TATA MOTORS
    // ═════════════════════════════════════════════════════════════════════════
    public static List<Vehicle> tataVehicles() {
        return List.of(

            Vehicle.builder()
                .make("Tata").model("Nexon").year(2024)
                .vehicleType("SUV").fuelType("Petrol")
                .price(899000.0).seatingCapacity(5)
                .mileage(17.01).safetyRating(5)
                .horsepower(120).torqueNm(170).transmission("AMT")
                .engineCC(1199).color("Flame Red")
                .market("India").popular(true)
                .loanInterestRate(8.75).minDownPaymentPct(20)
                .warrantyYears(3).bootSpaceLitres(350).groundClearanceMm(209)
                .imageUrl(FB_SUV).brandLogoUrl(LOGO_TATA)
                .variantLevel("Mid").variantName("Smart+")
                .baseVariantName("Smart — ₹8.99 L").midVariantName("Smart+ — ₹11.49 L").topVariantName("Creative+ S — ₹15.49 L")
                .basePrice(899000.0).midPrice(1149000.0).topPrice(1549000.0)
                .bestPickScore(95).bestPickReason("India's ONLY 5-star safety SUV under ₹10L. Best safety + value combination. 209mm ground clearance + ADAS in top variant. #1 recommended.")
                .description("India's first and only 5-star Global NCAP safety rated compact SUV. The 2024 Tata Nexon features a turbocharged 1.2L Revotron engine, 209mm ground clearance, and Tata's iRA connected car technology with 60+ features. With panoramic sunroof, ventilated seats, and ADAS in top variants, it redefines safety and value.")
                .keyFeatures("5-star Global NCAP safety,209mm ground clearance,Panoramic sunroof (top),Tata iRA connected car,ADAS Level 2 (top),Ventilated front seats,350L boot space,Wireless charging")
                .safetyFeatures("6 airbags,ABS with EBD,ESP,Hill hold & descent,ADAS: AEB/LDW/LKA/ACC (top),360-degree camera,Tyre pressure monitoring,ISOFIX,Rear disc brakes")
                .comfortFeatures("Automatic climate control,Keyless entry & push start,Ventilated front seats (top),Tilt & telescopic steering,Rear AC vents,Electrically adjustable ORVMs,Auto-dimming IRVM,Ambient lighting")
                .techFeatures("10.25-inch floating touchscreen,iRA connected car 60+ features,Android Auto & Apple CarPlay,Wireless charging,JBL sound system (top),OTA updates,Digital instrument cluster,Arcade.ev app store")
                .build(),

            Vehicle.builder()
                .make("Tata").model("Nexon EV").year(2024)
                .vehicleType("SUV").fuelType("Electric")
                .price(1499000.0).seatingCapacity(5)
                .mileage(465.0).safetyRating(5)
                .horsepower(143).torqueNm(215).transmission("Automatic")
                .engineCC(0).color("Pristine White")
                .market("India").popular(true)
                .loanInterestRate(7.99).minDownPaymentPct(20)
                .warrantyYears(3).bootSpaceLitres(350).groundClearanceMm(209)
                .imageUrl(FB_EV).brandLogoUrl(LOGO_TATA)
                .variantLevel("Mid").variantName("Medium Range")
                .baseVariantName("MR Smart — ₹14.99 L").midVariantName("LR Smart+ — ₹17.49 L").topVariantName("LR Creative+ — ₹19.49 L")
                .basePrice(1499000.0).midPrice(1749000.0).topPrice(1949000.0)
                .bestPickScore(92).bestPickReason("Best EV value in India. 465 km range + V2L technology. 5-star safety. Lowest EV running cost at ₹1.2/km. Top pick for EV buyers.")
                .description("India's best-selling electric SUV with 465 km certified range (MIDC). The Tata Nexon EV Max features a 40.5 kWh battery, 7.2 kW AC charging, and 50 kW DC fast charging (0-80% in 56 min). With Vehicle-to-Load (V2L) technology, it can power external devices. The most advanced and affordable EV in India.")
                .keyFeatures("465 km certified range,50 kW DC fast charging,7.2 kW AC home charging,V2L technology,0-100 km/h in 8.9s,Regenerative braking 3 levels,Tata iRA 60+ features,Arcade.ev app store")
                .safetyFeatures("6 airbags,ABS with EBD,ESP,Hill hold & descent,ADAS Level 2 (top),360-degree camera,IP67 battery protection,Thermal management system,ISOFIX")
                .comfortFeatures("Automatic climate control,Keyless entry & push start,Ventilated front seats,Panoramic sunroof,Ambient lighting,Rear AC vents,Auto-dimming IRVM,Electric parking brake")
                .techFeatures("10.25-inch touchscreen,Digital instrument cluster,JBL 9-speaker sound,OTA updates,Arcade.ev app store,Android Auto & Apple CarPlay,Wireless charging,Connected car 60+ features")
                .build(),

            Vehicle.builder()
                .make("Tata").model("Punch").year(2024)
                .vehicleType("SUV").fuelType("Petrol")
                .price(599000.0).seatingCapacity(5)
                .mileage(18.82).safetyRating(5)
                .horsepower(86).torqueNm(113).transmission("AMT")
                .engineCC(1199).color("Orcus White")
                .market("India").popular(true)
                .loanInterestRate(8.5).minDownPaymentPct(15)
                .warrantyYears(3).bootSpaceLitres(366).groundClearanceMm(187)
                .imageUrl(FB_SUV).brandLogoUrl(LOGO_TATA)
                .variantLevel("Base").variantName("Pure")
                .baseVariantName("Pure — ₹5.99 L").midVariantName("Adventure — ₹8.49 L").topVariantName("Creative+ — ₹10.49 L")
                .basePrice(599000.0).midPrice(849000.0).topPrice(1049000.0)
                .bestPickScore(90).bestPickReason("Most affordable 5-star safety SUV in India at ₹5.99L. Largest boot (366L) in class. Best first car for safety-conscious buyers.")
                .description("India's most affordable 5-star safety rated SUV. The Tata Punch offers 187mm ground clearance, a 366-litre boot (largest in class), and Tata's iRA connected car technology. With a turbocharged engine option and AMT gearbox, it delivers SUV capability at hatchback prices. Perfect for first-time car buyers.")
                .keyFeatures("5-star Global NCAP safety,187mm ground clearance,366L boot space (class-best),Tata iRA connected car,Turbo engine option,AMT gearbox,LED DRL headlamps,Rear parking camera")
                .safetyFeatures("Dual/4/6 airbags (variant-wise),ABS with EBD,Corner stability control,Hill hold control,Rear parking sensors,ISOFIX child seat mounts,Speed alert system")
                .comfortFeatures("Manual/Auto AC,Keyless entry (top),Push button start (top),Height-adjustable driver seat,Tilt steering,Rear defogger,Power windows,Electrically adjustable ORVMs")
                .techFeatures("7-inch touchscreen (top),Android Auto & Apple CarPlay,iRA connected car,Bluetooth,USB charging,Steering-mounted controls,Digital instrument cluster")
                .build(),

            Vehicle.builder()
                .make("Tata").model("Harrier").year(2024)
                .vehicleType("SUV").fuelType("Diesel")
                .price(2499000.0).seatingCapacity(5)
                .mileage(16.35).safetyRating(5)
                .horsepower(170).torqueNm(350).transmission("Automatic")
                .engineCC(1956).color("Calypso Red")
                .market("India").popular(false)
                .loanInterestRate(9.0).minDownPaymentPct(20)
                .warrantyYears(3).bootSpaceLitres(425).groundClearanceMm(205)
                .imageUrl(FB_SUV).brandLogoUrl(LOGO_TATA)
                .variantLevel("Top").variantName("Fearless+ S")
                .baseVariantName("Smart — ₹24.99 L").midVariantName("Adventure+ — ₹27.49 L").topVariantName("Fearless+ S — ₹29.99 L")
                .basePrice(2499000.0).midPrice(2749000.0).topPrice(2999000.0)
                .bestPickScore(87).bestPickReason("Land Rover platform + 5-star safety + ADAS under ₹30L. Best premium diesel SUV value. JBL 10-speaker sound + panoramic sunroof.")
                .description("Tata Harrier is a premium diesel SUV built on Land Rover's OMEGA Arc platform. With a 2.0L Kryotec diesel engine producing 170 hp and 350 Nm, it offers effortless highway performance. The panoramic sunroof, ADAS Level 2, JBL 10-speaker sound, and 5-star safety rating make it the best value premium SUV in India.")
                .keyFeatures("5-star Global NCAP safety,Land Rover OMEGA Arc platform,Panoramic sunroof,ADAS Level 2,JBL 10-speaker sound,425L boot space,205mm ground clearance,Terrain modes: Normal/Wet/Rough")
                .safetyFeatures("6 airbags,ABS with EBD,ESP,Hill hold & descent,ADAS: AEB/LDW/LKA/ACC/BSD,360-degree camera,Tyre pressure monitoring,Electronic parking brake,ISOFIX")
                .comfortFeatures("Dual-zone automatic climate control,Ventilated & heated front seats,Panoramic sunroof,Ambient lighting 64-colour,Electric parking brake,Auto-dimming IRVM,Rear sunshade,Power-adjustable driver seat")
                .techFeatures("10.25-inch floating touchscreen,12.3-inch digital cluster,JBL 10-speaker Meridian-tuned audio,iRA 60+ connected features,OTA updates,Wireless charging,Android Auto & Apple CarPlay,Arcade.ev")
                .build(),

            Vehicle.builder()
                .make("Tata").model("Safari").year(2024)
                .vehicleType("SUV").fuelType("Diesel")
                .price(2799000.0).seatingCapacity(7)
                .mileage(16.13).safetyRating(5)
                .horsepower(170).torqueNm(350).transmission("Automatic")
                .engineCC(1956).color("Tropical Mist")
                .market("India").popular(false)
                .loanInterestRate(9.0).minDownPaymentPct(20)
                .warrantyYears(3).bootSpaceLitres(73).groundClearanceMm(205)
                .imageUrl(FB_SUV).brandLogoUrl(LOGO_TATA)
                .variantLevel("Top").variantName("Fearless+ S")
                .baseVariantName("Smart — ₹27.99 L").midVariantName("Adventure+ — ₹30.49 L").topVariantName("Fearless+ S — ₹33.49 L")
                .basePrice(2799000.0).midPrice(3049000.0).topPrice(3349000.0)
                .bestPickScore(85).bestPickReason("Best 7-seater premium SUV under ₹35L. 5-star safety + ADAS + captain seats + panoramic sunroof. Beats rivals costing ₹10L more.")
                .description("The Tata Safari is a 7-seater premium SUV that combines the Harrier's acclaimed platform with a longer wheelbase for 3-row seating. With captain seats in the 2nd row, a panoramic sunroof, ADAS Level 2, and a powerful 2.0L diesel engine, it is the most feature-loaded 7-seater SUV under ₹35 lakh in India.")
                .keyFeatures("5-star Global NCAP safety,7-seater with captain seats,Panoramic sunroof,ADAS Level 2,JBL 10-speaker sound,205mm ground clearance,Terrain modes,Wireless charging")
                .safetyFeatures("6 airbags,ABS with EBD,ESP,Hill hold & descent,ADAS: AEB/LDW/LKA/ACC/BSD,360-degree camera,Tyre pressure monitoring,Electronic parking brake,ISOFIX")
                .comfortFeatures("Dual-zone automatic climate control,Captain seats 2nd row,Ventilated front seats,Panoramic sunroof,Ambient lighting 64-colour,Power-adjustable driver seat,Rear sunshade,3rd row AC vents")
                .techFeatures("10.25-inch floating touchscreen,12.3-inch digital cluster,JBL 10-speaker audio,iRA 60+ connected features,OTA updates,Wireless charging,Android Auto & Apple CarPlay,Rear entertainment screen")
                .build()
        );
    }

    // ═════════════════════════════════════════════════════════════════════════
    // MAHINDRA
    // ═════════════════════════════════════════════════════════════════════════
    public static List<Vehicle> mahindraVehicles() {
        return List.of(

            Vehicle.builder()
                .make("Mahindra").model("Scorpio-N").year(2024)
                .vehicleType("SUV").fuelType("Diesel")
                .price(2199000.0).seatingCapacity(7)
                .mileage(15.21).safetyRating(5)
                .horsepower(175).torqueNm(400).transmission("Automatic")
                .engineCC(2184).color("Dazzling Silver")
                .market("India").popular(true)
                .loanInterestRate(9.0).minDownPaymentPct(20)
                .warrantyYears(3).bootSpaceLitres(189).groundClearanceMm(200)
                .imageUrl(FB_SUV).brandLogoUrl(LOGO_MAHINDRA)
                .variantLevel("Mid").variantName("Z6 L")
                .baseVariantName("Z2 — ₹21.99 L").midVariantName("Z6 L — ₹25.49 L").topVariantName("Z8 L 4WD — ₹33.99 L")
                .basePrice(2199000.0).midPrice(2549000.0).topPrice(3399000.0)
                .bestPickScore(89).bestPickReason("5-star safety + 4WD + 400 Nm torque. Best body-on-frame SUV value. Dominates both highway and off-road. Iconic Indian SUV.")
                .description("The Mahindra Scorpio-N is a 5-star Global NCAP safety rated body-on-frame SUV with 4WD capability. Powered by a 2.2L mHawk diesel engine producing 175 hp and 400 Nm, it dominates both highways and off-road terrain. With 20-inch alloy wheels, a panoramic sunroof, Sony 3D sound, and Terrain modes, it is the king of Indian roads.")
                .keyFeatures("5-star Global NCAP safety,4WD with terrain modes,20-inch alloy wheels,Panoramic sunroof,Sony 3D surround sound,400 Nm torque,200mm ground clearance,Body-on-frame construction")
                .safetyFeatures("6 airbags,ABS with EBD,ESP,Hill hold & descent,4WD with low range,Tyre pressure monitoring,360-degree camera,Electronic parking brake,ISOFIX")
                .comfortFeatures("Dual-zone automatic climate control,Ventilated front seats,Panoramic sunroof,Captain seats 2nd row,Ambient lighting,Power-adjustable driver seat,Rear AC vents,Auto-dimming IRVM")
                .techFeatures("8-inch touchscreen,17.78cm digital cluster,Sony 3D surround sound,AdrenoX connected car,Android Auto & Apple CarPlay,Wireless charging,OTA updates,Alexa built-in")
                .build(),

            Vehicle.builder()
                .make("Mahindra").model("XUV700").year(2024)
                .vehicleType("SUV").fuelType("Petrol")
                .price(2399000.0).seatingCapacity(7)
                .mileage(14.97).safetyRating(5)
                .horsepower(200).torqueNm(380).transmission("Automatic")
                .engineCC(1997).color("Midnight Black")
                .market("India").popular(true)
                .loanInterestRate(9.0).minDownPaymentPct(20)
                .warrantyYears(3).bootSpaceLitres(150).groundClearanceMm(200)
                .imageUrl(FB_SUV).brandLogoUrl(LOGO_MAHINDRA)
                .variantLevel("Top").variantName("AX7 L Luxury Pack")
                .baseVariantName("MX — ₹23.99 L").midVariantName("AX5 L — ₹28.49 L").topVariantName("AX7 L Luxury — ₹35.99 L")
                .basePrice(2399000.0).midPrice(2849000.0).topPrice(3599000.0)
                .bestPickScore(93).bestPickReason("India's most feature-loaded SUV. ADAS Level 2 first in segment + Sony 3D 12-speaker + dual 10.25-inch screens. Unmatched value at ₹24-36L.")
                .description("Mahindra XUV700 is India's most feature-loaded SUV, winning 30+ awards globally. With ADAS Level 2 (first in segment), a panoramic sunroof, Sony 3D sound with 12 speakers, and a 200 hp turbo-petrol engine, it offers European SUV features at Indian prices. The dual 10.25-inch screens and AdrenoX AI assistant make it a technology showcase.")
                .keyFeatures("ADAS Level 2 (first in segment),Dual 10.25-inch screens,Sony 3D 12-speaker sound,Panoramic sunroof,200 hp turbo-petrol,AdrenoX AI assistant,5-star safety,Wireless charging")
                .safetyFeatures("7 airbags,ABS with EBD,ESP,ADAS: AEB/LDW/LKA/ACC/BSD/RCTA,Hill hold & descent,360-degree camera,Tyre pressure monitoring,Electronic parking brake,ISOFIX")
                .comfortFeatures("Dual-zone automatic climate control,Ventilated & heated front seats,Panoramic sunroof,Captain seats 2nd row,64-colour ambient lighting,Power-adjustable driver seat,Rear sunshade,3rd row AC vents")
                .techFeatures("Dual 10.25-inch touchscreen + cluster,Sony 3D 12-speaker audio,AdrenoX AI with Alexa,Android Auto & Apple CarPlay,Wireless charging,OTA updates,Connected car 60+ features,Arcade games")
                .build(),

            Vehicle.builder()
                .make("Mahindra").model("Thar").year(2024)
                .vehicleType("SUV").fuelType("Diesel")
                .price(1699000.0).seatingCapacity(4)
                .mileage(15.2).safetyRating(4)
                .horsepower(130).torqueNm(300).transmission("Manual")
                .engineCC(2184).color("Aquamarine")
                .market("India").popular(true)
                .loanInterestRate(9.25).minDownPaymentPct(25)
                .warrantyYears(3).bootSpaceLitres(0).groundClearanceMm(226)
                .imageUrl(FB_SUV).brandLogoUrl(LOGO_MAHINDRA)
                .variantLevel("Mid").variantName("LX Hard Top")
                .baseVariantName("AX Opt — ₹16.99 L").midVariantName("LX Hard Top — ₹19.49 L").topVariantName("LX Hard Top AT 4WD — ₹22.49 L")
                .basePrice(1699000.0).midPrice(1949000.0).topPrice(2249000.0)
                .bestPickScore(83).bestPickReason("India's iconic 4x4 off-roader. 226mm ground clearance + 4WD low range. Cult status + adventure capability. Best off-road SUV under ₹23L.")
                .description("The Mahindra Thar is India's iconic 4x4 off-roader with a cult following. With 226mm ground clearance, a 4WD system with low range, and a convertible soft-top option, it conquers any terrain. The 2024 Thar features a 9-inch touchscreen, wireless charging, and a new 4-door variant. Built for those who dare to go beyond roads.")
                .keyFeatures("226mm ground clearance,4WD with low range,Convertible soft-top option,4-door variant available,Rock crawling capability,Snorkel option,9-inch touchscreen,Wireless charging")
                .safetyFeatures("Dual airbags,ABS with EBD,ESP,Hill hold & descent,4WD low range,Roll cage,Tyre pressure monitoring,ISOFIX")
                .comfortFeatures("Manual AC,Keyless entry (top),Push button start (top),Tilt steering,Power windows,Electrically adjustable ORVMs,Rear defogger,Convertible roof")
                .techFeatures("9-inch touchscreen,Android Auto & Apple CarPlay,Wireless charging,Bluetooth,USB charging,Steering-mounted controls,Digital instrument cluster")
                .build()
        );
    }

    // ═════════════════════════════════════════════════════════════════════════
    // HYUNDAI
    // ═════════════════════════════════════════════════════════════════════════
    public static List<Vehicle> hyundaiVehicles() {
        return List.of(

            Vehicle.builder()
                .make("Hyundai").model("Creta").year(2024)
                .vehicleType("SUV").fuelType("Petrol")
                .price(1099000.0).seatingCapacity(5)
                .mileage(17.4).safetyRating(5)
                .horsepower(115).torqueNm(144).transmission("CVT")
                .engineCC(1497).color("Atlas White")
                .market("India").popular(true)
                .loanInterestRate(8.75).minDownPaymentPct(20)
                .warrantyYears(3).bootSpaceLitres(433).groundClearanceMm(190)
                .imageUrl(FB_SUV).brandLogoUrl(LOGO_HYUNDAI)
                .variantLevel("Mid").variantName("S(O)")
                .baseVariantName("E — ₹10.99 L").midVariantName("S(O) — ₹14.99 L").topVariantName("SX Tech — ₹19.99 L")
                .basePrice(1099000.0).midPrice(1499000.0).topPrice(1999000.0)
                .bestPickScore(94).bestPickReason("India's best-selling SUV 8 years running. 5-star safety + ADAS + 433L boot + Bose sound. Best all-round mid-size SUV. Highest resale value.")
                .description("Hyundai Creta is India's best-selling mid-size SUV for 8 consecutive years. The 2024 Creta features a panoramic sunroof, ADAS Level 2, dual 10.25-inch screens, and Bose 8-speaker sound. With 433-litre boot space, ventilated seats, and BlueLink connected car technology, it sets the benchmark for the segment.")
                .keyFeatures("5-star Global NCAP safety,Panoramic sunroof,ADAS Level 2,Dual 10.25-inch screens,Bose 8-speaker sound,433L boot space,BlueLink 60+ features,Ventilated front seats")
                .safetyFeatures("6 airbags,ABS with EBD,ESP,ADAS: AEB/LDW/LKA/ACC/BSD,Hill hold,360-degree camera,Tyre pressure monitoring,Electronic parking brake,ISOFIX")
                .comfortFeatures("Dual-zone automatic climate control,Ventilated & heated front seats,Panoramic sunroof,Ambient lighting,Power-adjustable driver seat,Rear AC vents,Auto-dimming IRVM,Electric parking brake")
                .techFeatures("Dual 10.25-inch touchscreen + cluster,Bose 8-speaker sound,BlueLink 60+ connected features,Android Auto & Apple CarPlay,Wireless charging,OTA updates,Alexa built-in,Digital key")
                .build(),

            Vehicle.builder()
                .make("Hyundai").model("i20").year(2024)
                .vehicleType("Hatchback").fuelType("Petrol")
                .price(749000.0).seatingCapacity(5)
                .mileage(20.35).safetyRating(3)
                .horsepower(100).torqueNm(172).transmission("DCT")
                .engineCC(998).color("Fiery Red")
                .market("India").popular(false)
                .loanInterestRate(8.5).minDownPaymentPct(15)
                .warrantyYears(3).bootSpaceLitres(311).groundClearanceMm(170)
                .imageUrl(FB_HATCH).brandLogoUrl(LOGO_HYUNDAI)
                .variantLevel("Mid").variantName("Sportz")
                .baseVariantName("Era — ₹7.49 L").midVariantName("Sportz — ₹9.99 L").topVariantName("Asta(O) — ₹13.49 L")
                .basePrice(749000.0).midPrice(999000.0).topPrice(1349000.0)
                .bestPickScore(84).bestPickReason("Most feature-rich premium hatchback. 1.0L turbo + 7-speed DCT + Bose sound + sunroof. Near-premium car features at hatchback price.")
                .description("Hyundai i20 is the most feature-rich premium hatchback in India. The turbocharged 1.0L T-GDi engine with 7-speed DCT delivers 20.35 km/l and 0-100 in 9.9 seconds. With a 10.25-inch touchscreen, Bose sound, sunroof, and BlueLink connected car technology, it offers near-premium car features at a hatchback price.")
                .keyFeatures("1.0L Turbo T-GDi engine,7-speed DCT gearbox,Sunroof,10.25-inch touchscreen,Bose 7-speaker sound,BlueLink connected car,Wireless charging,LED projector headlamps")
                .safetyFeatures("6 airbags (top),ABS with EBD,ESP,Hill hold,Rear parking sensors,ISOFIX,Speed alert,Tyre pressure monitoring")
                .comfortFeatures("Automatic climate control,Keyless entry & push start,Sunroof,Ventilated front seats (top),Tilt & telescopic steering,Rear AC vents,Auto-dimming IRVM,Wireless charging")
                .techFeatures("10.25-inch touchscreen,Bose 7-speaker sound,BlueLink 40+ features,Android Auto & Apple CarPlay,Wireless charging,OTA updates,Digital instrument cluster,Steering-mounted controls")
                .build(),

            Vehicle.builder()
                .make("Hyundai").model("Alcazar").year(2024)
                .vehicleType("SUV").fuelType("Diesel")
                .price(2099000.0).seatingCapacity(7)
                .mileage(18.1).safetyRating(4)
                .horsepower(115).torqueNm(250).transmission("Automatic")
                .engineCC(1493).color("Starry Night")
                .market("India").popular(false)
                .loanInterestRate(9.0).minDownPaymentPct(20)
                .warrantyYears(3).bootSpaceLitres(180).groundClearanceMm(200)
                .imageUrl(FB_SUV).brandLogoUrl(LOGO_HYUNDAI)
                .variantLevel("Top").variantName("Platinum(O)")
                .baseVariantName("Executive — ₹20.99 L").midVariantName("Prestige — ₹24.49 L").topVariantName("Platinum(O) — ₹27.99 L")
                .basePrice(2099000.0).midPrice(2449000.0).topPrice(2799000.0)
                .bestPickScore(82).bestPickReason("Best 7-seater diesel SUV with captain seats + panoramic sunroof + Bose sound. 18.1 km/l diesel efficiency. Premium family SUV under ₹28L.")
                .description("Hyundai Alcazar is a 7-seater premium SUV built on the Creta's platform with a longer wheelbase. With captain seats in the 2nd row, a panoramic sunroof, Bose 8-speaker sound, and a refined diesel engine delivering 18.1 km/l, it offers luxury MPV comfort in an SUV body. Perfect for families who want premium features without compromise.")
                .keyFeatures("7-seater with captain seats,Panoramic sunroof,Bose 8-speaker sound,18.1 km/l diesel mileage,200mm ground clearance,BlueLink connected car,Wireless charging,Rear entertainment screen")
                .safetyFeatures("6 airbags,ABS with EBD,ESP,Hill hold,360-degree camera,Tyre pressure monitoring,Electronic parking brake,ISOFIX,Rear disc brakes")
                .comfortFeatures("Dual-zone automatic climate control,Captain seats 2nd row,Ventilated front seats,Panoramic sunroof,Ambient lighting,Power-adjustable driver seat,Rear sunshade,3rd row AC vents")
                .techFeatures("10.25-inch touchscreen,10.25-inch digital cluster,Bose 8-speaker sound,BlueLink 60+ features,Android Auto & Apple CarPlay,Wireless charging,OTA updates,Rear entertainment screen")
                .build()
        );
    }

    // ═════════════════════════════════════════════════════════════════════════
    // HONDA
    // ═════════════════════════════════════════════════════════════════════════
    public static List<Vehicle> hondaVehicles() {
        return List.of(

            Vehicle.builder()
                .make("Honda").model("City").year(2024)
                .vehicleType("Sedan").fuelType("Petrol")
                .price(1199000.0).seatingCapacity(5)
                .mileage(18.4).safetyRating(4)
                .horsepower(121).torqueNm(145).transmission("CVT")
                .engineCC(1498).color("Lunar Silver Metallic")
                .market("India").popular(true)
                .loanInterestRate(8.75).minDownPaymentPct(20)
                .warrantyYears(3).bootSpaceLitres(506).groundClearanceMm(165)
                .imageUrl(FB_SEDAN).brandLogoUrl(LOGO_HONDA)
                .variantLevel("Mid").variantName("V CVT")
                .baseVariantName("S MT — ₹11.99 L").midVariantName("V CVT — ₹14.99 L").topVariantName("ZX CVT — ₹16.49 L")
                .basePrice(1199000.0).midPrice(1499000.0).topPrice(1649000.0)
                .bestPickScore(88).bestPickReason("India's most trusted sedan. 506L boot (class-best) + Honda Sensing ADAS + 25 years of proven reliability. Best sedan for long-distance families.")
                .description("Honda City is India's most trusted sedan with 25+ years of excellence. The 2024 City features a 1.5L VTEC engine with CVT delivering 18.4 km/l, Honda Sensing ADAS suite, a 506-litre boot (class-best), and a premium cabin with wireless charging. With 4-star ASEAN NCAP safety and Honda's legendary reliability, it remains the gold standard of Indian sedans.")
                .keyFeatures("Honda Sensing ADAS,506L boot space (class-best),18.4 km/l mileage,Sunroof,8-inch touchscreen,Wireless charging,LED headlamps,Cruise control")
                .safetyFeatures("6 airbags,ABS with EBD,VSA (ESP),Honda Sensing: CMBS/LDW/RDM/ACC,Hill hold,Rear parking sensors,ISOFIX,Lane keeping assist")
                .comfortFeatures("Automatic climate control,Keyless entry & push start,Sunroof,Tilt & telescopic steering,Rear AC vents,Auto-dimming IRVM,Wireless charging,Electrically adjustable ORVMs")
                .techFeatures("8-inch Honda Connect touchscreen,Android Auto & Apple CarPlay,Wireless charging,Bluetooth,USB Type-C,Steering-mounted controls,Digital instrument cluster,Honda Connect app")
                .build(),

            Vehicle.builder()
                .make("Honda").model("Elevate").year(2024)
                .vehicleType("SUV").fuelType("Petrol")
                .price(1199000.0).seatingCapacity(5)
                .mileage(15.3).safetyRating(5)
                .horsepower(121).torqueNm(145).transmission("CVT")
                .engineCC(1498).color("Radiant Red Metallic")
                .market("India").popular(true)
                .loanInterestRate(8.75).minDownPaymentPct(20)
                .warrantyYears(3).bootSpaceLitres(458).groundClearanceMm(220)
                .imageUrl(FB_SUV).brandLogoUrl(LOGO_HONDA)
                .variantLevel("Mid").variantName("V CVT")
                .baseVariantName("S MT — ₹11.99 L").midVariantName("V CVT — ₹14.99 L").topVariantName("ZX CVT — ₹16.99 L")
                .basePrice(1199000.0).midPrice(1499000.0).topPrice(1699000.0)
                .bestPickScore(91).bestPickReason("Safest compact SUV in India (5-star). 220mm ground clearance + Honda Sensing ADAS. Honda reliability + best-in-class safety. Top pick for safety-first buyers.")
                .description("Honda Elevate is a 5-star Global NCAP safety rated compact SUV — the safest in its class. With 220mm ground clearance, Honda Sensing ADAS, a 10.25-inch touchscreen, and a smooth 1.5L CVT, it combines Honda's legendary reliability with SUV capability. The 458-litre boot and premium cabin make it the most practical compact SUV in India.")
                .keyFeatures("5-star Global NCAP safety,220mm ground clearance,Honda Sensing ADAS,10.25-inch touchscreen,458L boot space,Wireless charging,Sunroof,LED headlamps with DRL")
                .safetyFeatures("6 airbags,ABS with EBD,VSA (ESP),Honda Sensing: CMBS/LDW/RDM/ACC,Hill hold,360-degree camera,Tyre pressure monitoring,ISOFIX,Rear disc brakes")
                .comfortFeatures("Automatic climate control,Keyless entry & push start,Sunroof,Ventilated front seats (top),Tilt & telescopic steering,Rear AC vents,Wireless charging,Auto-dimming IRVM")
                .techFeatures("10.25-inch Honda Connect touchscreen,Android Auto & Apple CarPlay,Wireless charging,Bluetooth,USB Type-C,Digital instrument cluster,Honda Connect app,OTA updates")
                .build()
        );
    }

    // ═════════════════════════════════════════════════════════════════════════
    // TOYOTA
    // ═════════════════════════════════════════════════════════════════════════
    public static List<Vehicle> toyotaVehicles() {
        return List.of(

            Vehicle.builder()
                .make("Toyota").model("Innova Crysta").year(2024)
                .vehicleType("MUV").fuelType("Diesel")
                .price(2099000.0).seatingCapacity(8)
                .mileage(15.1).safetyRating(4)
                .horsepower(150).torqueNm(360).transmission("Automatic")
                .engineCC(2393).color("Super White")
                .market("India").popular(true)
                .loanInterestRate(9.0).minDownPaymentPct(20)
                .warrantyYears(3).bootSpaceLitres(300).groundClearanceMm(178)
                .imageUrl(FB_MUV).brandLogoUrl(LOGO_TOYOTA)
                .variantLevel("Mid").variantName("GX+")
                .baseVariantName("GX — ₹20.99 L").midVariantName("GX+ — ₹23.49 L").topVariantName("VX — ₹26.99 L")
                .basePrice(2099000.0).midPrice(2349000.0).topPrice(2699000.0)
                .bestPickScore(86).bestPickReason("India's most reliable 8-seater MPV. Toyota's legendary bulletproof diesel engine. Lowest maintenance cost in segment. Best resale value MPV.")
                .description("Toyota Innova Crysta is India's most trusted 8-seater MPV with 18+ years of excellence. The 2.4L diesel engine produces 150 hp and 360 Nm, delivering effortless performance with 15.1 km/l. With Toyota's legendary reliability, a premium cabin, and the lowest total cost of ownership in its segment, it remains the undisputed king of Indian MPVs.")
                .keyFeatures("Toyota legendary reliability,2.4L diesel 360 Nm torque,8-seater premium cabin,15.1 km/l mileage,Automatic transmission,LED headlamps,Cruise control,Rear entertainment screen")
                .safetyFeatures("7 airbags,ABS with EBD,VSC (ESP),Hill hold,Rear parking sensors,ISOFIX,Speed alert,Rear camera")
                .comfortFeatures("Automatic climate control,Captain seats 2nd row,Keyless entry & push start,Tilt & telescopic steering,Rear AC vents,Power-adjustable driver seat,Auto-dimming IRVM,Rear sunshade")
                .techFeatures("9-inch touchscreen,Android Auto & Apple CarPlay,Bluetooth,USB charging,Steering-mounted controls,Digital instrument cluster,Rear entertainment screen,Toyota Connect app")
                .build(),

            Vehicle.builder()
                .make("Toyota").model("Fortuner").year(2024)
                .vehicleType("SUV").fuelType("Diesel")
                .price(3499000.0).seatingCapacity(7)
                .mileage(14.02).safetyRating(4)
                .horsepower(204).torqueNm(500).transmission("Automatic")
                .engineCC(2755).color("Phantom Brown")
                .market("India").popular(true)
                .loanInterestRate(9.25).minDownPaymentPct(25)
                .warrantyYears(3).bootSpaceLitres(163).groundClearanceMm(221)
                .imageUrl(FB_SUV).brandLogoUrl(LOGO_TOYOTA)
                .variantLevel("Top").variantName("Legender 4x4")
                .baseVariantName("4x2 AT — ₹34.99 L").midVariantName("4x4 AT — ₹39.99 L").topVariantName("Legender 4x4 — ₹44.99 L")
                .basePrice(3499000.0).midPrice(3999000.0).topPrice(4499000.0)
                .bestPickScore(84).bestPickReason("India's ultimate status symbol SUV. 500 Nm torque + 4WD + Toyota reliability. Best premium SUV for highway and off-road. Highest resale value in segment.")
                .description("Toyota Fortuner is India's most aspirational SUV and the ultimate status symbol on Indian roads. The 2.8L diesel engine produces 204 hp and 500 Nm, with 4WD and terrain management for any surface. With a commanding 221mm ground clearance, premium leather interior, and Toyota's legendary reliability, it justifies every rupee of its price.")
                .keyFeatures("Toyota legendary reliability,2.8L diesel 500 Nm torque,4WD with terrain management,221mm ground clearance,Panoramic sunroof (Legender),JBL 11-speaker sound,LED headlamps,Cruise control")
                .safetyFeatures("7 airbags,ABS with EBD,VSC (ESP),Hill hold & descent,4WD terrain management,Tyre pressure monitoring,360-degree camera,Electronic parking brake,ISOFIX")
                .comfortFeatures("Dual-zone automatic climate control,Ventilated front seats,Panoramic sunroof (Legender),Captain seats 2nd row,Power-adjustable driver seat,Rear sunshade,3rd row AC vents,Auto-dimming IRVM")
                .techFeatures("9-inch touchscreen,JBL 11-speaker sound,Android Auto & Apple CarPlay,Wireless charging,Bluetooth,Digital instrument cluster,Toyota Connect app,OTA updates")
                .build(),

            Vehicle.builder()
                .make("Toyota").model("Urban Cruiser Hyryder").year(2024)
                .vehicleType("SUV").fuelType("Hybrid")
                .price(1999000.0).seatingCapacity(5)
                .mileage(27.97).safetyRating(5)
                .horsepower(115).torqueNm(141).transmission("Automatic")
                .engineCC(1490).color("Enticing Silver")
                .market("India").popular(false)
                .loanInterestRate(8.5).minDownPaymentPct(20)
                .warrantyYears(3).bootSpaceLitres(373).groundClearanceMm(200)
                .imageUrl(FB_SUV).brandLogoUrl(LOGO_TOYOTA)
                .variantLevel("Top").variantName("V Hybrid")
                .baseVariantName("E MT — ₹19.99 L").midVariantName("S Hybrid — ₹22.49 L").topVariantName("V Hybrid — ₹25.99 L")
                .basePrice(1999000.0).midPrice(2249000.0).topPrice(2599000.0)
                .description("Toyota Urban Cruiser Hyryder with Strong Hybrid delivers 27.97 km/l — the most fuel-efficient SUV in India. The self-charging hybrid system requires no external charging and delivers seamless EV-like performance in city traffic. With 5-star safety, a panoramic sunroof, and Toyota's legendary reliability, it is the smartest SUV purchase in India today.")
                .keyFeatures("27.97 km/l (most efficient SUV),Self-charging hybrid,5-star Global NCAP safety,Panoramic sunroof,200mm ground clearance,No range anxiety,EV mode in city,Toyota reliability")
                .safetyFeatures("6 airbags,ABS with EBD,VSC (ESP),Hill hold,360-degree camera,Tyre pressure monitoring,Electronic parking brake,ISOFIX,Rear disc brakes")
                .comfortFeatures("Automatic climate control,Keyless entry & push start,Panoramic sunroof,Ventilated front seats,Tilt & telescopic steering,Rear AC vents,Wireless charging,Auto-dimming IRVM")
                .techFeatures("9-inch touchscreen,Android Auto & Apple CarPlay,Wireless charging,Digital instrument cluster,Toyota Connect app,Bluetooth,USB Type-C,OTA updates")
                .build()
        );
    }

    // ═════════════════════════════════════════════════════════════════════════
    // KIA
    // ═════════════════════════════════════════════════════════════════════════
    public static List<Vehicle> kiaVehicles() {
        return List.of(

            Vehicle.builder()
                .make("Kia").model("Seltos").year(2024)
                .vehicleType("SUV").fuelType("Petrol")
                .price(1099000.0).seatingCapacity(5)
                .mileage(16.5).safetyRating(4)
                .horsepower(138).torqueNm(242).transmission("DCT")
                .engineCC(1353).color("Gravity Grey")
                .market("India").popular(true)
                .loanInterestRate(8.75).minDownPaymentPct(20)
                .warrantyYears(3).bootSpaceLitres(433).groundClearanceMm(190)
                .imageUrl(FB_SUV).brandLogoUrl(LOGO_KIA)
                .variantLevel("Mid").variantName("HTX+")
                .baseVariantName("EX — ₹10.99 L").midVariantName("HTX+ — ₹15.99 L").topVariantName("GTX+ — ₹20.99 L")
                .basePrice(1099000.0).midPrice(1599000.0).topPrice(2099000.0)
                .description("Kia Seltos is the most feature-loaded compact SUV in India. The 2024 Seltos features dual 10.25-inch screens, Bose 8-speaker sound, ADAS Level 2, a panoramic sunroof, and a punchy 1.4L turbo engine. With 433-litre boot space and Kia Connect 60+ features, it offers the best technology-to-price ratio in the segment.")
                .keyFeatures("Dual 10.25-inch screens,Bose 8-speaker sound,ADAS Level 2,Panoramic sunroof,1.4L turbo engine,Kia Connect 60+ features,433L boot space,Wireless charging")
                .safetyFeatures("6 airbags,ABS with EBD,ESP,ADAS: AEB/LDW/LKA/ACC/BSD,Hill hold,360-degree camera,Tyre pressure monitoring,Electronic parking brake,ISOFIX")
                .comfortFeatures("Dual-zone automatic climate control,Ventilated front seats,Panoramic sunroof,Ambient lighting,Power-adjustable driver seat,Rear AC vents,Wireless charging,Auto-dimming IRVM")
                .techFeatures("Dual 10.25-inch touchscreen + cluster,Bose 8-speaker sound,Kia Connect 60+ features,Android Auto & Apple CarPlay,Wireless charging,OTA updates,Alexa built-in,Digital key")
                .build(),

            Vehicle.builder()
                .make("Kia").model("Carens").year(2024)
                .vehicleType("MUV").fuelType("Diesel")
                .price(1099000.0).seatingCapacity(7)
                .mileage(21.0).safetyRating(3)
                .horsepower(115).torqueNm(250).transmission("Automatic")
                .engineCC(1493).color("Imperial Blue")
                .market("India").popular(false)
                .loanInterestRate(8.75).minDownPaymentPct(20)
                .warrantyYears(3).bootSpaceLitres(216).groundClearanceMm(195)
                .imageUrl(FB_MUV).brandLogoUrl(LOGO_KIA)
                .variantLevel("Mid").variantName("Prestige+")
                .baseVariantName("Premium — ₹10.99 L").midVariantName("Prestige+ — ₹14.99 L").topVariantName("Luxury+ — ₹18.99 L")
                .basePrice(1099000.0).midPrice(1499000.0).topPrice(1899000.0)
                .description("Kia Carens is a 7-seater family MPV that combines SUV styling with MPV practicality. The 1.5L diesel engine delivers 21 km/l with an automatic gearbox, making it the most fuel-efficient automatic 7-seater in India. With a panoramic sunroof, Bose sound, and Kia Connect, it offers premium features at a competitive price.")
                .keyFeatures("21 km/l diesel mileage,7-seater with panoramic sunroof,Bose 8-speaker sound,Kia Connect features,195mm ground clearance,Wireless charging,LED headlamps,Cruise control")
                .safetyFeatures("6 airbags,ABS with EBD,ESP,Hill hold,360-degree camera,Tyre pressure monitoring,ISOFIX,Rear parking sensors,Electronic parking brake")
                .comfortFeatures("Automatic climate control,Captain seats 2nd row,Keyless entry & push start,Panoramic sunroof,Tilt & telescopic steering,Rear AC vents,Wireless charging,Auto-dimming IRVM")
                .techFeatures("10.25-inch touchscreen,Bose 8-speaker sound,Kia Connect 40+ features,Android Auto & Apple CarPlay,Wireless charging,Bluetooth,USB Type-C,Digital instrument cluster")
                .build()
        );
    }

    // ═════════════════════════════════════════════════════════════════════════
    // MG MOTOR
    // ═════════════════════════════════════════════════════════════════════════
    public static List<Vehicle> mgVehicles() {
        return List.of(

            Vehicle.builder()
                .make("MG").model("Hector").year(2024)
                .vehicleType("SUV").fuelType("Petrol")
                .price(1499000.0).seatingCapacity(5)
                .mileage(14.16).safetyRating(4)
                .horsepower(143).torqueNm(250).transmission("CVT")
                .engineCC(1451).color("Starry Black")
                .market("India").popular(false)
                .loanInterestRate(9.0).minDownPaymentPct(20)
                .warrantyYears(5).bootSpaceLitres(587).groundClearanceMm(192)
                .imageUrl(FB_SUV).brandLogoUrl(LOGO_MG)
                .variantLevel("Mid").variantName("Sharp Pro")
                .baseVariantName("Select — ₹14.99 L").midVariantName("Sharp Pro — ₹18.99 L").topVariantName("Blackstorm — ₹22.99 L")
                .basePrice(1499000.0).midPrice(1899000.0).topPrice(2299000.0)
                .description("MG Hector is India's first internet car with a 14-inch portrait touchscreen, i-SMART AI assistant with 100+ voice commands, and a panoramic sunroof. The 587-litre boot is the largest in its class. With ADAS Level 2, Bose 6-speaker sound, and a 5-year warranty, the Hector offers the most technology per rupee in the mid-size SUV segment.")
                .keyFeatures("14-inch portrait touchscreen,i-SMART AI 100+ voice commands,587L boot space (class-best),Panoramic sunroof,ADAS Level 2,Bose 6-speaker sound,5-year warranty,Wireless charging")
                .safetyFeatures("6 airbags,ABS with EBD,ESP,ADAS: AEB/LDW/LKA/ACC,Hill hold,360-degree camera,Tyre pressure monitoring,Electronic parking brake,ISOFIX")
                .comfortFeatures("Automatic climate control,Keyless entry & push start,Panoramic sunroof,Ventilated front seats,Ambient lighting,Power-adjustable driver seat,Rear AC vents,Wireless charging")
                .techFeatures("14-inch portrait touchscreen,i-SMART AI with Alexa & Google,Bose 6-speaker sound,MG iSMART 60+ features,Android Auto & Apple CarPlay,Wireless charging,OTA updates,Digital key")
                .build(),

            Vehicle.builder()
                .make("MG").model("Windsor EV").year(2024)
                .vehicleType("SUV").fuelType("Electric")
                .price(1399000.0).seatingCapacity(5)
                .mileage(331.0).safetyRating(4)
                .horsepower(136).torqueNm(200).transmission("Automatic")
                .engineCC(0).color("Aurora Silver")
                .market("India").popular(true)
                .loanInterestRate(7.99).minDownPaymentPct(20)
                .warrantyYears(5).bootSpaceLitres(604).groundClearanceMm(168)
                .imageUrl(FB_EV).brandLogoUrl(LOGO_MG)
                .variantLevel("Mid").variantName("Excite Pro")
                .baseVariantName("Excite — ₹13.99 L").midVariantName("Excite Pro — ₹15.99 L").topVariantName("Essence — ₹17.99 L")
                .basePrice(1399000.0).midPrice(1599000.0).topPrice(1799000.0)
                .description("MG Windsor EV is India's best-selling electric car with a unique Battery-as-a-Service (BaaS) model that reduces upfront cost. With 331 km range, a 604-litre boot (largest in class), lounge-like reclining rear seats, and a 15.6-inch touchscreen, it redefines EV ownership. The 5-year warranty and MG's extensive service network make it the most practical EV in India.")
                .keyFeatures("331 km range,Battery-as-a-Service option,604L boot space (class-best),Reclining rear seats,15.6-inch touchscreen,V2L technology,5-year warranty,50 kW DC fast charging")
                .safetyFeatures("6 airbags,ABS with EBD,ESP,Hill hold,360-degree camera,Tyre pressure monitoring,Electronic parking brake,ISOFIX,IP67 battery protection")
                .comfortFeatures("Automatic climate control,Reclining rear seats,Keyless entry & push start,Panoramic sunroof,Ambient lighting,Power-adjustable driver seat,Rear AC vents,Wireless charging")
                .techFeatures("15.6-inch touchscreen,i-SMART AI assistant,MG iSMART 60+ features,Android Auto & Apple CarPlay,Wireless charging,OTA updates,V2L technology,Digital key")
                .build()
        );
    }

    // ═════════════════════════════════════════════════════════════════════════
    // CNG VEHICLES — Maruti WagonR, Hyundai Aura, Tata Tiago
    // ═════════════════════════════════════════════════════════════════════════
    public static List<Vehicle> cngVehicles() {
        return List.of(

            Vehicle.builder()
                .make("Maruti Suzuki").model("WagonR CNG").year(2024)
                .vehicleType("Hatchback").fuelType("CNG")
                .price(699000.0).seatingCapacity(5)
                .mileage(34.05).safetyRating(3)
                .horsepower(57).torqueNm(82).transmission("Manual")
                .engineCC(998).color("Silky Silver")
                .market("India").popular(true)
                .loanInterestRate(8.5).minDownPaymentPct(15)
                .warrantyYears(2).bootSpaceLitres(341).groundClearanceMm(170)
                .imageUrl(FB_HATCH).brandLogoUrl(LOGO_MARUTI)
                .variantLevel("Mid").variantName("VXi CNG")
                .baseVariantName("LXi CNG — ₹6.99 L").midVariantName("VXi CNG — ₹7.99 L").topVariantName("ZXi+ CNG — ₹9.49 L")
                .basePrice(699000.0).midPrice(799000.0).topPrice(949000.0)
                .bestPickScore(86).bestPickReason("India's #1 CNG car. 34.05 km/kg — lowest running cost at ₹1.8/km. Factory-fitted CNG. Best budget city commuter.")
                .description("Maruti WagonR CNG is India's best-selling CNG car with an incredible 34.05 km/kg mileage. The factory-fitted CNG kit ensures safety and warranty coverage. With a spacious cabin, 341-litre boot, and Maruti's unmatched service network, it delivers the lowest running cost of any car in India — ideal for high-mileage city commuters.")
                .keyFeatures("34.05 km/kg CNG mileage,Factory-fitted CNG kit,341L boot space,Maruti service network,SmartPlay Studio infotainment,Rear parking camera,Keyless entry,LED headlamps")
                .safetyFeatures("Dual airbags,ABS with EBD,Rear parking sensors,CNG safety cut-off valve,Speed alert system,ISOFIX child seat mounts")
                .comfortFeatures("Manual AC,Power windows,Keyless entry,Height-adjustable driver seat,Tilt steering,Rear defogger,Electrically adjustable ORVMs")
                .techFeatures("7-inch SmartPlay Studio touchscreen,Android Auto & Apple CarPlay,Bluetooth,USB charging,Steering-mounted controls,Reverse camera")
                .build(),

            Vehicle.builder()
                .make("Hyundai").model("Aura CNG").year(2024)
                .vehicleType("Sedan").fuelType("CNG")
                .price(899000.0).seatingCapacity(5)
                .mileage(28.4).safetyRating(3)
                .horsepower(69).torqueNm(95).transmission("Manual")
                .engineCC(1197).color("Typhoon Silver")
                .market("India").popular(false)
                .loanInterestRate(8.5).minDownPaymentPct(15)
                .warrantyYears(3).bootSpaceLitres(402).groundClearanceMm(165)
                .imageUrl(FB_SEDAN).brandLogoUrl(LOGO_HYUNDAI)
                .variantLevel("Mid").variantName("S CNG")
                .baseVariantName("E CNG — ₹8.99 L").midVariantName("S CNG — ₹9.99 L").topVariantName("SX CNG — ₹11.49 L")
                .basePrice(899000.0).midPrice(999000.0).topPrice(1149000.0)
                .bestPickScore(78).bestPickReason("Best CNG sedan in India. 28.4 km/kg + 402L boot. Lowest running cost sedan. Ideal for cab operators and budget-conscious families.")
                .description("Hyundai Aura CNG is the best CNG sedan in India, delivering 28.4 km/kg with a factory-fitted bi-fuel system. The 402-litre boot is the largest in the CNG sedan segment. With Hyundai's BlueLink connected car features, a 8-inch touchscreen, and a comfortable cabin, it is the top choice for cab operators and budget-conscious families.")
                .keyFeatures("28.4 km/kg CNG mileage,402L boot space,Factory-fitted CNG,8-inch touchscreen,BlueLink connected car,LED headlamps,Rear parking camera,Wireless charging")
                .safetyFeatures("Dual airbags,ABS with EBD,Rear parking sensors,CNG safety cut-off valve,Speed alert,ISOFIX,Hill hold control")
                .comfortFeatures("Manual AC,Power windows,Keyless entry,Height-adjustable driver seat,Tilt steering,Rear defogger,Electrically adjustable ORVMs")
                .techFeatures("8-inch touchscreen,Android Auto & Apple CarPlay,BlueLink connected car,Bluetooth,USB charging,Steering-mounted controls,Reverse camera")
                .build(),

            Vehicle.builder()
                .make("Tata").model("Tiago CNG").year(2024)
                .vehicleType("Hatchback").fuelType("CNG")
                .price(699000.0).seatingCapacity(5)
                .mileage(26.49).safetyRating(4)
                .horsepower(73).torqueNm(95).transmission("Manual")
                .engineCC(1199).color("Daytona Grey")
                .market("India").popular(false)
                .loanInterestRate(8.5).minDownPaymentPct(15)
                .warrantyYears(3).bootSpaceLitres(242).groundClearanceMm(168)
                .imageUrl(FB_HATCH).brandLogoUrl(LOGO_TATA)
                .variantLevel("Mid").variantName("XZ+ CNG")
                .baseVariantName("XE CNG — ₹6.99 L").midVariantName("XZ+ CNG — ₹8.49 L").topVariantName("XZ+ DT CNG — ₹9.49 L")
                .basePrice(699000.0).midPrice(849000.0).topPrice(949000.0)
                .bestPickScore(81).bestPickReason("Only 4-star safety CNG hatchback in India. 26.49 km/kg + Tata iRA connected car. Best safe CNG city car.")
                .description("Tata Tiago CNG is the safest CNG hatchback in India with a 4-star Global NCAP rating. The factory-fitted CNG delivers 26.49 km/kg, and Tata's iRA connected car technology adds 40+ smart features. With a sporty design, 7-inch touchscreen, and Tata's 3-year warranty, it is the best combination of safety and economy in the CNG segment.")
                .keyFeatures("4-star Global NCAP safety,26.49 km/kg CNG mileage,Factory-fitted CNG,Tata iRA connected car,7-inch touchscreen,LED DRL headlamps,Rear parking camera,Dual airbags")
                .safetyFeatures("4 airbags,ABS with EBD,Corner stability control,CNG safety cut-off valve,Rear parking sensors,ISOFIX,Speed alert system")
                .comfortFeatures("Manual AC,Power windows,Keyless entry,Height-adjustable driver seat,Tilt steering,Rear defogger,Electrically adjustable ORVMs")
                .techFeatures("7-inch touchscreen,Android Auto & Apple CarPlay,iRA connected car,Bluetooth,USB charging,Steering-mounted controls,Digital instrument cluster")
                .build()
        );
    }

    // ═════════════════════════════════════════════════════════════════════════
    // HYBRID VEHICLES — Honda City e:HEV, Maruti Grand Vitara
    // ═════════════════════════════════════════════════════════════════════════
    public static List<Vehicle> hybridVehicles() {
        return List.of(

            Vehicle.builder()
                .make("Honda").model("City e:HEV").year(2024)
                .vehicleType("Sedan").fuelType("Hybrid")
                .price(1999000.0).seatingCapacity(5)
                .mileage(26.5).safetyRating(4)
                .horsepower(126).torqueNm(253).transmission("Automatic")
                .engineCC(1498).color("Platinum White Pearl")
                .market("India").popular(false)
                .loanInterestRate(8.5).minDownPaymentPct(20)
                .warrantyYears(3).bootSpaceLitres(506).groundClearanceMm(165)
                .imageUrl(FB_SEDAN).brandLogoUrl(LOGO_HONDA)
                .variantLevel("Top").variantName("e:HEV ZX")
                .baseVariantName("e:HEV V — ₹19.99 L").midVariantName("e:HEV VX — ₹21.49 L").topVariantName("e:HEV ZX — ₹22.99 L")
                .basePrice(1999000.0).midPrice(2149000.0).topPrice(2299000.0)
                .bestPickScore(87).bestPickReason("Most fuel-efficient sedan in India at 26.5 km/l. Self-charging hybrid — no plug needed. Honda reliability + EV-like city driving. Best premium sedan value.")
                .description("Honda City e:HEV is India's most fuel-efficient sedan with 26.5 km/l from its self-charging strong hybrid system. The twin-motor hybrid delivers EV-like silent city driving without any charging infrastructure. With Honda Sensing ADAS, a 506-litre boot, and Honda's legendary reliability, it is the smartest premium sedan purchase in India.")
                .keyFeatures("26.5 km/l hybrid mileage,Self-charging — no plug needed,Honda Sensing ADAS,506L boot space,EV mode in city,Twin-motor hybrid,Wireless charging,Sunroof")
                .safetyFeatures("6 airbags,ABS with EBD,VSA (ESP),Honda Sensing: CMBS/LDW/RDM/ACC,Hill hold,Rear parking sensors,ISOFIX,Lane keeping assist")
                .comfortFeatures("Automatic climate control,Keyless entry & push start,Sunroof,Ventilated front seats,Tilt & telescopic steering,Rear AC vents,Wireless charging,Auto-dimming IRVM")
                .techFeatures("9-inch Honda Connect touchscreen,Android Auto & Apple CarPlay,Wireless charging,Digital instrument cluster,Honda Connect app,Bluetooth,USB Type-C,OTA updates")
                .build(),

            Vehicle.builder()
                .make("Maruti Suzuki").model("Grand Vitara Hybrid").year(2024)
                .vehicleType("SUV").fuelType("Hybrid")
                .price(1999000.0).seatingCapacity(5)
                .mileage(27.97).safetyRating(5)
                .horsepower(115).torqueNm(141).transmission("Automatic")
                .engineCC(1490).color("Nexa Blue")
                .market("India").popular(true)
                .loanInterestRate(8.5).minDownPaymentPct(20)
                .warrantyYears(3).bootSpaceLitres(373).groundClearanceMm(200)
                .imageUrl(FB_SUV).brandLogoUrl(LOGO_MARUTI)
                .variantLevel("Top").variantName("Alpha+ Hybrid")
                .baseVariantName("Sigma — ₹19.99 L").midVariantName("Zeta+ — ₹22.49 L").topVariantName("Alpha+ Hybrid — ₹26.99 L")
                .basePrice(1999000.0).midPrice(2249000.0).topPrice(2699000.0)
                .bestPickScore(89).bestPickReason("27.97 km/l — most fuel-efficient SUV in India. 5-star safety + self-charging hybrid. No range anxiety. Best hybrid SUV value under ₹27L.")
                .description("Maruti Grand Vitara Strong Hybrid delivers 27.97 km/l — the highest fuel efficiency of any SUV in India. The self-charging Toyota-sourced hybrid system requires no external charging and provides seamless EV mode in city traffic. With 5-star Global NCAP safety, a panoramic sunroof, and Suzuki Connect, it is the most intelligent SUV purchase in India.")
                .keyFeatures("27.97 km/l (most efficient SUV),Self-charging strong hybrid,5-star Global NCAP safety,Panoramic sunroof,200mm ground clearance,Suzuki Connect 40+ features,Wireless charging,HUD display")
                .safetyFeatures("6 airbags,ABS with EBD,ESP,Hill hold & descent,360-degree camera,Tyre pressure monitoring,Electronic parking brake,ISOFIX,Rear disc brakes")
                .comfortFeatures("Automatic climate control,Keyless entry & push start,Panoramic sunroof,Ventilated front seats,Tilt & telescopic steering,Rear AC vents,Wireless charging,Auto-dimming IRVM")
                .techFeatures("9-inch SmartPlay Pro+ touchscreen,HUD display,Android Auto & Apple CarPlay,Suzuki Connect,OTA updates,USB Type-C,Wireless charging,Digital instrument cluster")
                .build()
        );
    }

    // ═════════════════════════════════════════════════════════════════════════
    // ELECTRIC VEHICLES — Hyundai Ioniq 5, BYD Atto 3, MG ZS EV
    // ═════════════════════════════════════════════════════════════════════════

    private static final String LOGO_HYUNDAI_EV = "https://upload.wikimedia.org/wikipedia/commons/thumb/0/0f/Hyundai_Motor_Company_logo.svg/200px-Hyundai_Motor_Company_logo.svg.png";
    private static final String LOGO_BYD        = "https://upload.wikimedia.org/wikipedia/commons/thumb/9/9e/BYD_Auto_logo.svg/200px-BYD_Auto_logo.svg.png";

    public static List<Vehicle> premiumEvVehicles() {
        return List.of(

            Vehicle.builder()
                .make("Hyundai").model("Ioniq 5").year(2024)
                .vehicleType("SUV").fuelType("Electric")
                .price(4599000.0).seatingCapacity(5)
                .mileage(631.0).safetyRating(5)
                .horsepower(217).torqueNm(350).transmission("Automatic")
                .engineCC(0).color("Gravity Gold Matte")
                .market("India").popular(false)
                .loanInterestRate(7.99).minDownPaymentPct(20)
                .warrantyYears(3).bootSpaceLitres(527).groundClearanceMm(160)
                .imageUrl(FB_EV).brandLogoUrl(LOGO_HYUNDAI_EV)
                .variantLevel("Top").variantName("AWD")
                .baseVariantName("RWD — ₹45.99 L").midVariantName("AWD — ₹52.99 L").topVariantName("AWD Bespoke — ₹59.99 L")
                .basePrice(4599000.0).midPrice(5299000.0).topPrice(5999000.0)
                .bestPickScore(88).bestPickReason("Best premium EV in India. 631 km range + 800V ultra-fast charging (10-80% in 18 min). V2L + V2G. Global Car of the Year 2022.")
                .description("Hyundai Ioniq 5 is India's most advanced premium electric SUV, winner of the World Car of the Year 2022. With 631 km range, 800V ultra-fast charging (10-80% in just 18 minutes), and Vehicle-to-Load/Grid technology, it is years ahead of the competition. The futuristic interior with a flat floor, reclining seats, and 12-inch dual screens redefines EV luxury.")
                .keyFeatures("631 km certified range,800V ultra-fast charging (18 min 10-80%),V2L and V2G technology,World Car of the Year 2022,217 hp AWD,Pixel LED headlamps,Augmented reality HUD,Solar roof option")
                .safetyFeatures("7 airbags,ABS with EBD,ESP,ADAS Level 2: AEB/LDW/LKA/ACC/BSD,Hill hold,360-degree camera,Tyre pressure monitoring,Electronic parking brake,ISOFIX")
                .comfortFeatures("Dual-zone automatic climate control,Reclining front seats,Flat floor design,Panoramic sunroof,Ambient lighting,Power-adjustable seats,Rear AC vents,Wireless charging")
                .techFeatures("Dual 12-inch screens,Augmented reality HUD,Bose 8-speaker sound,BlueLink 60+ features,Android Auto & Apple CarPlay,Wireless charging,OTA updates,Digital key,V2L/V2G")
                .build(),

            Vehicle.builder()
                .make("BYD").model("Atto 3").year(2024)
                .vehicleType("SUV").fuelType("Electric")
                .price(2499000.0).seatingCapacity(5)
                .mileage(521.0).safetyRating(5)
                .horsepower(204).torqueNm(310).transmission("Automatic")
                .engineCC(0).color("Boulder Grey")
                .market("India").popular(false)
                .loanInterestRate(7.99).minDownPaymentPct(20)
                .warrantyYears(6).bootSpaceLitres(440).groundClearanceMm(175)
                .imageUrl(FB_EV).brandLogoUrl(LOGO_BYD)
                .variantLevel("Top").variantName("Extended Range")
                .baseVariantName("Standard — ₹24.99 L").midVariantName("Extended — ₹27.99 L").topVariantName("Extended Premium — ₹29.99 L")
                .basePrice(2499000.0).midPrice(2799000.0).topPrice(2999000.0)
                .bestPickScore(85).bestPickReason("521 km range + 6-year battery warranty + 5-star safety. BYD Blade Battery — safest EV battery. Best value premium EV under ₹30L.")
                .description("BYD Atto 3 features the revolutionary Blade Battery technology — the safest EV battery in the world that passes the nail penetration test without fire. With 521 km range, a 6-year battery warranty, 5-star ANCAP safety, and a unique guitar-string interior design, it offers premium EV ownership at a competitive price. BYD is the world's largest EV manufacturer.")
                .keyFeatures("521 km range,BYD Blade Battery (safest),6-year battery warranty,5-star ANCAP safety,204 hp motor,440L boot space,12.8-inch rotating touchscreen,V2L technology")
                .safetyFeatures("7 airbags,ABS with EBD,ESP,ADAS: AEB/LDW/LKA/ACC,Hill hold,360-degree camera,Tyre pressure monitoring,Electronic parking brake,ISOFIX,Blade Battery fire-safe")
                .comfortFeatures("Automatic climate control,Keyless entry & push start,Panoramic sunroof,Ventilated front seats,Ambient lighting,Power-adjustable driver seat,Rear AC vents,Wireless charging")
                .techFeatures("12.8-inch rotating touchscreen,10.25-inch digital cluster,Dirac sound system,Android Auto & Apple CarPlay,Wireless charging,OTA updates,V2L technology,BYD DiLink app")
                .build(),

            Vehicle.builder()
                .make("MG").model("ZS EV").year(2024)
                .vehicleType("SUV").fuelType("Electric")
                .price(1899000.0).seatingCapacity(5)
                .mileage(461.0).safetyRating(4)
                .horsepower(176).torqueNm(280).transmission("Automatic")
                .engineCC(0).color("Candy White")
                .market("India").popular(false)
                .loanInterestRate(7.99).minDownPaymentPct(20)
                .warrantyYears(5).bootSpaceLitres(448).groundClearanceMm(177)
                .imageUrl(FB_EV).brandLogoUrl(LOGO_MG)
                .variantLevel("Mid").variantName("Excite Pro")
                .baseVariantName("Excite — ₹18.99 L").midVariantName("Excite Pro — ₹21.99 L").topVariantName("Exclusive — ₹24.99 L")
                .basePrice(1899000.0).midPrice(2199000.0).topPrice(2499000.0)
                .bestPickScore(83).bestPickReason("461 km range + 5-year warranty + 50 kW DC fast charging. Best mid-range EV SUV. MG's extensive service network. Good value at ₹19-25L.")
                .description("MG ZS EV is a practical electric SUV with 461 km range and a 5-year warranty. The 50 kW DC fast charger takes it from 0-80% in 60 minutes. With a 14-inch touchscreen, i-SMART AI assistant, and MG's growing service network, it offers a balanced EV ownership experience. The 448-litre boot and comfortable cabin make it a practical family EV.")
                .keyFeatures("461 km range,50 kW DC fast charging,5-year warranty,14-inch touchscreen,i-SMART AI assistant,448L boot space,V2L technology,MG service network")
                .safetyFeatures("6 airbags,ABS with EBD,ESP,ADAS: AEB/LDW/LKA,Hill hold,360-degree camera,Tyre pressure monitoring,Electronic parking brake,ISOFIX,IP67 battery")
                .comfortFeatures("Automatic climate control,Keyless entry & push start,Panoramic sunroof,Ventilated front seats,Ambient lighting,Power-adjustable driver seat,Rear AC vents,Wireless charging")
                .techFeatures("14-inch touchscreen,i-SMART AI with Alexa,MG iSMART 60+ features,Android Auto & Apple CarPlay,Wireless charging,OTA updates,V2L technology,Digital key")
                .build()
        );
    }

    // ═════════════════════════════════════════════════════════════════════════
    // SEDANS — Skoda Slavia, VW Virtus, Honda Amaze
    // ═════════════════════════════════════════════════════════════════════════

    private static final String LOGO_SKODA = "https://upload.wikimedia.org/wikipedia/commons/thumb/9/9b/Skoda_2016_logo.svg/200px-Skoda_2016_logo.svg.png";
    private static final String LOGO_VW    = "https://upload.wikimedia.org/wikipedia/commons/thumb/6/6d/Volkswagen_logo_2019.svg/200px-Volkswagen_logo_2019.svg.png";

    public static List<Vehicle> sedanVehicles() {
        return List.of(

            Vehicle.builder()
                .make("Skoda").model("Slavia").year(2024)
                .vehicleType("Sedan").fuelType("Petrol")
                .price(1099000.0).seatingCapacity(5)
                .mileage(19.47).safetyRating(5)
                .horsepower(115).torqueNm(178).transmission("Automatic")
                .engineCC(999).color("Candy White")
                .market("India").popular(true)
                .loanInterestRate(8.75).minDownPaymentPct(20)
                .warrantyYears(4).bootSpaceLitres(521).groundClearanceMm(179)
                .imageUrl(FB_SEDAN).brandLogoUrl(LOGO_SKODA)
                .variantLevel("Mid").variantName("Style AT")
                .baseVariantName("Active — ₹10.99 L").midVariantName("Ambition — ₹14.99 L").topVariantName("Style AT — ₹18.99 L")
                .basePrice(1099000.0).midPrice(1499000.0).topPrice(1899000.0)
                .bestPickScore(90).bestPickReason("5-star safety + 521L boot (class-best) + 4-year warranty. European build quality at Indian price. Best premium sedan under ₹19L.")
                .description("Skoda Slavia is a 5-star Global NCAP safety rated sedan built on the MQB-A0-IN platform — the same platform as European Skodas. With a 521-litre boot (class-best), a 1.0L TSI turbo engine, 6 airbags, and a 4-year warranty, it offers European build quality and safety at an Indian price. The sunroof, ventilated seats, and wireless charging add premium appeal.")
                .keyFeatures("5-star Global NCAP safety,521L boot space (class-best),European MQB-A0-IN platform,4-year warranty,1.0L TSI turbo,Sunroof,Ventilated seats,Wireless charging")
                .safetyFeatures("6 airbags,ABS with EBD,ESP,Hill hold,Rear parking sensors,ISOFIX,Tyre pressure monitoring,Multi-collision braking,Lane departure warning")
                .comfortFeatures("Automatic climate control,Keyless entry & push start,Sunroof,Ventilated front seats,Tilt & telescopic steering,Rear AC vents,Wireless charging,Auto-dimming IRVM")
                .techFeatures("10-inch touchscreen,Android Auto & Apple CarPlay,Wireless charging,Digital instrument cluster,Bluetooth,USB Type-C,Steering-mounted controls,OTA updates")
                .build(),

            Vehicle.builder()
                .make("Volkswagen").model("Virtus").year(2024)
                .vehicleType("Sedan").fuelType("Petrol")
                .price(1199000.0).seatingCapacity(5)
                .mileage(19.89).safetyRating(5)
                .horsepower(128).torqueNm(200).transmission("DCT")
                .engineCC(1498).color("Reflex Silver")
                .market("India").popular(false)
                .loanInterestRate(8.75).minDownPaymentPct(20)
                .warrantyYears(4).bootSpaceLitres(521).groundClearanceMm(179)
                .imageUrl(FB_SEDAN).brandLogoUrl(LOGO_VW)
                .variantLevel("Top").variantName("GT Plus Sport")
                .baseVariantName("Comfortline — ₹11.99 L").midVariantName("Highline — ₹15.49 L").topVariantName("GT Plus Sport — ₹19.99 L")
                .basePrice(1199000.0).midPrice(1549000.0).topPrice(1999000.0)
                .bestPickScore(88).bestPickReason("5-star safety + 1.5L TSI 128 hp + 7-speed DSG. Most powerful sedan under ₹20L. European performance + safety. Best driver's sedan in India.")
                .description("Volkswagen Virtus GT is the most powerful sedan in its class with a 1.5L TSI engine producing 128 hp and 200 Nm, paired with a 7-speed DSG. With 5-star Global NCAP safety, a 521-litre boot, and European build quality, it is the best driver's sedan in India. The GT Sport variant adds a sporty body kit, 17-inch alloys, and a performance-tuned suspension.")
                .keyFeatures("5-star Global NCAP safety,1.5L TSI 128 hp engine,7-speed DSG gearbox,521L boot space,European build quality,4-year warranty,Sunroof,Wireless charging")
                .safetyFeatures("6 airbags,ABS with EBD,ESP,Hill hold,Rear parking sensors,ISOFIX,Tyre pressure monitoring,Multi-collision braking,Lane departure warning")
                .comfortFeatures("Automatic climate control,Keyless entry & push start,Sunroof,Ventilated front seats,Tilt & telescopic steering,Rear AC vents,Wireless charging,Auto-dimming IRVM")
                .techFeatures("10-inch touchscreen,Android Auto & Apple CarPlay,Wireless charging,Digital instrument cluster,Bluetooth,USB Type-C,Steering-mounted controls,OTA updates")
                .build(),

            Vehicle.builder()
                .make("Honda").model("Amaze").year(2024)
                .vehicleType("Sedan").fuelType("Petrol")
                .price(799000.0).seatingCapacity(5)
                .mileage(18.6).safetyRating(4)
                .horsepower(90).torqueNm(110).transmission("CVT")
                .engineCC(1199).color("Meteoroid Grey Metallic")
                .market("India").popular(true)
                .loanInterestRate(8.5).minDownPaymentPct(15)
                .warrantyYears(3).bootSpaceLitres(420).groundClearanceMm(165)
                .imageUrl(FB_SEDAN).brandLogoUrl(LOGO_HONDA)
                .variantLevel("Mid").variantName("V CVT")
                .baseVariantName("E MT — ₹7.99 L").midVariantName("V CVT — ₹10.49 L").topVariantName("ZX CVT — ₹12.49 L")
                .basePrice(799000.0).midPrice(1049000.0).topPrice(1249000.0)
                .bestPickScore(82).bestPickReason("Most affordable Honda sedan. 18.6 km/l + CVT + 420L boot. Honda reliability at entry-sedan price. Best first sedan for young professionals.")
                .description("Honda Amaze is the most affordable Honda sedan in India, offering the brand's legendary reliability at an entry-level price. The 1.2L i-VTEC engine with CVT delivers 18.6 km/l and smooth city performance. With a 420-litre boot, 8-inch touchscreen, and Honda's 3-year warranty, it is the ideal first sedan for young professionals and small families.")
                .keyFeatures("Honda reliability,18.6 km/l mileage,CVT gearbox,420L boot space,8-inch touchscreen,LED headlamps,Rear parking camera,Wireless charging")
                .safetyFeatures("Dual/4 airbags (variant-wise),ABS with EBD,Hill hold,Rear parking sensors,ISOFIX,Speed alert,Vehicle stability assist")
                .comfortFeatures("Automatic climate control,Keyless entry & push start,Tilt & telescopic steering,Rear AC vents,Auto-dimming IRVM,Electrically adjustable ORVMs,Rear defogger")
                .techFeatures("8-inch Honda Connect touchscreen,Android Auto & Apple CarPlay,Bluetooth,USB charging,Steering-mounted controls,Digital instrument cluster,Honda Connect app")
                .build()
        );
    }

    // ═════════════════════════════════════════════════════════════════════════
    // COUPE / SPORTS — Hyundai Elantra, Skoda Octavia
    // ═════════════════════════════════════════════════════════════════════════
    public static List<Vehicle> coupeVehicles() {
        return List.of(

            Vehicle.builder()
                .make("Hyundai").model("Elantra").year(2024)
                .vehicleType("Sedan").fuelType("Petrol")
                .price(2099000.0).seatingCapacity(5)
                .mileage(16.1).safetyRating(4)
                .horsepower(159).torqueNm(192).transmission("DCT")
                .engineCC(1598).color("Phantom Black")
                .market("India").popular(false)
                .loanInterestRate(9.0).minDownPaymentPct(20)
                .warrantyYears(3).bootSpaceLitres(480).groundClearanceMm(140)
                .imageUrl(FB_SEDAN).brandLogoUrl(LOGO_HYUNDAI)
                .variantLevel("Top").variantName("SX(O) DCT")
                .baseVariantName("S — ₹20.99 L").midVariantName("SX — ₹22.49 L").topVariantName("SX(O) DCT — ₹24.99 L")
                .basePrice(2099000.0).midPrice(2249000.0).topPrice(2499000.0)
                .bestPickScore(80).bestPickReason("Most stylish sedan in India. Parametric jewel grille + 159 hp + Bose sound. Best sporty sedan under ₹25L. Turns heads everywhere.")
                .description("Hyundai Elantra is the most stylish sedan in India with its award-winning parametric jewel grille design. The 1.6L turbo engine produces 159 hp and 192 Nm, paired with a 7-speed DCT for sporty performance. With a Bose 8-speaker sound system, 10.25-inch touchscreen, ventilated seats, and BlueLink connected car, it is the premium choice for style-conscious buyers.")
                .keyFeatures("Parametric jewel grille design,1.6L turbo 159 hp,7-speed DCT,Bose 8-speaker sound,10.25-inch touchscreen,Ventilated seats,BlueLink connected car,Wireless charging")
                .safetyFeatures("6 airbags,ABS with EBD,ESP,Hill hold,Rear parking sensors,ISOFIX,Tyre pressure monitoring,Lane departure warning,Blind spot monitor")
                .comfortFeatures("Dual-zone automatic climate control,Ventilated & heated front seats,Keyless entry & push start,Tilt & telescopic steering,Rear AC vents,Wireless charging,Auto-dimming IRVM,Ambient lighting")
                .techFeatures("10.25-inch touchscreen,10.25-inch digital cluster,Bose 8-speaker sound,BlueLink 60+ features,Android Auto & Apple CarPlay,Wireless charging,OTA updates,Digital key")
                .build(),

            Vehicle.builder()
                .make("Skoda").model("Octavia").year(2024)
                .vehicleType("Sedan").fuelType("Petrol")
                .price(2699000.0).seatingCapacity(5)
                .mileage(16.36).safetyRating(5)
                .horsepower(190).torqueNm(320).transmission("DCT")
                .engineCC(1984).color("Moon White")
                .market("India").popular(false)
                .loanInterestRate(9.0).minDownPaymentPct(20)
                .warrantyYears(4).bootSpaceLitres(600).groundClearanceMm(155)
                .imageUrl(FB_SEDAN).brandLogoUrl(LOGO_SKODA)
                .variantLevel("Top").variantName("Style Plus")
                .baseVariantName("Ambition — ₹26.99 L").midVariantName("Style — ₹29.99 L").topVariantName("Style Plus — ₹32.99 L")
                .basePrice(2699000.0).midPrice(2999000.0).topPrice(3299000.0)
                .bestPickScore(86).bestPickReason("Best executive sedan under ₹33L. 190 hp + 600L boot (class-best) + 5-star safety. European performance + practicality. Beats German rivals costing ₹20L more.")
                .description("Skoda Octavia is the best executive sedan in India, offering European performance and practicality at a competitive price. The 2.0L TSI engine produces 190 hp and 320 Nm, with a 7-speed DSG for effortless performance. The 600-litre boot is the largest in its class. With 5-star safety, a Canton sound system, and a 4-year warranty, it beats German rivals costing ₹20L more.")
                .keyFeatures("5-star safety,2.0L TSI 190 hp,600L boot space (class-best),7-speed DSG,Canton 12-speaker sound,4-year warranty,Panoramic sunroof,Virtual cockpit")
                .safetyFeatures("8 airbags,ABS with EBD,ESP,Hill hold,Rear parking sensors,ISOFIX,Tyre pressure monitoring,Multi-collision braking,Lane assist,Blind spot detection")
                .comfortFeatures("Dual-zone automatic climate control,Ventilated front seats,Panoramic sunroof,Keyless entry & push start,Tilt & telescopic steering,Rear AC vents,Wireless charging,Ambient lighting")
                .techFeatures("10-inch touchscreen,Virtual cockpit digital cluster,Canton 12-speaker sound,Android Auto & Apple CarPlay,Wireless charging,OTA updates,Bluetooth,USB Type-C")
                .build()
        );
    }

    // ═════════════════════════════════════════════════════════════════════════
    // VAN / CARGO — Maruti Eeco, Toyota Hiace
    // ═════════════════════════════════════════════════════════════════════════

    private static final String LOGO_TOYOTA_VAN = "https://upload.wikimedia.org/wikipedia/commons/thumb/9/9d/Toyota_carlogo.svg/200px-Toyota_carlogo.svg.png";

    public static List<Vehicle> vanVehicles() {
        return List.of(

            Vehicle.builder()
                .make("Maruti Suzuki").model("Eeco").year(2024)
                .vehicleType("Van").fuelType("CNG")
                .price(599000.0).seatingCapacity(7)
                .mileage(20.88).safetyRating(2)
                .horsepower(73).torqueNm(98).transmission("Manual")
                .engineCC(1196).color("Pearl Arctic White")
                .market("India").popular(false)
                .loanInterestRate(8.5).minDownPaymentPct(15)
                .warrantyYears(2).bootSpaceLitres(0).groundClearanceMm(170)
                .imageUrl(FB_MUV).brandLogoUrl(LOGO_MARUTI)
                .variantLevel("Base").variantName("CNG 7-Seater")
                .baseVariantName("5-Seater CNG — ₹5.99 L").midVariantName("7-Seater CNG — ₹6.49 L").topVariantName("7-Seater AC CNG — ₹6.99 L")
                .basePrice(599000.0).midPrice(649000.0).topPrice(699000.0)
                .bestPickScore(70).bestPickReason("Most affordable 7-seater in India at ₹5.99L. CNG running cost ₹1.5/km. Best budget family van and commercial vehicle.")
                .description("Maruti Eeco is India's most affordable 7-seater van and the go-to choice for budget-conscious families and small businesses. The factory-fitted CNG delivers 20.88 km/kg, making it the cheapest vehicle to run in India. With a flat floor, sliding rear door, and Maruti's unmatched service network, it is the most practical budget vehicle in India.")
                .keyFeatures("Most affordable 7-seater,20.88 km/kg CNG mileage,Sliding rear door,Flat floor design,Factory-fitted CNG,Maruti service network,AC variant available,Cargo variant available")
                .safetyFeatures("Dual airbags,ABS with EBD,CNG safety cut-off valve,Speed alert system,Rear parking sensors")
                .comfortFeatures("Manual AC (top variant),Power windows,Sliding rear door,Flat floor,7-seater configuration,Rear defogger")
                .techFeatures("Basic audio system,Bluetooth connectivity,USB charging,Steering-mounted controls")
                .build(),

            Vehicle.builder()
                .make("Toyota").model("Hiace").year(2024)
                .vehicleType("Van").fuelType("Diesel")
                .price(5499000.0).seatingCapacity(14)
                .mileage(12.5).safetyRating(4)
                .horsepower(150).torqueNm(300).transmission("Automatic")
                .engineCC(2755).color("Super White")
                .market("India").popular(false)
                .loanInterestRate(9.5).minDownPaymentPct(25)
                .warrantyYears(3).bootSpaceLitres(0).groundClearanceMm(185)
                .imageUrl(FB_MUV).brandLogoUrl(LOGO_TOYOTA_VAN)
                .variantLevel("Top").variantName("High Roof GL")
                .baseVariantName("Standard — ₹54.99 L").midVariantName("High Roof — ₹57.99 L").topVariantName("High Roof GL — ₹62.99 L")
                .basePrice(5499000.0).midPrice(5799000.0).topPrice(6299000.0)
                .bestPickScore(79).bestPickReason("India's most reliable premium van. 14-seater + Toyota legendary reliability. Best for hotel transfers, corporate fleets, and large family travel.")
                .description("Toyota Hiace is India's most reliable premium van, trusted by hotels, corporates, and large families for decades. The 2.8L diesel engine delivers effortless performance with Toyota's legendary reliability and lowest maintenance costs. With 14-seater capacity, individual reclining seats, dual AC, and a high roof variant, it is the gold standard for premium passenger transport.")
                .keyFeatures("14-seater capacity,Toyota legendary reliability,Dual AC zones,Individual reclining seats,High roof variant,2.8L diesel engine,Automatic transmission,Lowest maintenance cost")
                .safetyFeatures("Dual airbags,ABS with EBD,VSC (ESP),Hill hold,Rear parking sensors,ISOFIX,Speed alert,Rear camera")
                .comfortFeatures("Dual-zone AC,Individual reclining seats,High roof headroom,Sliding side doors,Rear entertainment,Power windows,Keyless entry,Reading lights")
                .techFeatures("9-inch touchscreen,Android Auto & Apple CarPlay,Bluetooth,USB charging,Rear entertainment screen,Digital instrument cluster,Toyota Connect app")
                .build()
        );
    }

    // ═════════════════════════════════════════════════════════════════════════
    // PICKUP TRUCK — Tata Intra V30, Mahindra Bolero Pik-Up
    // ═════════════════════════════════════════════════════════════════════════

    private static final String LOGO_MAHINDRA_TRUCK = "https://upload.wikimedia.org/wikipedia/commons/thumb/4/4b/Mahindra_Rise_Logo.svg/200px-Mahindra_Rise_Logo.svg.png";

    public static List<Vehicle> truckVehicles() {
        return List.of(

            Vehicle.builder()
                .make("Tata").model("Intra V30").year(2024)
                .vehicleType("Truck").fuelType("Diesel")
                .price(899000.0).seatingCapacity(2)
                .mileage(19.5).safetyRating(3)
                .horsepower(70).torqueNm(140).transmission("Manual")
                .engineCC(1396).color("Tata White")
                .market("India").popular(false)
                .loanInterestRate(9.5).minDownPaymentPct(25)
                .warrantyYears(2).bootSpaceLitres(0).groundClearanceMm(210)
                .imageUrl(FB_SUV).brandLogoUrl(LOGO_TATA)
                .variantLevel("Mid").variantName("V30 Plus")
                .baseVariantName("V20 — ₹8.99 L").midVariantName("V30 — ₹9.99 L").topVariantName("V30 Plus — ₹10.99 L")
                .basePrice(899000.0).midPrice(999000.0).topPrice(1099000.0)
                .bestPickScore(75).bestPickReason("Best compact pickup truck for small businesses. 1-tonne payload + 19.5 km/l diesel. Lowest cost of ownership in mini-truck segment.")
                .description("Tata Intra V30 is India's best compact pickup truck for small businesses and last-mile delivery. With a 1-tonne payload capacity, 210mm ground clearance, and 19.5 km/l diesel efficiency, it offers the lowest cost of ownership in the mini-truck segment. The comfortable cabin with AC, power steering, and a touchscreen makes it the most driver-friendly commercial vehicle.")
                .keyFeatures("1-tonne payload capacity,210mm ground clearance,19.5 km/l diesel mileage,Power steering,AC cabin,Touchscreen infotainment,Tata service network,Low maintenance cost")
                .safetyFeatures("Dual airbags,ABS with EBD,Rear parking sensors,Speed alert system,Hill hold control")
                .comfortFeatures("Manual AC,Power steering,Power windows,Tilt steering,Comfortable bench seat,Rear defogger")
                .techFeatures("7-inch touchscreen,Android Auto & Apple CarPlay,Bluetooth,USB charging,Reverse camera,Digital instrument cluster")
                .build(),

            Vehicle.builder()
                .make("Mahindra").model("Bolero Pik-Up").year(2024)
                .vehicleType("Truck").fuelType("Diesel")
                .price(1099000.0).seatingCapacity(2)
                .mileage(16.5).safetyRating(3)
                .horsepower(75).torqueNm(200).transmission("Manual")
                .engineCC(2523).color("Diamond White")
                .market("India").popular(false)
                .loanInterestRate(9.5).minDownPaymentPct(25)
                .warrantyYears(2).bootSpaceLitres(0).groundClearanceMm(220)
                .imageUrl(FB_SUV).brandLogoUrl(LOGO_MAHINDRA_TRUCK)
                .variantLevel("Mid").variantName("1.7T Plus")
                .baseVariantName("1.2T — ₹10.99 L").midVariantName("1.7T — ₹11.99 L").topVariantName("1.7T Plus — ₹12.99 L")
                .basePrice(1099000.0).midPrice(1199000.0).topPrice(1299000.0)
                .bestPickScore(74).bestPickReason("India's most trusted pickup truck. 1.7-tonne payload + 220mm ground clearance + Mahindra reliability. Best for agriculture and construction.")
                .description("Mahindra Bolero Pik-Up is India's most trusted pickup truck, the backbone of Indian agriculture and construction. With a 1.7-tonne payload, 220mm ground clearance, and Mahindra's legendary mHawk diesel engine, it handles the toughest jobs. The comfortable cabin with AC and power steering makes long working days manageable. Mahindra's extensive rural service network ensures minimal downtime.")
                .keyFeatures("1.7-tonne payload capacity,220mm ground clearance,Mahindra mHawk diesel,Power steering,AC cabin,Mahindra rural service network,4WD option,Low maintenance cost")
                .safetyFeatures("Dual airbags,ABS with EBD,Rear parking sensors,Speed alert system,Hill hold control")
                .comfortFeatures("Manual AC,Power steering,Power windows,Tilt steering,Comfortable bench seat,Rear defogger")
                .techFeatures("Basic audio system,Bluetooth connectivity,USB charging,Reverse camera,Digital instrument cluster")
                .build()
        );
    }
}
