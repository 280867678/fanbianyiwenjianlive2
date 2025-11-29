package org.dom4j.tree;

import com.alipay.sdk.sys.a;
import com.alipay.sdk.util.i;
import java.io.IOException;
import java.io.Writer;
import org.dom4j.Element;
import org.dom4j.Entity;
import org.dom4j.Visitor;

public abstract class AbstractEntity extends AbstractNode implements Entity {
    public short getNodeType() {
        return (short) 5;
    }

    public String getPath(Element element) {
        Object parent = getParent();
        if (parent == null || parent == element) {
            return "text()";
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(parent.getPath(element));
        stringBuilder.append("/text()");
        return stringBuilder.toString();
    }

    public String getUniquePath(Element element) {
        Object parent = getParent();
        if (parent == null || parent == element) {
            return "text()";
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(parent.getUniquePath(element));
        stringBuilder.append("/text()");
        return stringBuilder.toString();
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" [Entity: &");
        stringBuilder.append(getName());
        stringBuilder.append(";]");
        return stringBuilder.toString();
    }

    public String getStringValue() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(a.b);
        stringBuilder.append(getName());
        stringBuilder.append(i.b);
        return stringBuilder.toString();
    }

    public String asXML() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(a.b);
        stringBuilder.append(getName());
        stringBuilder.append(i.b);
        return stringBuilder.toString();
    }

    public void write(Writer writer) throws IOException {
        writer.write(a.b);
        writer.write(getName());
        writer.write(i.b);
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}
