package org.dom4j;

import com.fasterxml.jackson.core.C4781d;
import javax.xml.XMLConstants;
import org.dom4j.tree.AbstractNode;
import org.dom4j.tree.C20459f;
import org.dom4j.tree.DefaultNamespace;

/* loaded from: classes.dex */
public class Namespace extends AbstractNode {
    private int hashCode;
    private String prefix;
    private String uri;
    protected static final C20459f CACHE = new C20459f();
    public static final Namespace XML_NAMESPACE = CACHE.m6101a(XMLConstants.XML_NS_PREFIX, "http://www.w3.org/XML/1998/namespace");
    public static final Namespace NO_NAMESPACE = CACHE.m6101a("", "");

    @Override // org.dom4j.tree.AbstractNode, org.dom4j.AbstractC20441m
    public short getNodeType() {
        return (short) 13;
    }

    public Namespace(String str, String str2) {
        this.prefix = str == null ? "" : str;
        this.uri = str2 == null ? "" : str2;
        if (!this.prefix.isEmpty()) {
            QName.validateNCName(this.prefix);
        }
    }

    public static Namespace get(String str, String str2) {
        return CACHE.m6101a(str, str2);
    }

    public static Namespace get(String str) {
        return CACHE.m6102a(str);
    }

    public int hashCode() {
        if (this.hashCode == 0) {
            this.hashCode = createHashCode();
        }
        return this.hashCode;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int createHashCode() {
        int hashCode = this.uri.hashCode() ^ this.prefix.hashCode();
        if (hashCode == 0) {
            return 47806;
        }
        return hashCode;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Namespace) {
            Namespace namespace = (Namespace) obj;
            return hashCode() == namespace.hashCode() && this.uri.equals(namespace.getURI()) && this.prefix.equals(namespace.getPrefix());
        }
        return false;
    }

    @Override // org.dom4j.tree.AbstractNode, org.dom4j.AbstractC20441m
    public String getText() {
        return this.uri;
    }

    @Override // org.dom4j.tree.AbstractNode, org.dom4j.AbstractC20441m
    public String getStringValue() {
        return this.uri;
    }

    public String getPrefix() {
        return this.prefix;
    }

    public String getURI() {
        return this.uri;
    }

    public String getXPathNameStep() {
        String str = this.prefix;
        if (str == null || "".equals(str)) {
            return "namespace::*[name()='']";
        }
        return "namespace::" + this.prefix;
    }

    @Override // org.dom4j.AbstractC20441m
    public String getPath(AbstractC20395i iVar) {
        StringBuffer stringBuffer = new StringBuffer(10);
        AbstractC20395i parent = getParent();
        if (!(parent == null || parent == iVar)) {
            stringBuffer.append(parent.getPath(iVar));
            stringBuffer.append(C4781d.f14060a);
        }
        stringBuffer.append(getXPathNameStep());
        return stringBuffer.toString();
    }

    @Override // org.dom4j.AbstractC20441m
    public String getUniquePath(AbstractC20395i iVar) {
        StringBuffer stringBuffer = new StringBuffer(10);
        AbstractC20395i parent = getParent();
        if (!(parent == null || parent == iVar)) {
            stringBuffer.append(parent.getUniquePath(iVar));
            stringBuffer.append(C4781d.f14060a);
        }
        stringBuffer.append(getXPathNameStep());
        return stringBuffer.toString();
    }

    public String toString() {
        return super.toString() + " [Namespace: prefix " + getPrefix() + " mapped to URI \"" + getURI() + "\"]";
    }

    @Override // org.dom4j.AbstractC20441m
    public String asXML() {
        StringBuffer stringBuffer = new StringBuffer(10);
        String prefix = getPrefix();
        if (prefix == null || prefix.length() <= 0) {
            stringBuffer.append("xmlns=\"");
        } else {
            stringBuffer.append("xmlns:");
            stringBuffer.append(prefix);
            stringBuffer.append("=\"");
        }
        stringBuffer.append(getURI());
        stringBuffer.append("\"");
        return stringBuffer.toString();
    }

    @Override // org.dom4j.AbstractC20441m
    public void accept(AbstractC20445q qVar) {
        qVar.mo6154a(this);
    }

    @Override // org.dom4j.tree.AbstractNode
    protected AbstractC20441m createXPathResult(AbstractC20395i iVar) {
        return new DefaultNamespace(iVar, getPrefix(), getURI());
    }
}
