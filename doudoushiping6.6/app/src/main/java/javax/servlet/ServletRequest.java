package javax.servlet;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.Enumeration;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes.dex */
public interface ServletRequest {
    /* renamed from: A */
    DispatcherType mo4195A();

    /* renamed from: a */
    Object mo3907a(String str);

    /* renamed from: a */
    Enumeration<String> mo4187a();

    /* renamed from: a */
    AsyncContext mo4179a(ServletRequest servletRequest, ServletResponse servletResponse) throws IllegalStateException;

    /* renamed from: a */
    void mo4182a(String str, Object obj);

    /* renamed from: b */
    String mo4146b();

    /* renamed from: b */
    void mo4144b(String str) throws UnsupportedEncodingException;

    /* renamed from: c */
    int mo4141c();

    /* renamed from: c */
    String mo4140c(String str);

    /* renamed from: d */
    String mo4138d();

    /* renamed from: d */
    String[] mo4137d(String str);

    /* renamed from: e */
    ServletInputStream mo4135e() throws IOException;

    /* renamed from: e */
    void mo4134e(String str);

    /* renamed from: f */
    Enumeration<String> mo4133f();

    /* renamed from: f */
    RequestDispatcher mo4132f(String str);

    /* renamed from: g */
    String mo4130g(String str);

    /* renamed from: g */
    Map<String, String[]> mo4131g();

    /* renamed from: h */
    String mo4129h();

    /* renamed from: i */
    String mo4128i();

    /* renamed from: j */
    String mo4127j();

    /* renamed from: k */
    int mo4126k();

    /* renamed from: l */
    BufferedReader mo4125l() throws IOException;

    /* renamed from: m */
    String mo4124m();

    /* renamed from: n */
    String mo4123n();

    /* renamed from: o */
    Locale mo4121o();

    /* renamed from: p */
    Enumeration<Locale> mo4119p();

    /* renamed from: q */
    boolean mo4117q();

    /* renamed from: r */
    int mo4115r();

    /* renamed from: s */
    String mo4113s();

    /* renamed from: t */
    String mo4111t();

    /* renamed from: u */
    int mo4109u();

    /* renamed from: v */
    ServletContext mo4107v();

    /* renamed from: w */
    AsyncContext mo4105w() throws IllegalStateException;

    /* renamed from: x */
    boolean mo4103x();

    /* renamed from: y */
    boolean mo4101y();

    /* renamed from: z */
    AsyncContext mo4099z();
}
