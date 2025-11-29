package org.jsoup.parser;

import java.io.Reader;
import java.util.ArrayList;
import java.util.List;
import org.jsoup.helper.Validate;
import org.jsoup.nodes.Attributes;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.Node;
import org.jsoup.parser.Token.TokenType;

abstract class TreeBuilder {
    protected String baseUri;
    protected Token currentToken;
    protected Document doc;
    private EndTag end = new EndTag();
    protected Parser parser;
    CharacterReader reader;
    protected ParseSettings settings;
    protected ArrayList<Element> stack;
    private StartTag start = new StartTag();
    Tokeniser tokeniser;

    abstract ParseSettings defaultSettings();

    abstract List<Node> parseFragment(String str, Element element, String str2, Parser parser);

    protected abstract boolean process(Token token);

    TreeBuilder() {
    }

    protected void initialiseParse(Reader reader, String str, Parser parser) {
        Validate.notNull(reader, "String input must not be null");
        Validate.notNull(str, "BaseURI must not be null");
        this.doc = new Document(str);
        this.doc.parser(parser);
        this.parser = parser;
        this.settings = parser.settings();
        this.reader = new CharacterReader(reader);
        this.currentToken = null;
        this.tokeniser = new Tokeniser(this.reader, parser.getErrors());
        this.stack = new ArrayList(32);
        this.baseUri = str;
    }

    Document parse(Reader reader, String str, Parser parser) {
        initialiseParse(reader, str, parser);
        runParser();
        this.reader.close();
        this.reader = null;
        this.tokeniser = null;
        this.stack = null;
        return this.doc;
    }

    protected void runParser() {
        Tokeniser tokeniser = this.tokeniser;
        TokenType tokenType = TokenType.EOF;
        Token read;
        do {
            read = tokeniser.read();
            process(read);
            read.reset();
        } while (read.type != tokenType);
    }

    protected boolean processStartTag(String str) {
        Token token = this.start;
        if (this.currentToken == token) {
            return process(new StartTag().name(str));
        }
        return process(token.reset().name(str));
    }

    public boolean processStartTag(String str, Attributes attributes) {
        Token token = this.start;
        if (this.currentToken == token) {
            return process(new StartTag().nameAttr(str, attributes));
        }
        token.reset();
        token.nameAttr(str, attributes);
        return process(token);
    }

    protected boolean processEndTag(String str) {
        Token token = this.currentToken;
        Token token2 = this.end;
        if (token == token2) {
            return process(new EndTag().name(str));
        }
        return process(token2.reset().name(str));
    }

    protected Element currentElement() {
        int size = this.stack.size();
        return size > 0 ? (Element) this.stack.get(size - 1) : null;
    }

    protected void error(String str) {
        ArrayList errors = this.parser.getErrors();
        if (errors.canAddError()) {
            errors.add(new ParseError(this.reader.pos(), str));
        }
    }
}
