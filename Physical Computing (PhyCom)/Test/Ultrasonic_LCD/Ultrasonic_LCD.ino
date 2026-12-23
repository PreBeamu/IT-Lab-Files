#include <LiquidCrystal_I2C.h>
LiquidCrystal_I2C lcd(0x27,16,2);

void setup()
{
  Serial.begin(9600);
  lcd.init();
  lcd.backlight();
  lcd.print("Distance: ");
}

void loop() 
{
  long duration, cm;
  pinMode(13, OUTPUT);
  
  digitalWrite(13, LOW);
  delayMicroseconds(2);
  digitalWrite(13, HIGH);
  delayMicroseconds(5);
  digitalWrite(13, LOW);
  pinMode(12, INPUT);
  duration = pulseIn(12, HIGH);
  
  cm = microsecondsToCentimeters(duration);
  
  lcd.setCursor(10, 0);
  lcd.print(cm);
  lcd.print("cm  ");
  Serial.println(cm);
  
  delay(100);
}

long microsecondsToCentimeters(long microseconds)
{
  return microseconds / 29 / 2;
}