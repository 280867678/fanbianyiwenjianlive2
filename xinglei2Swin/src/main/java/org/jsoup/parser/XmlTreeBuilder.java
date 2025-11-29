package org.jsoup.parser;

import java.io.Reader;
import java.io.StringReader;
import java.util.List;
import org.jsoup.helper.Validate;
import org.jsoup.nodes.Attributes;
import org.jsoup.nodes.CDataNode;
import org.jsoup.nodes.Comment;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Document.OutputSettings.Syntax;
import org.jsoup.nodes.DocumentType;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.Node;
import org.jsoup.nodes.TextNode;
import org.jsoup.parser.Token.TokenType;

public class XmlTreeBuilder extends TreeBuilder {

    /* renamed from: org.jsoup.parser.XmlTreeBuilder$1 */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$jsoup$parser$Token$TokenType = new int[TokenType.values().length];

        static {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r0 = org.jsoup.parser.Token.TokenType.values();
            r0 = r0.length;
            r0 = new int[r0];
            $SwitchMap$org$jsoup$parser$Token$TokenType = r0;
            r0 = $SwitchMap$org$jsoup$parser$Token$TokenType;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = org.jsoup.parser.Token.TokenType.StartTag;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0014 }
            r2 = 1;	 Catch:{ NoSuchFieldError -> 0x0014 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0014 }
        L_0x0014:
            r0 = $SwitchMap$org$jsoup$parser$Token$TokenType;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = org.jsoup.parser.Token.TokenType.EndTag;	 Catch:{ NoSuchFieldError -> 0x001f }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x001f }
            r2 = 2;	 Catch:{ NoSuchFieldError -> 0x001f }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x001f }
        L_0x001f:
            r0 = $SwitchMap$org$jsoup$parser$Token$TokenType;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = org.jsoup.parser.Token.TokenType.Comment;	 Catch:{ NoSuchFieldError -> 0x002a }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x002a }
            r2 = 3;	 Catch:{ NoSuchFieldError -> 0x002a }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x002a }
        L_0x002a:
            r0 = $SwitchMap$org$jsoup$parser$Token$TokenType;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r1 = org.jsoup.parser.Token.TokenType.Character;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0035 }
            r2 = 4;	 Catch:{ NoSuchFieldError -> 0x0035 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0035 }
        L_0x0035:
            r0 = $SwitchMap$org$jsoup$parser$Token$TokenType;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r1 = org.jsoup.parser.Token.TokenType.Doctype;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0040 }
            r2 = 5;	 Catch:{ NoSuchFieldError -> 0x0040 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0040 }
        L_0x0040:
            r0 = $SwitchMap$org$jsoup$parser$Token$TokenType;	 Catch:{ NoSuchFieldError -> 0x004b }
            r1 = org.jsoup.parser.Token.TokenType.EOF;	 Catch:{ NoSuchFieldError -> 0x004b }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x004b }
            r2 = 6;	 Catch:{ NoSuchFieldError -> 0x004b }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x004b }
        L_0x004b:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: org.jsoup.parser.XmlTreeBuilder.1.<clinit>():void");
        }
    }

    public /* bridge */ /* synthetic */ boolean processStartTag(String str, Attributes attributes) {
        return super.processStartTag(str, attributes);
    }

    ParseSettings defaultSettings() {
        return ParseSettings.preserveCase;
    }

    protected void initialiseParse(Reader reader, String str, Parser parser) {
        super.initialiseParse(reader, str, parser);
        this.stack.add(this.doc);
        this.doc.outputSettings().syntax(Syntax.xml);
    }

    Document parse(Reader reader, String str) {
        return parse(reader, str, new Parser(this));
    }

    Document parse(String str, String str2) {
        return parse(new StringReader(str), str2, new Parser(this));
    }

    protected boolean process(Token token) {
        switch (AnonymousClass1.$SwitchMap$org$jsoup$parser$Token$TokenType[token.type.ordinal()]) {
            case 1:
                insert(token.asStartTag());
                break;
            case 2:
                popStackToClose(token.asEndTag());
                break;
            case 3:
                insert(token.asComment());
                break;
            case 4:
                insert(token.asCharacter());
                break;
            case 5:
                insert(token.asDoctype());
                break;
            case 6:
                break;
            default:
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unexpected token type: ");
                stringBuilder.append(token.type);
                Validate.fail(stringBuilder.toString());
                break;
        }
        return true;
    }

    private void insertNode(Node node) {
        currentElement().appendChild(node);
    }

    Element insert(StartTag startTag) {
        Tag valueOf = Tag.valueOf(startTag.name(), this.settings);
        Attributes attributes = startTag.attributes;
        if (attributes != null) {
            attributes.deduplicate(this.settings);
        }
        Node element = new Element(valueOf, null, this.settings.normalizeAttributes(startTag.attributes));
        insertNode(element);
        if (startTag.isSelfClosing() == null) {
            this.stack.add(element);
        } else if (valueOf.isKnownTag() == null) {
            valueOf.setSelfClosing();
        }
        return element;
    }

    void insert(Comment comment) {
        Comment comment2 = new Comment(comment.getData());
        if (!(comment.bogus == null || comment2.isXmlDeclaration() == null)) {
            comment = comment2.asXmlDeclaration();
            if (comment != null) {
                insertNode(comment);
            }
        }
        comment = comment2;
        insertNode(comment);
    }

    void insert(Character character) {
        String data = character.getData();
        insertNode(character.isCData() != null ? new CDataNode(data) : new TextNode(data));
    }

    void insert(Doctype doctype) {
        Node documentType = new DocumentType(this.settings.normalizeTag(doctype.getName()), doctype.getPublicIdentifier(), doctype.getSystemIdentifier());
        documentType.setPubSysKey(doctype.getPubSysKey());
        insertNode(documentType);
    }

    private void popStackToClose(EndTag endTag) {
        Element element;
        endTag = this.settings.normalizeTag(endTag.tagName);
        for (int size = this.stack.size() - 1; size >= 0; size--) {
            element = (Element) this.stack.get(size);
            if (element.nodeName().equals(endTag)) {
                break;
            }
        }
        element = null;
        if (element != null) {
            for (endTag = this.stack.size() - 1; endTag >= null; endTag--) {
                Element element2 = (Element) this.stack.get(endTag);
                this.stack.remove(endTag);
                if (element2 == element) {
                    break;
                }
            }
        }
    }

    List<Node> parseFragment(String str, String str2, Parser parser) {
        initialiseParse(new StringReader(str), str2, parser);
        runParser();
        return this.doc.childNodes();
    }

    List<Node> parseFragment(String str, Element element, String str2, Parser parser) {
        return parseFragment(str, str2, parser);
    }
}
