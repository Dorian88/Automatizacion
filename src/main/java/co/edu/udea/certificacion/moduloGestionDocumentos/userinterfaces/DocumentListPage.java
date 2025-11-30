package co.edu.udea.certificacion.moduloGestionDocumentos.userinterfaces;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;

public class DocumentListPage extends PageObject {

    public static final Target DOCUMENT_BUTTON = Target.the("Button that opens the document").locatedBy("//*[@id='root']/div[2]/div/div[1]/div[2]/div/div[2]/div/div/ul/li[1]/a/span");
}
