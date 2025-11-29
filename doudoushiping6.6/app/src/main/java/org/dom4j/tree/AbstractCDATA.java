package org.dom4j.tree;

import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import org.dom4j.AbstractC20382c;
import org.dom4j.AbstractC20445q;
import org.seamless.xml.AbstractC21512b;

/* loaded from: classes.dex */
public abstract class AbstractCDATA extends AbstractCharacterData implements AbstractC20382c {
    @Override // org.dom4j.tree.AbstractNode, org.dom4j.AbstractC20441m
    public short getNodeType() {
        return (short) 4;
    }

    public String toString() {
        return super.toString() + " [CDATA: \"" + getText() + "\"]";
    }

    @Override // org.dom4j.AbstractC20441m
    public String asXML() {
        StringWriter stringWriter = new StringWriter();
        try {
            write(stringWriter);
        } catch (IOException unused) {
        }
        return stringWriter.toString();
    }

    @Override // org.dom4j.tree.AbstractNode, org.dom4j.AbstractC20441m
    public void write(Writer writer) throws IOException {
        writer.write(AbstractC21512b.CDATA_BEGIN);
        if (getText() != null) {
            writer.write(getText());
        }
        writer.write(AbstractC21512b.CDATA_END);
    }

    @Override // org.dom4j.AbstractC20441m
    public void accept(AbstractC20445q qVar) {
        qVar.mo6152a(this);
    }
}
