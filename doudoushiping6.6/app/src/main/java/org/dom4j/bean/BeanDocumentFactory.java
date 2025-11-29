package org.dom4j.bean;

import java.io.PrintStream;
import org.dom4j.AbstractC20362a;
import org.dom4j.AbstractC20395i;
import org.dom4j.DocumentFactory;
import org.dom4j.QName;
import org.dom4j.tree.DefaultAttribute;
import org.seamless.xhtml.XHTML;
import org.xml.sax.Attributes;

/* loaded from: classes.dex */
public class BeanDocumentFactory extends DocumentFactory {

    /* renamed from: a */
    private static BeanDocumentFactory f62732a = new BeanDocumentFactory();

    protected Object createBean(QName qName) {
        return null;
    }

    public static DocumentFactory getInstance() {
        return f62732a;
    }

    @Override // org.dom4j.DocumentFactory
    public AbstractC20395i createElement(QName qName) {
        Object createBean = createBean(qName);
        if (createBean == null) {
            return new BeanElement(qName);
        }
        return new BeanElement(qName, createBean);
    }

    public AbstractC20395i createElement(QName qName, Attributes attributes) {
        Object createBean = createBean(qName, attributes);
        if (createBean == null) {
            return new BeanElement(qName);
        }
        return new BeanElement(qName, createBean);
    }

    @Override // org.dom4j.DocumentFactory
    public AbstractC20362a createAttribute(AbstractC20395i iVar, QName qName, String str) {
        return new DefaultAttribute(qName, str);
    }

    protected Object createBean(QName qName, Attributes attributes) {
        String value = attributes.getValue(XHTML.ATTR.CLASS);
        if (value == null) {
            return null;
        }
        try {
            return Class.forName(value, true, BeanDocumentFactory.class.getClassLoader()).newInstance();
        } catch (Exception e) {
            handleException(e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void handleException(Exception exc) {
        PrintStream printStream = System.out;
        printStream.println("#### Warning: couldn't create bean: " + exc);
    }
}
