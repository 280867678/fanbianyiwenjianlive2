package javax.servlet.http;

import java.io.IOException;
import java.util.Collection;
import javax.servlet.ServletResponseWrapper;

/* loaded from: classes.dex */
public class HttpServletResponseWrapper extends ServletResponseWrapper implements HttpServletResponse {
    public HttpServletResponseWrapper(HttpServletResponse httpServletResponse) {
        super(httpServletResponse);
    }

    /* renamed from: m */
    private HttpServletResponse m14905m() {
        return (HttpServletResponse) super.m14950k();
    }

    @Override // javax.servlet.http.HttpServletResponse
    /* renamed from: a */
    public void mo3959a(Cookie cookie) {
        m14905m().mo3959a(cookie);
    }

    @Override // javax.servlet.http.HttpServletResponse
    /* renamed from: c */
    public boolean mo3953c(String str) {
        return m14905m().mo3953c(str);
    }

    @Override // javax.servlet.http.HttpServletResponse
    /* renamed from: d */
    public String mo3951d(String str) {
        return m14905m().mo3951d(str);
    }

    @Override // javax.servlet.http.HttpServletResponse
    /* renamed from: e */
    public String mo3950e(String str) {
        return m14905m().mo3950e(str);
    }

    @Override // javax.servlet.http.HttpServletResponse
    /* renamed from: f */
    public String mo3949f(String str) {
        return m14905m().mo3949f(str);
    }

    @Override // javax.servlet.http.HttpServletResponse
    /* renamed from: g */
    public String mo3948g(String str) {
        return m14905m().mo3948g(str);
    }

    @Override // javax.servlet.http.HttpServletResponse
    /* renamed from: a */
    public void mo3963a(int i, String str) throws IOException {
        m14905m().mo3963a(i, str);
    }

    @Override // javax.servlet.http.HttpServletResponse
    /* renamed from: c */
    public void mo3954c(int i) throws IOException {
        m14905m().mo3954c(i);
    }

    @Override // javax.servlet.http.HttpServletResponse
    /* renamed from: h */
    public void mo3947h(String str) throws IOException {
        m14905m().mo3947h(str);
    }

    @Override // javax.servlet.http.HttpServletResponse
    /* renamed from: a */
    public void mo3961a(String str, long j) {
        m14905m().mo3961a(str, j);
    }

    @Override // javax.servlet.http.HttpServletResponse
    /* renamed from: b */
    public void mo3956b(String str, long j) {
        m14905m().mo3956b(str, j);
    }

    @Override // javax.servlet.http.HttpServletResponse
    /* renamed from: a */
    public void mo3960a(String str, String str2) {
        m14905m().mo3960a(str, str2);
    }

    @Override // javax.servlet.http.HttpServletResponse
    /* renamed from: b */
    public void mo3955b(String str, String str2) {
        m14905m().mo3955b(str, str2);
    }

    @Override // javax.servlet.http.HttpServletResponse
    /* renamed from: a */
    public void mo3962a(String str, int i) {
        m14905m().mo3962a(str, i);
    }

    @Override // javax.servlet.http.HttpServletResponse
    /* renamed from: b */
    public void mo3957b(String str, int i) {
        m14905m().mo3957b(str, i);
    }

    @Override // javax.servlet.http.HttpServletResponse
    /* renamed from: d */
    public void mo3952d(int i) {
        m14905m().mo3952d(i);
    }

    @Override // javax.servlet.http.HttpServletResponse
    /* renamed from: b */
    public void mo3958b(int i, String str) {
        m14905m().mo3958b(i, str);
    }

    @Override // javax.servlet.http.HttpServletResponse
    /* renamed from: T_ */
    public int mo3964T_() {
        return m14905m().mo3964T_();
    }

    @Override // javax.servlet.http.HttpServletResponse
    /* renamed from: i */
    public String mo3946i(String str) {
        return m14905m().mo3946i(str);
    }

    @Override // javax.servlet.http.HttpServletResponse
    /* renamed from: j */
    public Collection<String> mo3945j(String str) {
        return m14905m().mo3945j(str);
    }

    @Override // javax.servlet.http.HttpServletResponse
    /* renamed from: l */
    public Collection<String> mo3944l() {
        return m14905m().mo3944l();
    }
}
