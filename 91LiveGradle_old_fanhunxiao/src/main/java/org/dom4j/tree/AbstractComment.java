package org.dom4j.tree;

import java.io.IOException;
import java.io.Writer;
import org.dom4j.Comment;
import org.dom4j.Element;
import org.dom4j.Visitor;

public abstract class AbstractComment extends AbstractCharacterData implements Comment {
    @Override // org.dom4j.Node, org.dom4j.tree.AbstractNode
    public short getNodeType() {
        return 8;
    }

    @Override // org.dom4j.Node, org.dom4j.tree.AbstractCharacterData
    public String getPath(Element element) {
        Element parent = getParent();
        if (parent == null || parent == element) {
            return "comment()";
        }
        return parent.getPath(element) + "/comment()";
    }

    @Override // org.dom4j.Node, org.dom4j.tree.AbstractCharacterData
    public String getUniquePath(Element element) {
        Element parent = getParent();
        if (parent == null || parent == element) {
            return "comment()";
        }
        return parent.getUniquePath(element) + "/comment()";
    }

    public String toString() {
        return super.toString() + " [Comment: \"" + getText() + "\"]";
    }

    @Override // org.dom4j.Node
    public String asXML() {
        return "<!--" + getText() + "-->";
    }

    @Override // org.dom4j.Node, org.dom4j.tree.AbstractNode
    public void write(Writer writer) throws IOException {
        writer.write("<!--");
        writer.write(getText());
        writer.write("-->");
    }

    @Override // org.dom4j.Node
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}
