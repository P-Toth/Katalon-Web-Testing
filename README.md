# Katalon-Web-Testing

Jednoduche testovanie webstranky pomocou Katalon Studio.

## Popis projektu

Tento projekt obsahuje automatizovane testy pre demo webstranku **CURA Healthcare Service**:  
https://katalon-demo-cura.herokuapp.com

## Struktura projektu

```
Katalon-Web-Testing/
├── Test Cases/
│   └── TC_LoginTest.groovy       # Test: prihlasenie a rezervacia terminu
├── Object Repository/
│   └── Page_Home/
│       └── btn_MakeAppointment.rs  # Tlacidlo Make Appointment
└── README.md
```

## Co test overuje

1. Otvorenie stranky CURA Healthcare
2. Kliknutie na tlacidlo **Make Appointment**
3. Prihlasenie (username: `John Doe`, heslo: `ThisIsNotAPassword`)
4. Vyplnenie formulara rezervacie (facility, datum, komentar)
5. Potvrdenie rezervacie
6. Overenie uspesneho potvrdenia

## Poziadavky

- [Katalon Studio](https://katalon.com/katalon-studio) (bezplatna verzia)
- Google Chrome + ChromeDriver

## Spustenie testu

1. Otvori Katalon Studio
2. Importuj tento projekt: `File > Open Project`
3. Spusti test: `Test Cases/TC_LoginTest`
4. Sleduj vysledky v **Log Viewer**

## Autor

**P-Toth** - zaciatocnicky projekt pre ucenie sa automatizovaneho testovania
