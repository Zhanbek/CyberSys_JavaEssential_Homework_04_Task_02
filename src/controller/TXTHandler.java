package controller;

import model.AbstractDocument;
import model.DocumentTXT;

public class TXTHandler extends AbstractHandler {
    @Override
    public DocumentTXT create(String title, String content) {
        return new DocumentTXT(title, content);
    }

    @Override
    public void open(AbstractDocument document) {
        System.out.println("Відкриття документа з розширенням TXT з заголовком: " + document.title);
    }


    @Override
    public void change(AbstractDocument document) {
        System.out.println("Зміна документа з розширенням TXT з заголовком: " + document.title);
    }

    @Override
    public void save(AbstractDocument document) {
        System.out.println("Збереження документа з розширенням TXT з заголовком: " + document.title);
    }
}
