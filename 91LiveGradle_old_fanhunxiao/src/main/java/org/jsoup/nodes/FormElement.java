package org.jsoup.nodes;

import org.jsoup.parser.Tag;
import org.jsoup.select.Elements;

public class FormElement extends Element {
    private final Elements elements = new Elements();

    public FormElement(Tag tag, String str, Attributes attributes) {
        super(tag, str, attributes);
    }

    public FormElement addElement(Element element) {
        this.elements.add(element);
        return this;
    }

    /* access modifiers changed from: protected */
    @Override // org.jsoup.nodes.Node
    public void removeChild(Node node) {
        super.removeChild(node);
        this.elements.remove(node);
    }

    @Override // org.jsoup.nodes.Node, org.jsoup.nodes.Node, org.jsoup.nodes.Element, org.jsoup.nodes.Element, org.jsoup.nodes.Element, java.lang.Object
    public FormElement clone() {
        return (FormElement) super.clone();
    }
}
