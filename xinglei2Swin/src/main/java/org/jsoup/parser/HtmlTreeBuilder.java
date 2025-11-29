package org.jsoup.parser;

import com.alipay.sdk.cons.c;
import com.coremedia.iso.boxes.MetaBox;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.seven.movie.commonservice.api.ApiConstant.PHONE;
import com.seven.movie.commonservice.pay.bean.rep.PayResultp;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import java.io.Reader;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.List;
import org.bouncycastle.i18n.ErrorBundle;
import org.jsoup.helper.Validate;
import org.jsoup.internal.StringUtil;
import org.jsoup.nodes.Attributes;
import org.jsoup.nodes.CDataNode;
import org.jsoup.nodes.Comment;
import org.jsoup.nodes.DataNode;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.FormElement;
import org.jsoup.nodes.Node;
import org.jsoup.nodes.TextNode;

public class HtmlTreeBuilder extends TreeBuilder {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final int MaxScopeSearchDepth = 100;
    static final String[] TagSearchButton = new String[]{"button"};
    static final String[] TagSearchEndTags = new String[]{"dd", "dt", "li", "optgroup", "option", "p", "rp", "rt"};
    static final String[] TagSearchList = new String[]{"ol", "ul"};
    static final String[] TagSearchSelectScope = new String[]{"optgroup", "option"};
    static final String[] TagSearchSpecial = new String[]{PHONE.ADDRESS, "applet", "area", "article", "aside", "base", "basefont", "bgsound", "blockquote", TtmlNode.TAG_BODY, TtmlNode.TAG_BR, "button", "caption", TtmlNode.CENTER, "col", "colgroup", "command", "dd", ErrorBundle.DETAIL_ENTRY, "dir", TtmlNode.TAG_DIV, "dl", "dt", "embed", "fieldset", "figcaption", "figure", "footer", c.c, "frame", "frameset", "h1", "h2", "h3", "h4", "h5", "h6", TtmlNode.TAG_HEAD, TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_HEADER, "hgroup", "hr", PayResultp.HTML, "iframe", "img", "input", "isindex", "li", "link", "listing", "marquee", "menu", MetaBox.TYPE, "nav", "noembed", "noframes", "noscript", "object", "ol", "p", "param", "plaintext", "pre", "script", "section", "select", TtmlNode.TAG_STYLE, ErrorBundle.SUMMARY_ENTRY, "table", "tbody", "td", "textarea", "tfoot", "th", "thead", "title", "tr", "ul", "wbr", "xmp"};
    static final String[] TagSearchTableScope = new String[]{PayResultp.HTML, "table"};
    static final String[] TagsSearchInScope = new String[]{"applet", "caption", PayResultp.HTML, "marquee", "object", "table", "td", "th"};
    private boolean baseUriSetFromDoc;
    private Element contextElement;
    private EndTag emptyEnd;
    private FormElement formElement;
    private ArrayList<Element> formattingElements;
    private boolean fosterInserts;
    private boolean fragmentParsing;
    private boolean framesetOk;
    private Element headElement;
    private HtmlTreeBuilderState originalState;
    private List<String> pendingTableCharacters;
    private String[] specificScopeTarget = new String[]{null};
    private HtmlTreeBuilderState state;

    public /* bridge */ /* synthetic */ boolean processStartTag(String str, Attributes attributes) {
        return super.processStartTag(str, attributes);
    }

    ParseSettings defaultSettings() {
        return ParseSettings.htmlDefault;
    }

    protected void initialiseParse(Reader reader, String str, Parser parser) {
        super.initialiseParse(reader, str, parser);
        this.state = HtmlTreeBuilderState.Initial;
        this.originalState = null;
        this.baseUriSetFromDoc = false;
        this.headElement = null;
        this.formElement = null;
        this.contextElement = null;
        this.formattingElements = new ArrayList();
        this.pendingTableCharacters = new ArrayList();
        this.emptyEnd = new EndTag();
        this.framesetOk = true;
        this.fosterInserts = false;
        this.fragmentParsing = false;
    }

