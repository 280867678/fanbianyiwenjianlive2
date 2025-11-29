package org.eclipse.jetty.server;

import java.io.IOException;
import java.util.Collection;
import javax.servlet.ServletResponse;
import javax.servlet.ServletResponseWrapper;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletResponse;

/* renamed from: org.eclipse.jetty.server.y */
/* loaded from: classes.dex */
public class C20813y extends ServletResponseWrapper implements HttpServletResponse {
    @Override // javax.servlet.http.HttpServletResponse
    /* renamed from: T_ */
    public int mo3964T_() {
        return 0;
    }

    @Override // javax.servlet.http.HttpServletResponse
    /* renamed from: a */
    public void mo3963a(int i, String str) throws IOException {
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

    @Override // javax.servlet.http.HttpServletResponse
    /* renamed from: a */
    public void mo3959a(Cookie cookie) {
    }

    @Override // javax.servlet.http.HttpServletResponse
    /* renamed from: b */
    public void mo3958b(int i, String str) {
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

    @Override // javax.servlet.http.HttpServletResponse
    /* renamed from: g */
    public String mo3948g(String str) {
        return null;
    }

    @Override // javax.servlet.http.HttpServletResponse
    /* renamed from: h */
    public void mo3947h(String str) throws IOException {
    }

    @Override // javax.servlet.http.HttpServletResponse
    /* renamed from: i */
    public String mo3946i(String str) {
        return null;
    }

    @Override // javax.servlet.http.HttpServletResponse
    /* renamed from: j */
    public Collection<String> mo3945j(String str) {
        return null;
    }

    @Override // javax.servlet.http.HttpServletResponse
    /* renamed from: l */
    public Collection<String> mo3944l() {
        return null;
    }

    public C20813y(ServletResponse servletResponse) {
        super(servletResponse);
    }
}
