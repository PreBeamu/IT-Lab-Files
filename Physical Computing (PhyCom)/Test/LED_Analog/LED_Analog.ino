const int ledPins[] = {11,10,9,3};

void setup() {
  for (int i = 0; i < 4; i++) {
    pinMode(ledPins[i], OUTPUT);
  }
}

void loop() {
  for (int fadeValue = 0 ; fadeValue <= 255; fadeValue += 5){
    analogWrite(ledPins[0], fadeValue);
    analogWrite(ledPins[1], constrain(fadeValue*2, 0, 255));
    analogWrite(ledPins[2], 255-fadeValue);
    analogWrite(ledPins[3], 128+fadeValue/2);
    delay(30);
  }
}