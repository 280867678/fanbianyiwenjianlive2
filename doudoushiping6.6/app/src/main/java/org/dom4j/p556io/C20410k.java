package org.dom4j.p556io;

import com.tomatolive.library.utils.ConstantUtils;
import java.io.IOException;
import java.io.OutputStream;
import java.io.StringWriter;
import java.io.UnsupportedEncodingException;
import java.io.Writer;
import java.util.HashSet;
import java.util.Set;
import java.util.Stack;
import org.dom4j.AbstractC20395i;
import org.dom4j.AbstractC20440l;
import org.dom4j.C20393g;
import org.dom4j.DocumentException;
import org.xml.sax.SAXException;

/* renamed from: org.dom4j.io.k */
/* loaded from: classes.dex */
public class C20410k extends C20397aa {

    /* renamed from: j */
    private Stack<C20411a> f62872j = new Stack<>();

    /* renamed from: k */
    private String f62873k = "";

    /* renamed from: l */
    private int f62874l = 0;

    /* renamed from: m */
    private int f62875m = -1;

    /* renamed from: n */
    private HashSet<String> f62876n = f62869a;

    /* renamed from: o */
    private HashSet<String> f62877o;

    /* renamed from: i */
    private static String f62871i = System.getProperty("line.separator");

    /* renamed from: a */
    protected static final HashSet<String> f62869a = new HashSet<>();

    /* renamed from: b */
    protected static final C20413m f62870b = new C20413m(ConstantUtils.PLACEHOLDER_STR_TWO, true);

    @Override // org.dom4j.p556io.C20397aa
    /* renamed from: a */
    protected void mo6433a() throws IOException {
    }

    @Override // org.dom4j.p556io.C20397aa, org.xml.sax.ext.LexicalHandler
    public void endCDATA() throws SAXException {
    }

    @Override // org.dom4j.p556io.C20397aa, org.xml.sax.ext.LexicalHandler
    public void startCDATA() throws SAXException {
    }

    static {
        f62869a.add("PRE");
        f62869a.add("SCRIPT");
        f62869a.add("STYLE");
        f62869a.add("TEXTAREA");
        f62870b.m6390f(true);
        f62870b.m6396c(true);
    }

    public C20410k(Writer writer) {
        super(writer, f62870b);
    }

    public C20410k(Writer writer, C20413m mVar) {
        super(writer, mVar);
    }

    public C20410k() throws UnsupportedEncodingException {
        super(f62870b);
    }

    public C20410k(C20413m mVar) throws UnsupportedEncodingException {
        super(mVar);
    }

    public C20410k(OutputStream outputStream) throws UnsupportedEncodingException {
        super(outputStream, f62870b);
    }

