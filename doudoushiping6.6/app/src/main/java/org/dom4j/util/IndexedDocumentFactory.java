package org.dom4j.util;

import org.dom4j.AbstractC20395i;
import org.dom4j.DocumentFactory;
import org.dom4j.QName;

/* loaded from: classes.dex */
public class IndexedDocumentFactory extends DocumentFactory {
    protected static transient IndexedDocumentFactory singleton = new IndexedDocumentFactory();

    public static DocumentFactory getInstance() {
        return singleton;
    }

    @Override // org.dom4j.DocumentFactory
    public AbstractC20395i createElement(QName qName) {
        return new IndexedElement(qName);
    }

    public AbstractC20395i createElement(QName qName, int i) {
        return new IndexedElement(qName, i);
    }
}
