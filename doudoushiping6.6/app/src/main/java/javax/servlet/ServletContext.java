package javax.servlet;

import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Enumeration;
import java.util.EventListener;
import java.util.Map;
import java.util.Set;
import javax.servlet.FilterRegistration;
import javax.servlet.ServletRegistration;
import javax.servlet.descriptor.JspConfigDescriptor;

/* loaded from: classes.dex */
public interface ServletContext {

    /* renamed from: a */
    public static final String f59342a = "javax.servlet.context.tempdir";

    /* renamed from: b */
    public static final String f59343b = "javax.servlet.context.orderedLibs";

    /* renamed from: a */
    String mo4446a();

    /* renamed from: a */
    FilterRegistration.Dynamic mo3830a(String str, Filter filter);

    /* renamed from: a */
    <T extends Servlet> T mo3833a(Class<T> cls) throws ServletException;

    /* renamed from: a */
    ServletContext mo4443a(String str);

    /* renamed from: a */
    ServletRegistration.Dynamic mo3832a(String str, Class<? extends Servlet> cls);

    /* renamed from: a */
    ServletRegistration.Dynamic mo3829a(String str, Servlet servlet);

    /* renamed from: a */
    void mo4444a(Exception exc, String str);

    /* renamed from: a */
    void mo4442a(String str, Object obj);

    /* renamed from: a */
    void mo4441a(String str, Throwable th);

    /* renamed from: a */
    <T extends EventListener> void mo3828a(T t);

    /* renamed from: a */
    void mo3827a(Set<SessionTrackingMode> set);

    /* renamed from: a */
    void mo3825a(String... strArr);

    /* renamed from: a */
    boolean mo3831a(String str, String str2);

    /* renamed from: b */
    int mo4439b();

    /* renamed from: b */
    String mo4437b(String str);

    /* renamed from: b */
    <T extends Filter> T mo3824b(Class<T> cls) throws ServletException;

    /* renamed from: b */
    FilterRegistration.Dynamic mo3823b(String str, Class<? extends Filter> cls);

    /* renamed from: b */
    ServletRegistration.Dynamic mo3822b(String str, String str2);

    /* renamed from: c */
    int mo4436c();

    /* renamed from: c */
    Set<String> mo4435c(String str);

    /* renamed from: c */
    FilterRegistration.Dynamic mo3820c(String str, String str2);

    /* renamed from: c */
    void mo3821c(Class<? extends EventListener> cls);

    /* renamed from: d */
    int mo4434d();

    /* renamed from: d */
    URL mo4433d(String str) throws MalformedURLException;

    /* renamed from: d */
    <T extends EventListener> T mo3819d(Class<T> cls) throws ServletException;

    /* renamed from: e */
    int mo4432e();

    /* renamed from: e */
    InputStream mo4431e(String str);

    /* renamed from: f */
    Enumeration<Servlet> mo4430f();

    /* renamed from: f */
    RequestDispatcher mo4429f(String str);

    /* renamed from: g */
    Enumeration<String> mo4428g();

    /* renamed from: g */
    RequestDispatcher mo3818g(String str);

    /* renamed from: h */
    String mo4427h();

    /* renamed from: h */
    Servlet mo4426h(String str) throws ServletException;

    /* renamed from: i */
    Enumeration<String> mo4425i();

    /* renamed from: i */
    void mo4424i(String str);

    /* renamed from: j */
    String mo4422j(String str);

    /* renamed from: j */
    Enumeration<String> mo4423j();

    /* renamed from: k */
    String mo4421k();

    /* renamed from: k */
    String mo4420k(String str);

    /* renamed from: l */
    Object mo4419l(String str);

    /* renamed from: l */
    Map<String, ? extends ServletRegistration> mo3817l();

    /* renamed from: m */
    Map<String, ? extends FilterRegistration> mo3816m();

    /* renamed from: m */
    void mo4418m(String str);

    /* renamed from: n */
    ServletRegistration mo3814n(String str);

    /* renamed from: n */
    SessionCookieConfig mo3815n();

    /* renamed from: o */
    Set<SessionTrackingMode> mo3813o();

    /* renamed from: o */
    FilterRegistration mo3812o(String str);

    /* renamed from: p */
    Set<SessionTrackingMode> mo3811p();

    /* renamed from: p */
    void mo3810p(String str);

    /* renamed from: q */
    JspConfigDescriptor mo3809q();

    /* renamed from: r */
    ClassLoader mo4417r();
}
