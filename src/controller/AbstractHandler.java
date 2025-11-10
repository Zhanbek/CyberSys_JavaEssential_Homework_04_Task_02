package controller;

import model.AbstractDocument;
import model.DocumentDoc;

public abstract class AbstractHandler {
    public abstract AbstractDocument create(String title, String content);
    public abstract void open(AbstractDocument document);
    public abstract void change (AbstractDocument document);
    public abstract void save(AbstractDocument document);
}
