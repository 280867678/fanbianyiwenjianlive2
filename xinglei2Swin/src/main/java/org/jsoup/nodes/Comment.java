package org.jsoup.nodes;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document.OutputSettings;
import org.jsoup.parser.Parser;

public class Comment extends LeafNode {
    public String nodeName() {
        return "#comment";
    }

    void outerHtmlTail(Appendable appendable, int i, OutputSettings outputSettings) {
    }

    public /* bridge */ /* synthetic */ String absUrl(String str) {
        return super.absUrl(str);
    }

    public /* bridge */ /* synthetic */ String attr(String str) {
        return super.attr(str);
    }

    public /* bridge */ /* synthetic */ Node attr(String str, String str2) {
        return super.attr(str, str2);
    }

    public /* bridge */ /* synthetic */ String baseUri() {
        return super.baseUri();
    }

    public /* bridge */ /* synthetic */ int childNodeSize() {
        return super.childNodeSize();
    }

    public /* bridge */ /* synthetic */ Node empty() {
        return super.empty();
    }

    public /* bridge */ /* synthetic */ boolean hasAttr(String str) {
        return super.hasAttr(str);
    }

    public /* bridge */ /* synthetic */ Node removeAttr(String str) {
        return super.removeAttr(str);
    }

    public Comment(String str) {
        this.value = str;
    }

    public String getData() {
        return coreValue();
    }

    public Comment setData(String str) {
        coreValue(str);
        return this;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    void outerHtmlHead(java.lang.Appendable r3, int r4, org.jsoup.nodes.Document.OutputSettings r5) throws java.io.IOException {
        /*
        r2 = this;
        r0 = r5.prettyPrint();
        if (r0 == 0) goto L_0x0027;
    L_0x0006:
        r0 = r2.siblingIndex();
        if (r0 != 0) goto L_0x001e;
    L_0x000c:
        r0 = r2.parentNode;
        r1 = r0 instanceof org.jsoup.nodes.Element;
        if (r1 == 0) goto L_0x001e;
    L_0x0012:
        r0 = (org.jsoup.nodes.Element) r0;
        r0 = r0.tag();
        r0 = r0.formatAsBlock();
        if (r0 != 0) goto L_0x0024;
    L_0x001e:
        r0 = r5.outline();
        if (r0 == 0) goto L_0x0027;
    L_0x0024:
        r2.indent(r3, r4, r5);
    L_0x0027:
        r4 = "<!--";
        r3 = r3.append(r4);
        r4 = r2.getData();
        r3 = r3.append(r4);
        r4 = "-->";
        r3.append(r4);
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.jsoup.nodes.Comment.outerHtmlHead(java.lang.Appendable, int, org.jsoup.nodes.Document$OutputSettings):void");
    }

    public String toString() {
        return outerHtml();
    }

    public Comment clone() {
        return (Comment) super.clone();
    }

    public boolean isXmlDeclaration() {
        String data = getData();
        if (data.length() > 1) {
            if (data.startsWith("!")) {
                return true;
            }
            if (data.startsWith("?")) {
                return true;
            }
        }
        return false;
    }

    public XmlDeclaration asXmlDeclaration() {
        String data = getData();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("<");
        stringBuilder.append(data.substring(1, data.length() - 1));
        stringBuilder.append(">");
        Node parse = Jsoup.parse(stringBuilder.toString(), baseUri(), Parser.xmlParser());
        if (parse.children().size() <= 0) {
            return null;
        }
        Element child = parse.child(0);
        XmlDeclaration xmlDeclaration = new XmlDeclaration(NodeUtils.parser(parse).settings().normalizeTag(child.tagName()), data.startsWith("!"));
        xmlDeclaration.attributes().addAll(child.attributes());
        return xmlDeclaration;
    }
}
