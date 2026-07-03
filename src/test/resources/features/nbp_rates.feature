Feature: Weryfikacja kursów walut NBP

  Scenario: Kursy walut
    Given Pobierz kursy walut
    Then Wyświetl kurs dla waluty: "USD"
    And Wyświetl kurs dla waluty o nazwie: "dolar amerykański"
    And Wyświetl waluty o kursie powyżej: "5"
    And Wyświetl waluty o kursie poniżej: "3"
