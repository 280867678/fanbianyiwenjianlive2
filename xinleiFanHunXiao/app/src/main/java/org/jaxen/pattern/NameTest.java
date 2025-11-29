package org.jaxen.pattern;

import org.jaxen.Context;
import org.jaxen.Navigator;

/* loaded from: classes12.dex */
public class NameTest extends NodeTest {
    private String name;
    private short nodeType;

    @Override // org.jaxen.pattern.Pattern
    public double getPriority() {
        return 0.0d;
    }

    public NameTest(String str, short s) {
        this.name = str;
        this.nodeType = s;
    }

    @Override // org.jaxen.pattern.Pattern
    public boolean matches(Object obj, Context context) {
        Navigator navigator = context.getNavigator();
        short s = this.nodeType;
        if (s == 1) {
            return navigator.isElement(obj) && this.name.equals(navigator.getElementName(obj));
        }
        if (s == 2) {
            return navigator.isAttribute(obj) && this.name.equals(navigator.getAttributeName(obj));
        }
        if (navigator.isElement(obj)) {
            return this.name.equals(navigator.getElementName(obj));
        }
        if (navigator.isAttribute(obj)) {
            return this.name.equals(navigator.getAttributeName(obj));
        }
        return false;
    }

    @Override // org.jaxen.pattern.Pattern
    public short getMatchType() {
        return this.nodeType;
    }

    @Override // org.jaxen.pattern.Pattern
    public String getText() {
        if (this.nodeType != 2) {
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
        stringBuffer.append((int) this.nodeType);
        stringBuffer.append(" ]");
        return stringBuffer.toString();
    }
}
