package org.jsoup.nodes;

import com.coremedia.iso.boxes.MetaBox;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.seven.movie.commonservice.pay.bean.rep.PayResultp;
import com.slzhibo.library.utils.ConstantUtils;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayList;
import java.util.List;
import org.eclipse.jetty.util.StringUtil;
import org.jsoup.helper.Validate;
import org.jsoup.nodes.Entities.EscapeMode;
import org.jsoup.parser.ParseSettings;
import org.jsoup.parser.Parser;
import org.jsoup.parser.Tag;

public class Document extends Element {
    private String location;
    private OutputSettings outputSettings = new OutputSettings();
    private Parser parser;
    private QuirksMode quirksMode = QuirksMode.noQuirks;
    private boolean updateMetaCharset = false;

    public static class OutputSettings implements Cloneable {
        private Charset charset;
        CoreCharset coreCharset;
        private ThreadLocal<CharsetEncoder> encoderThreadLocal = new ThreadLocal();
        private EscapeMode escapeMode = EscapeMode.base;
        private int indentAmount = 1;
        private boolean outline = false;
        private boolean prettyPrint = true;
        private Syntax syntax = Syntax.html;

        public enum Syntax {
            html,
            xml
        }

        public OutputSettings() {
            charset(Charset.forName(StringUtil.__UTF8Alt));
        }

        public EscapeMode escapeMode() {
            return this.escapeMode;
        }

        public OutputSettings escapeMode(EscapeMode escapeMode) {
            this.escapeMode = escapeMode;
            return this;
        }

        public Charset charset() {
            return this.charset;
        }

        public OutputSettings charset(Charset charset) {
            this.charset = charset;
            return this;
        }

        public OutputSettings charset(String str) {
            charset(Charset.forName(str));
            return this;
        }

        CharsetEncoder prepareEncoder() {
            CharsetEncoder newEncoder = this.charset.newEncoder();
            this.encoderThreadLocal.set(newEncoder);
            this.coreCharset = CoreCharset.byName(newEncoder.charset().name());
            return newEncoder;
        }

        CharsetEncoder encoder() {
            CharsetEncoder charsetEncoder = (CharsetEncoder) this.encoderThreadLocal.get();
            return charsetEncoder != null ? charsetEncoder : prepareEncoder();
        }

        public Syntax syntax() {
            return this.syntax;
        }

        public OutputSettings syntax(Syntax syntax) {
            this.syntax = syntax;
            return this;
        }

        public boolean prettyPrint() {
            return this.prettyPrint;
        }

        public OutputSettings prettyPrint(boolean z) {
            this.prettyPrint = z;
            return this;
        }

        public boolean outline() {
            return this.outline;
        }

        public OutputSettings outline(boolean z) {
            this.outline = z;
            return this;
        }

        public int indentAmount() {
            return this.indentAmount;
        }

        public OutputSettings indentAmount(int i) {
            Validate.isTrue(i >= 0);
            this.indentAmount = i;
            return this;
        }

        public OutputSettings clone() {
            try {
                OutputSettings outputSettings = (OutputSettings) super.clone();
                outputSettings.charset(this.charset.name());
                outputSettings.escapeMode = EscapeMode.valueOf(this.escapeMode.name());
                return outputSettings;
            } catch (Throwable e) {
                throw new RuntimeException(e);
            }
        }
    }

    public enum QuirksMode {
        noQuirks,
        quirks,
        limitedQuirks
    }

    public String nodeName() {
        return "#document";
    }

    public Document(String str) {
        super(Tag.valueOf("#root", ParseSettings.htmlDefault), str);
        this.location = str;
    }

    public static Document createShell(String str) {
        Validate.notNull(str);
        Element document = new Document(str);
        document.parser = document.parser();
        str = document.appendElement(PayResultp.HTML);
        str.appendElement(TtmlNode.TAG_HEAD);
        str.appendElement(TtmlNode.TAG_BODY);
        return document;
    }

    public String location() {
        return this.location;
    }

    public DocumentType documentType() {
        for (Node node : this.childNodes) {
            if (!(node instanceof DocumentType)) {
                if (!(node instanceof LeafNode)) {
                    break;
                }
            }
            return (DocumentType) node;
        }
        return null;
    }

    public Element head() {
        return findFirstElementByTagName(TtmlNode.TAG_HEAD, this);
    }

    public Element body() {
        return findFirstElementByTagName(TtmlNode.TAG_BODY, this);
    }

    public String title() {
        Element first = getElementsByTag("title").first();
        return first != null ? org.jsoup.internal.StringUtil.normaliseWhitespace(first.text()).trim() : "";
    }

    public void title(String str) {
        Validate.notNull(str);
        String str2 = "title";
        Element first = getElementsByTag(str2).first();
        if (first == null) {
            head().appendElement(str2).text(str);
        } else {
            first.text(str);
        }
    }

    public Element createElement(String str) {
        return new Element(Tag.valueOf(str, ParseSettings.preserveCase), baseUri());
    }

