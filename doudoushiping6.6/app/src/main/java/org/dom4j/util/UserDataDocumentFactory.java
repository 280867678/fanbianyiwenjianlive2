package org.dom4j.util;

import org.dom4j.AbstractC20362a;
import org.dom4j.AbstractC20395i;
import org.dom4j.DocumentFactory;
import org.dom4j.QName;

/* loaded from: classes.dex */
public class UserDataDocumentFactory extends DocumentFactory {
    protected static transient UserDataDocumentFactory singleton = new UserDataDocumentFactory();

    public static DocumentFactory getInstance() {
        return singleton;
    }

    @Override // org.dom4j.DocumentFactory
    public AbstractC20395i createElement(QName qName) {
        return new UserDataElement(qName);
    }

    @Override // org.dom4j.DocumentFactory
    public AbstractC20362a createAttribute(AbstractC20395i iVar, QName qName, String str) {
        return new UserDataAttribute(qName, str);
    }
}
