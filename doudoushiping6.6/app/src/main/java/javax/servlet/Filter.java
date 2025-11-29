package javax.servlet;

import java.io.IOException;

/* loaded from: classes.dex */
public interface Filter {
    /* renamed from: a */
    void mo5831a();

    /* renamed from: a */
    void mo5828a(FilterConfig filterConfig) throws ServletException;

    /* renamed from: a */
    void mo5827a(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException;
}
