package org.dom4j.p556io;

import com.xiaomi.mipush.sdk.C16737c;
import javax.xml.XMLConstants;
import org.dom4j.AbstractC20368b;
import org.dom4j.AbstractC20382c;
import org.dom4j.AbstractC20391e;
import org.dom4j.AbstractC20392f;
import org.dom4j.AbstractC20395i;
import org.dom4j.AbstractC20444p;
import org.dom4j.Namespace;
import org.dom4j.QName;
import org.dom4j.dom.DOMAttribute;
import org.dom4j.dom.DOMCDATA;
import org.dom4j.dom.DOMComment;
import org.dom4j.dom.DOMDocumentFactory;
import org.dom4j.dom.DOMElement;
import org.dom4j.dom.DOMText;
import org.dom4j.tree.C20460g;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.ProcessingInstruction;
import org.xml.sax.Attributes;
import org.xml.sax.EntityResolver;
import org.xml.sax.InputSource;
import org.xml.sax.Locator;
import org.xml.sax.SAXException;
import org.xml.sax.SAXParseException;
import org.xml.sax.ext.LexicalHandler;
import org.xml.sax.ext.Locator2;
import org.xml.sax.helpers.DefaultHandler;

/* renamed from: org.dom4j.io.c */
/* loaded from: classes.dex */
public class C20401c extends DefaultHandler implements LexicalHandler {

    /* renamed from: a */
    private DOMDocumentFactory f62834a;

    /* renamed from: b */
    private AbstractC20392f f62835b;

    /* renamed from: c */
    private C20409j f62836c;

    /* renamed from: d */
    private C20460g f62837d;

    /* renamed from: e */
    private Locator f62838e;

    /* renamed from: f */
    private boolean f62839f;

    /* renamed from: g */
    private StringBuffer f62840g;

    /* renamed from: h */
    private int f62841h;

    /* renamed from: i */
    private InputSource f62842i;

    /* renamed from: j */
    private AbstractC20395i f62843j;

    /* renamed from: k */
    private EntityResolver f62844k;

    /* renamed from: l */
    private boolean f62845l;

    /* renamed from: m */
    private boolean f62846m;

    /* renamed from: n */
    private boolean f62847n;

    /* renamed from: o */
    private StringBuffer f62848o;

    /* renamed from: p */
    private boolean f62849p;

    @Override // org.xml.sax.ext.LexicalHandler
    public void endDTD() throws SAXException {
    }

    @Override // org.xml.sax.ext.LexicalHandler
    public void endEntity(String str) throws SAXException {
    }

    @Override // org.xml.sax.ext.LexicalHandler
    public void startDTD(String str, String str2, String str3) throws SAXException {
    }

