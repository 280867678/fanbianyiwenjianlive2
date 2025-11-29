package org.jaxen.pattern;

import org.jaxen.Context;
import org.jaxen.Navigator;

/* loaded from: classes14.dex */
public class NamespaceTest extends NodeTest {
    private short nodeType;
    private String prefix;

    @Override // org.jaxen.pattern.Pattern
    public double getPriority() {
        return -0.25d;
    }

    public NamespaceTest(String str, short s) {
        this.prefix = str == null ? "" : str;
        this.nodeType = s;
    }

    @Override // org.jaxen.pattern.Pattern
    public boolean matches(Object obj, Context context) {
        Navigator navigator = context.getNavigator();
        String uri = getURI(obj, context);
        short s = this.nodeType;
        return s == 1 ? navigator.isElement(obj) && uri.equals(navigator.getElementNamespaceUri(obj)) : s == 2 && navigator.isAttribute(obj) && uri.equals(navigator.getAttributeNamespaceUri(obj));
    }

    @Override // org.jaxen.pattern.Pattern
    public short getMatchType() {
        return this.nodeType;
    }

    @Override // org.jaxen.pattern.Pattern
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
        stringBuffer.append((int) this.nodeType);
        stringBuffer.append(" ]");
        return stringBuffer.toString();
    }

    protected String getURI(Object obj, Context context) {
        String translateNamespacePrefixToUri = context.getNavigator().translateNamespacePrefixToUri(this.prefix, obj);
        if (translateNamespacePrefixToUri == null) {
            translateNamespacePrefixToUri = context.getContextSupport().translateNamespacePrefixToUri(this.prefix);
        }
        return translateNamespacePrefixToUri == null ? "" : translateNamespacePrefixToUri;
    }
}
