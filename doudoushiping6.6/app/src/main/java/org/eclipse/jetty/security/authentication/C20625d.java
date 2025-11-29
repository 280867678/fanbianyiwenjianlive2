package org.eclipse.jetty.security.authentication;

import java.io.IOException;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Locale;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletRequestWrapper;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpServletResponseWrapper;
import javax.servlet.http.HttpSession;
import org.eclipse.jetty.http.C20552k;
import org.eclipse.jetty.security.AbstractC20616a;
import org.eclipse.jetty.security.C20661v;
import org.eclipse.jetty.security.ServerAuthException;
import org.eclipse.jetty.server.AbstractC20671ac;
import org.eclipse.jetty.server.AbstractC20675b;
import org.eclipse.jetty.server.AbstractC20727f;
import org.eclipse.jetty.server.C20801s;
import org.eclipse.jetty.util.C20975u;
import org.eclipse.jetty.util.C20977w;
import org.eclipse.jetty.util.MultiMap;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;

/* renamed from: org.eclipse.jetty.security.authentication.d */
/* loaded from: classes.dex */
public class C20625d extends AbstractC20629e {

    /* renamed from: a */
    public static final String f64055a = "org.eclipse.jetty.security.form_login_page";

    /* renamed from: b */
    public static final String f64056b = "org.eclipse.jetty.security.form_error_page";

    /* renamed from: c */
    public static final String f64057c = "org.eclipse.jetty.security.dispatch";

    /* renamed from: d */
    public static final String f64058d = "org.eclipse.jetty.security.form_URI";

    /* renamed from: e */
    public static final String f64059e = "org.eclipse.jetty.security.form_POST";

    /* renamed from: f */
    public static final String f64060f = "/j_security_check";

    /* renamed from: g */
    public static final String f64061g = "j_username";

    /* renamed from: h */
    public static final String f64062h = "j_password";

    /* renamed from: k */
    private static final AbstractC20904e f64063k = C20902d.m3444a(C20625d.class);

    /* renamed from: l */
    private String f64064l;

    /* renamed from: m */
    private String f64065m;

    /* renamed from: n */
    private String f64066n;

    /* renamed from: o */
    private String f64067o;

    /* renamed from: p */
    private boolean f64068p;

    /* renamed from: q */
    private boolean f64069q;

    @Override // org.eclipse.jetty.security.AbstractC20616a
    /* renamed from: a */
    public String mo5290a() {
        return "FORM";
    }

    @Override // org.eclipse.jetty.security.AbstractC20616a
    /* renamed from: a */
    public boolean mo5288a(ServletRequest servletRequest, ServletResponse servletResponse, boolean z, AbstractC20727f.AbstractC20738f fVar) throws ServerAuthException {
        return true;
    }

    public C20625d() {
    }

    public C20625d(String str, String str2, boolean z) {
        this();
        if (str != null) {
            m5307c(str);
        }
        if (str2 != null) {
            m5306d(str2);
        }
        this.f64068p = z;
    }

    /* renamed from: a */
    public void m5310a(boolean z) {
        this.f64069q = z;
    }

    /* renamed from: b */
    public boolean m5309b() {
        return this.f64069q;
    }

    @Override // org.eclipse.jetty.security.authentication.AbstractC20629e, org.eclipse.jetty.security.AbstractC20616a
    /* renamed from: a */
    public void mo5302a(AbstractC20616a.AbstractC20617a aVar) {
        super.mo5302a(aVar);
        String d_ = aVar.mo5188d_(f64055a);
        if (d_ != null) {
            m5307c(d_);
        }
        String d_2 = aVar.mo5188d_(f64056b);
        if (d_2 != null) {
            m5306d(d_2);
        }
        String d_3 = aVar.mo5188d_(f64057c);
        this.f64068p = d_3 == null ? this.f64068p : Boolean.valueOf(d_3).booleanValue();
    }

    /* renamed from: c */
    private void m5307c(String str) {
        if (!str.startsWith("/")) {
            f64063k.mo3414a("form-login-page must start with /", new Object[0]);
            str = "/" + str;
        }
        this.f64066n = str;
        this.f64067o = str;
        if (this.f64067o.indexOf(63) > 0) {
            String str2 = this.f64067o;
            this.f64067o = str2.substring(0, str2.indexOf(63));
        }
    }

    /* renamed from: d */
    private void m5306d(String str) {
        if (str == null || str.trim().length() == 0) {
            this.f64065m = null;
            this.f64064l = null;
            return;
        }
        if (!str.startsWith("/")) {
            f64063k.mo3414a("form-error-page must start with /", new Object[0]);
            str = "/" + str;
        }
        this.f64064l = str;
        this.f64065m = str;
        if (this.f64065m.indexOf(63) > 0) {
            String str2 = this.f64065m;
            this.f64065m = str2.substring(0, str2.indexOf(63));
        }
    }

