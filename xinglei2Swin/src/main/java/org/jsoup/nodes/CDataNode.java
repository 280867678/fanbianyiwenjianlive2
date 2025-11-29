package org.jsoup.nodes;

import java.io.IOException;
import org.jsoup.UncheckedIOException;
import org.jsoup.nodes.Document.OutputSettings;
import org.seamless.xml.DOM;

public class CDataNode extends TextNode {
    public String nodeName() {
        return "#cdata";
    }

    public CDataNode(String str) {
        super(str);
    }

    public String text() {
        return getWholeText();
    }

    void outerHtmlHead(Appendable appendable, int i, OutputSettings outputSettings) throws IOException {
        appendable.append(DOM.CDATA_BEGIN).append(getWholeText());
    }

    void outerHtmlTail(Appendable appendable, int i, OutputSettings outputSettings) {
        try {
            appendable.append(DOM.CDATA_END);
        } catch (Appendable appendable2) {
            throw new UncheckedIOException(appendable2);
        }
    }

    public CDataNode clone() {
        return (CDataNode) super.clone();
    }
}
