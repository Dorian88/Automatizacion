package co.edu.udea.certificacion.moduloGestionDocumentos.stepdefinitions;

import co.edu.udea.certificacion.moduloGestionDocumentos.tasks.LoginIntoTheSystem;
import co.edu.udea.certificacion.moduloGestionDocumentos.tasks.OpenTheDocument;
import co.edu.udea.certificacion.moduloGestionDocumentos.userinterfaces.LoginPage;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Managed;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import org.openqa.selenium.WebDriver;

public class DocumentProtectionStepDefinitions {

    public final Actor user = Actor.named("admin");

    @Managed(driver = "chrome", uniqueSession = true)
    public WebDriver theDriver;

    @Before
    public void config(){
        user.can(BrowseTheWeb.with(theDriver));
        OnStage.setTheStage(new OnlineCast());
        OnStage.theActorCalled("admin");
    }

    @Given("I am logged")
    public void iAmLogged() {
        user.attemptsTo(LoginIntoTheSystem.navigator(new LoginPage()));
    }

    @When("I open the document")
    public void iOpenTheDocument() {
        OnStage.theActorInTheSpotlight().attemptsTo(OpenTheDocument.now());
    }

    @Then("I can view the document content")
    public void iCanViewTheDocumentContent() {
        // Todo Question
    }

    @Then("I see a notification that access is denied")
    public void iSeeNotificationAccessDenied() {
        // Todo Question
    }

}