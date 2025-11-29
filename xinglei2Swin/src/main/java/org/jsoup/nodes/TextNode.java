package org.jsoup.nodes;

import org.jsoup.helper.Validate;
import org.jsoup.internal.StringUtil;
import org.jsoup.nodes.Document.OutputSettings;

public class TextNode extends LeafNode {
    public String nodeName() {
        return "#text";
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

    public TextNode(String str) {
        this.value = str;
    }

    public String text() {
        return StringUtil.normaliseWhitespace(getWholeText());
    }

    public TextNode text(String str) {
        coreValue(str);
        return this;
    }

    public String getWholeText() {
        return coreValue();
    }

    public boolean isBlank() {
        return StringUtil.isBlank(coreValue());
    }

    public TextNode splitText(int i) {
        String coreValue = coreValue();
        Validate.isTrue(i >= 0, "Split offset must be not be negative");
        Validate.isTrue(i < coreValue.length(), "Split offset must not be greater than current text length");
        String substring = coreValue.substring(0, i);
        i = coreValue.substring(i);
        text(substring);
        TextNode textNode = new TextNode(i);
        if (parent() != 0) {
            parent().addChildren(siblingIndex() + 1, textNode);
        }
        return textNode;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    void outerHtmlHead(java.lang.Appendable r10, int r11, org.jsoup.nodes.Document.OutputSettings r12) throws java.io.IOException {
        /*
        r9 = this;
        r0 = r12.prettyPrint();
        if (r0 == 0) goto L_0x003d;
    L_0x0006:
        r1 = r9.siblingIndex();
        if (r1 != 0) goto L_0x0024;
    L_0x000c:
        r1 = r9.parentNode;
        r2 = r1 instanceof org.jsoup.nodes.Element;
        if (r2 == 0) goto L_0x0024;
    L_0x0012:
        r1 = (org.jsoup.nodes.Element) r1;
        r1 = r1.tag();
        r1 = r1.formatAsBlock();
        if (r1 == 0) goto L_0x0024;
    L_0x001e:
        r1 = r9.isBlank();
        if (r1 == 0) goto L_0x003a;
    L_0x0024:
        r1 = r12.outline();
        if (r1 == 0) goto L_0x003d;
    L_0x002a:
        r1 = r9.siblingNodes();
        r1 = r1.size();
        if (r1 <= 0) goto L_0x003d;
    L_0x0034:
        r1 = r9.isBlank();
        if (r1 != 0) goto L_0x003d;
    L_0x003a:
        r9.indent(r10, r11, r12);
    L_0x003d:
        r11 = 1;
        r1 = 0;
        if (r0 == 0) goto L_0x004b;
    L_0x0041:
        r2 = r9.parentNode;
        r2 = org.jsoup.nodes.Element.preserveWhitespace(r2);
        if (r2 != 0) goto L_0x004b;
    L_0x0049:
        r7 = 1;
        goto L_0x004c;
    L_0x004b:
        r7 = 0;
    L_0x004c:
        if (r0 == 0) goto L_0x0056;
    L_0x004e:
        r0 = r9.parentNode;
        r0 = r0 instanceof org.jsoup.nodes.Document;
        if (r0 == 0) goto L_0x0056;
    L_0x0054:
        r8 = 1;
        goto L_0x0057;
    L_0x0056:
        r8 = 0;
    L_0x0057:
        r4 = r9.coreValue();
        r6 = 0;
        r3 = r10;
        r5 = r12;
        org.jsoup.nodes.Entities.escape(r3, r4, r5, r6, r7, r8);
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.jsoup.nodes.TextNode.outerHtmlHead(java.lang.Appendable, int, org.jsoup.nodes.Document$OutputSettings):void");
    }

    public String toString() {
        return outerHtml();
    }

    public TextNode clone() {
        return (TextNode) super.clone();
    }

    public static TextNode createFromEncoded(String str) {
        return new TextNode(Entities.unescape(str));
    }

    static String normaliseWhitespace(String str) {
        return StringUtil.normaliseWhitespace(str);
    }

    static String stripLeadingWhitespace(String str) {
        return str.replaceFirst("^\\s+", "");
    }

    static boolean lastCharIsWhitespace(StringBuilder stringBuilder) {
        return stringBuilder.length() != 0 && stringBuilder.charAt(stringBuilder.length() - 1) == 32;
    }
}
