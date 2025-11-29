package org.eclipse.jetty.server;

import java.io.IOException;
import java.security.Principal;
import java.util.Collection;
import java.util.Enumeration;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletRequestWrapper;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.servlet.http.Part;

/* renamed from: org.eclipse.jetty.server.x */
/* loaded from: classes.dex */
public class C20812x extends ServletRequestWrapper implements HttpServletRequest {
    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: B */
    public String mo3992B() {
        return null;
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: C */
    public Cookie[] mo3991C() {
        return null;
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: D */
    public Enumeration mo3990D() {
        return null;
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: E */
    public String mo3989E() {
        return null;
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: F */
    public String mo3909F() {
        return null;
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: G */
    public String mo3988G() {
        return null;
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: H */
    public String mo3987H() {
        return null;
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: I */
    public String mo3986I() {
        return null;
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: J */
    public String mo3985J() {
        return null;
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: K */
    public Principal mo3984K() {
        return null;
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: L */
    public String mo3983L() {
        return null;
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: M */
    public String mo3982M() {
        return null;
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: N */
    public StringBuffer mo3981N() {
        return null;
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: O */
    public String mo3908O() {
        return null;
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: P */
    public HttpSession mo3980P() {
        return null;
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: Q */
    public boolean mo3979Q() {
        return false;
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: R */
    public boolean mo3978R() {
        return false;
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: S */
    public boolean mo3977S() {
        return false;
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: T */
    public boolean mo3976T() {
        return false;
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: U */
    public void mo3975U() throws ServletException {
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: V */
    public Collection<Part> mo3974V() throws IOException, ServletException {
        return null;
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: a */
    public HttpSession mo3971a(boolean z) {
        return null;
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: a */
    public void mo3973a(String str, String str2) throws ServletException {
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: a */
    public boolean mo3972a(HttpServletResponse httpServletResponse) throws IOException, ServletException {
        return false;
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: h */
    public long mo3970h(String str) {
        return 0L;
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: i */
    public String mo3969i(String str) {
        return null;
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: j */
    public Enumeration mo3968j(String str) {
        return null;
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: k */
    public int mo3967k(String str) {
        return 0;
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: l */
    public boolean mo3966l(String str) {
        return false;
    }

    @Override // javax.servlet.http.HttpServletRequest
    /* renamed from: m */
    public Part mo3965m(String str) throws IOException, ServletException {
        return null;
    }

    public C20812x(ServletRequest servletRequest) {
        super(servletRequest);
    }
}