    @Override // org.eclipse.jetty.security.authentication.AbstractC20629e
    /* renamed from: a */
    public AbstractC20671ac mo5304a(String str, Object obj, ServletRequest servletRequest) {
        AbstractC20671ac a = super.mo5304a(str, obj, servletRequest);
        if (a != null) {
            ((HttpServletRequest) servletRequest).mo3971a(true).mo4717a(SessionAuthentication.__J_AUTHENTICATED, new SessionAuthentication(mo5290a(), a, obj));
        }
        return a;
    }

    @Override // org.eclipse.jetty.security.AbstractC20616a
    /* renamed from: a */
    public AbstractC20727f mo5289a(ServletRequest servletRequest, ServletResponse servletResponse, boolean z) throws ServerAuthException {
        String str;
        HttpServletRequest httpServletRequest = (HttpServletRequest) servletRequest;
        HttpServletResponse httpServletResponse = (HttpServletResponse) servletResponse;
        String M = httpServletRequest.mo3982M();
        if (M == null) {
            M = "/";
        }
        if (!z && !m5311a(M)) {
            return new C20622c(this);
        }
        if (m5308b(C20977w.m2928a(httpServletRequest.mo3908O(), httpServletRequest.mo3909F())) && !C20622c.m5313a(httpServletResponse)) {
            return new C20622c(this);
        }
        HttpSession a = httpServletRequest.mo3971a(true);
        try {
            if (m5311a(M)) {
                String c = httpServletRequest.mo4140c(f64061g);
                AbstractC20671ac a2 = mo5304a(c, httpServletRequest.mo4140c(f64062h), httpServletRequest);
                HttpSession a3 = httpServletRequest.mo3971a(true);
                if (a2 != null) {
                    synchronized (a3) {
                        str = (String) a3.mo4931a(f64058d);
                        if (str == null || str.length() == 0) {
                            str = httpServletRequest.mo3987H();
                            if (str.length() == 0) {
                                str = "/";
                            }
                        }
                    }
                    httpServletResponse.mo4055a(0);
                    httpServletResponse.mo3947h(httpServletResponse.mo3950e(str));
                    return new C20626a(mo5290a(), a2);
                }
                if (f64063k.mo3403b()) {
                    AbstractC20904e eVar = f64063k;
                    eVar.mo3394c("Form authentication FAILED for " + C20975u.m2955e(c), new Object[0]);
                }
                if (this.f64064l == null) {
                    if (httpServletResponse != null) {
                        httpServletResponse.mo3954c(403);
                    }
                } else if (this.f64068p) {
                    RequestDispatcher f = httpServletRequest.mo4132f(this.f64064l);
                    httpServletResponse.mo3960a("Cache-Control", "No-cache");
                    httpServletResponse.mo3961a("Expires", 1L);
                    f.mo4265a(new C20627b(httpServletRequest), new C20628c(httpServletResponse));
                } else {
                    httpServletResponse.mo3947h(httpServletResponse.mo3950e(C20977w.m2928a(httpServletRequest.mo3987H(), this.f64064l)));
                }
                return AbstractC20727f.f64478f;
            }
            AbstractC20727f fVar = (AbstractC20727f) a.mo4931a(SessionAuthentication.__J_AUTHENTICATED);
            if (fVar != null) {
                if (!(fVar instanceof AbstractC20727f.AbstractC20738f) || this.f64071i == null || this.f64071i.mo5172a(((AbstractC20727f.AbstractC20738f) fVar).getUserIdentity())) {
                    String str2 = (String) a.mo4931a(f64058d);
                    if (str2 != null) {
                        MultiMap<String> multiMap = (MultiMap) a.mo4931a(f64059e);
                        if (multiMap != null) {
                            StringBuffer N = httpServletRequest.mo3981N();
                            if (httpServletRequest.mo3986I() != null) {
                                N.append("?");
                                N.append(httpServletRequest.mo3986I());
                            }
                            if (str2.equals(N.toString())) {
                                a.mo4712c(f64059e);
                                C20801s n = servletRequest instanceof C20801s ? (C20801s) servletRequest : AbstractC20675b.m5059a().m5038n();
                                n.m4116q("POST");
                                n.m4170a(multiMap);
                            }
                        } else {
                            a.mo4712c(f64058d);
                        }
                    }
                    return fVar;
                }
                a.mo4712c(SessionAuthentication.__J_AUTHENTICATED);
            }
            if (C20622c.m5313a(httpServletResponse)) {
                f64063k.mo3394c("auth deferred {}", a.mo4928b());
                return AbstractC20727f.f64475c;
            }
            synchronized (a) {
                if (a.mo4931a(f64058d) == null || this.f64069q) {
                    StringBuffer N2 = httpServletRequest.mo3981N();
                    if (httpServletRequest.mo3986I() != null) {
                        N2.append("?");
                        N2.append(httpServletRequest.mo3986I());
                    }
                    a.mo4717a(f64058d, N2.toString());
                    if ("application/x-www-form-urlencoded".equalsIgnoreCase(servletRequest.mo4138d()) && "POST".equals(httpServletRequest.mo3989E())) {
                        C20801s n2 = servletRequest instanceof C20801s ? (C20801s) servletRequest : AbstractC20675b.m5059a().m5038n();
                        n2.m4191W();
                        a.mo4717a(f64059e, new MultiMap((MultiMap) n2.m4163ae()));
                    }
                }
            }
            if (this.f64068p) {
                RequestDispatcher f2 = httpServletRequest.mo4132f(this.f64066n);
                httpServletResponse.mo3960a("Cache-Control", "No-cache");
                httpServletResponse.mo3961a("Expires", 1L);
                f2.mo4265a(new C20627b(httpServletRequest), new C20628c(httpServletResponse));
            } else {
                httpServletResponse.mo3947h(httpServletResponse.mo3950e(C20977w.m2928a(httpServletRequest.mo3987H(), this.f64066n)));
            }
            return AbstractC20727f.f64477e;
        } catch (IOException e) {
            throw new ServerAuthException(e);
        } catch (ServletException e2) {
            throw new ServerAuthException(e2);
        }
    }

