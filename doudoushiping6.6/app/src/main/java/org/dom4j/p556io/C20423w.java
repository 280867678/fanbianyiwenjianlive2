package org.dom4j.p556io;

import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javax.xml.XMLConstants;
import org.dom4j.AbstractC20362a;
import org.dom4j.AbstractC20368b;
import org.dom4j.AbstractC20382c;
import org.dom4j.AbstractC20384d;
import org.dom4j.AbstractC20391e;
import org.dom4j.AbstractC20392f;
import org.dom4j.AbstractC20394h;
import org.dom4j.AbstractC20395i;
import org.dom4j.AbstractC20440l;
import org.dom4j.AbstractC20441m;
import org.dom4j.AbstractC20443o;
import org.dom4j.AbstractC20444p;
import org.dom4j.Namespace;
import org.dom4j.tree.C20460g;
import org.xml.sax.Attributes;
import org.xml.sax.ContentHandler;
import org.xml.sax.DTDHandler;
import org.xml.sax.EntityResolver;
import org.xml.sax.ErrorHandler;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.SAXNotRecognizedException;
import org.xml.sax.SAXNotSupportedException;
import org.xml.sax.XMLReader;
import org.xml.sax.ext.LexicalHandler;
import org.xml.sax.helpers.AttributesImpl;
import org.xml.sax.helpers.LocatorImpl;

/* renamed from: org.dom4j.io.w */
/* loaded from: classes.dex */
public class C20423w implements XMLReader {

    /* renamed from: a */
    protected static final String[] f62937a = {"http://xml.org/sax/properties/lexical-handler", "http://xml.org/sax/handlers/LexicalHandler"};

    /* renamed from: b */
    protected static final String f62938b = "http://xml.org/sax/features/namespace-prefixes";

    /* renamed from: c */
    protected static final String f62939c = "http://xml.org/sax/features/namespaces";

    /* renamed from: d */
    private ContentHandler f62940d;

    /* renamed from: e */
    private DTDHandler f62941e;

    /* renamed from: f */
    private EntityResolver f62942f;

    /* renamed from: g */
    private ErrorHandler f62943g;

    /* renamed from: h */
    private LexicalHandler f62944h;

    /* renamed from: i */
    private AttributesImpl f62945i;

    /* renamed from: j */
    private Map<String, Boolean> f62946j;

    /* renamed from: k */
    private Map<String, Object> f62947k;

    /* renamed from: l */
    private boolean f62948l;

    /* renamed from: d */
    protected void m6280d(AbstractC20392f fVar) throws SAXException {
    }

    /* renamed from: e */
    protected void m6278e() {
    }

    public C20423w() {
        this.f62945i = new AttributesImpl();
        this.f62946j = new HashMap();
        this.f62947k = new HashMap();
        this.f62947k.put(f62938b, Boolean.FALSE);
        this.f62947k.put(f62938b, Boolean.TRUE);
    }

    public C20423w(ContentHandler contentHandler) {
        this();
        this.f62940d = contentHandler;
    }

    public C20423w(ContentHandler contentHandler, LexicalHandler lexicalHandler) {
        this();
        this.f62940d = contentHandler;
        this.f62944h = lexicalHandler;
    }

    public C20423w(ContentHandler contentHandler, LexicalHandler lexicalHandler, EntityResolver entityResolver) {
        this();
        this.f62940d = contentHandler;
        this.f62944h = lexicalHandler;
        this.f62942f = entityResolver;
    }

    /* renamed from: a */
    public void m6295a(AbstractC20441m mVar) throws SAXException {
        switch (mVar.getNodeType()) {
            case 1:
                m6300a((AbstractC20395i) mVar);
                return;
            case 2:
                m6295a((AbstractC20362a) mVar);
                return;
            case 3:
                m6306a(mVar.getText());
                return;
            case 4:
                m6303a((AbstractC20382c) mVar);
                return;
            case 5:
                m6296a((AbstractC20440l) mVar);
                return;
            case 6:
            case 11:
            case 12:
            default:
                throw new SAXException("Invalid node type: " + mVar);
            case 7:
                m6294a((AbstractC20443o) mVar);
                return;
            case 8:
                m6302a((AbstractC20391e) mVar);
                return;
            case 9:
                m6301a((AbstractC20392f) mVar);
                return;
            case 10:
                m6295a((AbstractC20394h) mVar);
                return;
            case 13:
                return;
        }
    }

