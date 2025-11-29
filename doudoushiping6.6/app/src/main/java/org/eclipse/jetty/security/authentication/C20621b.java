package org.eclipse.jetty.security.authentication;

import java.io.InputStream;
import java.security.KeyStore;
import java.security.Principal;
import java.security.cert.CRL;
import java.security.cert.X509Certificate;
import java.util.Collection;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.eclipse.jetty.security.C20661v;
import org.eclipse.jetty.security.ServerAuthException;
import org.eclipse.jetty.server.AbstractC20671ac;
import org.eclipse.jetty.server.AbstractC20727f;
import org.eclipse.jetty.util.C20919e;
import org.eclipse.jetty.util.security.C20969b;
import org.eclipse.jetty.util.security.C20970c;
import org.eclipse.jetty.util.security.Password;

/* renamed from: org.eclipse.jetty.security.authentication.b */
/* loaded from: classes.dex */
public class C20621b extends AbstractC20629e {

    /* renamed from: a */
    private static final String f64039a = "org.eclipse.jetty.ssl.password";

    /* renamed from: b */
    private String f64040b;

    /* renamed from: c */
    private String f64041c;

    /* renamed from: e */
    private transient Password f64043e;

    /* renamed from: f */
    private boolean f64044f;

    /* renamed from: g */
    private String f64045g;

    /* renamed from: m */
    private String f64049m;

    /* renamed from: d */
    private String f64042d = "JKS";

    /* renamed from: h */
    private int f64046h = -1;

    /* renamed from: k */
    private boolean f64047k = false;

    /* renamed from: l */
    private boolean f64048l = false;

    @Override // org.eclipse.jetty.security.AbstractC20616a
    /* renamed from: a */
    public String mo5290a() {
        return "CLIENT_CERT";
    }

    @Override // org.eclipse.jetty.security.AbstractC20616a
    /* renamed from: a */
    public boolean mo5288a(ServletRequest servletRequest, ServletResponse servletResponse, boolean z, AbstractC20727f.AbstractC20738f fVar) throws ServerAuthException {
        return true;
    }

    @Override // org.eclipse.jetty.security.AbstractC20616a
    /* renamed from: a */
    public AbstractC20727f mo5289a(ServletRequest servletRequest, ServletResponse servletResponse, boolean z) throws ServerAuthException {
        if (!z) {
            return new C20622c(this);
        }
        HttpServletResponse httpServletResponse = (HttpServletResponse) servletResponse;
        X509Certificate[] x509CertificateArr = (X509Certificate[]) ((HttpServletRequest) servletRequest).mo3907a("javax.servlet.request.X509Certificate");
        if (x509CertificateArr != null) {
            try {
                if (x509CertificateArr.length > 0) {
                    if (this.f64044f) {
                        new C20970c(m5334a(null, this.f64040b, this.f64042d, this.f64041c, this.f64043e == null ? null : this.f64043e.toString()), m5333a(this.f64045g)).m2996a(x509CertificateArr);
                    }
                    for (X509Certificate x509Certificate : x509CertificateArr) {
                        if (x509Certificate != null) {
                            Principal subjectDN = x509Certificate.getSubjectDN();
                            if (subjectDN == null) {
                                subjectDN = x509Certificate.getIssuerDN();
                            }
                            AbstractC20671ac a = mo5304a(subjectDN == null ? "clientcert" : subjectDN.getName(), C20919e.m3369a(x509Certificate.getSignature()), servletRequest);
                            if (a != null) {
                                return new C20661v(mo5290a(), a);
                            }
                        }
                    }
                }
            } catch (Exception e) {
                throw new ServerAuthException(e.getMessage());
            }
        }
        if (C20622c.m5313a(httpServletResponse)) {
            return AbstractC20727f.f64475c;
        }
        httpServletResponse.mo3954c(403);
        return AbstractC20727f.f64478f;
    }

    /* renamed from: a */
    protected KeyStore m5334a(InputStream inputStream, String str, String str2, String str3, String str4) throws Exception {
        return C20969b.m3005a(inputStream, str, str2, str3, str4);
    }

    /* renamed from: a */
    protected Collection<? extends CRL> m5333a(String str) throws Exception {
        return C20969b.m3004a(str);
    }

    /* renamed from: b */
    public boolean m5331b() {
        return this.f64044f;
    }

    /* renamed from: a */
    public void m5332a(boolean z) {
        this.f64044f = z;
    }

    /* renamed from: c */
    public String m5328c() {
        return this.f64040b;
    }

    /* renamed from: b */
    public void m5330b(String str) {
        this.f64040b = str;
    }

    /* renamed from: d */
    public String m5325d() {
        return this.f64041c;
    }

    /* renamed from: c */
    public void m5327c(String str) {
        this.f64041c = str;
    }

    /* renamed from: e */
    public String m5323e() {
        return this.f64042d;
    }

    /* renamed from: d */
    public void m5324d(String str) {
        this.f64042d = str;
    }

    /* renamed from: e */
    public void m5322e(String str) {
        this.f64043e = Password.getPassword("org.eclipse.jetty.ssl.password", str, null);
    }

    /* renamed from: f */
    public String m5321f() {
        return this.f64045g;
    }

    /* renamed from: f */
    public void m5320f(String str) {
        this.f64045g = str;
    }

    /* renamed from: g */
    public int m5319g() {
        return this.f64046h;
    }

    /* renamed from: a */
    public void m5335a(int i) {
        this.f64046h = i;
    }

    /* renamed from: h */
    public boolean m5317h() {
        return this.f64047k;
    }

    /* renamed from: b */
    public void m5329b(boolean z) {
        this.f64047k = z;
    }

    /* renamed from: i */
    public boolean m5316i() {
        return this.f64048l;
    }

    /* renamed from: c */
    public void m5326c(boolean z) {
        this.f64048l = z;
    }

    /* renamed from: j */
    public String m5315j() {
        return this.f64049m;
    }

    /* renamed from: g */
    public void m5318g(String str) {
        this.f64049m = str;
    }
}
