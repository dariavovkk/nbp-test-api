Feature: Weryfikacja kursów walut NBP

  Scenario: Kursy walut
    Given Pobierz kursy walut
    Then Wyświetl kurs dla waluty: "USD"
