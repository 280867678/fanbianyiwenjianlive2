package org.dom4j.p556io;

import java.io.File;
import java.io.InputStream;
import java.io.Reader;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import org.dom4j.AbstractC20392f;
import org.dom4j.AbstractC20429j;
import org.dom4j.DocumentException;
import org.dom4j.DocumentFactory;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.XMLReader;

/* renamed from: org.dom4j.io.r */
/* loaded from: classes.dex */
public class C20418r {

    /* renamed from: a */
    private C20397aa f62925a;

    /* renamed from: b */
    private XMLReader f62926b;

    /* renamed from: c */
    private boolean f62927c;

    /* renamed from: d */
    private C20421u f62928d;

    /* renamed from: e */
    private HashMap<String, AbstractC20408i> f62929e = new HashMap<>();

    public C20418r() {
    }

    public C20418r(boolean z) {
        this.f62927c = z;
    }

    public C20418r(XMLReader xMLReader) {
        this.f62926b = xMLReader;
    }

    public C20418r(XMLReader xMLReader, boolean z) {
        this.f62926b = xMLReader;
    }

    /* renamed from: a */
    public AbstractC20392f m6341a(File file) throws DocumentException {
        try {
            return m6326e().m6649a(file);
        } catch (SAXModifyException e) {
            Throwable cause = e.getCause();
            throw new DocumentException(cause.getMessage(), cause);
        }
    }

    /* renamed from: a */
    public AbstractC20392f m6331a(InputSource inputSource) throws DocumentException {
        try {
            return m6326e().m6634a(inputSource);
        } catch (SAXModifyException e) {
            Throwable cause = e.getCause();
            throw new DocumentException(cause.getMessage(), cause);
        }
    }

    /* renamed from: a */
    public AbstractC20392f m6340a(InputStream inputStream) throws DocumentException {
        try {
            return m6326e().m6648a(inputStream);
        } catch (SAXModifyException e) {
            Throwable cause = e.getCause();
            throw new DocumentException(cause.getMessage(), cause);
        }
    }

    /* renamed from: a */
    public AbstractC20392f m6339a(InputStream inputStream, String str) throws DocumentException {
        try {
            return m6326e().m6648a(inputStream);
        } catch (SAXModifyException e) {
            Throwable cause = e.getCause();
            throw new DocumentException(cause.getMessage(), cause);
        }
    }

    /* renamed from: a */
    public AbstractC20392f m6338a(Reader reader) throws DocumentException {
        try {
            return m6326e().m6646a(reader);
        } catch (SAXModifyException e) {
            Throwable cause = e.getCause();
            throw new DocumentException(cause.getMessage(), cause);
        }
    }

    /* renamed from: a */
    public AbstractC20392f m6337a(Reader reader, String str) throws DocumentException {
        try {
            return m6326e().m6646a(reader);
        } catch (SAXModifyException e) {
            Throwable cause = e.getCause();
            throw new DocumentException(cause.getMessage(), cause);
        }
    }

    /* renamed from: a */
    public AbstractC20392f m6334a(URL url) throws DocumentException {
        try {
            return m6326e().m6640a(url);
        } catch (SAXModifyException e) {
            Throwable cause = e.getCause();
            throw new DocumentException(cause.getMessage(), cause);
        }
    }

    /* renamed from: a */
    public AbstractC20392f m6336a(String str) throws DocumentException {
        try {
            return m6326e().m6644a(str);
        } catch (SAXModifyException e) {
            Throwable cause = e.getCause();
            throw new DocumentException(cause.getMessage(), cause);
        }
    }

    /* renamed from: a */
    public void m6335a(String str, AbstractC20408i iVar) {
        this.f62929e.put(str, iVar);
    }

    /* renamed from: a */
    public void m6342a() {
        this.f62929e.clear();
        m6324g().m6606o();
    }

    /* renamed from: b */
    public void m6329b(String str) {
        this.f62929e.remove(str);
        m6324g().m6623d(str);
    }

    /* renamed from: b */
    public DocumentFactory m6330b() {
        return m6324g().m6611j();
    }

    /* renamed from: a */
    public void m6333a(DocumentFactory documentFactory) {
        m6324g().m6639a(documentFactory);
    }

    /* renamed from: c */
    public C20397aa m6328c() {
        return this.f62925a;
    }

    /* renamed from: a */
    public void m6332a(C20397aa aaVar) {
        this.f62925a = aaVar;
    }

    /* renamed from: d */
    public boolean m6327d() {
        return this.f62927c;
    }

    /* renamed from: e */
    private SAXReader m6326e() throws DocumentException {
        try {
            C20421u g = m6324g();
            if (m6327d()) {
                this.f62928d.m6638a((C20403e) new C20414n());
            }
            g.m6606o();
            for (Map.Entry<String, AbstractC20408i> entry : this.f62929e.entrySet()) {
                g.m6642a(entry.getKey(), (AbstractC20429j) new C20420t(entry.getValue()));
            }
            g.m6318a(m6328c());
            g.m6630b(m6325f());
            return g;
        } catch (SAXException e) {
            throw new DocumentException(e.getMessage(), e);
        }
    }

    /* renamed from: f */
    private XMLReader m6325f() throws SAXException {
        if (this.f62926b == null) {
            this.f62926b = C20417q.m6344a(false);
        }
        return this.f62926b;
    }

    /* renamed from: g */
    private C20421u m6324g() {
        if (this.f62928d == null) {
            this.f62928d = new C20421u();
        }
        return this.f62928d;
    }
}
