import controller.AbstractHandler;
import controller.DOCHandler;
import controller.TXTHandler;
import controller.XMLHandler;
import model.AbstractDocument;
import model.DocumentTXT;
import model.DocumentDoc;
import model.DocumentXML;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println();
        System.out.print("Вкажіть тип створюваного документа (DOC / TXT / XML): ");
        AbstractDocument document = null;
        Scanner input = new Scanner(System.in);
        String DocType = input.nextLine();

        System.out.println();
        System.out.println("------------------------------------------------------------------------");
        AbstractHandler handler;
        if (DocType.equalsIgnoreCase("XML")) {
            handler = new XMLHandler();
            document = handler.create("CV_XML", "Резюме у форматі XML...");
            handler.open(document);
            handler.change(document);
            handler.save(document);
        } else if (DocType.equalsIgnoreCase("TXT")) {
            handler = new TXTHandler();
            document = handler.create("CV_TXT", "Резюме у форматі TXT...");
            handler.open(document);
            handler.change(document);
            handler.save(document);
        } else if (DocType.equalsIgnoreCase("DOC")) {
            handler = new DOCHandler();
            document = handler.create("CV_DOC", "Резюме у форматі DOC...");
            handler.open(document);
            handler.change(document);
            handler.save(document);
        } else {
            System.out.println("Ви вказали тип створюваного документа відмінний від DOC / TXT / XML:");
            System.out.println("------------------------------------------------------------------------");
            return;
        }
        System.out.println("------------------------------------------------------------------------");

        System.out.println();
        String description = document.toString();
        System.out.println("Створено об'єкт документа: " + description);
    }
}