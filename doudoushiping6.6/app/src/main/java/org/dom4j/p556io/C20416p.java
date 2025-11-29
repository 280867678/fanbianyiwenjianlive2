package org.dom4j.p556io;

import java.util.ArrayList;
import java.util.List;
import javax.xml.XMLConstants;
import org.dom4j.AbstractC20368b;
import org.dom4j.AbstractC20392f;
import org.dom4j.AbstractC20394h;
import org.dom4j.AbstractC20395i;
import org.dom4j.AbstractC20429j;
import org.dom4j.DocumentFactory;
import org.dom4j.QName;
import org.dom4j.p552a.AbstractC20364b;
import org.dom4j.p552a.C20363a;
import org.dom4j.p552a.C20365c;
import org.dom4j.p552a.C20366d;
import org.dom4j.p552a.C20367e;
import org.dom4j.tree.AbstractElement;
import org.dom4j.tree.C20460g;
import org.xml.sax.Attributes;
import org.xml.sax.DTDHandler;
import org.xml.sax.EntityResolver;
import org.xml.sax.InputSource;
import org.xml.sax.Locator;
import org.xml.sax.SAXException;
import org.xml.sax.SAXParseException;
import org.xml.sax.ext.DeclHandler;
import org.xml.sax.ext.LexicalHandler;
import org.xml.sax.ext.Locator2;
import org.xml.sax.helpers.DefaultHandler;

/* renamed from: org.dom4j.io.p */
/* loaded from: classes.dex */
public class C20416p extends DefaultHandler implements DTDHandler, DeclHandler, LexicalHandler {

    /* renamed from: a */
    private DocumentFactory f62899a;

    /* renamed from: b */
    private AbstractC20392f f62900b;

    /* renamed from: c */
    private C20409j f62901c;

    /* renamed from: d */
    private C20460g f62902d;

    /* renamed from: e */
    private AbstractC20429j f62903e;

    /* renamed from: f */
    private Locator f62904f;

    /* renamed from: g */
    private String f62905g;

    /* renamed from: h */
    private boolean f62906h;

    /* renamed from: i */
    private boolean f62907i;

    /* renamed from: j */
    private StringBuffer f62908j;

    /* renamed from: k */
    private List<AbstractC20364b> f62909k;

    /* renamed from: l */
    private List<AbstractC20364b> f62910l;

    /* renamed from: m */
    private int f62911m;

    /* renamed from: n */
    private EntityResolver f62912n;

    /* renamed from: o */
    private InputSource f62913o;

    /* renamed from: p */
    private AbstractC20395i f62914p;

    /* renamed from: q */
    private boolean f62915q;

    /* renamed from: r */
    private boolean f62916r;

    /* renamed from: s */
    private int f62917s;

    /* renamed from: t */
    private boolean f62918t;

    /* renamed from: u */
    private boolean f62919u;

    /* renamed from: v */
    private boolean f62920v;

    /* renamed from: w */
    private boolean f62921w;

    /* renamed from: x */
    private StringBuffer f62922x;

