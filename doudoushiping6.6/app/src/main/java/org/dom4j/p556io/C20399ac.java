package org.dom4j.p556io;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.URL;
import org.dom4j.AbstractC20392f;
import org.dom4j.AbstractC20395i;
import org.dom4j.AbstractC20429j;
import org.dom4j.DocumentException;
import org.dom4j.DocumentFactory;
import org.dom4j.p555c.C20383a;
import org.gjt.xpp.XmlEndTag;
import org.gjt.xpp.XmlPullParser;
import org.gjt.xpp.XmlPullParserException;
import org.gjt.xpp.XmlPullParserFactory;

/* renamed from: org.dom4j.io.ac */
/* loaded from: classes.dex */
public class C20399ac {

    /* renamed from: a */
    private DocumentFactory f62828a;

    /* renamed from: b */
    private XmlPullParser f62829b;

    /* renamed from: c */
    private XmlPullParserFactory f62830c;

    /* renamed from: d */
    private C20403e f62831d;

    public C20399ac() {
    }

    public C20399ac(DocumentFactory documentFactory) {
        this.f62828a = documentFactory;
    }

    /* renamed from: a */
    public AbstractC20392f m6521a(File file) throws DocumentException, IOException, XmlPullParserException {
        return m6517a(new BufferedReader(new FileReader(file)), file.getAbsolutePath());
    }

    /* renamed from: a */
    public AbstractC20392f m6514a(URL url) throws DocumentException, IOException, XmlPullParserException {
        return m6517a(m6507b(url.openStream()), url.toExternalForm());
    }

    /* renamed from: a */
    public AbstractC20392f m6516a(String str) throws DocumentException, IOException, XmlPullParserException {
        if (str.indexOf(58) >= 0) {
            return m6514a(new URL(str));
        }
        return m6521a(new File(str));
    }

    /* renamed from: a */
    public AbstractC20392f m6520a(InputStream inputStream) throws DocumentException, IOException, XmlPullParserException {
        return m6518a(m6507b(inputStream));
    }

    /* renamed from: a */
    public AbstractC20392f m6518a(Reader reader) throws DocumentException, IOException, XmlPullParserException {
        m6522a().setInput(reader);
        return m6504d();
    }

    /* renamed from: a */
    public AbstractC20392f m6509a(char[] cArr) throws DocumentException, IOException, XmlPullParserException {
        m6522a().setInput(cArr);
        return m6504d();
    }

    /* renamed from: a */
    public AbstractC20392f m6519a(InputStream inputStream, String str) throws DocumentException, IOException, XmlPullParserException {
        return m6517a(m6507b(inputStream), str);
    }

    /* renamed from: a */
    public AbstractC20392f m6517a(Reader reader, String str) throws DocumentException, IOException, XmlPullParserException {
        AbstractC20392f a = m6518a(reader);
        a.setName(str);
        return a;
    }

    /* renamed from: a */
    public XmlPullParser m6522a() throws XmlPullParserException {
        if (this.f62829b == null) {
            this.f62829b = m6508b().newPullParser();
        }
        return this.f62829b;
    }

    /* renamed from: b */
    public XmlPullParserFactory m6508b() throws XmlPullParserException {
        if (this.f62830c == null) {
            this.f62830c = XmlPullParserFactory.newInstance();
        }
        return this.f62830c;
    }

    /* renamed from: a */
    public void m6510a(XmlPullParserFactory xmlPullParserFactory) {
        this.f62830c = xmlPullParserFactory;
    }

    /* renamed from: c */
    public DocumentFactory m6505c() {
        if (this.f62828a == null) {
            this.f62828a = DocumentFactory.getInstance();
        }
        return this.f62828a;
    }

    /* renamed from: a */
    public void m6513a(DocumentFactory documentFactory) {
        this.f62828a = documentFactory;
    }

    /* renamed from: a */
    public void m6515a(String str, AbstractC20429j jVar) {
        m6503e().m6452a(str, jVar);
    }

    /* renamed from: b */
    public void m6506b(String str) {
        m6503e().m6453a(str);
    }

    /* renamed from: a */
    public void m6511a(AbstractC20429j jVar) {
        m6503e().m6451a(jVar);
    }

    /* renamed from: d */
    protected AbstractC20392f m6504d() throws DocumentException, IOException, XmlPullParserException {
        AbstractC20392f createDocument = m6505c().createDocument();
        XmlPullParser a = m6522a();
        a.setNamespaceAware(true);
        C20383a aVar = new C20383a();
        XmlEndTag newEndTag = this.f62830c.newEndTag();
        AbstractC20395i iVar = null;
        while (true) {
            byte next = a.next();
            if (next == 1) {
                return createDocument;
            }
            if (next == 2) {
                a.readStartTag(aVar);
                AbstractC20395i j = aVar.m6756j();
                if (iVar != null) {
                    iVar.add(j);
                } else {
                    createDocument.add(j);
                }
                iVar = j;
            } else if (next == 3) {
                a.readEndTag(newEndTag);
                if (iVar != null) {
                    iVar = iVar.getParent();
                }
            } else if (next == 4) {
                String readContent = a.readContent();
                if (iVar != null) {
                    iVar.addText(readContent);
                } else {
                    throw new DocumentException("Cannot have text content outside of the root document");
                }
            } else {
                throw new DocumentException("Error: unknown type: " + ((int) next));
            }
        }
    }

    /* renamed from: e */
    protected C20403e m6503e() {
        if (this.f62831d == null) {
            this.f62831d = new C20403e();
        }
        return this.f62831d;
    }

    /* renamed from: a */
    protected void m6512a(C20403e eVar) {
        this.f62831d = eVar;
    }

    /* renamed from: b */
    protected Reader m6507b(InputStream inputStream) throws IOException {
        return new BufferedReader(new InputStreamReader(inputStream));
    }
}
