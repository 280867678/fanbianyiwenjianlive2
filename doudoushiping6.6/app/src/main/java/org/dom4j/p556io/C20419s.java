package org.dom4j.p556io;

import java.io.IOException;
import org.dom4j.AbstractC20429j;
import org.dom4j.DocumentFactory;
import org.xml.sax.Attributes;
import org.xml.sax.Locator;
import org.xml.sax.SAXException;

/* renamed from: org.dom4j.io.s */
/* loaded from: classes.dex */
class C20419s extends C20416p {

    /* renamed from: a */
    private C20397aa f62930a;

    public C20419s() {
    }

    public C20419s(DocumentFactory documentFactory) {
        super(documentFactory);
    }

    public C20419s(DocumentFactory documentFactory, AbstractC20429j jVar) {
        super(documentFactory, jVar);
    }

    public C20419s(DocumentFactory documentFactory, AbstractC20429j jVar, C20409j jVar2) {
        super(documentFactory, jVar, jVar2);
    }

    /* renamed from: a */
    public void m6323a(C20397aa aaVar) {
        this.f62930a = aaVar;
    }

    @Override // org.dom4j.p556io.C20416p, org.xml.sax.ext.LexicalHandler
    public void startCDATA() throws SAXException {
        C20397aa aaVar;
        super.startCDATA();
        if (!m6321n() && (aaVar = this.f62930a) != null) {
            aaVar.startCDATA();
        }
    }

    @Override // org.dom4j.p556io.C20416p, org.xml.sax.ext.LexicalHandler
    public void startDTD(String str, String str2, String str3) throws SAXException {
        super.startDTD(str, str2, str3);
        C20397aa aaVar = this.f62930a;
        if (aaVar != null) {
            aaVar.startDTD(str, str2, str3);
        }
    }

    @Override // org.dom4j.p556io.C20416p, org.xml.sax.ext.LexicalHandler
    public void endDTD() throws SAXException {
        super.endDTD();
        C20397aa aaVar = this.f62930a;
        if (aaVar != null) {
            aaVar.endDTD();
        }
    }

    @Override // org.dom4j.p556io.C20416p, org.xml.sax.ext.LexicalHandler
    public void comment(char[] cArr, int i, int i2) throws SAXException {
        C20397aa aaVar;
        super.comment(cArr, i, i2);
        if (!m6321n() && (aaVar = this.f62930a) != null) {
            aaVar.comment(cArr, i, i2);
        }
    }

    @Override // org.dom4j.p556io.C20416p, org.xml.sax.ext.LexicalHandler
    public void startEntity(String str) throws SAXException {
        super.startEntity(str);
        C20397aa aaVar = this.f62930a;
        if (aaVar != null) {
            aaVar.startEntity(str);
        }
    }

    @Override // org.dom4j.p556io.C20416p, org.xml.sax.ext.LexicalHandler
    public void endCDATA() throws SAXException {
        C20397aa aaVar;
        super.endCDATA();
        if (!m6321n() && (aaVar = this.f62930a) != null) {
            aaVar.endCDATA();
        }
    }

    @Override // org.dom4j.p556io.C20416p, org.xml.sax.ext.LexicalHandler
    public void endEntity(String str) throws SAXException {
        super.endEntity(str);
        C20397aa aaVar = this.f62930a;
        if (aaVar != null) {
            aaVar.endEntity(str);
        }
    }

    @Override // org.dom4j.p556io.C20416p, org.xml.sax.helpers.DefaultHandler, org.xml.sax.DTDHandler
    public void unparsedEntityDecl(String str, String str2, String str3, String str4) throws SAXException {
        C20397aa aaVar;
        super.unparsedEntityDecl(str, str2, str3, str4);
        if (!m6321n() && (aaVar = this.f62930a) != null) {
            aaVar.unparsedEntityDecl(str, str2, str3, str4);
        }
    }

