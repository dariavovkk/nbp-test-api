# NBP API Automation Tests

Zadanie rekrutacyjne polegające na automatyzacji testów API Narodowego Banku Polskiego (NBP) przy użyciu frameworka **Cucumber** oraz biblioteki **RestAssured**.

## Spełnione wymagania projektu:
* **a)** Pobieranie aktualnych kursów walut z tabeli A w formacie JSON.
* **b)** **Optymalizacja API:** Wysłanie tylko jednego zapytania do API NBP podczas działania całego scenariusza (dane są cache'owane w kontekście testu).
* **c)** Wyświetlanie kodów odpowiedzi (HTTP Status Code) w konsoli.
* **d)** Scenariusz Cucumber zrealizowany z użyciem parametrów (możliwość łatwej zmiany sprawdzanych walut i progów kursowych w pliku `.feature`).
* **e)** Kod udostępniony w publicznym repozytorium GitHub.

---

## Technologia i Narzędzia
* **Java 17**
* **RestAssured** (do obsługi zapytań HTTP i parsowania JSON)
* **Cucumber BDD** (do pisania scenariuszy w języku naturalnym)
* **JUnit 5 (JUnit Platform Suite)** (do uruchamiania testów)
* **Maven** (zarządzanie zależnościami)

---

## Struktura Projektu
* `src/test/resources/features/nbp_rates.feature` – Scenariusz testowy Cucumber.
* `src/test/java/pl/nbp/steps/NbpSteps.java` – Implementacja kroków testowych (Step Definitions) i logiki RestAssured.
* `src/test/java/pl/nbp/RunCucumberTest.java` – Klasa uruchomieniowa (Test Runner).

---

## Jak uruchomić testy?

1. Sklonuj repozytorium:
   ```bash
   mvn clean test