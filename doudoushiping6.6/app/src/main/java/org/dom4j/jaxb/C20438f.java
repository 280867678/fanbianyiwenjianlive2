package org.dom4j.jaxb;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.Writer;
import javax.xml.bind.Element;
import javax.xml.bind.JAXBException;
import org.dom4j.AbstractC20395i;
import org.dom4j.p556io.C20397aa;
import org.dom4j.p556io.C20413m;
import org.xml.sax.SAXException;

/* renamed from: org.dom4j.jaxb.f */
/* loaded from: classes.dex */
public class C20438f extends AbstractC20437e {

    /* renamed from: a */
    private C20397aa f62978a;

    /* renamed from: b */
    private C20413m f62979b;

    public C20438f(String str) {
        super(str);
        this.f62979b = new C20413m();
    }

    public C20438f(String str, C20413m mVar) {
        super(str);
        this.f62979b = mVar;
    }

    public C20438f(String str, ClassLoader classLoader) {
        super(str, classLoader);
    }

    public C20438f(String str, ClassLoader classLoader, C20413m mVar) {
        super(str, classLoader);
        this.f62979b = mVar;
    }

    /* renamed from: a */
    public C20413m m6173a() {
        return this.f62979b;
    }

    /* renamed from: a */
    public void m6172a(File file) throws IOException {
        m6163d().m6599a((OutputStream) new FileOutputStream(file));
    }

    /* renamed from: a */
    public void m6171a(OutputStream outputStream) throws IOException {
        m6163d().m6599a(outputStream);
    }

    /* renamed from: a */
    public void m6170a(Writer writer) throws IOException {
        m6163d().m6597a(writer);
    }

    /* renamed from: b */
    public void m6169b() throws IOException, SAXException {
        m6163d().startDocument();
    }

    /* renamed from: c */
    public void m6166c() throws IOException, SAXException {
        m6163d().endDocument();
    }

    /* renamed from: b */
    public void m6168b(Element element) throws IOException, JAXBException {
        m6163d().m6576b(m6177a(element));
    }

    /* renamed from: c */
    public void m6165c(Element element) throws IOException, JAXBException {
        m6163d().m6566d(m6177a(element));
    }

    /* renamed from: d */
    public void m6162d(Element element) throws IOException, JAXBException {
        m6163d().m6569c(m6177a(element));
    }

    /* renamed from: b */
    public void m6167b(AbstractC20395i iVar) throws IOException {
        m6163d().m6576b(iVar);
    }

    /* renamed from: c */
    public void m6164c(AbstractC20395i iVar) throws IOException {
        m6163d().m6566d(iVar);
    }

    /* renamed from: d */
    public void m6161d(AbstractC20395i iVar) throws IOException {
        m6163d().m6569c(iVar);
    }

    /* renamed from: d */
    private C20397aa m6163d() throws IOException {
        if (this.f62978a == null) {
            C20413m mVar = this.f62979b;
            if (mVar != null) {
                this.f62978a = new C20397aa(mVar);
            } else {
                this.f62978a = new C20397aa();
            }
        }
        return this.f62978a;
    }
}
