package org.dom4j.tree;

import java.io.IOException;
import java.io.Writer;
import org.dom4j.Attribute;
import org.dom4j.Element;
import org.dom4j.Namespace;
import org.dom4j.Node;
import org.dom4j.Visitor;

public abstract class AbstractAttribute extends AbstractNode implements Attribute {
    @Override // org.dom4j.Node, org.dom4j.tree.AbstractNode
    public short getNodeType() {
        return 2;
    }

    @Override // org.dom4j.Attribute
    public void setNamespace(Namespace namespace) {
        throw new UnsupportedOperationException("This Attribute is read only and cannot be changed");
    }

    @Override // org.dom4j.Node, org.dom4j.tree.AbstractNode
    public String getText() {
        return getValue();
    }

    @Override // org.dom4j.Node, org.dom4j.tree.AbstractNode
    public void setText(String str) {
        setValue(str);
    }

    @Override // org.dom4j.Attribute
    public void setValue(String str) {
        throw new UnsupportedOperationException("This Attribute is read only and cannot be changed");
    }

    @Override // org.dom4j.Attribute
    public Object getData() {
        return getValue();
    }

    @Override // org.dom4j.Attribute
    public void setData(Object obj) {
        setValue(obj == null ? null : obj.toString());
    }

    public String toString() {
        return super.toString() + " [Attribute: name " + getQualifiedName() + " value \"" + getValue() + "\"]";
    }

    @Override // org.dom4j.Node
    public String asXML() {
        return getQualifiedName() + "=\"" + getValue() + "\"";
    }

    @Override // org.dom4j.Node, org.dom4j.tree.AbstractNode
    public void write(Writer writer) throws IOException {
        writer.write(getQualifiedName());
        writer.write("=\"");
        writer.write(getValue());
        writer.write("\"");
    }

    @Override // org.dom4j.Node
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    @Override // org.dom4j.Attribute
    public Namespace getNamespace() {
        return getQName().getNamespace();
    }

    @Override // org.dom4j.Node, org.dom4j.tree.AbstractNode
    public String getName() {
        return getQName().getName();
    }

    @Override // org.dom4j.Attribute
    public String getNamespacePrefix() {
        return getQName().getNamespacePrefix();
    }

    @Override // org.dom4j.Attribute
    public String getNamespaceURI() {
        return getQName().getNamespaceURI();
    }

    @Override // org.dom4j.Attribute
    public String getQualifiedName() {
        return getQName().getQualifiedName();
    }

    @Override // org.dom4j.Node
    public String getPath(Element element) {
        StringBuilder sb = new StringBuilder();
        Element parent = getParent();
        if (!(parent == null || parent == element)) {
            sb.append(parent.getPath(element));
            sb.append("/");
        }
        sb.append("@");
        String namespaceURI = getNamespaceURI();
        String namespacePrefix = getNamespacePrefix();
        if (namespaceURI == null || namespaceURI.length() == 0 || namespacePrefix == null || namespacePrefix.length() == 0) {
            sb.append(getName());
        } else {
            sb.append(getQualifiedName());
        }
        return sb.toString();
    }

    @Override // org.dom4j.Node
    public String getUniquePath(Element element) {
        StringBuilder sb = new StringBuilder();
        Element parent = getParent();
        if (!(parent == null || parent == element)) {
            sb.append(parent.getUniquePath(element));
            sb.append("/");
        }
        sb.append("@");
        String namespaceURI = getNamespaceURI();
        String namespacePrefix = getNamespacePrefix();
        if (namespaceURI == null || namespaceURI.length() == 0 || namespacePrefix == null || namespacePrefix.length() == 0) {
            sb.append(getName());
        } else {
            sb.append(getQualifiedName());
        }
        return sb.toString();
    }

    /* access modifiers changed from: protected */
    @Override // org.dom4j.tree.AbstractNode
    public Node createXPathResult(Element element) {
        return new DefaultAttribute(element, getQName(), getValue());
    }
}
