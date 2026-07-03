package pl.nbp.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.restassured.response.Response;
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
}