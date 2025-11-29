package org.jaxen.pattern;

import org.jaxen.Context;
import org.jaxen.Navigator;

public class NamespaceTest extends NodeTest {
    private short nodeType;
    private String prefix;

    public double getPriority() {
        return -0.25d;
    }

    public NamespaceTest(String str, short s) {
        if (str == null) {
            str = "";
        }
        this.prefix = str;
        this.nodeType = s;
    }

    public boolean matches(Object obj, Context context) {
        Navigator navigator = context.getNavigator();
        context = getURI(obj, context);
        short s = this.nodeType;
        boolean z = false;
        if (s == (short) 1) {
            if (navigator.isElement(obj) && context.equals(navigator.getElementNamespaceUri(obj)) != null) {
                z = true;
            }
            return z;
        }
        if (s == (short) 2 && navigator.isAttribute(obj) && context.equals(navigator.getAttributeNamespaceUri(obj)) != null) {
            z = true;
        }
        return z;
    }

    public short getMatchType() {
        return this.nodeType;
    }

    public String getText() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.prefix);
        stringBuffer.append(":");
        return stringBuffer.toString();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(super.toString());
        stringBuffer.append("[ prefix: ");
        stringBuffer.append(this.prefix);
        stringBuffer.append(" type: ");
        stringBuffer.append(this.nodeType);
        stringBuffer.append(" ]");
        return stringBuffer.toString();
    }

    protected String getURI(Object obj, Context context) {
        obj = context.getNavigator().translateNamespacePrefixToUri(this.prefix, obj);
        if (obj == null) {
            obj = context.getContextSupport().translateNamespacePrefixToUri(this.prefix);
        }
        return obj == null ? "" : obj;
    }
}