    List<Node> parseFragment(String str, Element element, String str2, Parser parser) {
        this.state = HtmlTreeBuilderState.Initial;
        initialiseParse(new StringReader(str), str2, parser);
        this.contextElement = element;
        this.fragmentParsing = true;
        if (element != null) {
            if (element.ownerDocument() != null) {
                this.doc.quirksMode(element.ownerDocument().quirksMode());
            }
            str = element.normalName();
            if (StringUtil.in(str, new String[]{"title", "textarea"}) != null) {
                this.tokeniser.transition(TokeniserState.Rcdata);
            } else if (StringUtil.in(str, new String[]{"iframe", "noembed", "noframes", TtmlNode.TAG_STYLE, "xmp"}) != null) {
                this.tokeniser.transition(TokeniserState.Rawtext);
            } else if (str.equals("script") != null) {
                this.tokeniser.transition(TokeniserState.ScriptData);
            } else if (str.equals("noscript") != null) {
                this.tokeniser.transition(TokeniserState.Data);
            } else if (str.equals("plaintext") != null) {
                this.tokeniser.transition(TokeniserState.Data);
            } else {
                this.tokeniser.transition(TokeniserState.Data);
            }
            str = new Element(Tag.valueOf(PayResultp.HTML, this.settings), str2);
            this.doc.appendChild(str);
            this.stack.add(str);
            resetInsertionMode();
            str2 = element.parents();
            str2.add(null, element);
            str2 = str2.iterator();
            while (str2.hasNext() != null) {
                Element element2 = (Element) str2.next();
                if (element2 instanceof FormElement) {
                    this.formElement = (FormElement) element2;
                    break;
                }
            }
        }
        str = null;
        runParser();
        if (element != null) {
            return str.childNodes();
        }
        return this.doc.childNodes();
    }

    protected boolean process(Token token) {
        this.currentToken = token;
        return this.state.process(token, this);
    }

    boolean process(Token token, HtmlTreeBuilderState htmlTreeBuilderState) {
        this.currentToken = token;
        return htmlTreeBuilderState.process(token, this);
    }

    void transition(HtmlTreeBuilderState htmlTreeBuilderState) {
        this.state = htmlTreeBuilderState;
    }

    HtmlTreeBuilderState state() {
        return this.state;
    }

    void markInsertionMode() {
        this.originalState = this.state;
    }

    HtmlTreeBuilderState originalState() {
        return this.originalState;
    }

    void framesetOk(boolean z) {
        this.framesetOk = z;
    }

    boolean framesetOk() {
        return this.framesetOk;
    }

    Document getDocument() {
        return this.doc;
    }

    String getBaseUri() {
        return this.baseUri;
    }

    void maybeSetBaseUri(Element element) {
        if (!this.baseUriSetFromDoc) {
            element = element.absUrl("href");
            if (element.length() != 0) {
                this.baseUri = element;
                this.baseUriSetFromDoc = true;
                this.doc.setBaseUri(element);
            }
        }
    }

    boolean isFragmentParsing() {
        return this.fragmentParsing;
    }

    void error(HtmlTreeBuilderState htmlTreeBuilderState) {
        if (this.parser.getErrors().canAddError()) {
            this.parser.getErrors().add(new ParseError(this.reader.pos(), "Unexpected token [%s] when in state [%s]", this.currentToken.tokenType(), htmlTreeBuilderState));
        }
    }

    Element insert(StartTag startTag) {
        Attributes attributes = startTag.attributes;
        if (!(attributes == null || attributes.isEmpty() || startTag.attributes.deduplicate(this.settings) <= 0)) {
            error("Duplicate attribute");
        }
        if (startTag.isSelfClosing()) {
            startTag = insertEmpty(startTag);
            this.stack.add(startTag);
            this.tokeniser.transition(TokeniserState.Data);
            this.tokeniser.emit(this.emptyEnd.reset().name(startTag.tagName()));
            return startTag;
        }
        Element element = new Element(Tag.valueOf(startTag.name(), this.settings), null, this.settings.normalizeAttributes(startTag.attributes));
        insert(element);
        return element;
    }

