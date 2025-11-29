package org.dom4j.tree;

import org.dom4j.Element;

public class DefaultEntity extends FlyweightEntity {
    private Element parent;

    @Override // org.dom4j.Node, org.dom4j.tree.AbstractNode
    public boolean isReadOnly() {
        return false;
    }

    @Override // org.dom4j.Node, org.dom4j.tree.AbstractNode
    public boolean supportsParent() {
        return true;
    }

    public DefaultEntity(String str) {
        super(str);
    }

    public DefaultEntity(String str, String str2) {
        super(str, str2);
    }

    public DefaultEntity(Element element, String str, String str2) {
        super(str, str2);
        this.parent = element;
    }

    @Override // org.dom4j.Node, org.dom4j.tree.AbstractNode
    public void setName(String str) {
        this.name = str;
    }

    @Override // org.dom4j.tree.FlyweightEntity, org.dom4j.Node, org.dom4j.tree.AbstractNode
    public void setText(String str) {
        this.text = str;
    }

    @Override // org.dom4j.Node, org.dom4j.tree.AbstractNode
    public Element getParent() {
        return this.parent;
    }

    @Override // org.dom4j.Node, org.dom4j.tree.AbstractNode
    public void setParent(Element element) {
        this.parent = element;
    }
}