    /* renamed from: a */
    public void m6301a(AbstractC20392f fVar) throws SAXException {
        if (fVar != null) {
            m6278e();
            m6287b(fVar);
            m6284c();
            m6283c(fVar);
            m6280d(fVar);
            m6304a(fVar, new C20460g());
            m6281d();
        }
    }

    /* renamed from: a */
    public void m6300a(AbstractC20395i iVar) throws SAXException {
        m6299a(iVar, new C20460g());
    }

    /* renamed from: b */
    public void m6286b(AbstractC20395i iVar) throws SAXException {
        m6297a(iVar, (AttributesImpl) null);
    }

    /* renamed from: c */
    public void m6282c(AbstractC20395i iVar) throws SAXException {
        m6279d(iVar);
    }

    /* renamed from: a */
    public void m6306a(String str) throws SAXException {
        if (str != null) {
            char[] charArray = str.toCharArray();
            this.f62940d.characters(charArray, 0, charArray.length);
        }
    }

    /* renamed from: a */
    public void m6303a(AbstractC20382c cVar) throws SAXException {
        String text = cVar.getText();
        LexicalHandler lexicalHandler = this.f62944h;
        if (lexicalHandler != null) {
            lexicalHandler.startCDATA();
            m6306a(text);
            this.f62944h.endCDATA();
            return;
        }
        m6306a(text);
    }

    /* renamed from: a */
    public void m6302a(AbstractC20391e eVar) throws SAXException {
        if (this.f62944h != null) {
            char[] charArray = eVar.getText().toCharArray();
            this.f62944h.comment(charArray, 0, charArray.length);
        }
    }

    /* renamed from: a */
    public void m6296a(AbstractC20440l lVar) throws SAXException {
        String text = lVar.getText();
        if (this.f62944h != null) {
            String name = lVar.getName();
            this.f62944h.startEntity(name);
            m6306a(text);
            this.f62944h.endEntity(name);
            return;
        }
        m6306a(text);
    }

    /* renamed from: a */
    public void m6294a(AbstractC20443o oVar) throws SAXException {
        this.f62940d.processingInstruction(oVar.getTarget(), oVar.getText());
    }

    /* renamed from: a */
    public boolean m6307a() {
        return this.f62948l;
    }

    /* renamed from: a */
    public void m6289a(boolean z) {
        this.f62948l = z;
    }

    @Override // org.xml.sax.XMLReader
    public ContentHandler getContentHandler() {
        return this.f62940d;
    }

    @Override // org.xml.sax.XMLReader
    public void setContentHandler(ContentHandler contentHandler) {
        this.f62940d = contentHandler;
    }

    @Override // org.xml.sax.XMLReader
    public DTDHandler getDTDHandler() {
        return this.f62941e;
    }

    @Override // org.xml.sax.XMLReader
    public void setDTDHandler(DTDHandler dTDHandler) {
        this.f62941e = dTDHandler;
    }

    @Override // org.xml.sax.XMLReader
    public ErrorHandler getErrorHandler() {
        return this.f62943g;
    }

    @Override // org.xml.sax.XMLReader
    public void setErrorHandler(ErrorHandler errorHandler) {
        this.f62943g = errorHandler;
    }

    @Override // org.xml.sax.XMLReader
    public EntityResolver getEntityResolver() {
        return this.f62942f;
    }

    @Override // org.xml.sax.XMLReader
    public void setEntityResolver(EntityResolver entityResolver) {
        this.f62942f = entityResolver;
    }

    /* renamed from: b */
    public LexicalHandler m6288b() {
        return this.f62944h;
    }

    /* renamed from: a */
    public void m6291a(LexicalHandler lexicalHandler) {
        this.f62944h = lexicalHandler;
    }

    /* renamed from: a */
    public void m6292a(XMLReader xMLReader) {
        setContentHandler(xMLReader.getContentHandler());
        setDTDHandler(xMLReader.getDTDHandler());
        setEntityResolver(xMLReader.getEntityResolver());
        setErrorHandler(xMLReader.getErrorHandler());
    }

