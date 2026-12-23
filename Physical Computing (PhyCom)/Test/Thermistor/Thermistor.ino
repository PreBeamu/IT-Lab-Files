// Pin definition
const int THERMISTOR_PIN = A0;

// Thermistor & Circuit Parameters
const float SERIES_RESISTOR = 10000.0;    // 10k ohm fixed resistor
const float THERMISTOR_NOMINAL = 10000.0; // 10k ohm resistance at 25°C
const float TEMPERATURE_NOMINAL = 25.0;   // Nominal temperature (25°C)
const float B_COEFFICIENT = 3950.0;       // Beta coefficient (commonly 3950)
const int ADC_RESOLUTION = 1023;          // 10-bit ADC (1023 for Uno/Nano, 4095 for ESP32/Uno R4)

void setup() {
  Serial.begin(9600);
}

void loop() {
  // Read analog value
  int adcValue = analogRead(THERMISTOR_PIN);

  // Convert the ADC reading to thermistor resistance
  // Circuit: 5V -> Fixed Resistor -> A0 -> Thermistor -> GND
  float resistance = SERIES_RESISTOR / ((float)ADC_RESOLUTION / adcValue - 1.0);

  // Calculate temperature using the Beta parameter equation
  float steinhart;
  steinhart = resistance / THERMISTOR_NOMINAL;     // (R/Ro)
  steinhart = log(steinhart);                      // ln(R/Ro)
  steinhart /= B_COEFFICIENT;                      // 1/B * ln(R/Ro)
  steinhart += 1.0 / (TEMPERATURE_NOMINAL + 273.15); // + (1/To)
  steinhart = 1.0 / steinhart;                     // Invert to get Kelvin
  
  float temperatureC = steinhart - 273.15;         // Convert Kelvin to Celsius

  // Print results
  Serial.print("Raw ADC: ");
  Serial.print(adcValue);
  Serial.print(" | Resistance: ");
  Serial.print(resistance);
  Serial.print(" ohms | Temp: ");
  Serial.print(temperatureC);
  Serial.println(" °C");

  delay(1000);
}