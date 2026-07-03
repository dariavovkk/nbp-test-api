package pl.nbp.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.restassured.response.Response;


import java.util.List;
import java.util.Map;

import static io.restassured.RestAssured.given;

public class NbpSteps {

    private Response response;

    @Given("Pobierz kursy walut")
    public void pobierzKursyWalut() {
        response = given()
                .header("Accept", "application/json")
                .when()
                .get("http://api.nbp.pl/api/exchangerates/tables/A");

        System.out.println("=========================================");
        System.out.println("API RESPONSE CODE: " + response.getStatusCode());
        System.out.println("=========================================");
    }

    @Then("Wyświetl kurs dla waluty: {string}")
    public void wyswietlKursDlaWalutyOKodzie(String code) {
        double rate = response.jsonPath().getDouble("[0].rates.find { it.code == '" + code + "' }.mid");
        System.out.println("Kurs dla " + code + " wynosi: " + rate);
    }

    @Then("Wyświetl kurs dla waluty o nazwie: {string}")
    public void wyswietlKursDlaWalutyONazwie(String currencyName) {
        double rate = response.jsonPath().getDouble("[0].rates.find { it.currency == '" + currencyName + "' }.mid");
        System.out.println("Kurs dla waluty '" + currencyName + "' wynosi: " + rate);
    }

    @Then("Wyświetl waluty o kursie powyżej: {string}")
    public void wyswietlWalutyOKursiePowyzej(String value) {
        double limit = Double.parseDouble(value);
        List<Map<String, ?>> filtered = response.jsonPath().getList("[0].rates.findAll { it.mid > " + limit + " }");

        System.out.println("\n--- Waluty z kursem powyżej " + limit + " ---");
        if (filtered.isEmpty()) {
            System.out.println("Brak walut spełniających kryterium.");
        } else {
            filtered.forEach(r -> System.out.println(r.get("code") + " (" + r.get("currency") + "): " + r.get("mid")));
        }
    }

    @Then("Wyświetl waluty o kursie poniżej: {string}")
    public void wyswietlWalutyOKursiePonizej(String value) {
        double limit = Double.parseDouble(value);
        List<Map<String, ?>> filtered = response.jsonPath().getList("[0].rates.findAll { it.mid < " + limit + " }");

        System.out.println("\n--- Waluty z kursem poniżej " + limit + " ---");
        if (filtered.isEmpty()) {
            System.out.println("Brak walut spełniających kryterium.");
        } else {
            filtered.forEach(r -> System.out.println(r.get("code") + " (" + r.get("currency") + "): " + r.get("mid")));
        }
        System.out.println("=========================================");
    }
}