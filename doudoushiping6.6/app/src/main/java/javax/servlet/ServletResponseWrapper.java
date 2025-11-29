package javax.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Locale;

/* loaded from: classes.dex */
public class ServletResponseWrapper implements ServletResponse {

    /* renamed from: P */
    private ServletResponse f59347P;

    public ServletResponseWrapper(ServletResponse servletResponse) {
        if (servletResponse != null) {
            this.f59347P = servletResponse;
            return;
        }
        throw new IllegalArgumentException("Response cannot be null");
    }

    /* renamed from: k */
    public ServletResponse m14950k() {
        return this.f59347P;
    }

    /* renamed from: a */
    public void m14952a(ServletResponse servletResponse) {
        if (servletResponse != null) {
            this.f59347P = servletResponse;
            return;
        }
        throw new IllegalArgumentException("Response cannot be null");
    }

    @Override // javax.servlet.ServletResponse
    /* renamed from: a */
    public void mo4053a(String str) {
        this.f59347P.mo4053a(str);
    }

    @Override // javax.servlet.ServletResponse
    /* renamed from: a */
    public String mo4056a() {
        return this.f59347P.mo4056a();
    }

    @Override // javax.servlet.ServletResponse
    /* renamed from: c */
    public ServletOutputStream mo4045c() throws IOException {
        return this.f59347P.mo4045c();
    }

    @Override // javax.servlet.ServletResponse
    /* renamed from: d */
    public PrintWriter mo4044d() throws IOException {
        return this.f59347P.mo4044d();
    }

    @Override // javax.servlet.ServletResponse
    /* renamed from: a */
    public void mo4055a(int i) {
        this.f59347P.mo4055a(i);
    }

    @Override // javax.servlet.ServletResponse
    /* renamed from: b */
    public void mo4046b(String str) {
        this.f59347P.mo4046b(str);
    }

    @Override // javax.servlet.ServletResponse
    /* renamed from: b */
    public String mo4048b() {
        return this.f59347P.mo4048b();
    }

    @Override // javax.servlet.ServletResponse
    /* renamed from: b */
    public void mo4047b(int i) {
        this.f59347P.mo4047b(i);
    }

    @Override // javax.servlet.ServletResponse
    /* renamed from: e */
    public int mo4043e() {
        return this.f59347P.mo4043e();
    }

    @Override // javax.servlet.ServletResponse
    /* renamed from: f */
    public void mo4042f() throws IOException {
        this.f59347P.mo4042f();
    }

    @Override // javax.servlet.ServletResponse
    /* renamed from: h */
    public boolean mo4040h() {
        return this.f59347P.mo4040h();
    }

    @Override // javax.servlet.ServletResponse
    /* renamed from: i */
    public void mo4039i() {
        this.f59347P.mo4039i();
    }

    @Override // javax.servlet.ServletResponse
    /* renamed from: g */
    public void mo4041g() {
        this.f59347P.mo4041g();
    }

    @Override // javax.servlet.ServletResponse
    /* renamed from: a */
    public void mo4052a(Locale locale) {
        this.f59347P.mo4052a(locale);
    }

    @Override // javax.servlet.ServletResponse
    /* renamed from: j */
    public Locale mo4038j() {
        return this.f59347P.mo4038j();
    }

    /* renamed from: b */
    public boolean m14951b(ServletResponse servletResponse) {
        ServletResponse servletResponse2 = this.f59347P;
        if (servletResponse2 == servletResponse) {
            return true;
        }
        if (servletResponse2 instanceof ServletResponseWrapper) {
            return ((ServletResponseWrapper) servletResponse2).m14951b(servletResponse);
        }
        return false;
    }

    /* renamed from: a */
    public boolean m14953a(Class cls) {
        if (!ServletResponse.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Given class " + cls.getName() + " not a subinterface of " + ServletResponse.class.getName());
        } else if (cls.isAssignableFrom(this.f59347P.getClass())) {
            return true;
        } else {
            ServletResponse servletResponse = this.f59347P;
            if (servletResponse instanceof ServletResponseWrapper) {
                return ((ServletResponseWrapper) servletResponse).m14953a(cls);
            }
            return false;
        }
    }
}