    Element insertStartTag(String str) {
        Element element = new Element(Tag.valueOf(str, this.settings), null);
        insert(element);
        return element;
    }

    void insert(Element element) {
        insertNode(element);
        this.stack.add(element);
    }

    Element insertEmpty(StartTag startTag) {
        Tag valueOf = Tag.valueOf(startTag.name(), this.settings);
        Node element = new Element(valueOf, null, this.settings.normalizeAttributes(startTag.attributes));
        insertNode(element);
        if (startTag.isSelfClosing() != null) {
            if (valueOf.isKnownTag() == null) {
                valueOf.setSelfClosing();
            } else if (valueOf.isEmpty() == null) {
                this.tokeniser.error("Tag cannot be self closing; not a void tag");
            }
        }
        return element;
    }

    FormElement insertForm(StartTag startTag, boolean z) {
        Node formElement = new FormElement(Tag.valueOf(startTag.name(), this.settings), null, this.settings.normalizeAttributes(startTag.attributes));
        setFormElement(formElement);
        insertNode(formElement);
        if (z) {
            this.stack.add(formElement);
        }
        return formElement;
    }

    void insert(Comment comment) {
        insertNode(new Comment(comment.getData()));
    }

    void insert(Character character) {
        Element currentElement = currentElement();
        if (currentElement == null) {
            currentElement = this.doc;
        }
        String normalName = currentElement.normalName();
        String data = character.getData();
        if (character.isCData() != null) {
            character = new CDataNode(data);
        } else {
            if (normalName.equals("script") == null) {
                if (normalName.equals(TtmlNode.TAG_STYLE) == null) {
                    character = new TextNode(data);
                }
            }
            character = new DataNode(data);
        }
        currentElement.appendChild(character);
    }

    private void insertNode(Node node) {
        if (this.stack.isEmpty()) {
            this.doc.appendChild(node);
        } else if (isFosterInserts()) {
            insertInFosterParent(node);
        } else {
            currentElement().appendChild(node);
        }
        if (node instanceof Element) {
            Element element = (Element) node;
            if (element.tag().isFormListed()) {
                FormElement formElement = this.formElement;
                if (formElement != null) {
                    formElement.addElement(element);
                }
            }
        }
    }

    Element pop() {
        return (Element) this.stack.remove(this.stack.size() - 1);
    }

    void push(Element element) {
        this.stack.add(element);
    }

    ArrayList<Element> getStack() {
        return this.stack;
    }

    boolean onStack(Element element) {
        return isElementInQueue(this.stack, element);
    }

