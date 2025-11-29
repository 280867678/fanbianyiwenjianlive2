package javax.servlet;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.Enumeration;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes.dex */
public class ServletRequestWrapper implements ServletRequest {

    /* renamed from: a */
    private ServletRequest f59346a;

    public ServletRequestWrapper(ServletRequest servletRequest) {
        if (servletRequest != null) {
            this.f59346a = servletRequest;
            return;
        }
        throw new IllegalArgumentException("Request cannot be null");
    }

    /* renamed from: S_ */
    public ServletRequest m14957S_() {
        return this.f59346a;
    }

    /* renamed from: a */
    public void m14955a(ServletRequest servletRequest) {
        if (servletRequest != null) {
            this.f59346a = servletRequest;
            return;
        }
        throw new IllegalArgumentException("Request cannot be null");
    }

    @Override // javax.servlet.ServletRequest
    /* renamed from: a */
    public Object mo3907a(String str) {
        return this.f59346a.mo3907a(str);
    }

    @Override // javax.servlet.ServletRequest
    /* renamed from: a */
    public Enumeration<String> mo4187a() {
        return this.f59346a.mo4187a();
    }

    @Override // javax.servlet.ServletRequest
    /* renamed from: b */
    public String mo4146b() {
        return this.f59346a.mo4146b();
    }

    @Override // javax.servlet.ServletRequest
    /* renamed from: b */
    public void mo4144b(String str) throws UnsupportedEncodingException {
        this.f59346a.mo4144b(str);
    }

    @Override // javax.servlet.ServletRequest
    /* renamed from: c */
    public int mo4141c() {
        return this.f59346a.mo4141c();
    }

    @Override // javax.servlet.ServletRequest
    /* renamed from: d */
    public String mo4138d() {
        return this.f59346a.mo4138d();
    }

    @Override // javax.servlet.ServletRequest
    /* renamed from: e */
    public ServletInputStream mo4135e() throws IOException {
        return this.f59346a.mo4135e();
    }

    @Override // javax.servlet.ServletRequest
    /* renamed from: c */
    public String mo4140c(String str) {
        return this.f59346a.mo4140c(str);
    }

    @Override // javax.servlet.ServletRequest
    /* renamed from: g */
    public Map<String, String[]> mo4131g() {
        return this.f59346a.mo4131g();
    }

    @Override // javax.servlet.ServletRequest
    /* renamed from: f */
    public Enumeration<String> mo4133f() {
        return this.f59346a.mo4133f();
    }

    @Override // javax.servlet.ServletRequest
    /* renamed from: d */
    public String[] mo4137d(String str) {
        return this.f59346a.mo4137d(str);
    }

    @Override // javax.servlet.ServletRequest
    /* renamed from: h */
    public String mo4129h() {
        return this.f59346a.mo4129h();
    }

    @Override // javax.servlet.ServletRequest
    /* renamed from: i */
    public String mo4128i() {
        return this.f59346a.mo4128i();
    }

    @Override // javax.servlet.ServletRequest
    /* renamed from: j */
    public String mo4127j() {
        return this.f59346a.mo4127j();
    }

    @Override // javax.servlet.ServletRequest
    /* renamed from: k */
    public int mo4126k() {
        return this.f59346a.mo4126k();
    }

    @Override // javax.servlet.ServletRequest
    /* renamed from: l */
    public BufferedReader mo4125l() throws IOException {
        return this.f59346a.mo4125l();
    }

    @Override // javax.servlet.ServletRequest
    /* renamed from: m */
    public String mo4124m() {
        return this.f59346a.mo4124m();
    }

    @Override // javax.servlet.ServletRequest
    /* renamed from: n */
    public String mo4123n() {
        return this.f59346a.mo4123n();
    }

    @Override // javax.servlet.ServletRequest
    /* renamed from: a */
    public void mo4182a(String str, Object obj) {
        this.f59346a.mo4182a(str, obj);
    }

    @Override // javax.servlet.ServletRequest
    /* renamed from: e */
    public void mo4134e(String str) {
        this.f59346a.mo4134e(str);
    }

    @Override // javax.servlet.ServletRequest
    /* renamed from: o */
    public Locale mo4121o() {
        return this.f59346a.mo4121o();
    }

    @Override // javax.servlet.ServletRequest
    /* renamed from: p */
    public Enumeration<Locale> mo4119p() {
        return this.f59346a.mo4119p();
    }

    @Override // javax.servlet.ServletRequest
    /* renamed from: q */
    public boolean mo4117q() {
        return this.f59346a.mo4117q();
    }

    @Override // javax.servlet.ServletRequest
    /* renamed from: f */
    public RequestDispatcher mo4132f(String str) {
        return this.f59346a.mo4132f(str);
    }

    @Override // javax.servlet.ServletRequest
    /* renamed from: g */
    public String mo4130g(String str) {
        return this.f59346a.mo4130g(str);
    }

    @Override // javax.servlet.ServletRequest
    /* renamed from: r */
    public int mo4115r() {
        return this.f59346a.mo4115r();
    }

    @Override // javax.servlet.ServletRequest
    /* renamed from: s */
    public String mo4113s() {
        return this.f59346a.mo4113s();
    }

    @Override // javax.servlet.ServletRequest
    /* renamed from: t */
    public String mo4111t() {
        return this.f59346a.mo4111t();
    }

    @Override // javax.servlet.ServletRequest
    /* renamed from: u */
    public int mo4109u() {
        return this.f59346a.mo4109u();
    }

    @Override // javax.servlet.ServletRequest
    /* renamed from: v */
    public ServletContext mo4107v() {
        return this.f59346a.mo4107v();
    }

    @Override // javax.servlet.ServletRequest
    /* renamed from: w */
    public AsyncContext mo4105w() throws IllegalStateException {
        return this.f59346a.mo4105w();
    }

    @Override // javax.servlet.ServletRequest
    /* renamed from: a */
    public AsyncContext mo4179a(ServletRequest servletRequest, ServletResponse servletResponse) throws IllegalStateException {
        return this.f59346a.mo4179a(servletRequest, servletResponse);
    }

    @Override // javax.servlet.ServletRequest
    /* renamed from: x */
    public boolean mo4103x() {
        return this.f59346a.mo4103x();
    }

    @Override // javax.servlet.ServletRequest
    /* renamed from: y */
    public boolean mo4101y() {
        return this.f59346a.mo4101y();
    }

    @Override // javax.servlet.ServletRequest
    /* renamed from: z */
    public AsyncContext mo4099z() {
        return this.f59346a.mo4099z();
    }

    /* renamed from: b */
    public boolean m14954b(ServletRequest servletRequest) {
        ServletRequest servletRequest2 = this.f59346a;
        if (servletRequest2 == servletRequest) {
            return true;
        }
        if (servletRequest2 instanceof ServletRequestWrapper) {
            return ((ServletRequestWrapper) servletRequest2).m14954b(servletRequest);
        }
        return false;
    }

    /* renamed from: a */
    public boolean m14956a(Class cls) {
        if (!ServletRequest.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Given class " + cls.getName() + " not a subinterface of " + ServletRequest.class.getName());
        } else if (cls.isAssignableFrom(this.f59346a.getClass())) {
            return true;
        } else {
            ServletRequest servletRequest = this.f59346a;
            if (servletRequest instanceof ServletRequestWrapper) {
                return ((ServletRequestWrapper) servletRequest).m14956a(cls);
            }
            return false;
        }
    }

    @Override // javax.servlet.ServletRequest
    /* renamed from: A */
    public DispatcherType mo4195A() {
        return this.f59346a.mo4195A();
    }
}
