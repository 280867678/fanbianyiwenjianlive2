package org.dom4j.tree;

import java.io.IOException;
import java.io.Writer;
import org.dom4j.Comment;
import org.dom4j.Element;
import org.dom4j.Visitor;

public abstract class AbstractComment extends AbstractCharacterData implements Comment {
    public short getNodeType() {
        return (short) 8;
    }

    public String getPath(Element element) {
        Object parent = getParent();
        if (parent == null || parent == element) {
            return "comment()";
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(parent.getPath(element));
        stringBuilder.append("/comment()");
        return stringBuilder.toString();
    }

    public String getUniquePath(Element element) {
        Object parent = getParent();
        if (parent == null || parent == element) {
            return "comment()";
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(parent.getUniquePath(element));
        stringBuilder.append("/comment()");
        return stringBuilder.toString();
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" [Comment: \"");
        stringBuilder.append(getText());
        stringBuilder.append("\"]");
        return stringBuilder.toString();
    }

    public String asXML() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("<!--");
        stringBuilder.append(getText());
        stringBuilder.append("-->");
        return stringBuilder.toString();
    }

    public void write(Writer writer) throws IOException {
        writer.write("<!--");
        writer.write(getText());
        writer.write("-->");
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}
