package org.dom4j.util;

import org.dom4j.AbstractC20395i;
import org.dom4j.QName;
import org.dom4j.tree.DefaultElement;

/* loaded from: classes.dex */
public class UserDataElement extends DefaultElement {
    private Object data;

    public UserDataElement(String str) {
        super(str);
    }

    public UserDataElement(QName qName) {
        super(qName);
    }

    @Override // org.dom4j.tree.AbstractElement, org.dom4j.AbstractC20395i
    public Object getData() {
        return this.data;
    }

    @Override // org.dom4j.tree.AbstractElement, org.dom4j.AbstractC20395i
    public void setData(Object obj) {
        this.data = obj;
    }

    @Override // org.dom4j.tree.AbstractElement
    public String toString() {
        return super.toString() + " userData: " + this.data;
    }

    @Override // org.dom4j.tree.DefaultElement, org.dom4j.tree.AbstractNode, org.dom4j.AbstractC20441m
    public Object clone() {
        UserDataElement userDataElement = (UserDataElement) super.clone();
        if (userDataElement != this) {
            userDataElement.data = getCopyOfUserData();
        }
        return userDataElement;
    }

    protected Object getCopyOfUserData() {
        return this.data;
    }

    @Override // org.dom4j.tree.AbstractElement
    protected AbstractC20395i createElement(String str) {
        AbstractC20395i createElement = getDocumentFactory().createElement(str);
        createElement.setData(getCopyOfUserData());
        return createElement;
    }

    @Override // org.dom4j.tree.AbstractElement
    protected AbstractC20395i createElement(QName qName) {
        AbstractC20395i createElement = getDocumentFactory().createElement(qName);
        createElement.setData(getCopyOfUserData());
        return createElement;
    }
}
