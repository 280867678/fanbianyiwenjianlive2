package org.dom4j.p556io;

import com.fasterxml.jackson.core.C4781d;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.Reader;
import java.io.Serializable;
import java.net.URL;
import org.dom4j.AbstractC20392f;
import org.dom4j.AbstractC20429j;
import org.dom4j.DocumentException;
import org.dom4j.DocumentFactory;
import org.xml.sax.EntityResolver;
import org.xml.sax.ErrorHandler;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.SAXParseException;
import org.xml.sax.XMLFilter;
import org.xml.sax.XMLReader;
import org.xml.sax.helpers.DefaultHandler;
import org.xml.sax.helpers.XMLReaderFactory;

/* renamed from: org.dom4j.io.SAXReader */
/* loaded from: classes.dex */
public class SAXReader {

    /* renamed from: a */
    private static final String f62783a = "http://xml.org/sax/features/string-interning";

    /* renamed from: b */
    private static final String f62784b = "http://xml.org/sax/properties/declaration-handler";

    /* renamed from: c */
    private static final String f62785c = "http://xml.org/sax/properties/lexical-handler";

    /* renamed from: d */
    private static final String f62786d = "http://xml.org/sax/handlers/LexicalHandler";

    /* renamed from: e */
    private DocumentFactory f62787e;

    /* renamed from: f */
    private XMLReader f62788f;

    /* renamed from: g */
    private boolean f62789g;

    /* renamed from: h */
    private C20403e f62790h;

    /* renamed from: i */
    private ErrorHandler f62791i;

    /* renamed from: j */
    private EntityResolver f62792j;

    /* renamed from: k */
    private boolean f62793k = true;

    /* renamed from: l */
    private boolean f62794l = false;

    /* renamed from: m */
    private boolean f62795m = false;

    /* renamed from: n */
    private boolean f62796n = false;

    /* renamed from: o */
    private boolean f62797o = false;

    /* renamed from: p */
    private boolean f62798p = false;

    /* renamed from: q */
    private String f62799q = null;

    /* renamed from: r */
    private XMLFilter f62800r;

    public SAXReader() {
    }

    public SAXReader(boolean z) {
        this.f62789g = z;
    }

    public SAXReader(DocumentFactory documentFactory) {
        this.f62787e = documentFactory;
    }

    public SAXReader(DocumentFactory documentFactory, boolean z) {
        this.f62787e = documentFactory;
        this.f62789g = z;
    }

    public SAXReader(XMLReader xMLReader) {
        this.f62788f = xMLReader;
    }

    public SAXReader(XMLReader xMLReader, boolean z) {
        this.f62788f = xMLReader;
        this.f62789g = z;
    }

    public SAXReader(String str) throws SAXException {
        if (str != null) {
            this.f62788f = XMLReaderFactory.createXMLReader(str);
        }
    }

    public SAXReader(String str, boolean z) throws SAXException {
        if (str != null) {
            this.f62788f = XMLReaderFactory.createXMLReader(str);
        }
        this.f62789g = z;
    }

    /* renamed from: a */
    public void m6643a(String str, Object obj) throws SAXException {
        m6608m().setProperty(str, obj);
    }

    /* renamed from: a */
    public void m6641a(String str, boolean z) throws SAXException {
        m6608m().setFeature(str, z);
    }

    /* renamed from: a */
    public AbstractC20392f m6649a(File file) throws DocumentException {
        try {
            InputSource inputSource = new InputSource(new FileInputStream(file));
            if (this.f62799q != null) {
                inputSource.setEncoding(this.f62799q);
            }
            String absolutePath = file.getAbsolutePath();
            if (absolutePath != null) {
                StringBuffer stringBuffer = new StringBuffer("file://");
                if (!absolutePath.startsWith(File.separator)) {
                    stringBuffer.append("/");
                }
                stringBuffer.append(absolutePath.replace('\\', C4781d.f14060a));
                inputSource.setSystemId(stringBuffer.toString());
            }
            return m6634a(inputSource);
        } catch (FileNotFoundException e) {
            throw new DocumentException(e.getMessage(), e);
        }
    }

    /* renamed from: a */
    public AbstractC20392f m6640a(URL url) throws DocumentException {
        InputSource inputSource = new InputSource(url.toExternalForm());
        String str = this.f62799q;
        if (str != null) {
            inputSource.setEncoding(str);
        }
        return m6634a(inputSource);
    }

