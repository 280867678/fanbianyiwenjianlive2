package org.dom4j.tree;

import org.dom4j.AbstractC20384d;
import org.dom4j.AbstractC20395i;

/* loaded from: classes.dex */
public abstract class AbstractCharacterData extends AbstractNode implements AbstractC20384d {
    @Override // org.dom4j.AbstractC20441m
    public String getPath(AbstractC20395i iVar) {
        AbstractC20395i parent = getParent();
        if (parent == null || parent == iVar) {
            return "text()";
        }
        return parent.getPath(iVar) + "/text()";
    }

    @Override // org.dom4j.AbstractC20441m
    public String getUniquePath(AbstractC20395i iVar) {
        AbstractC20395i parent = getParent();
        if (parent == null || parent == iVar) {
            return "text()";
        }
        return parent.getUniquePath(iVar) + "/text()";
    }

    @Override // org.dom4j.AbstractC20384d
    public void appendText(String str) {
        setText(getText() + str);
    }
}
