package co.edu.udea.certificacion.moduloGestionDocumentos.tasks;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Open;

public class LoginIntoTheSystem implements Task {
    private LoginIntoTheSystem(){}

    PageObject page;
    public LoginIntoTheSystem(PageObject page){
        this.page = page;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Open.browserOn(page));
    }

    public static LoginIntoTheSystem navigator(PageObject page){
        return Tasks.instrumented(LoginIntoTheSystem.class, page);
    }
}