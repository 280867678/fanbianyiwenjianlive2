package javax.servlet.http;

import com.slzhibo.library.utils.ConstantUtils;
import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.Method;
import java.text.MessageFormat;
import java.util.Enumeration;
import java.util.ResourceBundle;
import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import org.eclipse.jetty.http.MimeTypes;

public abstract class HttpServlet extends GenericServlet implements Serializable {
    private static final String HEADER_IFMODSINCE = "If-Modified-Since";
    private static final String HEADER_LASTMOD = "Last-Modified";
    private static final String LSTRING_FILE = "javax.servlet.http.LocalStrings";
    private static final String METHOD_DELETE = "DELETE";
    private static final String METHOD_GET = "GET";
    private static final String METHOD_HEAD = "HEAD";
    private static final String METHOD_OPTIONS = "OPTIONS";
    private static final String METHOD_POST = "POST";
    private static final String METHOD_PUT = "PUT";
    private static final String METHOD_TRACE = "TRACE";
    private static ResourceBundle lStrings = ResourceBundle.getBundle(LSTRING_FILE);

    protected long getLastModified(HttpServletRequest httpServletRequest) {
        return -1;
    }

    protected void doGet(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws ServletException, IOException {
        httpServletRequest = httpServletRequest.getProtocol();
        String string = lStrings.getString("http.method_get_not_supported");
        if (httpServletRequest.endsWith("1.1") != null) {
            httpServletResponse.sendError(405, string);
        } else {
            httpServletResponse.sendError(400, string);
        }
    }

    protected void doHead(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws ServletException, IOException {
        Object noBodyResponse = new NoBodyResponse(httpServletResponse);
        doGet(httpServletRequest, noBodyResponse);
        noBodyResponse.setContentLength();
    }

    protected void doPost(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws ServletException, IOException {
        httpServletRequest = httpServletRequest.getProtocol();
        String string = lStrings.getString("http.method_post_not_supported");
        if (httpServletRequest.endsWith("1.1") != null) {
            httpServletResponse.sendError(405, string);
        } else {
            httpServletResponse.sendError(400, string);
        }
    }

    protected void doPut(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws ServletException, IOException {
        httpServletRequest = httpServletRequest.getProtocol();
        String string = lStrings.getString("http.method_put_not_supported");
        if (httpServletRequest.endsWith("1.1") != null) {
            httpServletResponse.sendError(405, string);
        } else {
            httpServletResponse.sendError(400, string);
        }
    }

    protected void doDelete(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws ServletException, IOException {
        httpServletRequest = httpServletRequest.getProtocol();
        String string = lStrings.getString("http.method_delete_not_supported");
        if (httpServletRequest.endsWith("1.1") != null) {
            httpServletResponse.sendError(405, string);
        } else {
            httpServletResponse.sendError(400, string);
        }
    }

    private Method[] getAllDeclaredMethods(Class<?> cls) {
        if (cls.equals(HttpServlet.class)) {
            return null;
        }
        Object allDeclaredMethods = getAllDeclaredMethods(cls.getSuperclass());
        cls = cls.getDeclaredMethods();
        if (allDeclaredMethods != null && allDeclaredMethods.length > 0) {
            Class<?> cls2 = new Method[(allDeclaredMethods.length + cls.length)];
            System.arraycopy(allDeclaredMethods, 0, cls2, 0, allDeclaredMethods.length);
            System.arraycopy(cls, 0, cls2, allDeclaredMethods.length, cls.length);
            cls = cls2;
        }
        return cls;
    }

    protected void doOptions(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws ServletException, IOException {
        httpServletRequest = getAllDeclaredMethods(getClass());
        Object obj = null;
        Object obj2 = null;
        Object obj3 = null;
        Object obj4 = null;
        Object obj5 = null;
        for (Method method : httpServletRequest) {
            if (method.getName().equals("doGet")) {
                obj = 1;
                obj2 = 1;
            }
            if (method.getName().equals("doPost")) {
                obj3 = 1;
            }
            if (method.getName().equals("doPut")) {
                obj4 = 1;
            }
            if (method.getName().equals("doDelete")) {
                obj5 = 1;
            }
        }
        httpServletRequest = null;
        if (obj != null) {
            httpServletRequest = "GET";
        }
        if (obj2 != null) {
            if (httpServletRequest == null) {
                httpServletRequest = "HEAD";
            } else {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(httpServletRequest);
                stringBuilder.append(", HEAD");
                httpServletRequest = stringBuilder.toString();
            }
        }
        if (obj3 != null) {
            if (httpServletRequest == null) {
                httpServletRequest = "POST";
            } else {
                stringBuilder = new StringBuilder();
                stringBuilder.append(httpServletRequest);
                stringBuilder.append(", POST");
                httpServletRequest = stringBuilder.toString();
            }
        }
        if (obj4 != null) {
            if (httpServletRequest == null) {
                httpServletRequest = "PUT";
            } else {
                stringBuilder = new StringBuilder();
                stringBuilder.append(httpServletRequest);
                stringBuilder.append(", PUT");
                httpServletRequest = stringBuilder.toString();
            }
        }
        if (obj5 != null) {
            if (httpServletRequest == null) {
                httpServletRequest = "DELETE";
            } else {
                stringBuilder = new StringBuilder();
                stringBuilder.append(httpServletRequest);
                stringBuilder.append(", DELETE");
                httpServletRequest = stringBuilder.toString();
            }
        }
        if (httpServletRequest == null) {
            httpServletRequest = "TRACE";
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(httpServletRequest);
            stringBuilder.append(", TRACE");
            httpServletRequest = stringBuilder.toString();
        }
        if (httpServletRequest == null) {
            httpServletRequest = "OPTIONS";
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(httpServletRequest);
            stringBuilder.append(", OPTIONS");
            httpServletRequest = stringBuilder.toString();
        }
        httpServletResponse.setHeader("Allow", httpServletRequest);
    }

    protected void doTrace(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws ServletException, IOException {
        StringBuilder stringBuilder = new StringBuilder("TRACE ");
        stringBuilder.append(httpServletRequest.getRequestURI());
        stringBuilder.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        stringBuilder.append(httpServletRequest.getProtocol());
        Enumeration headerNames = httpServletRequest.getHeaderNames();
        while (true) {
            String str = "\r\n";
            if (headerNames.hasMoreElements()) {
                String str2 = (String) headerNames.nextElement();
                stringBuilder.append(str);
                stringBuilder.append(str2);
                stringBuilder.append(": ");
                stringBuilder.append(httpServletRequest.getHeader(str2));
            } else {
                stringBuilder.append(str);
                httpServletRequest = stringBuilder.length();
                httpServletResponse.setContentType(MimeTypes.MESSAGE_HTTP);
                httpServletResponse.setContentLength(httpServletRequest);
                httpServletResponse.getOutputStream().print(stringBuilder.toString());
                return;
            }
        }
    }

    protected void service(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws ServletException, IOException {
        String method = httpServletRequest.getMethod();
        if (method.equals("GET")) {
            long lastModified = getLastModified(httpServletRequest);
            if (lastModified == -1) {
                doGet(httpServletRequest, httpServletResponse);
            } else if (httpServletRequest.getDateHeader("If-Modified-Since") < lastModified) {
                maybeSetLastModified(httpServletResponse, lastModified);
                doGet(httpServletRequest, httpServletResponse);
            } else {
                httpServletResponse.setStatus(304);
            }
        } else if (method.equals("HEAD")) {
            maybeSetLastModified(httpServletResponse, getLastModified(httpServletRequest));
            doHead(httpServletRequest, httpServletResponse);
        } else if (method.equals("POST")) {
            doPost(httpServletRequest, httpServletResponse);
        } else if (method.equals("PUT")) {
            doPut(httpServletRequest, httpServletResponse);
        } else if (method.equals("DELETE")) {
            doDelete(httpServletRequest, httpServletResponse);
        } else if (method.equals("OPTIONS")) {
            doOptions(httpServletRequest, httpServletResponse);
        } else if (method.equals("TRACE")) {
            doTrace(httpServletRequest, httpServletResponse);
        } else {
            httpServletResponse.sendError(501, MessageFormat.format(lStrings.getString("http.method_not_implemented"), new Object[]{method}));
        }
    }

    private void maybeSetLastModified(HttpServletResponse httpServletResponse, long j) {
        String str = "Last-Modified";
        if (!httpServletResponse.containsHeader(str) && j >= 0) {
            httpServletResponse.setDateHeader(str, j);
        }
    }

    public void service(javax.servlet.ServletRequest r1, javax.servlet.ServletResponse r2) throws javax.servlet.ServletException, java.io.IOException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = this;
        r1 = (javax.servlet.http.HttpServletRequest) r1;	 Catch:{ ClassCastException -> 0x0008 }
        r2 = (javax.servlet.http.HttpServletResponse) r2;	 Catch:{ ClassCastException -> 0x0008 }
        r0.service(r1, r2);
        return;
    L_0x0008:
        r1 = new javax.servlet.ServletException;
        r2 = "non-HTTP request or response";
        r1.<init>(r2);
        throw r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: javax.servlet.http.HttpServlet.service(javax.servlet.ServletRequest, javax.servlet.ServletResponse):void");
    }
}
