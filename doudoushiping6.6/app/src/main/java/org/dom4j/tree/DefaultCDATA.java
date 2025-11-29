package org.dom4j.tree;

import org.dom4j.AbstractC20395i;

/* loaded from: classes.dex */
public class DefaultCDATA extends FlyweightCDATA {
    private AbstractC20395i parent;

    @Override // org.dom4j.tree.AbstractNode, org.dom4j.AbstractC20441m
    public boolean isReadOnly() {
        return false;
    }

    @Override // org.dom4j.tree.AbstractNode, org.dom4j.AbstractC20441m
    public boolean supportsParent() {
        return true;
    }

    public DefaultCDATA(String str) {
        super(str);
    }

    public DefaultCDATA(AbstractC20395i iVar, String str) {
        super(str);
        this.parent = iVar;
    }

    @Override // org.dom4j.tree.AbstractNode, org.dom4j.AbstractC20441m
    public void setText(String str) {
        this.text = str;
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