    @Override // org.xml.sax.XMLReader
    public boolean getFeature(String str) throws SAXNotRecognizedException, SAXNotSupportedException {
        Boolean bool = this.f62946j.get(str);
        return bool != null && bool.booleanValue();
    }

    @Override // org.xml.sax.XMLReader
    public void setFeature(String str, boolean z) throws SAXNotRecognizedException, SAXNotSupportedException {
        if (f62938b.equals(str)) {
            m6289a(z);
        } else if (f62938b.equals(str) && !z) {
            throw new SAXNotSupportedException("Namespace feature is always supported in dom4j");
        }
        this.f62946j.put(str, z ? Boolean.TRUE : Boolean.FALSE);
    }

    @Override // org.xml.sax.XMLReader
    public void setProperty(String str, Object obj) {
        for (String str2 : f62937a) {
            if (str2.equals(str)) {
                m6291a((LexicalHandler) obj);
                return;
            }
        }
        this.f62947k.put(str, obj);
    }

    @Override // org.xml.sax.XMLReader
    public Object getProperty(String str) throws SAXNotRecognizedException, SAXNotSupportedException {
        for (String str2 : f62937a) {
            if (str2.equals(str)) {
                return m6288b();
            }
        }
        return this.f62947k.get(str);
    }

    @Override // org.xml.sax.XMLReader
    public void parse(String str) throws SAXNotSupportedException {
        throw new SAXNotSupportedException("This XMLReader can only accept <dom4j> InputSource objects");
    }

    @Override // org.xml.sax.XMLReader
    public void parse(InputSource inputSource) throws SAXException {
        if (inputSource instanceof C20404f) {
            m6301a(((C20404f) inputSource).m6446a());
            return;
        }
        throw new SAXNotSupportedException("This XMLReader can only accept <dom4j> InputSource objects");
    }

    /* renamed from: a */
    protected void m6304a(AbstractC20368b bVar, C20460g gVar) throws SAXException {
        Iterator<AbstractC20441m> nodeIterator = bVar.nodeIterator();
        while (nodeIterator.hasNext()) {
            AbstractC20441m next = nodeIterator.next();
            if (next instanceof AbstractC20395i) {
                m6299a((AbstractC20395i) next, gVar);
            } else if (next instanceof AbstractC20384d) {
                if (next instanceof AbstractC20444p) {
                    m6306a(((AbstractC20444p) next).getText());
                } else if (next instanceof AbstractC20382c) {
                    m6303a((AbstractC20382c) next);
                } else if (next instanceof AbstractC20391e) {
                    m6302a((AbstractC20391e) next);
                } else {
                    throw new SAXException("Invalid Node in DOM4J content: " + next + " of type: " + next.getClass());
                }
            } else if (next instanceof AbstractC20440l) {
                m6296a((AbstractC20440l) next);
            } else if (next instanceof AbstractC20443o) {
                m6294a((AbstractC20443o) next);
            } else if (next instanceof Namespace) {
                m6295a((Namespace) next);
            } else {
                throw new SAXException("Invalid Node in DOM4J content: " + next);
            }
        }
    }

    /* renamed from: b */
    protected void m6287b(AbstractC20392f fVar) throws SAXException {
        String str;
        LocatorImpl locatorImpl = new LocatorImpl();
        AbstractC20394h docType = fVar.getDocType();
        String str2 = null;
        if (docType != null) {
            str2 = docType.getPublicID();
            str = docType.getSystemID();
        } else {
            str = null;
        }
        if (str2 != null) {
            locatorImpl.setPublicId(str2);
        }
        if (str != null) {
            locatorImpl.setSystemId(str);
        }
        locatorImpl.setLineNumber(-1);
        locatorImpl.setColumnNumber(-1);
        this.f62940d.setDocumentLocator(locatorImpl);
    }

    /* renamed from: c */
    protected void m6283c(AbstractC20392f fVar) throws SAXException {
        AbstractC20394h docType;
        if (this.f62942f != null && (docType = fVar.getDocType()) != null) {
            String publicID = docType.getPublicID();
            String systemID = docType.getSystemID();
            if (publicID != null || systemID != null) {
                try {
                    this.f62942f.resolveEntity(publicID, systemID);
                } catch (IOException e) {
                    throw new SAXException("Could not resolve publicID: " + publicID + " systemID: " + systemID, e);
                }
            }
        }
    }

