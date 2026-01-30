# HGSpot – Selenium Automated Testing Framework

Testirana web aplikacija: https://www.hgspot.hr/

---

## Korištene tehnologije i alati

- Java (JDK 8)
- Selenium WebDriver
- TestNG
- Maven
- IntelliJ IDEA
- Google Chrome

---

## Struktura projekta

Projekt je organiziran prema **Page Object Model (POM)** obrascu:

src

└─ test  

└─ java

└─ hr.hgspot

├─ core (BaseTest, konfiguracija drivera)

├─ pages (Page Object klase)

└─ tests (TestNG testni slučajevi)


---

## Implementirani testni slučajevi

## Testni slučajevi

1. **Home page smoke test**  
   Provjerava da se početna stranica web aplikacije uspješno učitava i da je aplikacija dostupna za korištenje.

2. **Pretraga proizvoda**  
   Provjerava ispravnost funkcionalnosti pretrage unosom pojma i prikazom rezultata pretrage.

3. **Navigacija po kategorijama**  
   Provjerava da klik na kategoriju proizvoda otvara odgovarajuću stranicu kategorije.

4. **Dodavanje proizvoda u košaricu**  
   Provjerava da se proizvod može uspješno dodati u košaricu i da se broj proizvoda u košarici ažurira.

5. **Otvaranje košarice bez dodavanja proizvoda**  
   Provjerava da se stranica košarice može otvoriti i kada je košarica prazna.


Ukupno: **5 testnih slučajeva**

---

## Projekt uključuje:

- Page Object Model (POM)
- Explicit wait naredbe (WebDriverWait)
- Rad s dinamičkim elementima
- JavaScript fallback klikovi
- TestNG test suite
- Maven Surefire HTML reporting
- Testiranje bez korištenja XPath selektora

---

## Test report

HTML izvještaj o izvršavanju testova generira se pomoću **Maven Surefire Report Plugin-a**.

Screenshot uspješnog izvršavanja testova priložen je ispod:

![Test Report](./screenshot.png)




