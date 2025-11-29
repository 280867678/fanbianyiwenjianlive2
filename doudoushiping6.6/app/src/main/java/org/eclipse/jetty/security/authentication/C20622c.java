package org.eclipse.jetty.security.authentication;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Collection;
import java.util.Collections;
import java.util.Locale;
import javax.servlet.ServletOutputStream;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletResponse;
import org.eclipse.jetty.security.AbstractC20642k;
import org.eclipse.jetty.security.C20661v;
import org.eclipse.jetty.security.ServerAuthException;
import org.eclipse.jetty.server.AbstractC20671ac;
import org.eclipse.jetty.server.AbstractC20727f;
import org.eclipse.jetty.util.C20950k;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;

/* renamed from: org.eclipse.jetty.security.authentication.c */
/* loaded from: classes.dex */
public class C20622c implements AbstractC20727f.AbstractC20734b {

    /* renamed from: a */
    protected final AbstractC20629e f64053a;

    /* renamed from: i */
    private Object f64054i;

    /* renamed from: h */
    private static final AbstractC20904e f64051h = C20902d.m3444a(C20622c.class);

    /* renamed from: b */
    static final HttpServletResponse f64050b = new HttpServletResponse() { // from class: org.eclipse.jetty.security.authentication.c.1
        @Override // javax.servlet.http.HttpServletResponse
        /* renamed from: T_ */
        public int mo3964T_() {
            return 0;
        }

        @Override // javax.servlet.ServletResponse
        /* renamed from: a */
        public String mo4056a() {
            return null;
        }

        @Override // javax.servlet.ServletResponse
        /* renamed from: a */
        public void mo4055a(int i) {
        }

        @Override // javax.servlet.http.HttpServletResponse
        /* renamed from: a */
        public void mo3963a(int i, String str) throws IOException {
        }

        @Override // javax.servlet.ServletResponse
        /* renamed from: a */
        public void mo4053a(String str) {
        }

        @Override // javax.servlet.http.HttpServletResponse
        /* renamed from: a */
        public void mo3962a(String str, int i) {
        }

        @Override // javax.servlet.http.HttpServletResponse
        /* renamed from: a */
        public void mo3961a(String str, long j) {
        }

        @Override // javax.servlet.http.HttpServletResponse
        /* renamed from: a */
        public void mo3960a(String str, String str2) {
        }

        @Override // javax.servlet.ServletResponse
        /* renamed from: a */
        public void mo4052a(Locale locale) {
        }

        @Override // javax.servlet.http.HttpServletResponse
        /* renamed from: a */
        public void mo3959a(Cookie cookie) {
        }

        @Override // javax.servlet.ServletResponse
        /* renamed from: b */
        public String mo4048b() {
            return null;
        }

        @Override // javax.servlet.ServletResponse
        /* renamed from: b */
        public void mo4047b(int i) {
        }

        @Override // javax.servlet.http.HttpServletResponse
        /* renamed from: b */
        public void mo3958b(int i, String str) {
        }

        @Override // javax.servlet.ServletResponse
        /* renamed from: b */
        public void mo4046b(String str) {
        }

        @Override // javax.servlet.http.HttpServletResponse
        /* renamed from: b */
        public void mo3957b(String str, int i) {
        }

        @Override // javax.servlet.http.HttpServletResponse
        /* renamed from: b */
        public void mo3956b(String str, long j) {
        }

        @Override // javax.servlet.http.HttpServletResponse
        /* renamed from: b */
        public void mo3955b(String str, String str2) {
        }

        @Override // javax.servlet.http.HttpServletResponse
        /* renamed from: c */
        public void mo3954c(int i) throws IOException {
        }

        @Override // javax.servlet.http.HttpServletResponse
        /* renamed from: c */
        public boolean mo3953c(String str) {
            return false;
        }

        @Override // javax.servlet.http.HttpServletResponse
        /* renamed from: d */
        public String mo3951d(String str) {
            return null;
        }

        @Override // javax.servlet.http.HttpServletResponse
        /* renamed from: d */
        public void mo3952d(int i) {
        }

        @Override // javax.servlet.ServletResponse
        /* renamed from: e */
        public int mo4043e() {
            return 1024;
        }

        @Override // javax.servlet.http.HttpServletResponse
        /* renamed from: e */
        public String mo3950e(String str) {
            return null;
        }

        @Override // javax.servlet.http.HttpServletResponse
        /* renamed from: f */
        public String mo3949f(String str) {
            return null;
        }

        @Override // javax.servlet.ServletResponse
        /* renamed from: f */
        public void mo4042f() throws IOException {
        }

        @Override // javax.servlet.http.HttpServletResponse
        /* renamed from: g */
        public String mo3948g(String str) {
            return null;
        }

        @Override // javax.servlet.ServletResponse
        /* renamed from: g */
        public void mo4041g() {
        }

        @Override // javax.servlet.http.HttpServletResponse
        /* renamed from: h */
        public void mo3947h(String str) throws IOException {
        }

        @Override // javax.servlet.ServletResponse
        /* renamed from: h */
        public boolean mo4040h() {
            return true;
        }

        @Override // javax.servlet.http.HttpServletResponse
        /* renamed from: i */
        public String mo3946i(String str) {
            return null;
        }

        @Override // javax.servlet.ServletResponse
        /* renamed from: i */
        public void mo4039i() {
        }

        @Override // javax.servlet.ServletResponse
        /* renamed from: j */
        public Locale mo4038j() {
            return null;
        }

        @Override // javax.servlet.ServletResponse
        /* renamed from: c */
        public ServletOutputStream mo4045c() throws IOException {
            return C20622c.f64052j;
        }

        @Override // javax.servlet.ServletResponse
        /* renamed from: d */
        public PrintWriter mo4044d() throws IOException {
            return C20950k.m3077d();
        }

        @Override // javax.servlet.http.HttpServletResponse
        /* renamed from: l */
        public Collection<String> mo3944l() {
            return Collections.emptyList();
        }

        @Override // javax.servlet.http.HttpServletResponse
        /* renamed from: j */
        public Collection<String> mo3945j(String str) {
            return Collections.emptyList();
        }
    };

