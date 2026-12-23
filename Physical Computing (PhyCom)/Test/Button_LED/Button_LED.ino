const byte pinLed = 13;
const byte pinPushButton = 2; //(Don't connect 5V)

void setup() {
  Serial.begin(9600);
  pinMode(pinLed, OUTPUT);
  pinMode(pinPushButton, INPUT_PULLUP);
}

void loop() {
  if (digitalRead(pinPushButton) == LOW) {
    digitalWrite(pinLed, HIGH);
  } else if (digitalRead(pinPushButton) == HIGH) {
    digitalWrite(pinLed, LOW);
  }
  Serial.println(digitalRead(pinPushButton));
  delay(1000);
}