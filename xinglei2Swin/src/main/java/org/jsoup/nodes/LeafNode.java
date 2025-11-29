package org.jsoup.nodes;

import java.util.Collections;
import java.util.List;
import org.jsoup.helper.Validate;

abstract class LeafNode extends Node {
    private static final List<Node> EmptyNodes = Collections.emptyList();
    Object value;

    public int childNodeSize() {
        return 0;
    }

    protected void doSetBaseUri(String str) {
    }

    public Node empty() {
        return this;
    }

    LeafNode() {
    }

    protected final boolean hasAttributes() {
        return this.value instanceof Attributes;
    }

    public final Attributes attributes() {
        ensureAttributes();
        return (Attributes) this.value;
    }

    private void ensureAttributes() {
        if (!hasAttributes()) {
            Object obj = this.value;
            Attributes attributes = new Attributes();
            this.value = attributes;
            if (obj != null) {
                attributes.put(nodeName(), (String) obj);
            }
        }
    }

    String coreValue() {
        return attr(nodeName());
    }

    void coreValue(String str) {
        attr(nodeName(), str);
    }

    public String attr(String str) {
        Validate.notNull(str);
        if (hasAttributes()) {
            return super.attr(str);
        }
        return str.equals(nodeName()) != null ? this.value : "";
    }

    public Node attr(String str, String str2) {
        if (hasAttributes() || !str.equals(nodeName())) {
            ensureAttributes();
            super.attr(str, str2);
        } else {
            this.value = str2;
        }
        return this;
    }

    public boolean hasAttr(String str) {
        ensureAttributes();
        return super.hasAttr(str);
    }

    public Node removeAttr(String str) {
        ensureAttributes();
        return super.removeAttr(str);
    }

    public String absUrl(String str) {
        ensureAttributes();
        return super.absUrl(str);
    }

    public String baseUri() {
        return hasParent() ? parent().baseUri() : "";
    }

    protected List<Node> ensureChildNodes() {
        return EmptyNodes;
    }

    protected LeafNode doClone(Node node) {
        LeafNode leafNode = (LeafNode) super.doClone(node);
        if (hasAttributes()) {
            leafNode.value = ((Attributes) this.value).clone();
        }
        return leafNode;
    }
}
