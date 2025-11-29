package org.dom4j.bean;

import java.util.List;
import org.dom4j.AbstractC20362a;
import org.dom4j.AbstractC20395i;
import org.dom4j.DocumentFactory;
import org.dom4j.Namespace;
import org.dom4j.QName;
import org.dom4j.tree.C20460g;
import org.dom4j.tree.DefaultElement;
import org.seamless.xhtml.XHTML;
import org.xml.sax.Attributes;

/* loaded from: classes.dex */
public class BeanElement extends DefaultElement {

    /* renamed from: n */
    private static final DocumentFactory f62733n = BeanDocumentFactory.getInstance();
    private Object bean;

    public BeanElement(String str, Object obj) {
        this(f62733n.createQName(str), obj);
    }

    public BeanElement(String str, Namespace namespace, Object obj) {
        this(f62733n.createQName(str, namespace), obj);
    }

    public BeanElement(QName qName, Object obj) {
        super(qName);
        this.bean = obj;
    }

    public BeanElement(QName qName) {
        super(qName);
    }

    @Override // org.dom4j.tree.AbstractElement, org.dom4j.AbstractC20395i
    public Object getData() {
        return this.bean;
    }

    @Override // org.dom4j.tree.AbstractElement, org.dom4j.AbstractC20395i
    public void setData(Object obj) {
        this.bean = obj;
        setAttributeList(null);
    }

    @Override // org.dom4j.tree.DefaultElement, org.dom4j.tree.AbstractElement, org.dom4j.AbstractC20395i
    public BeanAttribute attribute(String str) {
        return getBeanAttributeList().m6796a(str);
    }

    @Override // org.dom4j.tree.DefaultElement, org.dom4j.tree.AbstractElement, org.dom4j.AbstractC20395i
    public BeanAttribute attribute(QName qName) {
        return getBeanAttributeList().m6795a(qName);
    }

    @Override // org.dom4j.tree.AbstractElement, org.dom4j.AbstractC20395i
    public AbstractC20395i addAttribute(String str, String str2) {
        BeanAttribute attribute = attribute(str);
        if (attribute != null) {
            attribute.setValue(str2);
        }
        return this;
    }

    @Override // org.dom4j.tree.AbstractElement, org.dom4j.AbstractC20395i
    public AbstractC20395i addAttribute(QName qName, String str) {
        BeanAttribute attribute = attribute(qName);
        if (attribute != null) {
            attribute.setValue(str);
        }
        return this;
    }

    @Override // org.dom4j.tree.DefaultElement, org.dom4j.AbstractC20395i
    public void setAttributes(List<AbstractC20362a> list) {
        throw new UnsupportedOperationException("Not implemented yet.");
    }

    @Override // org.dom4j.tree.AbstractElement
    public void setAttributes(Attributes attributes, C20460g gVar, boolean z) {
        String value = attributes.getValue(XHTML.ATTR.CLASS);
        if (value != null) {
            try {
                setData(Class.forName(value, true, BeanElement.class.getClassLoader()).newInstance());
                for (int i = 0; i < attributes.getLength(); i++) {
                    String localName = attributes.getLocalName(i);
                    if (!XHTML.ATTR.CLASS.equalsIgnoreCase(localName)) {
                        addAttribute(localName, attributes.getValue(i));
                    }
                }
            } catch (Exception e) {
                ((BeanDocumentFactory) getDocumentFactory()).handleException(e);
            }
        } else {
            super.setAttributes(attributes, gVar, z);
        }
    }

    @Override // org.dom4j.tree.DefaultElement, org.dom4j.tree.AbstractElement, org.dom4j.tree.AbstractNode
    protected DocumentFactory getDocumentFactory() {
        return f62733n;
    }

    protected C20380a getBeanAttributeList() {
        return (C20380a) attributeList();
    }

    @Override // org.dom4j.tree.AbstractElement
    protected List<AbstractC20362a> createAttributeList() {
        return new C20380a(this);
    }

    @Override // org.dom4j.tree.AbstractElement
    protected List<AbstractC20362a> createAttributeList(int i) {
        return new C20380a(this);
    }
}
