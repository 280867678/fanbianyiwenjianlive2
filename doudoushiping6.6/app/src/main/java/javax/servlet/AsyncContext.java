package javax.servlet;

/* loaded from: classes.dex */
public interface AsyncContext {

    /* renamed from: a */
    public static final String f59308a = "javax.servlet.async.request_uri";

    /* renamed from: b */
    public static final String f59309b = "javax.servlet.async.context_path";

    /* renamed from: c */
    public static final String f59310c = "javax.servlet.async.path_info";

    /* renamed from: d */
    public static final String f59311d = "javax.servlet.async.servlet_path";

    /* renamed from: e */
    public static final String f59312e = "javax.servlet.async.query_string";

    /* renamed from: a */
    <T extends AsyncListener> T mo5007a(Class<T> cls) throws ServletException;

    /* renamed from: a */
    ServletRequest mo5009a();

    /* renamed from: a */
    void mo5008a(long j);

    /* renamed from: a */
    void mo5006a(Runnable runnable);

    /* renamed from: a */
    void mo5005a(String str);

    /* renamed from: a */
    void mo5002a(AsyncListener asyncListener);

    /* renamed from: a */
    void mo5001a(AsyncListener asyncListener, ServletRequest servletRequest, ServletResponse servletResponse);

    /* renamed from: a */
    void mo5000a(ServletContext servletContext, String str);

    /* renamed from: b */
    ServletResponse mo4995b();

    /* renamed from: c */
    boolean mo4992c();

    /* renamed from: d */
    void mo4990d();

    /* renamed from: e */
    void mo4989e();

    /* renamed from: f */
    long mo4988f();
}