    /* renamed from: y */
    private boolean f62923y;

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.DTDHandler
    public void notationDecl(String str, String str2, String str3) throws SAXException {
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.DTDHandler
    public void unparsedEntityDecl(String str, String str2, String str3, String str4) throws SAXException {
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ErrorHandler
    public void warning(SAXParseException sAXParseException) throws SAXException {
    }

    public C20416p() {
        this(DocumentFactory.getInstance());
    }

    public C20416p(DocumentFactory documentFactory) {
        this(documentFactory, null);
    }

    public C20416p(DocumentFactory documentFactory, AbstractC20429j jVar) {
        this(documentFactory, jVar, null);
        this.f62901c = m6349l();
    }

    public C20416p(DocumentFactory documentFactory, AbstractC20429j jVar, C20409j jVar2) {
        this.f62915q = false;
        this.f62916r = false;
        this.f62918t = false;
        this.f62919u = false;
        this.f62920v = false;
        this.f62921w = false;
        this.f62923y = false;
        this.f62899a = documentFactory;
        this.f62903e = jVar;
        this.f62901c = jVar2;
        this.f62902d = new C20460g(documentFactory);
    }

    /* renamed from: a */
    public AbstractC20392f m6373a() {
        if (this.f62900b == null) {
            this.f62900b = m6350k();
        }
        return this.f62900b;
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void setDocumentLocator(Locator locator) {
        this.f62904f = locator;
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void processingInstruction(String str, String str2) throws SAXException {
        if (this.f62919u && this.f62920v) {
            m6351j();
        }
        AbstractC20395i iVar = this.f62914p;
        if (iVar != null) {
            iVar.addProcessingInstruction(str, str2);
        } else {
            m6373a().addProcessingInstruction(str, str2);
        }
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void startPrefixMapping(String str, String str2) throws SAXException {
        this.f62902d.m6095a(str, str2);
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void endPrefixMapping(String str) throws SAXException {
        this.f62902d.m6082c(str);
        this.f62911m = this.f62902d.m6089b();
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void startDocument() throws SAXException {
        this.f62900b = null;
        this.f62914p = null;
        this.f62901c.m6435e();
        AbstractC20429j jVar = this.f62903e;
        if (jVar != null && (jVar instanceof C20403e)) {
            this.f62901c.m6440a((C20403e) jVar);
        }
        this.f62902d.m6083c();
        this.f62911m = 0;
        if (this.f62919u && this.f62922x == null) {
            this.f62922x = new StringBuffer();
        }
        this.f62920v = false;
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void endDocument() throws SAXException {
        this.f62902d.m6083c();
        this.f62901c.m6435e();
        this.f62914p = null;
        this.f62922x = null;
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void startElement(String str, String str2, String str3, Attributes attributes) throws SAXException {
        if (this.f62919u && this.f62920v) {
            m6351j();
        }
        QName a = this.f62902d.m6094a(str, str2, str3);
        AbstractC20368b bVar = this.f62914p;
        if (bVar == null) {
            bVar = m6373a();
        }
        AbstractC20395i addElement = bVar.addElement(a);
        m6370a(addElement);
        m6369a(addElement, attributes);
        this.f62901c.m6441a(addElement);
        this.f62914p = addElement;
        this.f62905g = null;
        AbstractC20429j jVar = this.f62903e;
        if (jVar != null) {
            jVar.mo6180a(this.f62901c);
        }
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void endElement(String str, String str2, String str3) throws SAXException {
        if (this.f62919u && this.f62920v) {
            m6351j();
        }
        AbstractC20429j jVar = this.f62903e;
        if (!(jVar == null || this.f62914p == null)) {
            jVar.mo6179b(this.f62901c);
        }
        this.f62901c.mo6375g();
        this.f62914p = this.f62901c.m6434f();
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void characters(char[] cArr, int i, int i2) throws SAXException {
        AbstractC20395i iVar;
        if (i2 != 0 && (iVar = this.f62914p) != null) {
            if (this.f62905g != null) {
                if (this.f62919u && this.f62920v) {
                    m6351j();
                }
                this.f62914p.addEntity(this.f62905g, new String(cArr, i, i2));
                this.f62905g = null;
            } else if (this.f62907i) {
                if (this.f62919u && this.f62920v) {
                    m6351j();
                }
                this.f62908j.append(new String(cArr, i, i2));
            } else if (this.f62919u) {
                this.f62922x.append(cArr, i, i2);
                this.f62920v = true;
            } else {
                iVar.addText(new String(cArr, i, i2));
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
    public void startDTD(String str, String str2, String str3) throws SAXException {
        m6373a().addDocType(str, str2, str3);
        this.f62906h = true;
        this.f62918t = true;
    }

    @Override // org.xml.sax.ext.LexicalHandler
    public void endDTD() throws SAXException {
        this.f62906h = false;
        AbstractC20394h docType = m6373a().getDocType();
        if (docType != null) {
            List<AbstractC20364b> list = this.f62909k;
            if (list != null) {
                docType.setInternalDeclarations(list);
            }
            List<AbstractC20364b> list2 = this.f62910l;
            if (list2 != null) {
                docType.setExternalDeclarations(list2);
            }
        }
        this.f62909k = null;
        this.f62910l = null;
    }

    @Override // org.xml.sax.ext.LexicalHandler
    public void startEntity(String str) throws SAXException {
        this.f62917s++;
        this.f62905g = null;
        if (!this.f62906h && !m6372a(str)) {
            this.f62905g = str;
        }
        this.f62918t = false;
    }

    @Override // org.xml.sax.ext.LexicalHandler
    public void endEntity(String str) throws SAXException {
        this.f62917s--;
        this.f62905g = null;
        if (this.f62917s == 0) {
            this.f62918t = true;
        }
    }

    @Override // org.xml.sax.ext.LexicalHandler
    public void startCDATA() throws SAXException {
        this.f62907i = true;
        this.f62908j = new StringBuffer();
    }

    @Override // org.xml.sax.ext.LexicalHandler
    public void endCDATA() throws SAXException {
        this.f62907i = false;
        this.f62914p.addCDATA(this.f62908j.toString());
    }

    @Override // org.xml.sax.ext.LexicalHandler
    public void comment(char[] cArr, int i, int i2) throws SAXException {
        if (!this.f62921w) {
            if (this.f62919u && this.f62920v) {
                m6351j();
            }
            String str = new String(cArr, i, i2);
            if (!this.f62906h && str.length() > 0) {
                AbstractC20395i iVar = this.f62914p;
                if (iVar != null) {
                    iVar.addComment(str);
                } else {
                    m6373a().addComment(str);
                }
            }
        }
    }

    @Override // org.xml.sax.ext.DeclHandler
    public void elementDecl(String str, String str2) throws SAXException {
        if (this.f62918t) {
            if (this.f62915q) {
                m6371a(new C20365c(str, str2));
            }
        } else if (this.f62916r) {
            m6363b(new C20365c(str, str2));
        }
    }

    @Override // org.xml.sax.ext.DeclHandler
    public void attributeDecl(String str, String str2, String str3, String str4, String str5) throws SAXException {
        if (this.f62918t) {
            if (this.f62915q) {
                m6371a(new C20363a(str, str2, str3, str4, str5));
            }
        } else if (this.f62916r) {
            m6363b(new C20363a(str, str2, str3, str4, str5));
        }
    }

    @Override // org.xml.sax.ext.DeclHandler
    public void internalEntityDecl(String str, String str2) throws SAXException {
        if (this.f62918t) {
            if (this.f62915q) {
                m6371a(new C20367e(str, str2));
            }
        } else if (this.f62916r) {
            m6363b(new C20367e(str, str2));
        }
    }

    @Override // org.xml.sax.ext.DeclHandler
    public void externalEntityDecl(String str, String str2, String str3) throws SAXException {
        C20366d dVar = new C20366d(str, str2, str3);
        if (this.f62918t) {
            if (this.f62915q) {
                m6371a(dVar);
            }
        } else if (this.f62916r) {
            m6363b(dVar);
        }
    }

    /* renamed from: b */
    public C20409j m6364b() {
        return this.f62901c;
    }

    /* renamed from: a */
    public void m6368a(C20409j jVar) {
        this.f62901c = jVar;
    }

    /* renamed from: c */
    public EntityResolver m6361c() {
        return this.f62912n;
    }

    /* renamed from: a */
    public void m6367a(EntityResolver entityResolver) {
        this.f62912n = entityResolver;
    }

    /* renamed from: d */
    public InputSource m6359d() {
        return this.f62913o;
    }

    /* renamed from: a */
    public void m6366a(InputSource inputSource) {
        this.f62913o = inputSource;
    }

    /* renamed from: e */
    public boolean m6357e() {
        return this.f62915q;
    }

    /* renamed from: a */
    public void m6365a(boolean z) {
        this.f62915q = z;
    }

    /* renamed from: f */
    public boolean m6355f() {
        return this.f62916r;
    }

    /* renamed from: b */
    public void m6362b(boolean z) {
        this.f62916r = z;
    }

    /* renamed from: g */
    public boolean m6354g() {
        return this.f62919u;
    }

    /* renamed from: c */
    public void m6360c(boolean z) {
        this.f62919u = z;
    }

    /* renamed from: h */
    public boolean m6353h() {
        return this.f62923y;
    }

    /* renamed from: d */
    public void m6358d(boolean z) {
        this.f62923y = z;
    }

    /* renamed from: i */
    public boolean m6352i() {
        return this.f62921w;
    }

    /* renamed from: e */
    public void m6356e(boolean z) {
        this.f62921w = z;
    }

    /* renamed from: j */
    protected void m6351j() {
        boolean z;
        if (this.f62923y) {
            int length = this.f62922x.length();
            int i = 0;
            while (true) {
                if (i >= length) {
                    z = true;
                    break;
                } else if (!Character.isWhitespace(this.f62922x.charAt(i))) {
                    z = false;
                    break;
                } else {
                    i++;
                }
            }
            if (!z) {
                this.f62914p.addText(this.f62922x.toString());
            }
        } else {
            this.f62914p.addText(this.f62922x.toString());
        }
        this.f62922x.setLength(0);
        this.f62920v = false;
    }

    /* renamed from: k */
    protected AbstractC20392f m6350k() {
        AbstractC20392f createDocument = this.f62899a.createDocument(m6348m());
        createDocument.setEntityResolver(this.f62912n);
        InputSource inputSource = this.f62913o;
        if (inputSource != null) {
            createDocument.setName(inputSource.getSystemId());
        }
        return createDocument;
    }

    /* renamed from: m */
    private String m6348m() {
        Locator locator = this.f62904f;
        if (locator != null && (locator instanceof Locator2)) {
            return ((Locator2) locator).getEncoding();
        }
        return null;
    }

    /* renamed from: a */
    protected boolean m6372a(String str) {
        return "amp".equals(str) || "apos".equals(str) || "gt".equals(str) || "lt".equals(str) || "quot".equals(str);
    }

    /* renamed from: a */
    protected void m6370a(AbstractC20395i iVar) {
        iVar.getNamespace();
        int b = this.f62902d.m6089b();
        while (true) {
            int i = this.f62911m;
            if (i < b) {
                iVar.add(this.f62902d.m6097a(i));
                this.f62911m++;
            } else {
                return;
            }
        }
    }

    /* renamed from: a */
    protected void m6369a(AbstractC20395i iVar, Attributes attributes) {
        if (iVar instanceof AbstractElement) {
            ((AbstractElement) iVar).setAttributes(attributes, this.f62902d, false);
            return;
        }
        int length = attributes.getLength();
        for (int i = 0; i < length; i++) {
            String qName = attributes.getQName(i);
            if (!qName.startsWith(XMLConstants.XMLNS_ATTRIBUTE)) {
                String uri = attributes.getURI(i);
                String localName = attributes.getLocalName(i);
                iVar.addAttribute(this.f62902d.m6085b(uri, localName, qName), attributes.getValue(i));
            }
        }
    }

    /* renamed from: a */
    protected void m6371a(AbstractC20364b bVar) {
        if (this.f62909k == null) {
            this.f62909k = new ArrayList();
        }
        this.f62909k.add(bVar);
    }

    /* renamed from: b */
    protected void m6363b(AbstractC20364b bVar) {
        if (this.f62910l == null) {
            this.f62910l = new ArrayList();
        }
        this.f62910l.add(bVar);
    }

    /* renamed from: l */
    protected C20409j m6349l() {
        return new C20409j();
    }
}
