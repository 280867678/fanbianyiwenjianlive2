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

    public Object getData() {
        return this.data;
    }

    public void setData(Object obj) {
        this.data = obj;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" userData: ");
        stringBuilder.append(this.data);
        return stringBuilder.toString();
    }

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

    protected Element createElement(String str) {
        str = getDocumentFactory().createElement(str);
        str.setData(getCopyOfUserData());
        return str;
    }

    protected Element createElement(QName qName) {
        qName = getDocumentFactory().createElement(qName);
        qName.setData(getCopyOfUserData());
        return qName;
    }
}
