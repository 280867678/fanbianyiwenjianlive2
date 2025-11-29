package org.jaxen.pattern;

import org.jaxen.Context;

public class NameTest extends NodeTest {
    private String name;
    private short nodeType;

    public double getPriority() {
        return 0.0d;
    }

    public NameTest(String str, short s) {
        this.name = str;
        this.nodeType = s;
    }

    public boolean matches(Object obj, Context context) {
        context = context.getNavigator();
        short s = this.nodeType;
        boolean z = false;
        if (s == (short) 1) {
            if (context.isElement(obj) && this.name.equals(context.getElementName(obj)) != null) {
                z = true;
            }
            return z;
        } else if (s == (short) 2) {
            if (context.isAttribute(obj) && this.name.equals(context.getAttributeName(obj)) != null) {
                z = true;
            }
            return z;
        } else if (context.isElement(obj)) {
            return this.name.equals(context.getElementName(obj));
        } else {
            if (context.isAttribute(obj)) {
                return this.name.equals(context.getAttributeName(obj));
            }
            return false;
        }
    }

    public short getMatchType() {
        return this.nodeType;
    }

    public String getText() {
        if (this.nodeType != (short) 2) {
            return this.name;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("@");
        stringBuffer.append(this.name);
        return stringBuffer.toString();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(super.toString());
        stringBuffer.append("[ name: ");
        stringBuffer.append(this.name);
        stringBuffer.append(" type: ");
        stringBuffer.append(this.nodeType);
        stringBuffer.append(" ]");
        return stringBuffer.toString();
    }
}
