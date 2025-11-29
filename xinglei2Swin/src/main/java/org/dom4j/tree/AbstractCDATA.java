package org.dom4j.tree;

import java.io.IOException;
import java.io.Writer;
import org.dom4j.CDATA;
import org.dom4j.Visitor;
import org.seamless.xml.DOM;

public abstract class AbstractCDATA extends AbstractCharacterData implements CDATA {
    public short getNodeType() {
        return (short) 4;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" [CDATA: \"");
        stringBuilder.append(getText());
        stringBuilder.append("\"]");
        return stringBuilder.toString();
    }

    public java.lang.String asXML() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r1 = this;
        r0 = new java.io.StringWriter;
        r0.<init>();
        r1.write(r0);	 Catch:{ IOException -> 0x0008 }
    L_0x0008:
        r0 = r0.toString();
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.dom4j.tree.AbstractCDATA.asXML():java.lang.String");
    }

    public void write(Writer writer) throws IOException {
        writer.write(DOM.CDATA_BEGIN);
        if (getText() != null) {
            writer.write(getText());
        }
        writer.write(DOM.CDATA_END);
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}
