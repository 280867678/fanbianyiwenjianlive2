package javax.servlet;

import java.util.Enumeration;

/* loaded from: classes.dex */
public interface FilterConfig {
    /* renamed from: a */
    String mo3889a();

    String getInitParameter(String str);

    Enumeration<String> getInitParameterNames();

    ServletContext getServletContext();
}
