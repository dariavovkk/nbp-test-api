Feature: Weryfikacja kursów walut NBP

  Scenario: Kursy walut
    Given Pobierz kursy walut
    Then Wyświetl kurs dla waluty: "USD"
    And Wyświetl kurs dla waluty o nazwie: "dolar amerykański"
