package org.dom4j.tree;

import java.io.IOException;
import java.io.Writer;
import org.dom4j.Attribute;
import org.dom4j.Element;
import org.dom4j.Namespace;
import org.dom4j.Node;
import org.dom4j.Visitor;

public abstract class AbstractAttribute extends AbstractNode implements Attribute {
    public short getNodeType() {
        return (short) 2;
    }

    public void setNamespace(Namespace namespace) {
        throw new UnsupportedOperationException("This Attribute is read only and cannot be changed");
    }

    public String getText() {
        return getValue();
    }

    public void setText(String str) {
        setValue(str);
    }

    public void setValue(String str) {
        throw new UnsupportedOperationException("This Attribute is read only and cannot be changed");
    }

    public Object getData() {
        return getValue();
    }

    public void setData(Object obj) {
        setValue(obj == null ? null : obj.toString());
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" [Attribute: name ");
        stringBuilder.append(getQualifiedName());
        stringBuilder.append(" value \"");
        stringBuilder.append(getValue());
        stringBuilder.append("\"]");
        return stringBuilder.toString();
    }

    public String asXML() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(getQualifiedName());
        stringBuilder.append("=\"");
        stringBuilder.append(getValue());
        stringBuilder.append("\"");
        return stringBuilder.toString();
    }

    public void write(Writer writer) throws IOException {
        writer.write(getQualifiedName());
        writer.write("=\"");
        writer.write(getValue());
        writer.write("\"");
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public Namespace getNamespace() {
        return getQName().getNamespace();
    }

    public String getName() {
        return getQName().getName();
    }

    public String getNamespacePrefix() {
        return getQName().getNamespacePrefix();
    }

    public String getNamespaceURI() {
        return getQName().getNamespaceURI();
    }

    public String getQualifiedName() {
        return getQName().getQualifiedName();
    }

    public String getPath(Element element) {
        StringBuilder stringBuilder = new StringBuilder();
        Object parent = getParent();
        if (!(parent == null || parent == element)) {
            stringBuilder.append(parent.getPath(element));
            stringBuilder.append("/");
        }
        stringBuilder.append("@");
        element = getNamespaceURI();
        String namespacePrefix = getNamespacePrefix();
        if (!(element == null || element.length() == null || namespacePrefix == null)) {
            if (namespacePrefix.length() != null) {
                stringBuilder.append(getQualifiedName());
                return stringBuilder.toString();
            }
        }
        stringBuilder.append(getName());
        return stringBuilder.toString();
    }

    public String getUniquePath(Element element) {
        StringBuilder stringBuilder = new StringBuilder();
        Object parent = getParent();
        if (!(parent == null || parent == element)) {
            stringBuilder.append(parent.getUniquePath(element));
            stringBuilder.append("/");
        }
        stringBuilder.append("@");
        element = getNamespaceURI();
        String namespacePrefix = getNamespacePrefix();
        if (!(element == null || element.length() == null || namespacePrefix == null)) {
            if (namespacePrefix.length() != null) {
                stringBuilder.append(getQualifiedName());
                return stringBuilder.toString();
            }
        }
        stringBuilder.append(getName());
        return stringBuilder.toString();
    }

    protected Node createXPathResult(Element element) {
        return new DefaultAttribute(element, getQName(), getValue());
    }
}
