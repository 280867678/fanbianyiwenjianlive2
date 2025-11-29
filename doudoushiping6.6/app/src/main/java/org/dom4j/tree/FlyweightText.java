package org.dom4j.tree;

import org.dom4j.AbstractC20395i;
import org.dom4j.AbstractC20441m;
import org.dom4j.AbstractC20444p;

/* loaded from: classes.dex */
public class FlyweightText extends AbstractText implements AbstractC20444p {
    protected String text;

    public FlyweightText(String str) {
        this.text = str;
    }

    @Override // org.dom4j.tree.AbstractNode, org.dom4j.AbstractC20441m
    public String getText() {
        return this.text;
    }

    @Override // org.dom4j.tree.AbstractNode
    protected AbstractC20441m createXPathResult(AbstractC20395i iVar) {
        return new DefaultText(iVar, getText());
    }
}