    public Document normalise() {
        String str = PayResultp.HTML;
        Element findFirstElementByTagName = findFirstElementByTagName(str, this);
        if (findFirstElementByTagName == null) {
            findFirstElementByTagName = appendElement(str);
        }
        Element head = head();
        String str2 = TtmlNode.TAG_HEAD;
        if (head == null) {
            findFirstElementByTagName.prependElement(str2);
        }
        head = body();
        String str3 = TtmlNode.TAG_BODY;
        if (head == null) {
            findFirstElementByTagName.appendElement(str3);
        }
        normaliseTextNodes(head());
        normaliseTextNodes(findFirstElementByTagName);
        normaliseTextNodes(this);
        normaliseStructure(str2, findFirstElementByTagName);
        normaliseStructure(str3, findFirstElementByTagName);
        ensureMetaCharsetElement();
        return this;
    }

    private void normaliseTextNodes(Element element) {
        Node node;
        List arrayList = new ArrayList();
        for (Node node2 : element.childNodes) {
            if (node2 instanceof TextNode) {
                TextNode textNode = (TextNode) node2;
                if (!textNode.isBlank()) {
                    arrayList.add(textNode);
                }
            }
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            node2 = (Node) arrayList.get(size);
            element.removeChild(node2);
            body().prependChild(new TextNode(ConstantUtils.PLACEHOLDER_STR_ONE));
            body().prependChild(node2);
        }
    }

    private void normaliseStructure(String str, Element element) {
        str = getElementsByTag(str);
        Node first = str.first();
        int i = 1;
        if (str.size() > 1) {
            List<Node> arrayList = new ArrayList();
            while (i < str.size()) {
                Node node = (Node) str.get(i);
                arrayList.addAll(node.ensureChildNodes());
                node.remove();
                i++;
            }
            for (Node appendChild : arrayList) {
                first.appendChild(appendChild);
            }
        }
        if (first.parent().equals(element) == null) {
            element.appendChild(first);
        }
    }

    private Element findFirstElementByTagName(String str, Node node) {
        if (node.nodeName().equals(str)) {
            return (Element) node;
        }
        int childNodeSize = node.childNodeSize();
        for (int i = 0; i < childNodeSize; i++) {
            Element findFirstElementByTagName = findFirstElementByTagName(str, node.childNode(i));
            if (findFirstElementByTagName != null) {
                return findFirstElementByTagName;
            }
        }
        return null;
    }

    public String outerHtml() {
        return super.html();
    }

    public Element text(String str) {
        body().text(str);
        return this;
    }

    public void charset(Charset charset) {
        updateMetaCharsetElement(true);
        this.outputSettings.charset(charset);
        ensureMetaCharsetElement();
    }

    public Charset charset() {
        return this.outputSettings.charset();
    }

    public void updateMetaCharsetElement(boolean z) {
        this.updateMetaCharset = z;
    }

    public boolean updateMetaCharsetElement() {
        return this.updateMetaCharset;
    }

    public Document clone() {
        Document document = (Document) super.clone();
        document.outputSettings = this.outputSettings.clone();
        return document;
    }

    private void ensureMetaCharsetElement() {
        if (this.updateMetaCharset) {
            Syntax syntax = outputSettings().syntax();
            if (syntax == Syntax.html) {
                Element first = select("meta[charset]").first();
                String str = "charset";
                if (first != null) {
                    first.attr(str, charset().displayName());
                } else {
                    first = head();
                    if (first != null) {
                        first.appendElement(MetaBox.TYPE).attr(str, charset().displayName());
                    }
                }
                select("meta[name=charset]").remove();
            } else if (syntax == Syntax.xml) {
                Node node = (Node) childNodes().get(0);
                String str2 = "encoding";
                String str3 = "1.0";
                String str4 = "xml";
                String str5 = "version";
                if (node instanceof XmlDeclaration) {
                    XmlDeclaration xmlDeclaration = (XmlDeclaration) node;
                    if (xmlDeclaration.name().equals(str4)) {
                        xmlDeclaration.attr(str2, charset().displayName());
                        if (xmlDeclaration.attr(str5) != null) {
                            xmlDeclaration.attr(str5, str3);
                            return;
                        }
                        return;
                    }
                    node = new XmlDeclaration(str4, false);
                    node.attr(str5, str3);
                    node.attr(str2, charset().displayName());
                    prependChild(node);
                    return;
                }
                node = new XmlDeclaration(str4, false);
                node.attr(str5, str3);
                node.attr(str2, charset().displayName());
                prependChild(node);
            }
        }
    }

    public OutputSettings outputSettings() {
        return this.outputSettings;
    }

    public Document outputSettings(OutputSettings outputSettings) {
        Validate.notNull(outputSettings);
        this.outputSettings = outputSettings;
        return this;
    }

    public QuirksMode quirksMode() {
        return this.quirksMode;
    }

    public Document quirksMode(QuirksMode quirksMode) {
        this.quirksMode = quirksMode;
        return this;
    }

    public Parser parser() {
        return this.parser;
    }

    public Document parser(Parser parser) {
        this.parser = parser;
        return this;
    }
}
