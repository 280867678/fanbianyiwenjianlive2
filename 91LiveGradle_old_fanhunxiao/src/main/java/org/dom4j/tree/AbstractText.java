package org.dom4j.tree;

import java.io.IOException;
import java.io.Writer;
import org.dom4j.Text;
import org.dom4j.Visitor;

public abstract class AbstractText extends AbstractCharacterData implements Text {
    @Override // org.dom4j.Node, org.dom4j.tree.AbstractNode
    public short getNodeType() {
        return 3;
    }

    public String toString() {
        return super.toString() + " [Text: \"" + getText() + "\"]";
    }

    @Override // org.dom4j.Node
    public String asXML() {
        return getText();
    }

    @Override // org.dom4j.Node, org.dom4j.tree.AbstractNode
    public void write(Writer writer) throws IOException {
        writer.write(getText());
    }

    @Override // org.dom4j.Node
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}