    /* renamed from: a */
    public AbstractC20392f m6644a(String str) throws DocumentException {
        InputSource inputSource = new InputSource(str);
        String str2 = this.f62799q;
        if (str2 != null) {
            inputSource.setEncoding(str2);
        }
        return m6634a(inputSource);
    }

    /* renamed from: a */
    public AbstractC20392f m6648a(InputStream inputStream) throws DocumentException {
        InputSource inputSource = new InputSource(inputStream);
        String str = this.f62799q;
        if (str != null) {
            inputSource.setEncoding(str);
        }
        return m6634a(inputSource);
    }

    /* renamed from: a */
    public AbstractC20392f m6646a(Reader reader) throws DocumentException {
        InputSource inputSource = new InputSource(reader);
        String str = this.f62799q;
        if (str != null) {
            inputSource.setEncoding(str);
        }
        return m6634a(inputSource);
    }

    /* renamed from: a */
    public AbstractC20392f m6647a(InputStream inputStream, String str) throws DocumentException {
        InputSource inputSource = new InputSource(inputStream);
        inputSource.setSystemId(str);
        String str2 = this.f62799q;
        if (str2 != null) {
            inputSource.setEncoding(str2);
        }
        return m6634a(inputSource);
    }

    /* renamed from: a */
    public AbstractC20392f m6645a(Reader reader, String str) throws DocumentException {
        InputSource inputSource = new InputSource(reader);
        inputSource.setSystemId(str);
        String str2 = this.f62799q;
        if (str2 != null) {
            inputSource.setEncoding(str2);
        }
        return m6634a(inputSource);
    }

    /* renamed from: a */
    public AbstractC20392f m6634a(InputSource inputSource) throws DocumentException {
        try {
            XMLReader c = m6626c(m6608m());
            EntityResolver entityResolver = this.f62792j;
            if (entityResolver == null) {
                entityResolver = m6620e(inputSource.getSystemId());
                this.f62792j = entityResolver;
            }
            c.setEntityResolver(entityResolver);
            C20416p a = mo6317a(c);
            a.m6367a(entityResolver);
            a.m6366a(inputSource);
            boolean d = m6624d();
            boolean e = m6621e();
            a.m6365a(d);
            a.m6362b(e);
            a.m6360c(m6616g());
            a.m6358d(m6614h());
            a.m6356e(m6612i());
            c.setContentHandler(a);
            m6632a(c, a);
            c.parse(inputSource);
            return a.m6373a();
        } catch (Exception e2) {
            if (e2 instanceof SAXParseException) {
                SAXParseException sAXParseException = (SAXParseException) e2;
                String systemId = sAXParseException.getSystemId();
                if (systemId == null) {
                    systemId = "";
                }
                throw new DocumentException("Error on line " + sAXParseException.getLineNumber() + " of document " + systemId + " : " + sAXParseException.getMessage(), e2);
            }
            throw new DocumentException(e2.getMessage(), e2);
        }
    }

    /* renamed from: c */
    public boolean m6628c() {
        return this.f62789g;
    }

    /* renamed from: b */
    public void m6629b(boolean z) {
        this.f62789g = z;
    }

    /* renamed from: d */
    public boolean m6624d() {
        return this.f62794l;
    }

    /* renamed from: c */
    public void m6625c(boolean z) {
        this.f62794l = z;
    }

    /* renamed from: e */
    public boolean m6621e() {
        return this.f62795m;
    }

    /* renamed from: d */
    public void m6622d(boolean z) {
        this.f62795m = z;
    }

    /* renamed from: f */
    public boolean m6618f() {
        return this.f62793k;
    }

    /* renamed from: e */
    public void m6619e(boolean z) {
        this.f62793k = z;
    }

    /* renamed from: g */
    public boolean m6616g() {
        return this.f62796n;
    }

    /* renamed from: f */
    public void m6617f(boolean z) {
        this.f62796n = z;
    }

    /* renamed from: h */
    public boolean m6614h() {
        return this.f62797o;
    }

    /* renamed from: g */
    public void m6615g(boolean z) {
        this.f62797o = z;
    }

    /* renamed from: i */
    public boolean m6612i() {
        return this.f62798p;
    }

    /* renamed from: h */
    public void m6613h(boolean z) {
        this.f62798p = z;
    }

    /* renamed from: j */
    public DocumentFactory m6611j() {
        if (this.f62787e == null) {
            this.f62787e = DocumentFactory.getInstance();
        }
        return this.f62787e;
    }

    /* renamed from: a */
    public void m6639a(DocumentFactory documentFactory) {
        this.f62787e = documentFactory;
    }

    /* renamed from: k */
    public ErrorHandler m6610k() {
        return this.f62791i;
    }

