package javax.servlet;

import java.io.IOException;

/* loaded from: classes.dex */
public interface RequestDispatcher {

    /* renamed from: a */
    public static final String f59326a = "javax.servlet.forward.request_uri";

    /* renamed from: b */
    public static final String f59327b = "javax.servlet.forward.context_path";

    /* renamed from: c */
    public static final String f59328c = "javax.servlet.forward.path_info";

    /* renamed from: d */
    public static final String f59329d = "javax.servlet.forward.servlet_path";

    /* renamed from: e */
    public static final String f59330e = "javax.servlet.forward.query_string";

    /* renamed from: f */
    public static final String f59331f = "javax.servlet.include.request_uri";

    /* renamed from: g */
    public static final String f59332g = "javax.servlet.include.context_path";

    /* renamed from: h */
    public static final String f59333h = "javax.servlet.include.path_info";

    /* renamed from: i */
    public static final String f59334i = "javax.servlet.include.servlet_path";

    /* renamed from: j */
    public static final String f59335j = "javax.servlet.include.query_string";

    /* renamed from: k */
    public static final String f59336k = "javax.servlet.error.exception";

    /* renamed from: l */
    public static final String f59337l = "javax.servlet.error.exception_type";

    /* renamed from: m */
    public static final String f59338m = "javax.servlet.error.message";

    /* renamed from: n */
    public static final String f59339n = "javax.servlet.error.request_uri";

    /* renamed from: o */
    public static final String f59340o = "javax.servlet.error.servlet_name";

    /* renamed from: p */
    public static final String f59341p = "javax.servlet.error.status_code";

    /* renamed from: a */
    void mo4265a(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException;

    /* renamed from: b */
    void mo4261b(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException;
}