    private boolean isElementInQueue(ArrayList<Element> arrayList, Element element) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((Element) arrayList.get(size)) == element) {
                return true;
            }
        }
        return null;
    }

    Element getFromStack(String str) {
        for (int size = this.stack.size() - 1; size >= 0; size--) {
            Element element = (Element) this.stack.get(size);
            if (element.normalName().equals(str)) {
                return element;
            }
        }
        return null;
    }

    boolean removeFromStack(Element element) {
        for (int size = this.stack.size() - 1; size >= 0; size--) {
            if (((Element) this.stack.get(size)) == element) {
                this.stack.remove(size);
                return true;
            }
        }
        return null;
    }

    Element popStackToClose(String str) {
        for (int size = this.stack.size() - 1; size >= 0; size--) {
            Element element = (Element) this.stack.get(size);
            this.stack.remove(size);
            if (element.normalName().equals(str)) {
                return element;
            }
        }
        return null;
    }

    void popStackToClose(String... strArr) {
        int size = this.stack.size() - 1;
        while (size >= 0) {
            Element element = (Element) this.stack.get(size);
            this.stack.remove(size);
            if (!StringUtil.inSorted(element.normalName(), strArr)) {
                size--;
            } else {
                return;
            }
        }
    }

    void popStackToBefore(String str) {
        int size = this.stack.size() - 1;
        while (size >= 0) {
            if (!((Element) this.stack.get(size)).normalName().equals(str)) {
                this.stack.remove(size);
                size--;
            } else {
                return;
            }
        }
    }

    void clearStackToTableContext() {
        clearStackToContext("table");
    }

    void clearStackToTableBodyContext() {
        clearStackToContext("tbody", "tfoot", "thead", "template");
    }

    void clearStackToTableRowContext() {
        clearStackToContext("tr", "template");
    }

    private void clearStackToContext(String... strArr) {
        int size = this.stack.size() - 1;
        while (size >= 0) {
            Element element = (Element) this.stack.get(size);
            if (!StringUtil.in(element.normalName(), strArr)) {
                if (!element.normalName().equals(PayResultp.HTML)) {
                    this.stack.remove(size);
                    size--;
                } else {
                    return;
                }
            }
            return;
        }
    }

    Element aboveOnStack(Element element) {
        for (int size = this.stack.size() - 1; size >= 0; size--) {
            if (((Element) this.stack.get(size)) == element) {
                return (Element) this.stack.get(size - 1);
            }
        }
        return null;
    }

    void insertOnStackAfter(Element element, Element element2) {
        element = this.stack.lastIndexOf(element);
        Validate.isTrue(element != -1);
        this.stack.add(element + 1, element2);
    }

    void replaceOnStack(Element element, Element element2) {
        replaceInQueue(this.stack, element, element2);
    }

    private void replaceInQueue(ArrayList<Element> arrayList, Element element, Element element2) {
        element = arrayList.lastIndexOf(element);
        Validate.isTrue(element != -1);
        arrayList.set(element, element2);
    }

    void resetInsertionMode() {
        int size = this.stack.size() - 1;
        Object obj = null;
        while (size >= 0) {
            Element element = (Element) this.stack.get(size);
            if (size == 0) {
                element = this.contextElement;
                obj = 1;
            }
            String normalName = element.normalName();
            if ("select".equals(normalName)) {
                transition(HtmlTreeBuilderState.InSelect);
                return;
            }
            if (!"td".equals(normalName)) {
                if (!"th".equals(normalName) || obj != null) {
                    if ("tr".equals(normalName)) {
                        transition(HtmlTreeBuilderState.InRow);
                        return;
                    }
                    if (!("tbody".equals(normalName) || "thead".equals(normalName))) {
                        if (!"tfoot".equals(normalName)) {
                            if ("caption".equals(normalName)) {
                                transition(HtmlTreeBuilderState.InCaption);
                                return;
                            } else if ("colgroup".equals(normalName)) {
                                transition(HtmlTreeBuilderState.InColumnGroup);
                                return;
                            } else if ("table".equals(normalName)) {
                                transition(HtmlTreeBuilderState.InTable);
                                return;
                            } else if (TtmlNode.TAG_HEAD.equals(normalName)) {
                                transition(HtmlTreeBuilderState.InBody);
                                return;
                            } else if (TtmlNode.TAG_BODY.equals(normalName)) {
                                transition(HtmlTreeBuilderState.InBody);
                                return;
                            } else if ("frameset".equals(normalName)) {
                                transition(HtmlTreeBuilderState.InFrameset);
                                return;
                            } else if (PayResultp.HTML.equals(normalName)) {
                                transition(HtmlTreeBuilderState.BeforeHead);
                                return;
                            } else if (obj != null) {
                                transition(HtmlTreeBuilderState.InBody);
                                return;
                            } else {
                                size--;
                            }
                        }
                    }
                    transition(HtmlTreeBuilderState.InTableBody);
                    return;
                }
            }
            transition(HtmlTreeBuilderState.InCell);
            return;
        }
    }

    private boolean inSpecificScope(String str, String[] strArr, String[] strArr2) {
        String[] strArr3 = this.specificScopeTarget;
        strArr3[0] = str;
        return inSpecificScope(strArr3, strArr, strArr2);
    }

    private boolean inSpecificScope(String[] strArr, String[] strArr2, String[] strArr3) {
        int size = this.stack.size() - 1;
        r2 = size > 100 ? size - 100 : 0;
        while (size >= r2) {
            String normalName = ((Element) this.stack.get(size)).normalName();
            if (StringUtil.inSorted(normalName, strArr)) {
                return true;
            }
            if (StringUtil.inSorted(normalName, strArr2)) {
                return false;
            }
            if (strArr3 != null && StringUtil.inSorted(normalName, strArr3)) {
                return false;
            }
            size--;
        }
        return false;
    }

    boolean inScope(String[] strArr) {
        return inSpecificScope(strArr, TagsSearchInScope, null);
    }

    boolean inScope(String str) {
        return inScope(str, null);
    }

    boolean inScope(String str, String[] strArr) {
        return inSpecificScope(str, TagsSearchInScope, strArr);
    }

    boolean inListItemScope(String str) {
        return inScope(str, TagSearchList);
    }

    boolean inButtonScope(String str) {
        return inScope(str, TagSearchButton);
    }

    boolean inTableScope(String str) {
        return inSpecificScope(str, TagSearchTableScope, null);
    }

    boolean inSelectScope(String str) {
        for (int size = this.stack.size() - 1; size >= 0; size--) {
            String normalName = ((Element) this.stack.get(size)).normalName();
            if (normalName.equals(str)) {
                return true;
            }
            if (!StringUtil.inSorted(normalName, TagSearchSelectScope)) {
                return false;
            }
        }
        Validate.fail("Should not be reachable");
        return false;
    }

    void setHeadElement(Element element) {
        this.headElement = element;
    }

    Element getHeadElement() {
        return this.headElement;
    }

    boolean isFosterInserts() {
        return this.fosterInserts;
    }

    void setFosterInserts(boolean z) {
        this.fosterInserts = z;
    }

    FormElement getFormElement() {
        return this.formElement;
    }

    void setFormElement(FormElement formElement) {
        this.formElement = formElement;
    }

    void newPendingTableCharacters() {
        this.pendingTableCharacters = new ArrayList();
    }

    List<String> getPendingTableCharacters() {
        return this.pendingTableCharacters;
    }

    void generateImpliedEndTags(String str) {
        while (str != null && !currentElement().normalName().equals(str) && StringUtil.inSorted(currentElement().normalName(), TagSearchEndTags)) {
            pop();
        }
    }

    void generateImpliedEndTags() {
        generateImpliedEndTags(null);
    }

    boolean isSpecial(Element element) {
        return StringUtil.inSorted(element.normalName(), TagSearchSpecial);
    }

    Element lastFormattingElement() {
        if (this.formattingElements.size() <= 0) {
            return null;
        }
        ArrayList arrayList = this.formattingElements;
        return (Element) arrayList.get(arrayList.size() - 1);
    }

    Element removeLastFormattingElement() {
        int size = this.formattingElements.size();
        return size > 0 ? (Element) this.formattingElements.remove(size - 1) : null;
    }

    void pushActiveFormattingElements(Element element) {
        int i = 0;
        for (int size = this.formattingElements.size() - 1; size >= 0; size--) {
            Element element2 = (Element) this.formattingElements.get(size);
            if (element2 == null) {
                break;
            }
            if (isSameFormattingElement(element, element2)) {
                i++;
            }
            if (i == 3) {
                this.formattingElements.remove(size);
                break;
            }
        }
        this.formattingElements.add(element);
    }

    private boolean isSameFormattingElement(Element element, Element element2) {
        return (!element.normalName().equals(element2.normalName()) || element.attributes().equals(element2.attributes()) == null) ? null : true;
    }

    void reconstructFormattingElements() {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r7 = this;
        r0 = r7.lastFormattingElement();
        if (r0 == 0) goto L_0x0058;
    L_0x0006:
        r1 = r7.onStack(r0);
        if (r1 == 0) goto L_0x000d;
    L_0x000c:
        goto L_0x0058;
    L_0x000d:
        r1 = r7.formattingElements;
        r1 = r1.size();
        r2 = 1;
        r1 = r1 - r2;
        r3 = r0;
        r0 = r1;
    L_0x0017:
        r4 = 0;
        if (r0 != 0) goto L_0x001b;
    L_0x001a:
        goto L_0x002e;
    L_0x001b:
        r3 = r7.formattingElements;
        r0 = r0 + -1;
        r3 = r3.get(r0);
        r3 = (org.jsoup.nodes.Element) r3;
        if (r3 == 0) goto L_0x002d;
    L_0x0027:
        r5 = r7.onStack(r3);
        if (r5 == 0) goto L_0x0017;
    L_0x002d:
        r2 = 0;
    L_0x002e:
        if (r2 != 0) goto L_0x003b;
    L_0x0030:
        r2 = r7.formattingElements;
        r0 = r0 + 1;
        r2 = r2.get(r0);
        r2 = (org.jsoup.nodes.Element) r2;
        r3 = r2;
    L_0x003b:
        org.jsoup.helper.Validate.notNull(r3);
        r2 = r3.normalName();
        r2 = r7.insertStartTag(r2);
        r5 = r2.attributes();
        r6 = r3.attributes();
        r5.addAll(r6);
        r5 = r7.formattingElements;
        r5.set(r0, r2);
        if (r0 != r1) goto L_0x002d;
    L_0x0058:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.jsoup.parser.HtmlTreeBuilder.reconstructFormattingElements():void");
    }

    void clearFormattingElementsToLastMarker() {
        while (!this.formattingElements.isEmpty()) {
            if (removeLastFormattingElement() == null) {
                return;
            }
        }
    }

    void removeFromActiveFormattingElements(Element element) {
        for (int size = this.formattingElements.size() - 1; size >= 0; size--) {
            if (((Element) this.formattingElements.get(size)) == element) {
                this.formattingElements.remove(size);
                return;
            }
        }
    }

    boolean isInActiveFormattingElements(Element element) {
        return isElementInQueue(this.formattingElements, element);
    }

    Element getActiveFormattingElement(String str) {
        int size = this.formattingElements.size() - 1;
        while (size >= 0) {
            Element element = (Element) this.formattingElements.get(size);
            if (element == null) {
                break;
            } else if (element.normalName().equals(str)) {
                return element;
            } else {
                size--;
            }
        }
        return null;
    }

    void replaceActiveFormattingElement(Element element, Element element2) {
        replaceInQueue(this.formattingElements, element, element2);
    }

    void insertMarkerToFormattingElements() {
        this.formattingElements.add(null);
    }

    void insertInFosterParent(Node node) {
        Element element;
        Element fromStack = getFromStack("table");
        int i = 0;
        if (fromStack == null) {
            element = (Element) this.stack.get(0);
        } else if (fromStack.parent() != null) {
            element = fromStack.parent();
            i = 1;
        } else {
            element = aboveOnStack(fromStack);
        }
        if (i != 0) {
            Validate.notNull(fromStack);
            fromStack.before(node);
            return;
        }
        element.appendChild(node);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("TreeBuilder{currentToken=");
        stringBuilder.append(this.currentToken);
        stringBuilder.append(", state=");
        stringBuilder.append(this.state);
        stringBuilder.append(", currentElement=");
        stringBuilder.append(currentElement());
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}
