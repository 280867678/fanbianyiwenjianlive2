package org.dom4j.tree;

import java.io.IOException;
import java.io.Writer;
import org.dom4j.AbstractC20362a;
import org.dom4j.AbstractC20395i;
import org.dom4j.AbstractC20441m;
import org.dom4j.AbstractC20445q;
import org.dom4j.Namespace;

/* loaded from: classes.dex */
public abstract class AbstractAttribute extends AbstractNode implements AbstractC20362a {
    @Override // org.dom4j.tree.AbstractNode, org.dom4j.AbstractC20441m
    public short getNodeType() {
        return (short) 2;
    }

    @Override // org.dom4j.AbstractC20362a
    public void setNamespace(Namespace namespace) {
        throw new UnsupportedOperationException("This Attribute is read only and cannot be changed");
    }

    @Override // org.dom4j.tree.AbstractNode, org.dom4j.AbstractC20441m
    public String getText() {
        return getValue();
    }

    @Override // org.dom4j.tree.AbstractNode, org.dom4j.AbstractC20441m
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
        return super.toString() + " [Attribute: name " + getQualifiedName() + " value \"" + getValue() + "\"]";
    }

    @Override // org.dom4j.AbstractC20441m
    public String asXML() {
        return getQualifiedName() + "=\"" + getValue() + "\"";
    }

    @Override // org.dom4j.tree.AbstractNode, org.dom4j.AbstractC20441m
    public void write(Writer writer) throws IOException {
        writer.write(getQualifiedName());
        writer.write("=\"");
        writer.write(getValue());
        writer.write("\"");
    }

    @Override // org.dom4j.AbstractC20441m
    public void accept(AbstractC20445q qVar) {
        qVar.mo6153a(this);
    }

    @Override // org.dom4j.AbstractC20362a
    public Namespace getNamespace() {
        return getQName().getNamespace();
    }

    @Override // org.dom4j.tree.AbstractNode, org.dom4j.AbstractC20441m
    public String getName() {
        return getQName().getName();
    }

    @Override // org.dom4j.AbstractC20362a
    public String getNamespacePrefix() {
        return getQName().getNamespacePrefix();
    }

    public String getNamespaceURI() {
        return getQName().getNamespaceURI();
    }

    @Override // org.dom4j.AbstractC20362a
    public String getQualifiedName() {
        return getQName().getQualifiedName();
    }

    @Override // org.dom4j.AbstractC20441m
    public String getPath(AbstractC20395i iVar) {
        StringBuilder sb = new StringBuilder();
        AbstractC20395i parent = getParent();
        if (!(parent == null || parent == iVar)) {
            sb.append(parent.getPath(iVar));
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

    @Override // org.dom4j.AbstractC20441m
    public String getUniquePath(AbstractC20395i iVar) {
        StringBuilder sb = new StringBuilder();
        AbstractC20395i parent = getParent();
        if (!(parent == null || parent == iVar)) {
            sb.append(parent.getUniquePath(iVar));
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

    @Override // org.dom4j.tree.AbstractNode
    protected AbstractC20441m createXPathResult(AbstractC20395i iVar) {
        return new DefaultAttribute(iVar, getQName(), getValue());
    }
}