    /* renamed from: a */
    public void m6635a(ErrorHandler errorHandler) {
        this.f62791i = errorHandler;
    }

    /* renamed from: l */
    public EntityResolver m6609l() {
        return this.f62792j;
    }

    /* renamed from: a */
    public void m6636a(EntityResolver entityResolver) {
        this.f62792j = entityResolver;
    }

    /* renamed from: m */
    public XMLReader m6608m() throws SAXException {
        if (this.f62788f == null) {
            this.f62788f = m6603r();
        }
        return this.f62788f;
    }

    /* renamed from: b */
    public void m6630b(XMLReader xMLReader) {
        this.f62788f = xMLReader;
    }

    /* renamed from: n */
    public String m6607n() {
        return this.f62799q;
    }

    /* renamed from: b */
    public void m6631b(String str) {
        this.f62799q = str;
    }

    /* renamed from: c */
    public void m6627c(String str) throws SAXException {
        m6630b(XMLReaderFactory.createXMLReader(str));
    }

    /* renamed from: a */
    public void m6642a(String str, AbstractC20429j jVar) {
        m6604q().m6452a(str, jVar);
    }

    /* renamed from: d */
    public void m6623d(String str) {
        m6604q().m6453a(str);
    }

    /* renamed from: a */
    public void m6637a(AbstractC20429j jVar) {
        m6604q().m6451a(jVar);
    }

    /* renamed from: o */
    public void m6606o() {
        m6604q().m6450b();
    }

    /* renamed from: p */
    public XMLFilter m6605p() {
        return this.f62800r;
    }

    /* renamed from: a */
    public void m6633a(XMLFilter xMLFilter) {
        this.f62800r = xMLFilter;
    }

    /* renamed from: c */
    protected XMLReader m6626c(XMLReader xMLReader) {
        XMLFilter p = m6605p();
        if (p == null) {
            return xMLReader;
        }
        XMLFilter xMLFilter = p;
        while (true) {
            XMLReader parent = xMLFilter.getParent();
            if (parent instanceof XMLFilter) {
                xMLFilter = (XMLFilter) parent;
            } else {
                xMLFilter.setParent(xMLReader);
                return p;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: q */
    public C20403e m6604q() {
        if (this.f62790h == null) {
            this.f62790h = new C20403e();
        }
        return this.f62790h;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m6638a(C20403e eVar) {
        this.f62790h = eVar;
    }

    /* renamed from: r */
    protected XMLReader m6603r() throws SAXException {
        return C20417q.m6344a(m6628c());
    }

    /* renamed from: a */
    protected void m6632a(XMLReader xMLReader, DefaultHandler defaultHandler) throws DocumentException {
        C20417q.m6346a(xMLReader, f62786d, defaultHandler);
        C20417q.m6346a(xMLReader, f62785c, defaultHandler);
        if (this.f62794l || this.f62795m) {
            C20417q.m6346a(xMLReader, f62784b, defaultHandler);
        }
        C20417q.m6345a(xMLReader, f62783a, m6618f());
        try {
            xMLReader.setFeature("http://xml.org/sax/features/validation", m6628c());
            if (this.f62791i != null) {
                xMLReader.setErrorHandler(this.f62791i);
            } else {
                xMLReader.setErrorHandler(defaultHandler);
            }
        } catch (Exception e) {
            if (m6628c()) {
                throw new DocumentException("Validation not supported for XMLReader: " + xMLReader, e);
            }
        }
    }

    /* renamed from: a */
    protected C20416p mo6317a(XMLReader xMLReader) {
        return new C20416p(m6611j(), this.f62790h);
    }

    /* renamed from: e */
    protected EntityResolver m6620e(String str) {
        int lastIndexOf;
        return new SAXEntityResolver((str == null || str.length() <= 0 || (lastIndexOf = str.lastIndexOf(47)) <= 0) ? null : str.substring(0, lastIndexOf + 1));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: org.dom4j.io.SAXReader$SAXEntityResolver */
    /* loaded from: classes.dex */
    public static class SAXEntityResolver implements Serializable, EntityResolver {
        protected String uriPrefix;

        public SAXEntityResolver(String str) {
            this.uriPrefix = str;
        }

        @Override // org.xml.sax.EntityResolver
        public InputSource resolveEntity(String str, String str2) {
            if (str2 != null && str2.length() > 0 && this.uriPrefix != null && str2.indexOf(58) <= 0) {
                str2 = this.uriPrefix + str2;
            }
            return new InputSource(str2);
        }
    }
}