    @Override // org.xml.sax.ext.LexicalHandler
    public void startEntity(String str) throws SAXException {
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ErrorHandler
    public void warning(SAXParseException sAXParseException) throws SAXException {
    }

    public C20401c() {
        this((DOMDocumentFactory) DOMDocumentFactory.getInstance());
    }

    public C20401c(DOMDocumentFactory dOMDocumentFactory) {
        this.f62845l = false;
        this.f62846m = false;
        this.f62847n = false;
        this.f62849p = false;
        this.f62834a = dOMDocumentFactory;
        this.f62836c = m6475j();
        this.f62837d = new C20460g(dOMDocumentFactory);
    }

    /* renamed from: a */
    public Document m6493a() {
        if (this.f62835b == null) {
            this.f62835b = m6476i();
        }
        return (Document) this.f62835b;
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void setDocumentLocator(Locator locator) {
        this.f62838e = locator;
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void processingInstruction(String str, String str2) throws SAXException {
        if (this.f62845l && this.f62846m) {
            m6477h();
        }
        ProcessingInstruction processingInstruction = (ProcessingInstruction) this.f62834a.createProcessingInstruction(str, str2);
        AbstractC20395i iVar = this.f62843j;
        if (iVar != null) {
            ((Element) iVar).appendChild(processingInstruction);
        } else {
            m6493a().appendChild(processingInstruction);
        }
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void startPrefixMapping(String str, String str2) throws SAXException {
        this.f62837d.m6095a(str, str2);
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void endPrefixMapping(String str) throws SAXException {
        this.f62837d.m6082c(str);
        this.f62841h = this.f62837d.m6089b();
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void startDocument() throws SAXException {
        this.f62835b = null;
        this.f62843j = null;
        this.f62836c.m6435e();
        this.f62837d.m6083c();
        this.f62841h = 0;
        if (this.f62845l && this.f62848o == null) {
            this.f62848o = new StringBuffer();
        }
        this.f62846m = false;
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void endDocument() throws SAXException {
        this.f62837d.m6083c();
        this.f62836c.m6435e();
        this.f62843j = null;
        this.f62848o = null;
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void startElement(String str, String str2, String str3, Attributes attributes) throws SAXException {
        if (this.f62845l && this.f62846m) {
            m6477h();
        }
        QName a = this.f62837d.m6094a(str, str2, str3);
        AbstractC20368b bVar = this.f62843j;
        if (bVar == null) {
            bVar = (AbstractC20392f) m6493a();
        }
        DOMElement dOMElement = new DOMElement(a);
        bVar.add((AbstractC20395i) dOMElement);
        m6491a(dOMElement);
        m6490a(dOMElement, attributes);
        this.f62836c.m6441a(dOMElement);
        this.f62843j = dOMElement;
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void endElement(String str, String str2, String str3) throws SAXException {
        if (this.f62845l && this.f62846m) {
            m6477h();
        }
        this.f62836c.mo6375g();
        this.f62843j = this.f62836c.m6434f();
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void characters(char[] cArr, int i, int i2) throws SAXException {
        if (i2 != 0 && this.f62843j != null) {
            if (this.f62839f) {
                if (this.f62845l && this.f62846m) {
                    m6477h();
                }
                this.f62840g.append(new String(cArr, i, i2));
            } else if (this.f62845l) {
                this.f62848o.append(cArr, i, i2);
                this.f62846m = true;
            } else {
                ((DOMElement) this.f62843j).add((AbstractC20444p) new DOMText(new String(cArr, i, i2)));
            }
        }
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ErrorHandler
    public void error(SAXParseException sAXParseException) throws SAXException {
        throw sAXParseException;
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ErrorHandler
    public void fatalError(SAXParseException sAXParseException) throws SAXException {
        throw sAXParseException;
    }

    @Override // org.xml.sax.ext.LexicalHandler
    public void startCDATA() throws SAXException {
        this.f62839f = true;
        this.f62840g = new StringBuffer();
    }

    @Override // org.xml.sax.ext.LexicalHandler
    public void endCDATA() throws SAXException {
        this.f62839f = false;
        ((DOMElement) this.f62843j).add((AbstractC20382c) new DOMCDATA(this.f62840g.toString()));
    }

    @Override // org.xml.sax.ext.LexicalHandler
    public void comment(char[] cArr, int i, int i2) throws SAXException {
        if (!this.f62847n) {
            if (this.f62845l && this.f62846m) {
                m6477h();
            }
            String str = new String(cArr, i, i2);
            if (str.length() > 0) {
                DOMComment dOMComment = new DOMComment(str);
                AbstractC20395i iVar = this.f62843j;
                if (iVar != null) {
                    ((DOMElement) iVar).add((AbstractC20391e) dOMComment);
                } else {
                    m6493a().appendChild(dOMComment);
                }
            }
        }
    }

    /* renamed from: b */
    public C20409j m6485b() {
        return this.f62836c;
    }

    /* renamed from: a */
    public void m6489a(C20409j jVar) {
        this.f62836c = jVar;
    }

    /* renamed from: c */
    public EntityResolver m6483c() {
        return this.f62844k;
    }

    /* renamed from: a */
    public void m6488a(EntityResolver entityResolver) {
        this.f62844k = entityResolver;
    }

    /* renamed from: d */
    public InputSource m6481d() {
        return this.f62842i;
    }

    /* renamed from: a */
    public void m6487a(InputSource inputSource) {
        this.f62842i = inputSource;
    }

    /* renamed from: e */
    public boolean m6480e() {
        return this.f62845l;
    }

    /* renamed from: a */
    public void m6486a(boolean z) {
        this.f62845l = z;
    }

    /* renamed from: f */
    public boolean m6479f() {
        return this.f62849p;
    }

    /* renamed from: b */
    public void m6484b(boolean z) {
        this.f62849p = z;
    }

    /* renamed from: g */
    public boolean m6478g() {
        return this.f62847n;
    }

    /* renamed from: c */
    public void m6482c(boolean z) {
        this.f62847n = z;
    }

    /* renamed from: h */
    protected void m6477h() {
        boolean z;
        if (this.f62849p) {
            int length = this.f62848o.length();
            int i = 0;
            while (true) {
                if (i >= length) {
                    z = true;
                    break;
                } else if (!Character.isWhitespace(this.f62848o.charAt(i))) {
                    z = false;
                    break;
                } else {
                    i++;
                }
            }
            if (!z) {
                ((DOMElement) this.f62843j).add((AbstractC20444p) new DOMText(this.f62848o.toString()));
            }
        } else {
            ((DOMElement) this.f62843j).add((AbstractC20444p) new DOMText(this.f62848o.toString()));
        }
        this.f62848o.setLength(0);
        this.f62846m = false;
    }

    /* renamed from: i */
    protected AbstractC20392f m6476i() {
        AbstractC20392f createDocument = this.f62834a.createDocument(m6474k());
        createDocument.setEntityResolver(this.f62844k);
        InputSource inputSource = this.f62842i;
        if (inputSource != null) {
            createDocument.setName(inputSource.getSystemId());
        }
        return createDocument;
    }

    /* renamed from: k */
    private String m6474k() {
        Locator locator = this.f62838e;
        if (locator != null && (locator instanceof Locator2)) {
            return ((Locator2) locator).getEncoding();
        }
        return null;
    }

    /* renamed from: a */
    protected void m6491a(AbstractC20395i iVar) {
        int b = this.f62837d.m6089b();
        while (true) {
            int i = this.f62841h;
            if (i < b) {
                Namespace a = this.f62837d.m6097a(i);
                ((DOMElement) iVar).setAttribute(m6492a(a), a.getURI());
                this.f62841h++;
            } else {
                return;
            }
        }
    }

    /* renamed from: a */
    protected void m6490a(AbstractC20395i iVar, Attributes attributes) {
        int length = attributes.getLength();
        for (int i = 0; i < length; i++) {
            String qName = attributes.getQName(i);
            if (!qName.startsWith(XMLConstants.XMLNS_ATTRIBUTE)) {
                String uri = attributes.getURI(i);
                String localName = attributes.getLocalName(i);
                ((DOMElement) iVar).setAttributeNode(new DOMAttribute(this.f62837d.m6085b(uri, localName, qName), attributes.getValue(i)));
            }
        }
    }

    /* renamed from: j */
    protected C20409j m6475j() {
        return new C20409j();
    }

    /* renamed from: a */
    protected String m6492a(Namespace namespace) {
        String prefix = namespace.getPrefix();
        if (prefix.length() <= 0) {
            return XMLConstants.XMLNS_ATTRIBUTE;
        }
        return XMLConstants.XMLNS_ATTRIBUTE + C16737c.f52579I + prefix;
    }
}
