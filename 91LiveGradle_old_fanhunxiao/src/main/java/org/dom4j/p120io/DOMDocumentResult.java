package org.dom4j.p120io;

import javax.xml.transform.sax.SAXResult;
import org.w3c.dom.Document;
import org.xml.sax.ContentHandler;
import org.xml.sax.ext.LexicalHandler;

/* renamed from: org.dom4j.io.DOMDocumentResult */
public class DOMDocumentResult extends SAXResult {
    private DOMSAXContentHandler contentHandler;

    public DOMDocumentResult() {
        this(new DOMSAXContentHandler());
    }

    public DOMDocumentResult(DOMSAXContentHandler dOMSAXContentHandler) {
        this.contentHandler = dOMSAXContentHandler;
        super.setHandler(this.contentHandler);
        super.setLexicalHandler(this.contentHandler);
    }

    public Document getDocument() {
        return this.contentHandler.getDocument();
    }

    public void setHandler(ContentHandler contentHandler2) {
        if (contentHandler2 instanceof DOMSAXContentHandler) {
            this.contentHandler = (DOMSAXContentHandler) contentHandler2;
            super.setHandler(this.contentHandler);
        }
    }

    public void setLexicalHandler(LexicalHandler lexicalHandler) {
        if (lexicalHandler instanceof DOMSAXContentHandler) {
            this.contentHandler = (DOMSAXContentHandler) lexicalHandler;
            super.setLexicalHandler(this.contentHandler);
        }
    }
}
