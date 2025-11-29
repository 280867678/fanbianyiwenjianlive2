package org.dom4j.jaxb;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.URL;
import java.nio.charset.Charset;
import javax.xml.bind.Element;
import org.dom4j.AbstractC20392f;
import org.dom4j.AbstractC20395i;
import org.dom4j.AbstractC20429j;
import org.dom4j.AbstractC20439k;
import org.dom4j.DocumentException;
import org.dom4j.p556io.SAXReader;
import org.xml.sax.InputSource;

/* renamed from: org.dom4j.jaxb.d */
/* loaded from: classes.dex */
public class C20434d extends AbstractC20437e {

    /* renamed from: a */
    private SAXReader f62967a;

    /* renamed from: b */
    private boolean f62968b;

    public C20434d(String str) {
        super(str);
    }

    public C20434d(String str, ClassLoader classLoader) {
        super(str, classLoader);
    }

    /* renamed from: a */
    public AbstractC20392f m6196a(File file) throws DocumentException {
        return m6182c().m6649a(file);
    }

    /* renamed from: a */
    public AbstractC20392f m6195a(File file, Charset charset) throws DocumentException {
        try {
            return m6182c().m6646a(new InputStreamReader(new FileInputStream(file), charset));
        } catch (FileNotFoundException e) {
            throw new DocumentException(e.getMessage(), e);
        } catch (JAXBRuntimeException e2) {
            Throwable cause = e2.getCause();
            throw new DocumentException(cause.getMessage(), cause);
        }
    }

    /* renamed from: a */
    public AbstractC20392f m6186a(InputSource inputSource) throws DocumentException {
        try {
            return m6182c().m6634a(inputSource);
        } catch (JAXBRuntimeException e) {
            Throwable cause = e.getCause();
            throw new DocumentException(cause.getMessage(), cause);
        }
    }

    /* renamed from: a */
    public AbstractC20392f m6194a(InputStream inputStream) throws DocumentException {
        try {
            return m6182c().m6648a(inputStream);
        } catch (JAXBRuntimeException e) {
            Throwable cause = e.getCause();
            throw new DocumentException(cause.getMessage(), cause);
        }
    }

    /* renamed from: a */
    public AbstractC20392f m6193a(InputStream inputStream, String str) throws DocumentException {
        try {
            return m6182c().m6648a(inputStream);
        } catch (JAXBRuntimeException e) {
            Throwable cause = e.getCause();
            throw new DocumentException(cause.getMessage(), cause);
        }
    }

    /* renamed from: a */
    public AbstractC20392f m6192a(Reader reader) throws DocumentException {
        try {
            return m6182c().m6646a(reader);
        } catch (JAXBRuntimeException e) {
            Throwable cause = e.getCause();
            throw new DocumentException(cause.getMessage(), cause);
        }
    }

    /* renamed from: a */
    public AbstractC20392f m6191a(Reader reader, String str) throws DocumentException {
        try {
            return m6182c().m6646a(reader);
        } catch (JAXBRuntimeException e) {
            Throwable cause = e.getCause();
            throw new DocumentException(cause.getMessage(), cause);
        }
    }

    /* renamed from: a */
    public AbstractC20392f m6190a(String str) throws DocumentException {
        try {
            return m6182c().m6644a(str);
        } catch (JAXBRuntimeException e) {
            Throwable cause = e.getCause();
            throw new DocumentException(cause.getMessage(), cause);
        }
    }

    /* renamed from: a */
    public AbstractC20392f m6187a(URL url) throws DocumentException {
        try {
            return m6182c().m6640a(url);
        } catch (JAXBRuntimeException e) {
            Throwable cause = e.getCause();
            throw new DocumentException(cause.getMessage(), cause);
        }
    }

    /* renamed from: a */
    public void m6188a(String str, AbstractC20432b bVar) {
        m6182c().m6642a(str, (AbstractC20429j) new C20436b(this, bVar));
    }

    /* renamed from: b */
    public void m6183b(String str) {
        m6182c().m6623d(str);
    }

    /* renamed from: a */
    public void m6189a(String str, AbstractC20429j jVar) {
        m6182c().m6642a(str, jVar);
    }

    /* renamed from: c */
    public void m6181c(String str) {
        m6182c().m6623d(str);
    }

    /* renamed from: a */
    public void m6197a() {
        m6182c().m6606o();
    }

    /* renamed from: b */
    public boolean m6184b() {
        return this.f62968b;
    }

    /* renamed from: a */
    public void m6185a(boolean z) {
        this.f62968b = z;
        if (z) {
            m6182c().m6637a(new C20435a());
        }
    }

    /* renamed from: c */
    private SAXReader m6182c() {
        if (this.f62967a == null) {
            this.f62967a = new SAXReader();
        }
        return this.f62967a;
    }

    /* renamed from: org.dom4j.jaxb.d$b */
    /* loaded from: classes.dex */
    private class C20436b implements AbstractC20429j {

        /* renamed from: b */
        private C20434d f62971b;

        /* renamed from: c */
        private AbstractC20432b f62972c;

        @Override // org.dom4j.AbstractC20429j
        /* renamed from: a */
        public void mo6180a(AbstractC20439k kVar) {
        }

        public C20436b(C20434d dVar, AbstractC20432b bVar) {
            this.f62971b = dVar;
            this.f62972c = bVar;
        }

        @Override // org.dom4j.AbstractC20429j
        /* renamed from: b */
        public void mo6179b(AbstractC20439k kVar) {
            try {
                AbstractC20395i c = kVar.mo6155c();
                Element a = this.f62971b.m6176a(c);
                if (this.f62971b.m6184b()) {
                    c.detach();
                }
                this.f62972c.m6199a(a);
            } catch (Exception e) {
                throw new JAXBRuntimeException(e);
            }
        }
    }

    /* renamed from: org.dom4j.jaxb.d$a */
    /* loaded from: classes.dex */
    private class C20435a implements AbstractC20429j {
        @Override // org.dom4j.AbstractC20429j
        /* renamed from: a */
        public void mo6180a(AbstractC20439k kVar) {
        }

        public C20435a() {
        }

        @Override // org.dom4j.AbstractC20429j
        /* renamed from: b */
        public void mo6179b(AbstractC20439k kVar) {
            kVar.mo6155c().detach();
        }
    }
}
