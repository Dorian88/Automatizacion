package co.edu.udea.certificacion.moduloGestionDocumentos.tasks;

import co.edu.udea.certificacion.moduloGestionDocumentos.userinterfaces.DocumentListPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;

public class OpenTheDocument implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Click.on(DocumentListPage.DOCUMENT_BUTTON));
    }

    public static OpenTheDocument now(){
        return Tasks.instrumented(OpenTheDocument.class);
    }
}
