package org.dom4j.tree;

import java.io.IOException;
import java.io.Writer;
import org.dom4j.AbstractC20444p;
import org.dom4j.AbstractC20445q;

/* loaded from: classes.dex */
public abstract class AbstractText extends AbstractCharacterData implements AbstractC20444p {
    @Override // org.dom4j.tree.AbstractNode, org.dom4j.AbstractC20441m
    public short getNodeType() {
        return (short) 3;
    }

    public String toString() {
        return super.toString() + " [Text: \"" + getText() + "\"]";
    }

    @Override // org.dom4j.AbstractC20441m
    public String asXML() {
        return getText();
    }

    @Override // org.dom4j.tree.AbstractNode, org.dom4j.AbstractC20441m
    public void write(Writer writer) throws IOException {
        writer.write(getText());
    }

    @Override // org.dom4j.AbstractC20441m
    public void accept(AbstractC20445q qVar) {
        qVar.mo6145a(this);
    }
}