    @Override // org.dom4j.p556io.C20416p, org.xml.sax.helpers.DefaultHandler, org.xml.sax.DTDHandler
    public void notationDecl(String str, String str2, String str3) throws SAXException {
        super.notationDecl(str, str2, str3);
        C20397aa aaVar = this.f62930a;
        if (aaVar != null) {
            aaVar.notationDecl(str, str2, str3);
        }
    }

    @Override // org.dom4j.p556io.C20416p, org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void startElement(String str, String str2, String str3, Attributes attributes) throws SAXException {
        C20397aa aaVar;
        super.startElement(str, str2, str3, attributes);
        if (!m6321n() && (aaVar = this.f62930a) != null) {
            aaVar.startElement(str, str2, str3, attributes);
        }
    }

    @Override // org.dom4j.p556io.C20416p, org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void startDocument() throws SAXException {
        super.startDocument();
        C20397aa aaVar = this.f62930a;
        if (aaVar != null) {
            aaVar.startDocument();
        }
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void ignorableWhitespace(char[] cArr, int i, int i2) throws SAXException {
        C20397aa aaVar;
        super.ignorableWhitespace(cArr, i, i2);
        if (!m6321n() && (aaVar = this.f62930a) != null) {
            aaVar.ignorableWhitespace(cArr, i, i2);
        }
    }

    @Override // org.dom4j.p556io.C20416p, org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void processingInstruction(String str, String str2) throws SAXException {
        C20397aa aaVar;
        super.processingInstruction(str, str2);
        if (!m6321n() && (aaVar = this.f62930a) != null) {
            aaVar.processingInstruction(str, str2);
        }
    }

    @Override // org.dom4j.p556io.C20416p, org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void setDocumentLocator(Locator locator) {
        super.setDocumentLocator(locator);
        C20397aa aaVar = this.f62930a;
        if (aaVar != null) {
            aaVar.setDocumentLocator(locator);
        }
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void skippedEntity(String str) throws SAXException {
        C20397aa aaVar;
        super.skippedEntity(str);
        if (!m6321n() && (aaVar = this.f62930a) != null) {
            aaVar.skippedEntity(str);
        }
    }

    @Override // org.dom4j.p556io.C20416p, org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void endDocument() throws SAXException {
        super.endDocument();
        C20397aa aaVar = this.f62930a;
        if (aaVar != null) {
            aaVar.endDocument();
        }
    }

    @Override // org.dom4j.p556io.C20416p, org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void startPrefixMapping(String str, String str2) throws SAXException {
        super.startPrefixMapping(str, str2);
        C20397aa aaVar = this.f62930a;
        if (aaVar != null) {
            aaVar.startPrefixMapping(str, str2);
        }
    }

    @Override // org.dom4j.p556io.C20416p, org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void endElement(String str, String str2, String str3) throws SAXException {
        C20397aa aaVar;
        AbstractC20429j c = m6364b().m6436d().m6447c(m6364b().mo6156b());
        super.endElement(str, str2, str3);
        if (!m6321n() && (aaVar = this.f62930a) != null) {
            if (c == null) {
                aaVar.endElement(str, str2, str3);
            } else if (c instanceof C20420t) {
                try {
                    this.f62930a.m6576b(((C20420t) c).m6320a());
                } catch (IOException e) {
                    throw new SAXModifyException(e);
                }
            }
        }
    }

    @Override // org.dom4j.p556io.C20416p, org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void endPrefixMapping(String str) throws SAXException {
        super.endPrefixMapping(str);
        C20397aa aaVar = this.f62930a;
        if (aaVar != null) {
            aaVar.endPrefixMapping(str);
        }
    }

    @Override // org.dom4j.p556io.C20416p, org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void characters(char[] cArr, int i, int i2) throws SAXException {
        C20397aa aaVar;
        super.characters(cArr, i, i2);
        if (!m6321n() && (aaVar = this.f62930a) != null) {
            aaVar.characters(cArr, i, i2);
        }
    }

    /* renamed from: m */
    protected C20397aa m6322m() {
        return this.f62930a;
    }

    /* renamed from: n */
    private boolean m6321n() {
        return m6364b().m6436d().m6454a() > 0;
    }
}