    /* renamed from: a */
    public boolean m5311a(String str) {
        char charAt;
        int indexOf = str.indexOf(f64060f);
        if (indexOf < 0) {
            return false;
        }
        int i = indexOf + 17;
        return i == str.length() || (charAt = str.charAt(i)) == ';' || charAt == '#' || charAt == '/' || charAt == '?';
    }

    /* renamed from: b */
    public boolean m5308b(String str) {
        return str != null && (str.equals(this.f64065m) || str.equals(this.f64067o));
    }

    /* renamed from: org.eclipse.jetty.security.authentication.d$b */
    /* loaded from: classes.dex */
    protected static class C20627b extends HttpServletRequestWrapper {
        public C20627b(HttpServletRequest httpServletRequest) {
            super(httpServletRequest);
        }

        @Override // javax.servlet.http.HttpServletRequestWrapper, javax.servlet.http.HttpServletRequest
        /* renamed from: h */
        public long mo3970h(String str) {
            if (str.toLowerCase(Locale.ENGLISH).startsWith("if-")) {
                return -1L;
            }
            return super.mo3970h(str);
        }

        @Override // javax.servlet.http.HttpServletRequestWrapper, javax.servlet.http.HttpServletRequest
        /* renamed from: i */
        public String mo3969i(String str) {
            if (str.toLowerCase(Locale.ENGLISH).startsWith("if-")) {
                return null;
            }
            return super.mo3969i(str);
        }

        @Override // javax.servlet.http.HttpServletRequestWrapper, javax.servlet.http.HttpServletRequest
        /* renamed from: D */
        public Enumeration mo3990D() {
            return Collections.enumeration(Collections.list(super.mo3990D()));
        }

        @Override // javax.servlet.http.HttpServletRequestWrapper, javax.servlet.http.HttpServletRequest
        /* renamed from: j */
        public Enumeration mo3968j(String str) {
            if (str.toLowerCase(Locale.ENGLISH).startsWith("if-")) {
                return Collections.enumeration(Collections.EMPTY_LIST);
            }
            return super.mo3968j(str);
        }
    }

    /* renamed from: org.eclipse.jetty.security.authentication.d$c */
    /* loaded from: classes.dex */
    protected static class C20628c extends HttpServletResponseWrapper {
        public C20628c(HttpServletResponse httpServletResponse) {
            super(httpServletResponse);
        }

        @Override // javax.servlet.http.HttpServletResponseWrapper, javax.servlet.http.HttpServletResponse
        /* renamed from: b */
        public void mo3956b(String str, long j) {
            if (m5305k(str)) {
                super.mo3956b(str, j);
            }
        }

        @Override // javax.servlet.http.HttpServletResponseWrapper, javax.servlet.http.HttpServletResponse
        /* renamed from: b */
        public void mo3955b(String str, String str2) {
            if (m5305k(str)) {
                super.mo3955b(str, str2);
            }
        }

        @Override // javax.servlet.http.HttpServletResponseWrapper, javax.servlet.http.HttpServletResponse
        /* renamed from: a */
        public void mo3961a(String str, long j) {
            if (m5305k(str)) {
                super.mo3961a(str, j);
            }
        }

        @Override // javax.servlet.http.HttpServletResponseWrapper, javax.servlet.http.HttpServletResponse
        /* renamed from: a */
        public void mo3960a(String str, String str2) {
            if (m5305k(str)) {
                super.mo3960a(str, str2);
            }
        }

        /* renamed from: k */
        private boolean m5305k(String str) {
            return !"Cache-Control".equalsIgnoreCase(str) && !C20552k.f63614d.equalsIgnoreCase(str) && !"ETag".equalsIgnoreCase(str) && !"Expires".equalsIgnoreCase(str) && !"Last-Modified".equalsIgnoreCase(str) && !C20552k.f63474W.equalsIgnoreCase(str);
        }
    }

    /* renamed from: org.eclipse.jetty.security.authentication.d$a */
    /* loaded from: classes.dex */
    public static class C20626a extends C20661v implements AbstractC20727f.AbstractC20736d {
        public C20626a(String str, AbstractC20671ac acVar) {
            super(str, acVar);
        }

        @Override // org.eclipse.jetty.security.C20661v
        public String toString() {
            return "Form" + super.toString();
        }
    }
}
