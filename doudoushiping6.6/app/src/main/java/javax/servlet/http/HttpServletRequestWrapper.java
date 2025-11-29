package javax.servlet.http;

import java.io.IOException;
import java.security.Principal;
import java.util.Collection;
import java.util.Enumeration;
import javax.servlet.ServletException;
import javax.servlet.ServletRequestWrapper;

/* loaded from: classes.dex */
public class HttpServletRequestWrapper extends ServletRequestWrapper implements HttpServletRequest {
    public HttpServletRequestWrapper(HttpServletRequest httpServletRequest) {
        super(httpServletRequest);
    }

    /* renamed from: W */
    private HttpServletRequest m14906W() {
        return (HttpServletRequest) super.m14957S_();
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: B */
    public String mo3992B() {
        return m14906W().mo3992B();
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: C */
    public Cookie[] mo3991C() {
        return m14906W().mo3991C();
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: h */
    public long mo3970h(String str) {
        return m14906W().mo3970h(str);
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: i */
    public String mo3969i(String str) {
        return m14906W().mo3969i(str);
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: j */
    public Enumeration<String> mo3968j(String str) {
        return m14906W().mo3968j(str);
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: D */
    public Enumeration<String> mo3990D() {
        return m14906W().mo3990D();
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: k */
    public int mo3967k(String str) {
        return m14906W().mo3967k(str);
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: E */
    public String mo3989E() {
        return m14906W().mo3989E();
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: F */
    public String mo3909F() {
        return m14906W().mo3909F();
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: G */
    public String mo3988G() {
        return m14906W().mo3988G();
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: H */
    public String mo3987H() {
        return m14906W().mo3987H();
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: I */
    public String mo3986I() {
        return m14906W().mo3986I();
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: J */
    public String mo3985J() {
        return m14906W().mo3985J();
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: l */
    public boolean mo3966l(String str) {
        return m14906W().mo3966l(str);
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: K */
    public Principal mo3984K() {
        return m14906W().mo3984K();
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: L */
    public String mo3983L() {
        return m14906W().mo3983L();
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: M */
    public String mo3982M() {
        return m14906W().mo3982M();
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: N */
    public StringBuffer mo3981N() {
        return m14906W().mo3981N();
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: O */
    public String mo3908O() {
        return m14906W().mo3908O();
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: a */
    public HttpSession mo3971a(boolean z) {
        return m14906W().mo3971a(z);
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: P */
    public HttpSession mo3980P() {
        return m14906W().mo3980P();
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: Q */
    public boolean mo3979Q() {
        return m14906W().mo3979Q();
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: R */
    public boolean mo3978R() {
        return m14906W().mo3978R();
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: S */
    public boolean mo3977S() {
        return m14906W().mo3977S();
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: T */
    public boolean mo3976T() {
        return m14906W().mo3976T();
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: a */
    public boolean mo3972a(HttpServletResponse httpServletResponse) throws IOException, ServletException {
        return m14906W().mo3972a(httpServletResponse);
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: a */
    public void mo3973a(String str, String str2) throws ServletException {
        m14906W().mo3973a(str, str2);
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: U */
    public void mo3975U() throws ServletException {
        m14906W().mo3975U();
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: V */
    public Collection<Part> mo3974V() throws IOException, ServletException {
        return m14906W().mo3974V();
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: m */
    public Part mo3965m(String str) throws IOException, ServletException {
        return m14906W().mo3965m(str);
    }
}