    public C20410k(OutputStream outputStream, C20413m mVar) throws UnsupportedEncodingException {
        super(outputStream, mVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.dom4j.p556io.C20397aa
    /* renamed from: a */
    public void mo6432a(String str) throws IOException {
        if (m6544p().m6382k()) {
            super.mo6432a(str);
        } else {
            this.f62809g.write(str);
        }
        this.f62807e = 4;
    }

    @Override // org.dom4j.p556io.C20397aa
    /* renamed from: a */
    protected void mo6428a(AbstractC20440l lVar) throws IOException {
        this.f62809g.write(lVar.getText());
        this.f62807e = 5;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.dom4j.p556io.C20397aa
    /* renamed from: b */
    public void mo6426b(String str) throws IOException {
        if (!str.equals("\n")) {
            this.f62873k = str;
            if (this.f62872j.empty()) {
                super.mo6426b(str.trim());
            } else {
                super.mo6426b(str);
            }
        } else if (!this.f62872j.empty()) {
            super.mo6426b(f62871i);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.dom4j.p556io.C20397aa
    /* renamed from: c */
    public void mo6423c(String str) throws IOException {
        if (!m6420e(str)) {
            super.mo6423c(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.dom4j.p556io.C20397aa
    /* renamed from: d */
    public void mo6421d(String str) throws IOException {
        if (m6544p().m6382k()) {
            if (m6420e(str)) {
                this.f62809g.write(" />");
            } else {
                super.mo6421d(str);
            }
        } else if (m6420e(str)) {
            this.f62809g.write(">");
        } else {
            super.mo6421d(str);
        }
    }

    /* renamed from: e */
    protected boolean m6420e(String str) {
        return m6415r().contains(str.toUpperCase());
    }

    /* renamed from: r */
    private HashSet<String> m6415r() {
        if (this.f62877o == null) {
            this.f62877o = new HashSet<>();
            m6430a((Set<String>) this.f62877o);
        }
        return this.f62877o;
    }

    /* renamed from: a */
    protected void m6430a(Set<String> set) {
        set.add("AREA");
        set.add("BASE");
        set.add("BR");
        set.add("COL");
        set.add("HR");
        set.add("IMG");
        set.add("INPUT");
        set.add("LINK");
        set.add("META");
        set.add("P");
        set.add("PARAM");
    }

    /* renamed from: b */
    public Set<String> m6427b() {
        return (Set) m6415r().clone();
    }

    /* renamed from: b */
    public void m6425b(Set<String> set) {
        this.f62877o = new HashSet<>();
        if (set != null) {
            this.f62877o = new HashSet<>();
            for (String str : set) {
                if (str != null) {
                    this.f62877o.add(str.toUpperCase());
                }
            }
        }
    }

    /* renamed from: c */
    public Set<String> m6424c() {
        return (Set) this.f62876n.clone();
    }

    /* renamed from: c */
    public void m6422c(Set<String> set) {
        this.f62876n = new HashSet<>();
        if (set != null) {
            for (String str : set) {
                if (str != null) {
                    this.f62876n.add(str.toUpperCase());
                }
            }
        }
    }

    /* renamed from: f */
    public boolean m6419f(String str) {
        HashSet<String> hashSet = this.f62876n;
        return hashSet != null && hashSet.contains(str.toUpperCase());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.dom4j.p556io.C20397aa
    /* renamed from: a */
    public void mo6429a(AbstractC20395i iVar) throws IOException {
        int i;
        if (this.f62875m == -1) {
            m6414s();
        }
        int i2 = this.f62875m;
        if (i2 > 0 && (i = this.f62874l) > 0 && i % i2 == 0) {
            this.f62809g.write(f62871i);
        }
        this.f62874l++;
        String qualifiedName = iVar.getQualifiedName();
        String str = this.f62873k;
        iVar.nodeCount();
        if (m6419f(qualifiedName)) {
            C20413m p = m6544p();
            boolean b = p.m6402b();
            boolean h = p.m6387h();
            String j = p.m6383j();
            this.f62872j.push(new C20411a(b, h, j));
            try {
                super.m6549m();
                if (str.trim().length() == 0 && j != null && j.length() > 0) {
                    this.f62809g.write(m6416o(str));
                }
                p.m6404a(false);
                p.m6390f(false);
                p.m6397c("");
                super.mo6429a(iVar);
            } finally {
                C20411a pop = this.f62872j.pop();
                p.m6404a(pop.m6413a());
                p.m6390f(pop.m6412b());
                p.m6397c(pop.m6411c());
            }
        } else {
            super.mo6429a(iVar);
        }
    }

    /* renamed from: o */
    private String m6416o(String str) {
        int length = str.length();
        StringBuffer stringBuffer = new StringBuffer(length);
        for (int i = 0; i < length; i++) {
            char charAt = str.charAt(i);
            if (!(charAt == '\n' || charAt == '\r')) {
                stringBuffer.append(charAt);
            }
        }
        return stringBuffer.toString();
    }

    /* renamed from: s */
    private void m6414s() {
        if (m6544p().m6402b()) {
            this.f62875m = 0;
        } else {
            this.f62875m = m6544p().m6381l();
        }
    }

    /* renamed from: g */
    public static String m6418g(String str) throws IOException, UnsupportedEncodingException, DocumentException {
        return m6431a(str, true, true, false, true);
    }

    /* renamed from: h */
    public static String m6417h(String str) throws IOException, UnsupportedEncodingException, DocumentException {
        return m6431a(str, true, true, true, false);
    }

    /* renamed from: a */
    public static String m6431a(String str, boolean z, boolean z2, boolean z3, boolean z4) throws IOException, UnsupportedEncodingException, DocumentException {
        StringWriter stringWriter = new StringWriter();
        C20413m n = C20413m.m6379n();
        n.m6404a(z);
        n.m6390f(z2);
        n.m6384i(z3);
        n.m6392e(z4);
        C20410k kVar = new C20410k(stringWriter, n);
        kVar.m6589a(C20393g.m6651i(str));
        kVar.m6563f();
        return stringWriter.toString();
    }

    /* renamed from: org.dom4j.io.k$a */
    /* loaded from: classes.dex */
    private class C20411a {

        /* renamed from: b */
        private boolean f62879b;

        /* renamed from: c */
        private boolean f62880c;

        /* renamed from: d */
        private String f62881d;

        public C20411a(boolean z, boolean z2, String str) {
            this.f62879b = false;
            this.f62880c = false;
            this.f62881d = "";
            this.f62879b = z;
            this.f62880c = z2;
            this.f62881d = str;
        }

        /* renamed from: a */
        public boolean m6413a() {
            return this.f62879b;
        }

        /* renamed from: b */
        public boolean m6412b() {
            return this.f62880c;
        }

        /* renamed from: c */
        public String m6411c() {
            return this.f62881d;
        }
    }
}