    /* renamed from: c */
    protected void m6284c() throws SAXException {
        this.f62940d.startDocument();
    }

    /* renamed from: d */
    protected void m6281d() throws SAXException {
        this.f62940d.endDocument();
    }

    /* renamed from: a */
    protected void m6299a(AbstractC20395i iVar, C20460g gVar) throws SAXException {
        int b = gVar.m6089b();
        m6297a(iVar, m6285b(iVar, gVar));
        m6304a((AbstractC20368b) iVar, gVar);
        m6279d(iVar);
        m6293a(gVar, b);
    }

    /* renamed from: b */
    protected AttributesImpl m6285b(AbstractC20395i iVar, C20460g gVar) throws SAXException {
        Namespace namespace = iVar.getNamespace();
        AttributesImpl attributesImpl = null;
        if (namespace != null && !m6305a(namespace, gVar)) {
            gVar.m6090a(namespace);
            this.f62940d.startPrefixMapping(namespace.getPrefix(), namespace.getURI());
            attributesImpl = m6290a((AttributesImpl) null, namespace);
        }
        for (Namespace namespace2 : iVar.declaredNamespaces()) {
            if (!m6305a(namespace2, gVar)) {
                gVar.m6090a(namespace2);
                this.f62940d.startPrefixMapping(namespace2.getPrefix(), namespace2.getURI());
                attributesImpl = m6290a(attributesImpl, namespace2);
            }
        }
        return attributesImpl;
    }

    /* renamed from: a */
    protected void m6293a(C20460g gVar, int i) throws SAXException {
        while (gVar.m6089b() > i) {
            Namespace a = gVar.m6098a();
            if (a != null) {
                this.f62940d.endPrefixMapping(a.getPrefix());
            }
        }
    }

    /* renamed from: a */
    protected void m6297a(AbstractC20395i iVar, AttributesImpl attributesImpl) throws SAXException {
        this.f62940d.startElement(iVar.getNamespaceURI(), iVar.getName(), iVar.getQualifiedName(), m6298a(iVar, (Attributes) attributesImpl));
    }

    /* renamed from: d */
    protected void m6279d(AbstractC20395i iVar) throws SAXException {
        this.f62940d.endElement(iVar.getNamespaceURI(), iVar.getName(), iVar.getQualifiedName());
    }

    /* renamed from: a */
    protected Attributes m6298a(AbstractC20395i iVar, Attributes attributes) throws SAXException {
        this.f62945i.clear();
        if (attributes != null) {
            this.f62945i.setAttributes(attributes);
        }
        Iterator<AbstractC20362a> attributeIterator = iVar.attributeIterator();
        while (attributeIterator.hasNext()) {
            AbstractC20362a next = attributeIterator.next();
            this.f62945i.addAttribute(next.getNamespaceURI(), next.getName(), next.getQualifiedName(), "CDATA", next.getValue());
        }
        return this.f62945i;
    }

    /* renamed from: a */
    protected AttributesImpl m6290a(AttributesImpl attributesImpl, Namespace namespace) {
        String str;
        if (this.f62948l) {
            if (attributesImpl == null) {
                attributesImpl = new AttributesImpl();
            }
            String prefix = namespace.getPrefix();
            if (prefix == null || prefix.length() <= 0) {
                str = XMLConstants.XMLNS_ATTRIBUTE;
            } else {
                str = "xmlns:" + prefix;
            }
            attributesImpl.addAttribute("", prefix, str, "CDATA", namespace.getURI());
        }
        return attributesImpl;
    }

    /* renamed from: a */
    protected boolean m6305a(Namespace namespace, C20460g gVar) {
        String uri;
        if (namespace.equals(Namespace.NO_NAMESPACE) || namespace.equals(Namespace.XML_NAMESPACE) || (uri = namespace.getURI()) == null || uri.length() <= 0) {
            return true;
        }
        return gVar.m6084b(namespace);
    }
}
