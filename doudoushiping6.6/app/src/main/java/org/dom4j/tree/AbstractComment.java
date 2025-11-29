package org.dom4j.tree;

import java.io.IOException;
import java.io.Writer;
import org.dom4j.AbstractC20391e;
import org.dom4j.AbstractC20395i;
import org.dom4j.AbstractC20445q;

/* loaded from: classes.dex */
public abstract class AbstractComment extends AbstractCharacterData implements AbstractC20391e {
    @Override // org.dom4j.tree.AbstractNode, org.dom4j.AbstractC20441m
    public short getNodeType() {
        return (short) 8;
    }

    @Override // org.dom4j.tree.AbstractCharacterData, org.dom4j.AbstractC20441m
    public String getPath(AbstractC20395i iVar) {
        AbstractC20395i parent = getParent();
        if (parent == null || parent == iVar) {
            return "comment()";
        }
        return parent.getPath(iVar) + "/comment()";
    }

    @Override // org.dom4j.tree.AbstractCharacterData, org.dom4j.AbstractC20441m
    public String getUniquePath(AbstractC20395i iVar) {
        AbstractC20395i parent = getParent();
        if (parent == null || parent == iVar) {
            return "comment()";
        }
        return parent.getUniquePath(iVar) + "/comment()";
    }

    public String toString() {
        return super.toString() + " [Comment: \"" + getText() + "\"]";
    }

    @Override // org.dom4j.AbstractC20441m
    public String asXML() {
        return "<!--" + getText() + "-->";
    }

    @Override // org.dom4j.tree.AbstractNode, org.dom4j.AbstractC20441m
    public void write(Writer writer) throws IOException {
        writer.write("<!--");
        writer.write(getText());
        writer.write("-->");
    }

    @Override // org.dom4j.AbstractC20441m
    public void accept(AbstractC20445q qVar) {
        qVar.mo6151a(this);
    }
}