    /* renamed from: j */
    private static ServletOutputStream f64052j = new ServletOutputStream() { // from class: org.eclipse.jetty.security.authentication.c.2
        @Override // javax.servlet.ServletOutputStream
        /* renamed from: a */
        public void mo4027a(String str) throws IOException {
        }

        @Override // javax.servlet.ServletOutputStream
        /* renamed from: b */
        public void mo4026b(String str) throws IOException {
        }

        @Override // java.io.OutputStream
        public void write(int i) throws IOException {
        }
    };

    public C20622c(AbstractC20629e eVar) {
        if (eVar != null) {
            this.f64053a = eVar;
            return;
        }
        throw new NullPointerException("No Authenticator");
    }

    @Override // org.eclipse.jetty.server.AbstractC20727f.AbstractC20734b
    /* renamed from: a */
    public AbstractC20727f mo4641a(ServletRequest servletRequest) {
        try {
            AbstractC20727f a = this.f64053a.mo5289a(servletRequest, (ServletResponse) f64050b, true);
            if (a != null && (a instanceof AbstractC20727f.AbstractC20738f) && !(a instanceof AbstractC20727f.AbstractC20736d)) {
                AbstractC20642k f = this.f64053a.m5301k().mo5168f();
                if (f != null) {
                    this.f64054i = f.mo5242a(((AbstractC20727f.AbstractC20738f) a).getUserIdentity());
                }
                return a;
            }
        } catch (ServerAuthException e) {
            f64051h.mo3393c(e);
        }
        return this;
    }

    @Override // org.eclipse.jetty.server.AbstractC20727f.AbstractC20734b
    /* renamed from: a */
    public AbstractC20727f mo4640a(ServletRequest servletRequest, ServletResponse servletResponse) {
        try {
            AbstractC20642k f = this.f64053a.m5301k().mo5168f();
            AbstractC20727f a = this.f64053a.mo5289a(servletRequest, servletResponse, true);
            if ((a instanceof AbstractC20727f.AbstractC20738f) && f != null) {
                this.f64054i = f.mo5242a(((AbstractC20727f.AbstractC20738f) a).getUserIdentity());
            }
            return a;
        } catch (ServerAuthException e) {
            f64051h.mo3393c(e);
            return this;
        }
    }

    @Override // org.eclipse.jetty.server.AbstractC20727f.AbstractC20734b
    /* renamed from: a */
    public AbstractC20727f mo4642a(String str, Object obj, ServletRequest servletRequest) {
        AbstractC20671ac a = this.f64053a.mo5304a(str, obj, servletRequest);
        if (a == null) {
            return null;
        }
        AbstractC20642k f = this.f64053a.m5301k().mo5168f();
        C20661v vVar = new C20661v("API", a);
        if (f != null) {
            this.f64054i = f.mo5242a(a);
        }
        return vVar;
    }

    /* renamed from: a */
    public Object m5314a() {
        return this.f64054i;
    }

    /* renamed from: a */
    public static boolean m5313a(HttpServletResponse httpServletResponse) {
        return httpServletResponse == f64050b;
    }
}
