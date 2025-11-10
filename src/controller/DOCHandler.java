package controller;

import model.AbstractDocument;
import model.DocumentDoc;

public class DOCHandler extends AbstractHandler {
    @Override
    public DocumentDoc create(String title, String content) {
        return new DocumentDoc(title, content);
    }

    @Override
    public void open(AbstractDocument document) {
        System.out.println("Відкриття документа з розширенням DOC з заголовком: " + document.title);
    }

    @Override
    public void change(AbstractDocument document) {
        System.out.println("Зміна документа з розширенням DOC з заголовком: " + document.title);
    }

    @Override
    public void save(AbstractDocument document) {
        System.out.println("Збереження документа з розширенням DOC з заголовком: " + document.title);
    }
}
