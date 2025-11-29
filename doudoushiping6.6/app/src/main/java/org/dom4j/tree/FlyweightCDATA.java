package org.dom4j.tree;

import org.dom4j.AbstractC20382c;
import org.dom4j.AbstractC20395i;
import org.dom4j.AbstractC20441m;

/* loaded from: classes.dex */
public class FlyweightCDATA extends AbstractCDATA implements AbstractC20382c {
    protected String text;

    public FlyweightCDATA(String str) {
        this.text = str;
    }

    @Override // org.dom4j.tree.AbstractNode, org.dom4j.AbstractC20441m
    public String getText() {
        return this.text;
    }

    @Override // org.dom4j.tree.AbstractNode
    protected AbstractC20441m createXPathResult(AbstractC20395i iVar) {
        return new DefaultCDATA(iVar, getText());
    }
}
