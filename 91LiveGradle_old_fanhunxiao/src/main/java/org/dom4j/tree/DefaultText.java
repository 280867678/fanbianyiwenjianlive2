package org.dom4j.tree;

import org.dom4j.Element;

public class DefaultText extends FlyweightText {
    private Element parent;

    @Override // org.dom4j.Node, org.dom4j.tree.AbstractNode
    public boolean isReadOnly() {
        return false;
    }

    @Override // org.dom4j.Node, org.dom4j.tree.AbstractNode
    public boolean supportsParent() {
        return true;
    }

    public DefaultText(String str) {
        super(str);
    }

    public DefaultText(Element element, String str) {
        super(str);
        this.parent = element;
    }

    @Override // org.dom4j.Node, org.dom4j.tree.AbstractNode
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
