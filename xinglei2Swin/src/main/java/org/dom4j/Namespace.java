package org.dom4j;

import com.seven.movie.common.utils.IOUtils;
import org.dom4j.tree.AbstractNode;
import org.dom4j.tree.DefaultNamespace;
import org.dom4j.tree.NamespaceCache;

public class Namespace extends AbstractNode {
    protected static final NamespaceCache CACHE = new NamespaceCache();
    public static final Namespace NO_NAMESPACE;
    public static final Namespace XML_NAMESPACE = CACHE.get("xml", "http://www.w3.org/XML/1998/namespace");
    private int hashCode;
    private String prefix;
    private String uri;

    public short getNodeType() {
        return (short) 13;
    }

    static {
        String str = "";
        NO_NAMESPACE = CACHE.get(str, str);
    }

    public Namespace(String str, String str2) {
        String str3 = "";
        if (str == null) {
            str = str3;
        }
        this.prefix = str;
        if (str2 == null) {
            str2 = str3;
        }
        this.uri = str2;
    }

    public static Namespace get(String str, String str2) {
        return CACHE.get(str, str2);
    }

    public static Namespace get(String str) {
        return CACHE.get(str);
    }

    public int hashCode() {
        if (this.hashCode == 0) {
            this.hashCode = createHashCode();
        }
        return this.hashCode;
    }

    protected int createHashCode() {
        int hashCode = this.uri.hashCode() ^ this.prefix.hashCode();
        return hashCode == 0 ? 47806 : hashCode;
    }

    public boolean equals(Object obj) {
        boolean z = true;
        if (this == obj) {
            return true;
        }
        if (obj instanceof Namespace) {
            Namespace namespace = (Namespace) obj;
            if (hashCode() == namespace.hashCode()) {
                if (!this.uri.equals(namespace.getURI()) || this.prefix.equals(namespace.getPrefix()) == null) {
                    z = false;
                }
                return z;
            }
        }
        return false;
    }

    public String getText() {
        return this.uri;
    }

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
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("namespace::");
        stringBuilder.append(this.prefix);
        return stringBuilder.toString();
    }

    public String getPath(Element element) {
        StringBuffer stringBuffer = new StringBuffer(10);
        Object parent = getParent();
        if (!(parent == null || parent == element)) {
            stringBuffer.append(parent.getPath(element));
            stringBuffer.append(IOUtils.DIR_SEPARATOR_UNIX);
        }
        stringBuffer.append(getXPathNameStep());
        return stringBuffer.toString();
    }

    public String getUniquePath(Element element) {
        StringBuffer stringBuffer = new StringBuffer(10);
        Object parent = getParent();
        if (!(parent == null || parent == element)) {
            stringBuffer.append(parent.getUniquePath(element));
            stringBuffer.append(IOUtils.DIR_SEPARATOR_UNIX);
        }
        stringBuffer.append(getXPathNameStep());
        return stringBuffer.toString();
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" [Namespace: prefix ");
        stringBuilder.append(getPrefix());
        stringBuilder.append(" mapped to URI \"");
        stringBuilder.append(getURI());
        stringBuilder.append("\"]");
        return stringBuilder.toString();
    }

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

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    protected Node createXPathResult(Element element) {
        return new DefaultNamespace(element, getPrefix(), getURI());
    }
}
