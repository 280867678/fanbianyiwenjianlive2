package org.dom4j.tree;

import org.dom4j.AbstractC20395i;
import org.dom4j.Namespace;
import org.dom4j.QName;

/* loaded from: classes.dex */
public class DefaultAttribute extends FlyweightAttribute {
    private AbstractC20395i parent;

    @Override // org.dom4j.tree.AbstractNode, org.dom4j.AbstractC20441m
    public boolean isReadOnly() {
        return false;
    }

    @Override // org.dom4j.tree.AbstractNode, org.dom4j.AbstractC20441m
    public boolean supportsParent() {
        return true;
    }

    public DefaultAttribute(QName qName) {
        super(qName);
    }

    public DefaultAttribute(QName qName, String str) {
        super(qName, str);
    }

    public DefaultAttribute(AbstractC20395i iVar, QName qName, String str) {
        super(qName, str);
        this.parent = iVar;
    }

    public DefaultAttribute(String str, String str2) {
        super(str, str2);
    }

    public DefaultAttribute(String str, String str2, Namespace namespace) {
        super(str, str2, namespace);
    }

    public DefaultAttribute(AbstractC20395i iVar, String str, String str2, Namespace namespace) {
        super(str, str2, namespace);
        this.parent = iVar;
    }

    @Override // org.dom4j.tree.AbstractAttribute, org.dom4j.AbstractC20362a
    public void setValue(String str) {
        this.value = str;
    }

    @Override // org.dom4j.tree.AbstractNode, org.dom4j.AbstractC20441m
    public AbstractC20395i getParent() {
        return this.parent;
    }

    @Override // org.dom4j.tree.AbstractNode, org.dom4j.AbstractC20441m
    public void setParent(AbstractC20395i iVar) {
        this.parent = iVar;
    }
}
