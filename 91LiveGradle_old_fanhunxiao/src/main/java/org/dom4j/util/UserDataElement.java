package org.dom4j.util;

import org.dom4j.Element;
import org.dom4j.QName;
import org.dom4j.tree.DefaultElement;

public class UserDataElement extends DefaultElement {
    private Object data;

    public UserDataElement(String str) {
        super(str);
    }

    public UserDataElement(QName qName) {
        super(qName);
    }

    @Override // org.dom4j.Element, org.dom4j.tree.AbstractElement
    public Object getData() {
        return this.data;
    }

    @Override // org.dom4j.Element, org.dom4j.tree.AbstractElement
    public void setData(Object obj) {
        this.data = obj;
    }

    @Override // org.dom4j.tree.AbstractElement
    public String toString() {
        return super.toString() + " userData: " + this.data;
    }

    @Override // org.dom4j.tree.DefaultElement, org.dom4j.Node, org.dom4j.tree.AbstractNode, java.lang.Object
    public Object clone() {
        UserDataElement userDataElement = (UserDataElement) super.clone();
        if (userDataElement != this) {
            userDataElement.data = getCopyOfUserData();
        }
        return userDataElement;
    }

    /* access modifiers changed from: protected */
    public Object getCopyOfUserData() {
        return this.data;
    }

    /* access modifiers changed from: protected */
    @Override // org.dom4j.tree.AbstractElement
    public Element createElement(String str) {
        Element createElement = getDocumentFactory().createElement(str);
        createElement.setData(getCopyOfUserData());
        return createElement;
    }

    /* access modifiers changed from: protected */
    @Override // org.dom4j.tree.AbstractElement
    public Element createElement(QName qName) {
        Element createElement = getDocumentFactory().createElement(qName);
        createElement.setData(getCopyOfUserData());
        return createElement;
    }
}
