package org.jsoup.nodes;

import org.jsoup.nodes.Document.OutputSettings;
import org.jsoup.parser.Tag;

public class PseudoTextElement extends Element {
    void outerHtmlHead(Appendable appendable, int i, OutputSettings outputSettings) {
    }

    void outerHtmlTail(Appendable appendable, int i, OutputSettings outputSettings) {
    }

    public PseudoTextElement(Tag tag, String str, Attributes attributes) {
        super(tag, str, attributes);
    }
}
