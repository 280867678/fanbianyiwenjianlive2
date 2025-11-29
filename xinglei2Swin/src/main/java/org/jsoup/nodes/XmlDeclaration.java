package org.jsoup.nodes;

import java.io.IOException;
import java.util.Iterator;
import org.jsoup.SerializationException;
import org.jsoup.helper.Validate;
import org.jsoup.internal.StringUtil;
import org.jsoup.nodes.Document.OutputSettings;

public class XmlDeclaration extends LeafNode {
    private final boolean isProcessingInstruction;

    public String nodeName() {
        return "#declaration";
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

    public XmlDeclaration(String str, boolean z) {
        Validate.notNull(str);
        this.value = str;
        this.isProcessingInstruction = z;
    }

    public String name() {
        return coreValue();
    }

    public String getWholeDeclaration() {
        Appendable borrowBuilder = StringUtil.borrowBuilder();
        try {
            getWholeDeclaration(borrowBuilder, new OutputSettings());
            return StringUtil.releaseBuilder(borrowBuilder).trim();
        } catch (Throwable e) {
            throw new SerializationException(e);
        }
    }

    private void getWholeDeclaration(Appendable appendable, OutputSettings outputSettings) throws IOException {
        Iterator it = attributes().iterator();
        while (it.hasNext()) {
            Attribute attribute = (Attribute) it.next();
            if (!attribute.getKey().equals(nodeName())) {
                appendable.append(' ');
                attribute.html(appendable, outputSettings);
            }
        }
    }

    void outerHtmlHead(Appendable appendable, int i, OutputSettings outputSettings) throws IOException {
        CharSequence charSequence = "!";
        String str = "?";
        appendable.append("<").append(this.isProcessingInstruction ? charSequence : str).append(coreValue());
        getWholeDeclaration(appendable, outputSettings);
        if (this.isProcessingInstruction == 0) {
            charSequence = str;
        }
        appendable.append(charSequence).append(">");
    }

    public String toString() {
        return outerHtml();
    }

    public XmlDeclaration clone() {
        return (XmlDeclaration) super.clone();
    }
}
