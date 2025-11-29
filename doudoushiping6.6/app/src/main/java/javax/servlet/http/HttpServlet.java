package javax.servlet.http;

import com.tomatolive.library.utils.ConstantUtils;
import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.Method;
import java.text.MessageFormat;
import java.util.Enumeration;
import java.util.ResourceBundle;
import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import org.eclipse.jetty.http.C20560r;

/* loaded from: classes.dex */
public abstract class HttpServlet extends GenericServlet implements Serializable {
    private static final String HEADER_IFMODSINCE = "If-Modified-Since";
    private static final String HEADER_LASTMOD = "Last-Modified";
    private static final String METHOD_DELETE = "DELETE";
    private static final String METHOD_GET = "GET";
    private static final String METHOD_HEAD = "HEAD";
    private static final String METHOD_OPTIONS = "OPTIONS";
    private static final String METHOD_POST = "POST";
    private static final String METHOD_PUT = "PUT";
    private static final String METHOD_TRACE = "TRACE";
    private static final String LSTRING_FILE = "javax.servlet.http.LocalStrings";
    private static ResourceBundle lStrings = ResourceBundle.getBundle(LSTRING_FILE);

    protected long getLastModified(HttpServletRequest httpServletRequest) {
        return -1L;
    }

    protected void doGet(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws ServletException, IOException {
        String h = httpServletRequest.mo4129h();
        String string = lStrings.getString("http.method_get_not_supported");
        if (h.endsWith("1.1")) {
            httpServletResponse.mo3963a(405, string);
        } else {
            httpServletResponse.mo3963a(400, string);
        }
    }

    protected void doHead(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws ServletException, IOException {
        C18637b bVar = new C18637b(httpServletResponse);
        doGet(httpServletRequest, bVar);
        bVar.m14896m();
    }

    protected void doPost(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws ServletException, IOException {
        String h = httpServletRequest.mo4129h();
        String string = lStrings.getString("http.method_post_not_supported");
        if (h.endsWith("1.1")) {
            httpServletResponse.mo3963a(405, string);
        } else {
            httpServletResponse.mo3963a(400, string);
        }
    }

    protected void doPut(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws ServletException, IOException {
        String h = httpServletRequest.mo4129h();
        String string = lStrings.getString("http.method_put_not_supported");
        if (h.endsWith("1.1")) {
            httpServletResponse.mo3963a(405, string);
        } else {
            httpServletResponse.mo3963a(400, string);
        }
    }

    protected void doDelete(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws ServletException, IOException {
        String h = httpServletRequest.mo4129h();
        String string = lStrings.getString("http.method_delete_not_supported");
        if (h.endsWith("1.1")) {
            httpServletResponse.mo3963a(405, string);
        } else {
            httpServletResponse.mo3963a(400, string);
        }
    }

    private Method[] getAllDeclaredMethods(Class<?> cls) {
        if (cls.equals(HttpServlet.class)) {
            return null;
        }
        Method[] allDeclaredMethods = getAllDeclaredMethods(cls.getSuperclass());
        Method[] declaredMethods = cls.getDeclaredMethods();
        if (allDeclaredMethods == null || allDeclaredMethods.length <= 0) {
            return declaredMethods;
        }
        Method[] methodArr = new Method[allDeclaredMethods.length + declaredMethods.length];
        System.arraycopy(allDeclaredMethods, 0, methodArr, 0, allDeclaredMethods.length);
        System.arraycopy(declaredMethods, 0, methodArr, allDeclaredMethods.length, declaredMethods.length);
        return methodArr;
    }

    protected void doOptions(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws ServletException, IOException {
        Method[] allDeclaredMethods;
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        for (Method method : getAllDeclaredMethods(getClass())) {
            if (method.getName().equals("doGet")) {
                z = true;
                z2 = true;
            }
            if (method.getName().equals("doPost")) {
                z3 = true;
            }
            if (method.getName().equals("doPut")) {
                z4 = true;
            }
            if (method.getName().equals("doDelete")) {
                z5 = true;
            }
        }
        String str = null;
        if (z) {
            str = "GET";
        }
        if (z2) {
            str = str == null ? "HEAD" : str + ", HEAD";
        }
        if (z3) {
            str = str == null ? "POST" : str + ", POST";
        }
        if (z4) {
            str = str == null ? "PUT" : str + ", PUT";
        }
        if (z5) {
            str = str == null ? "DELETE" : str + ", DELETE";
        }
        String str2 = str == null ? "TRACE" : str + ", TRACE";
        httpServletResponse.mo3960a("Allow", str2 == null ? "OPTIONS" : str2 + ", OPTIONS");
    }

    protected void doTrace(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws ServletException, IOException {
        StringBuilder sb = new StringBuilder("TRACE ");
        sb.append(httpServletRequest.mo3982M());
        sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        sb.append(httpServletRequest.mo4129h());
        Enumeration<String> D = httpServletRequest.mo3990D();
        while (D.hasMoreElements()) {
            String nextElement = D.nextElement();
            sb.append("\r\n");
            sb.append(nextElement);
            sb.append(": ");
            sb.append(httpServletRequest.mo3969i(nextElement));
        }
        sb.append("\r\n");
        int length = sb.length();
        httpServletResponse.mo4046b(C20560r.f63798b);
        httpServletResponse.mo4055a(length);
        httpServletResponse.mo4045c().mo4027a(sb.toString());
    }

    protected void service(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws ServletException, IOException {
        String E = httpServletRequest.mo3989E();
        if (E.equals("GET")) {
            long lastModified = getLastModified(httpServletRequest);
            if (lastModified == -1) {
                doGet(httpServletRequest, httpServletResponse);
            } else if (httpServletRequest.mo3970h("If-Modified-Since") < lastModified) {
                maybeSetLastModified(httpServletResponse, lastModified);
                doGet(httpServletRequest, httpServletResponse);
            } else {
                httpServletResponse.mo3952d(304);
            }
        } else if (E.equals("HEAD")) {
            maybeSetLastModified(httpServletResponse, getLastModified(httpServletRequest));
            doHead(httpServletRequest, httpServletResponse);
        } else if (E.equals("POST")) {
            doPost(httpServletRequest, httpServletResponse);
        } else if (E.equals("PUT")) {
            doPut(httpServletRequest, httpServletResponse);
        } else if (E.equals("DELETE")) {
            doDelete(httpServletRequest, httpServletResponse);
        } else if (E.equals("OPTIONS")) {
            doOptions(httpServletRequest, httpServletResponse);
        } else if (E.equals("TRACE")) {
            doTrace(httpServletRequest, httpServletResponse);
        } else {
            httpServletResponse.mo3963a(501, MessageFormat.format(lStrings.getString("http.method_not_implemented"), E));
        }
    }

    private void maybeSetLastModified(HttpServletResponse httpServletResponse, long j) {
        if (!httpServletResponse.mo3953c("Last-Modified") && j >= 0) {
            httpServletResponse.mo3961a("Last-Modified", j);
        }
    }

    @Override // javax.servlet.GenericServlet, javax.servlet.Servlet
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        try {
            service((HttpServletRequest) servletRequest, (HttpServletResponse) servletResponse);
        } catch (ClassCastException unused) {
            throw new ServletException("non-HTTP request or response");
        }
    }
}
