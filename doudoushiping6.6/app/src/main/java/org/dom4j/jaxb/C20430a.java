package org.dom4j.jaxb;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.io.Writer;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;
import org.dom4j.AbstractC20392f;
import org.dom4j.AbstractC20395i;
import org.dom4j.DocumentException;
import org.dom4j.p556io.AbstractC20408i;
import org.dom4j.p556io.C20397aa;
import org.dom4j.p556io.C20413m;
import org.dom4j.p556io.C20418r;
import org.xml.sax.InputSource;

/* renamed from: org.dom4j.jaxb.a */
/* loaded from: classes.dex */
public class C20430a extends AbstractC20437e {

    /* renamed from: a */
    private C20418r f62959a;

    /* renamed from: b */
    private C20397aa f62960b;

    /* renamed from: c */
    private boolean f62961c;

    /* renamed from: d */
    private C20413m f62962d;

    /* renamed from: e */
    private HashMap<String, AbstractC20433c> f62963e;

    public C20430a(String str) {
        super(str);
        this.f62963e = new HashMap<>();
        this.f62962d = new C20413m();
    }

    public C20430a(String str, ClassLoader classLoader) {
        super(str, classLoader);
        this.f62963e = new HashMap<>();
        this.f62962d = new C20413m();
    }

    public C20430a(String str, C20413m mVar) {
        super(str);
        this.f62963e = new HashMap<>();
        this.f62962d = mVar;
    }

    public C20430a(String str, ClassLoader classLoader, C20413m mVar) {
        super(str, classLoader);
        this.f62963e = new HashMap<>();
        this.f62962d = mVar;
    }

    /* renamed from: a */
    public AbstractC20392f m6220a(File file) throws DocumentException, IOException {
        return m6204c().m6341a(file);
    }

    /* renamed from: a */
    public AbstractC20392f m6219a(File file, Charset charset) throws DocumentException, IOException {
        try {
            return m6204c().m6338a(new InputStreamReader(new FileInputStream(file), charset));
        } catch (FileNotFoundException e) {
            throw new DocumentException(e.getMessage(), e);
        } catch (JAXBRuntimeException e2) {
            Throwable cause = e2.getCause();
            throw new DocumentException(cause.getMessage(), cause);
        }
    }

    /* renamed from: a */
    public AbstractC20392f m6209a(InputSource inputSource) throws DocumentException, IOException {
        try {
            return m6204c().m6331a(inputSource);
        } catch (JAXBRuntimeException e) {
            Throwable cause = e.getCause();
            throw new DocumentException(cause.getMessage(), cause);
        }
    }

    /* renamed from: a */
    public AbstractC20392f m6218a(InputStream inputStream) throws DocumentException, IOException {
        try {
            return m6204c().m6340a(inputStream);
        } catch (JAXBRuntimeException e) {
            Throwable cause = e.getCause();
            throw new DocumentException(cause.getMessage(), cause);
        }
    }

    /* renamed from: a */
    public AbstractC20392f m6217a(InputStream inputStream, String str) throws DocumentException, IOException {
        try {
            return m6204c().m6340a(inputStream);
        } catch (JAXBRuntimeException e) {
            Throwable cause = e.getCause();
            throw new DocumentException(cause.getMessage(), cause);
        }
    }

    /* renamed from: a */
    public AbstractC20392f m6215a(Reader reader) throws DocumentException, IOException {
        try {
            return m6204c().m6338a(reader);
        } catch (JAXBRuntimeException e) {
            Throwable cause = e.getCause();
            throw new DocumentException(cause.getMessage(), cause);
        }
    }

    /* renamed from: a */
    public AbstractC20392f m6214a(Reader reader, String str) throws DocumentException, IOException {
        try {
            return m6204c().m6338a(reader);
        } catch (JAXBRuntimeException e) {
            Throwable cause = e.getCause();
            throw new DocumentException(cause.getMessage(), cause);
        }
    }

    /* renamed from: a */
    public AbstractC20392f m6212a(String str) throws DocumentException, IOException {
        try {
            return m6204c().m6336a(str);
        } catch (JAXBRuntimeException e) {
            Throwable cause = e.getCause();
            throw new DocumentException(cause.getMessage(), cause);
        }
    }

    /* renamed from: a */
    public AbstractC20392f m6210a(URL url) throws DocumentException, IOException {
        try {
            return m6204c().m6334a(url);
        } catch (JAXBRuntimeException e) {
            Throwable cause = e.getCause();
            throw new DocumentException(cause.getMessage(), cause);
        }
    }

    /* renamed from: b */
    public void m6206b(File file) throws IOException {
        m6201f().m6599a((OutputStream) new FileOutputStream(file));
    }

    /* renamed from: a */
    public void m6216a(OutputStream outputStream) throws IOException {
        m6201f().m6599a(outputStream);
    }

    /* renamed from: a */
    public void m6213a(Writer writer) throws IOException {
        m6201f().m6597a(writer);
    }

    /* renamed from: a */
    public void m6211a(String str, AbstractC20433c cVar) {
        this.f62963e.put(str, cVar);
    }

    /* renamed from: b */
    public void m6205b(String str) {
        this.f62963e.remove(str);
        m6203d().m6329b(str);
    }

    /* renamed from: a */
    public void m6221a() {
        this.f62963e.clear();
        m6203d().m6342a();
    }

    /* renamed from: b */
    public boolean m6207b() {
        return this.f62961c;
    }

    /* renamed from: a */
    public void m6208a(boolean z) {
        this.f62961c = z;
    }

    /* renamed from: c */
    private C20418r m6204c() throws IOException {
        this.f62959a = new C20418r(m6207b());
        this.f62959a.m6342a();
        for (Map.Entry<String, AbstractC20433c> entry : this.f62963e.entrySet()) {
            m6203d().m6335a(entry.getKey(), new C20431a(this, entry.getValue()));
        }
        this.f62959a.m6332a(m6202e());
        return this.f62959a;
    }

    /* renamed from: d */
    private C20418r m6203d() {
        if (this.f62959a == null) {
            this.f62959a = new C20418r(m6207b());
        }
        return this.f62959a;
    }

    /* renamed from: e */
    private C20397aa m6202e() {
        return this.f62960b;
    }

    /* renamed from: f */
    private C20397aa m6201f() throws IOException {
        if (this.f62960b == null) {
            this.f62960b = new C20397aa(this.f62962d);
        }
        return this.f62960b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: org.dom4j.jaxb.a$a */
    /* loaded from: classes.dex */
    public class C20431a implements AbstractC20408i {

        /* renamed from: b */
        private C20430a f62965b;

        /* renamed from: c */
        private AbstractC20433c f62966c;

        public C20431a(C20430a aVar, AbstractC20433c cVar) {
            this.f62965b = aVar;
            this.f62966c = cVar;
        }

        @Override // org.dom4j.p556io.AbstractC20408i
        /* renamed from: a */
        public AbstractC20395i mo6200a(AbstractC20395i iVar) throws Exception {
            return this.f62965b.m6177a(this.f62966c.m6198a(this.f62965b.m6176a(iVar)));
        }
    }
}
