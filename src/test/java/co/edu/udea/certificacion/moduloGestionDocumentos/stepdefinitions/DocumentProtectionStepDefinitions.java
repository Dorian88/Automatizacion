package co.edu.udea.certificacion.moduloGestionDocumentos.stepdefinitions;

import co.edu.udea.certificacion.moduloGestionDocumentos.tasks.LoginIntoTheSystem;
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

    @Given("an {string} is logged into the system")
    public void anIsLoggedIntoTheSystem(String string) {
        user.attemptsTo(LoginIntoTheSystem.navigator(new LoginPage()));
    }
    @Given("the {string} is the owner of {string}")
    public void theIsTheOwnerOf(String string, String string2) {
        // Todo Task
    }
    @Given("the {string} attempts to access {string}")
    public void theAttemptsToAccess(String string, String string2) {
        // Todo Task
    }
    @When("the system verifies the user's permissions for the documents")
    public void theSystemVerifiesTheUserSPermissionsForTheDocuments() {
        // Todo Task
    }
    @Then("the system confirms that the {string} has the permissions")
    public void theSystemConfirmsThatTheHasThePermissions(String string) {
        // Todo Question
    }
    @Then("the system displays the document {string}")
    public void theSystemDisplaysTheDocument(String string) {
        // Todo Question
    }

}
