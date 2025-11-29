package org.dom4j.tree;

import org.dom4j.AbstractC20391e;
import org.dom4j.AbstractC20395i;
import org.dom4j.AbstractC20441m;

/* loaded from: classes.dex */
public class FlyweightComment extends AbstractComment implements AbstractC20391e {
    protected String text;

    public FlyweightComment(String str) {
        this.text = str;
    }

    @Override // org.dom4j.tree.AbstractNode, org.dom4j.AbstractC20441m
    public String getText() {
        return this.text;
    }

    @Override // org.dom4j.tree.AbstractNode
    protected AbstractC20441m createXPathResult(AbstractC20395i iVar) {
        return new DefaultComment(iVar, getText());
    }
}
