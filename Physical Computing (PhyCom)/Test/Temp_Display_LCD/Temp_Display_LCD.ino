#include <LiquidCrystal_I2C.h>
LiquidCrystal_I2C lcd(0x27,16,2);
byte degree[8] = {
  B11100,
  B10100,
  B11100,
  B00000,
  B00000,
  B00000,
  B00000,
  B00000
};
byte heart[8] = {
  B00000,
  B01010,
  B11111,
  B11111,
  B01110,
  B00100,
  B00000,
  B00000
};

void setup()
{
  lcd.init();
  lcd.backlight();
  lcd.createChar(1, degree); 
  lcd.createChar(2, heart); 
  
  lcd.setCursor(5, 0);
  lcd.print("I ");
  lcd.write(byte(2));
  lcd.print(" IT");
}

void loop() 
{
  int sensorValue = analogRead(A0);
  float tempC = (sensorValue * 5.0 / 1024.0 - 0.5) * 100.0;
  float tempF = (tempC * 1.8) + 32.0;

  lcd.setCursor(0, 1);
  lcd.print(tempF, 2);
  lcd.write(byte(1));
  lcd.print("F");
  if (tempF >= 0 && tempF < 100) lcd.print(" ");

  lcd.setCursor(8, 1);
  lcd.print(tempC, 2);
  lcd.write(byte(1));
  lcd.print("C");
  if (tempC >= 0 && tempC < 100) lcd.print(" ");
}