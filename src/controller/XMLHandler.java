package controller;

import model.AbstractDocument;
import model.DocumentXML;

public class XMLHandler extends AbstractHandler {

    @Override
    public DocumentXML create(String title, String content) {
        return new DocumentXML(title, content);
    }

    @Override
    public void open(AbstractDocument document) {
        System.out.println("Відкриття документа з розширенням XML");
    }

    @Override
    public void change(AbstractDocument document) {
        System.out.println("Зміна документа з розширенням XML");
    }

    @Override
    public void save(AbstractDocument document) {
        System.out.println("Збереження документа з розширенням XML");
    }
}
