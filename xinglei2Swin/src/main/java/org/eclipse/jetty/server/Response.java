package org.eclipse.jetty.server;

import com.alipay.sdk.sys.a;
import com.seven.movie.common.utils.IOUtils;
import com.slzhibo.library.utils.ConstantUtils;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.Locale;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import org.eclipse.jetty.http.HttpCookie;
import org.eclipse.jetty.http.HttpFields;
import org.eclipse.jetty.http.HttpGenerator;
import org.eclipse.jetty.http.HttpHeaderValues;
import org.eclipse.jetty.http.HttpHeaders;
import org.eclipse.jetty.http.HttpStatus;
import org.eclipse.jetty.http.HttpURI;
import org.eclipse.jetty.http.HttpVersions;
import org.eclipse.jetty.http.MimeTypes;
import org.eclipse.jetty.io.AbstractBuffer;
import org.eclipse.jetty.io.Buffer;
import org.eclipse.jetty.io.BufferCache.CachedBuffer;
import org.eclipse.jetty.server.handler.ContextHandler.Context;
import org.eclipse.jetty.server.handler.ErrorHandler;
import org.eclipse.jetty.util.ByteArrayISO8859Writer;
import org.eclipse.jetty.util.QuotedStringTokenizer;
import org.eclipse.jetty.util.StringUtil;
import org.eclipse.jetty.util.URIUtil;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;
import org.java_websocket.WebSocketImpl;

public class Response implements HttpServletResponse {
    public static final String HTTP_ONLY_COMMENT = "__HTTP_ONLY__";
    private static final Logger LOG = Log.getLogger(Response.class);
    public static final int NONE = 0;
    public static final String SET_INCLUDE_HEADER_PREFIX = "org.eclipse.jetty.server.include.";
    public static final int STREAM = 1;
    public static final int WRITER = 2;
    private CachedBuffer _cachedMimeType;
    private String _characterEncoding;
    private final AbstractHttpConnection _connection;
    private String _contentType;
    private boolean _explicitEncoding;
    private Locale _locale;
    private String _mimeType;
    private volatile int _outputState;
    private String _reason;
    private int _status = 200;
    private PrintWriter _writer;

    private static class NullOutput extends ServletOutputStream {
        public void print(String str) throws IOException {
        }

        public void println(String str) throws IOException {
        }

        public void write(int i) throws IOException {
        }

        public void write(byte[] bArr, int i, int i2) throws IOException {
        }

        private NullOutput() {
        }
    }

    public static Response getResponse(HttpServletResponse httpServletResponse) {
        if (httpServletResponse instanceof Response) {
            return (Response) httpServletResponse;
        }
        return AbstractHttpConnection.getCurrentConnection().getResponse();
    }

    public Response(AbstractHttpConnection abstractHttpConnection) {
        this._connection = abstractHttpConnection;
    }

    protected void recycle() {
        this._status = 200;
        this._reason = null;
        this._locale = null;
        this._mimeType = null;
        this._cachedMimeType = null;
        this._characterEncoding = null;
        this._explicitEncoding = false;
        this._contentType = null;
        this._writer = null;
        this._outputState = 0;
    }

    public void addCookie(HttpCookie httpCookie) {
        this._connection.getResponseFields().addSetCookie(httpCookie);
    }

    public void addCookie(Cookie cookie) {
        String str;
        Object obj;
        HttpFields responseFields;
        String name;
        String value;
        String domain;
        String path;
        long maxAge;
        boolean secure;
        boolean z;
        String comment = cookie.getComment();
        if (comment != null) {
            CharSequence charSequence = HTTP_ONLY_COMMENT;
            if (comment.indexOf(charSequence) >= 0) {
                comment = comment.replace(charSequence, "").trim();
                if (comment.length() == 0) {
                    comment = null;
                }
                str = comment;
                obj = 1;
                responseFields = this._connection.getResponseFields();
                name = cookie.getName();
                value = cookie.getValue();
                domain = cookie.getDomain();
                path = cookie.getPath();
                maxAge = (long) cookie.getMaxAge();
                secure = cookie.getSecure();
                if (obj == null) {
                    if (cookie.isHttpOnly()) {
                        z = false;
                        responseFields.addSetCookie(name, value, domain, path, maxAge, str, secure, z, cookie.getVersion());
                    }
                }
                z = true;
                responseFields.addSetCookie(name, value, domain, path, maxAge, str, secure, z, cookie.getVersion());
            }
        }
        str = comment;
        obj = null;
        responseFields = this._connection.getResponseFields();
        name = cookie.getName();
        value = cookie.getValue();
        domain = cookie.getDomain();
        path = cookie.getPath();
        maxAge = (long) cookie.getMaxAge();
        secure = cookie.getSecure();
        if (obj == null) {
            if (cookie.isHttpOnly()) {
                z = false;
                responseFields.addSetCookie(name, value, domain, path, maxAge, str, secure, z, cookie.getVersion());
            }
        }
        z = true;
        responseFields.addSetCookie(name, value, domain, path, maxAge, str, secure, z, cookie.getVersion());
    }

    public boolean containsHeader(String str) {
        return this._connection.getResponseFields().containsKey(str);
    }

    public String encodeURL(String str) {
        Request request = this._connection.getRequest();
        SessionManager sessionManager = request.getSessionManager();
        if (sessionManager == null) {
            return str;
        }
        String path;
        String str2 = "https";
        String str3 = "";
        HttpURI httpURI;
        if (sessionManager.isCheckingRemoteSessionIdEncoding() && URIUtil.hasScheme(str)) {
            httpURI = new HttpURI(str);
            path = httpURI.getPath();
            if (path == null) {
                path = str3;
            }
            int port = httpURI.getPort();
            if (port < 0) {
                port = str2.equalsIgnoreCase(httpURI.getScheme()) ? WebSocketImpl.DEFAULT_WSS_PORT : 80;
            }
            if (!(request.getServerName().equalsIgnoreCase(httpURI.getHost()) && request.getServerPort() == r7 && r6.startsWith(request.getContextPath()))) {
                return str;
            }
        }
        httpURI = null;
        path = sessionManager.getSessionIdPathParameterNamePrefix();
        if (path == null) {
            return str;
        }
        if (str == null) {
            return null;
        }
        String str4 = "#";
        String str5 = "?";
        int indexOf;
        if (request.isRequestedSessionIdFromCookie()) {
            int indexOf2 = str.indexOf(path);
            if (indexOf2 != -1) {
                indexOf = str.indexOf(str5, indexOf2);
                if (indexOf < 0) {
                    indexOf = str.indexOf(str4, indexOf2);
                }
                if (indexOf <= indexOf2) {
                    return str.substring(0, indexOf2);
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(str.substring(0, indexOf2));
                stringBuilder.append(str.substring(indexOf));
                str = stringBuilder.toString();
            }
            return str;
        }
        HttpSession session = request.getSession(false);
        if (session == null || !sessionManager.isValid(session)) {
            return str;
        }
        String nodeId = sessionManager.getNodeId(session);
        if (httpURI == null) {
            httpURI = new HttpURI(str);
        }
        indexOf = str.indexOf(path);
        if (indexOf != -1) {
            int indexOf3 = str.indexOf(str5, indexOf);
            if (indexOf3 < 0) {
                indexOf3 = str.indexOf(str4, indexOf);
            }
            if (indexOf3 <= indexOf) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(str.substring(0, indexOf + path.length()));
                stringBuilder.append(nodeId);
                return stringBuilder.toString();
            }
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(str.substring(0, indexOf + path.length()));
            stringBuilder2.append(nodeId);
            stringBuilder2.append(str.substring(indexOf3));
            return stringBuilder2.toString();
        }
        indexOf = str.indexOf(63);
        if (indexOf < 0) {
            indexOf = str.indexOf(35);
        }
        String str6 = "/";
        str4 = "http";
        if (indexOf < 0) {
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append(str);
            if ((str2.equalsIgnoreCase(httpURI.getScheme()) == null && str4.equalsIgnoreCase(httpURI.getScheme()) == null) || httpURI.getPath() != null) {
                str6 = str3;
            }
            stringBuilder3.append(str6);
            stringBuilder3.append(path);
            stringBuilder3.append(nodeId);
            return stringBuilder3.toString();
        }
        StringBuilder stringBuilder4 = new StringBuilder();
        stringBuilder4.append(str.substring(0, indexOf));
        if ((!str2.equalsIgnoreCase(httpURI.getScheme()) && !str4.equalsIgnoreCase(httpURI.getScheme())) || httpURI.getPath() != null) {
            str6 = str3;
        }
        stringBuilder4.append(str6);
        stringBuilder4.append(path);
        stringBuilder4.append(nodeId);
        stringBuilder4.append(str.substring(indexOf));
        return stringBuilder4.toString();
    }

    public String encodeRedirectURL(String str) {
        return encodeURL(str);
    }

    @Deprecated
    public String encodeUrl(String str) {
        return encodeURL(str);
    }

    @Deprecated
    public String encodeRedirectUrl(String str) {
        return encodeRedirectURL(str);
    }

    public void sendError(int i, String str) throws IOException {
        if (!this._connection.isIncluding()) {
            int i2 = 0;
            if (isCommitted()) {
                Logger logger = LOG;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Committed before ");
                stringBuilder.append(i);
                stringBuilder.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                stringBuilder.append(str);
                logger.warn(stringBuilder.toString(), new Object[0]);
            }
            resetBuffer();
            this._characterEncoding = null;
            setHeader("Expires", null);
            setHeader("Last-Modified", null);
            String str2 = "Cache-Control";
            setHeader(str2, null);
            setHeader("Content-Type", null);
            setHeader("Content-Length", null);
            this._outputState = 0;
            setStatus(i, str);
            if (str == null) {
                str = HttpStatus.getMessage(i);
            }
            if (i != 204 && i != 304 && i != 206 && i >= 200) {
                Request request = this._connection.getRequest();
                Context context = request.getContext();
                ErrorHandler errorHandler = context != null ? context.getContextHandler().getErrorHandler() : null;
                if (errorHandler == null) {
                    errorHandler = (ErrorHandler) this._connection.getConnector().getServer().getBean(ErrorHandler.class);
                }
                if (errorHandler != null) {
                    request.setAttribute(RequestDispatcher.ERROR_STATUS_CODE, new Integer(i));
                    request.setAttribute(RequestDispatcher.ERROR_MESSAGE, str);
                    request.setAttribute(RequestDispatcher.ERROR_REQUEST_URI, request.getRequestURI());
                    request.setAttribute(RequestDispatcher.ERROR_SERVLET_NAME, request.getServletName());
                    errorHandler.handle(null, this._connection.getRequest(), this._connection.getRequest(), this);
                } else {
                    setHeader(str2, "must-revalidate,no-cache,no-store");
                    setContentType(MimeTypes.TEXT_HTML_8859_1);
                    ByteArrayISO8859Writer byteArrayISO8859Writer = new ByteArrayISO8859Writer(2048);
                    str2 = "&gt;";
                    String str3 = ">";
                    String str4 = "&lt;";
                    String str5 = "<";
                    String str6 = "&amp;";
                    String str7 = a.b;
                    if (str != null) {
                        str = StringUtil.replace(StringUtil.replace(StringUtil.replace(str, str7, str6), str5, str4), str3, str2);
                    }
                    String requestURI = request.getRequestURI();
                    if (requestURI != null) {
                        requestURI = StringUtil.replace(StringUtil.replace(StringUtil.replace(requestURI, str7, str6), str5, str4), str3, str2);
                    }
                    byteArrayISO8859Writer.write("<html>\n<head>\n<meta http-equiv=\"Content-Type\" content=\"text/html;charset=ISO-8859-1\"/>\n");
                    byteArrayISO8859Writer.write("<title>Error ");
                    byteArrayISO8859Writer.write(Integer.toString(i));
                    byteArrayISO8859Writer.write(' ');
                    if (str == null) {
                        str = HttpStatus.getMessage(i);
                    }
                    byteArrayISO8859Writer.write(str);
                    byteArrayISO8859Writer.write("</title>\n</head>\n<body>\n<h2>HTTP ERROR: ");
                    byteArrayISO8859Writer.write(Integer.toString(i));
                    byteArrayISO8859Writer.write("</h2>\n<p>Problem accessing ");
                    byteArrayISO8859Writer.write(requestURI);
                    byteArrayISO8859Writer.write(". Reason:\n<pre>    ");
                    byteArrayISO8859Writer.write(str);
                    byteArrayISO8859Writer.write("</pre>");
                    byteArrayISO8859Writer.write("</p>\n<hr /><i><small>Powered by Jetty://</small></i>");
                    while (i2 < 20) {
                        byteArrayISO8859Writer.write("\n                                                ");
                        i2++;
                    }
                    byteArrayISO8859Writer.write("\n</body>\n</html>\n");
                    byteArrayISO8859Writer.flush();
                    setContentLength(byteArrayISO8859Writer.size());
                    byteArrayISO8859Writer.writeTo(getOutputStream());
                    byteArrayISO8859Writer.destroy();
                }
            } else if (i != 206) {
                this._connection.getRequestFields().remove(HttpHeaders.CONTENT_TYPE_BUFFER);
                this._connection.getRequestFields().remove(HttpHeaders.CONTENT_LENGTH_BUFFER);
                this._characterEncoding = null;
                this._mimeType = null;
                this._cachedMimeType = null;
            }
            complete();
        }
    }

    public void sendError(int i) throws IOException {
        if (i == 102) {
            sendProcessing();
        } else {
            sendError(i, null);
        }
    }

    public void sendProcessing() throws IOException {
        if (this._connection.isExpecting102Processing() && !isCommitted()) {
            ((HttpGenerator) this._connection.getGenerator()).send1xx(102);
        }
    }

    public void sendRedirect(String str) throws IOException {
        if (!this._connection.isIncluding()) {
            if (str != null) {
                if (!URIUtil.hasScheme(str)) {
                    String requestURI;
                    StringBuilder rootURL = this._connection.getRequest().getRootURL();
                    String str2 = "/";
                    if (str.startsWith(str2)) {
                        rootURL.append(str);
                    } else {
                        requestURI = this._connection.getRequest().getRequestURI();
                        if (!requestURI.endsWith(str2)) {
                            requestURI = URIUtil.parentPath(requestURI);
                        }
                        str = URIUtil.addPaths(requestURI, str);
                        if (str != null) {
                            if (!str.startsWith(str2)) {
                                rootURL.append(IOUtils.DIR_SEPARATOR_UNIX);
                            }
                            rootURL.append(str);
                        } else {
                            throw new IllegalStateException("path cannot be above root");
                        }
                    }
                    str = rootURL.toString();
                    HttpURI httpURI = new HttpURI(str);
                    str2 = httpURI.getDecodedPath();
                    requestURI = URIUtil.canonicalPath(str2);
                    if (requestURI == null) {
                        throw new IllegalArgumentException();
                    } else if (!requestURI.equals(str2)) {
                        str = this._connection.getRequest().getRootURL();
                        str.append(URIUtil.encodePath(requestURI));
                        str2 = httpURI.getParam();
                        if (str2 != null) {
                            str.append(';');
                            str.append(str2);
                        }
                        str2 = httpURI.getQuery();
                        if (str2 != null) {
                            str.append('?');
                            str.append(str2);
                        }
                        String fragment = httpURI.getFragment();
                        if (fragment != null) {
                            str.append('#');
                            str.append(fragment);
                        }
                        str = str.toString();
                    }
                }
                resetBuffer();
                setHeader("Location", str);
                setStatus(302);
                complete();
                return;
            }
            throw new IllegalArgumentException();
        }
    }

    public void setDateHeader(String str, long j) {
        if (!this._connection.isIncluding()) {
            this._connection.getResponseFields().putDateField(str, j);
        }
    }

    public void addDateHeader(String str, long j) {
        if (!this._connection.isIncluding()) {
            this._connection.getResponseFields().addDateField(str, j);
        }
    }

    public void setHeader(String str, String str2) {
        if ("Content-Type".equalsIgnoreCase(str)) {
            setContentType(str2);
        } else {
            if (this._connection.isIncluding()) {
                if (str.startsWith(SET_INCLUDE_HEADER_PREFIX)) {
                    str = str.substring(33);
                } else {
                    return;
                }
            }
            this._connection.getResponseFields().put(str, str2);
            if ("Content-Length".equalsIgnoreCase(str) != null) {
                if (str2 == null) {
                    this._connection._generator.setContentLength(-1);
                } else {
                    this._connection._generator.setContentLength(Long.parseLong(str2));
                }
            }
        }
    }

    public Collection<String> getHeaderNames() {
        return this._connection.getResponseFields().getFieldNamesCollection();
    }

    public String getHeader(String str) {
        return this._connection.getResponseFields().getStringField(str);
    }

    public Collection<String> getHeaders(String str) {
        str = this._connection.getResponseFields().getValuesCollection(str);
        return str == null ? Collections.EMPTY_LIST : str;
    }

    public void addHeader(String str, String str2) {
        if (this._connection.isIncluding()) {
            if (str.startsWith(SET_INCLUDE_HEADER_PREFIX)) {
                str = str.substring(33);
            } else {
                return;
            }
        }
        if ("Content-Type".equalsIgnoreCase(str)) {
            setContentType(str2);
            return;
        }
        this._connection.getResponseFields().add(str, str2);
        if ("Content-Length".equalsIgnoreCase(str) != null) {
            this._connection._generator.setContentLength(Long.parseLong(str2));
        }
    }

    public void setIntHeader(String str, int i) {
        if (!this._connection.isIncluding()) {
            long j = (long) i;
            this._connection.getResponseFields().putLongField(str, j);
            if ("Content-Length".equalsIgnoreCase(str) != null) {
                this._connection._generator.setContentLength(j);
            }
        }
    }

    public void addIntHeader(String str, int i) {
        if (!this._connection.isIncluding()) {
            long j = (long) i;
            this._connection.getResponseFields().addLongField(str, j);
            if ("Content-Length".equalsIgnoreCase(str) != null) {
                this._connection._generator.setContentLength(j);
            }
        }
    }

    public void setStatus(int i) {
        setStatus(i, null);
    }

    public void setStatus(int i, String str) {
        if (i <= 0) {
            throw new IllegalArgumentException();
        } else if (!this._connection.isIncluding()) {
            this._status = i;
            this._reason = str;
        }
    }

    public String getCharacterEncoding() {
        if (this._characterEncoding == null) {
            this._characterEncoding = "ISO-8859-1";
        }
        return this._characterEncoding;
    }

    String getSetCharacterEncoding() {
        return this._characterEncoding;
    }

    public String getContentType() {
        return this._contentType;
    }

    public ServletOutputStream getOutputStream() throws IOException {
        if (this._outputState != 0) {
            if (this._outputState != 1) {
                throw new IllegalStateException("WRITER");
            }
        }
        ServletOutputStream outputStream = this._connection.getOutputStream();
        this._outputState = 1;
        return outputStream;
    }

    public boolean isWriting() {
        return this._outputState == 2;
    }

    public boolean isOutputing() {
        return this._outputState != 0;
    }

    public PrintWriter getWriter() throws IOException {
        if (this._outputState != 0) {
            if (this._outputState != 2) {
                throw new IllegalStateException("STREAM");
            }
        }
        if (this._writer == null) {
            String str = this._characterEncoding;
            if (str == null) {
                Buffer buffer = this._cachedMimeType;
                if (buffer != null) {
                    str = MimeTypes.getCharsetFromContentType(buffer);
                }
                if (str == null) {
                    str = "ISO-8859-1";
                }
                setCharacterEncoding(str);
            }
            this._writer = this._connection.getPrintWriter(str);
        }
        this._outputState = 2;
        return this._writer;
    }

    public void setCharacterEncoding(String str) {
        if (!(this._connection.isIncluding() || this._outputState != 0 || isCommitted())) {
            this._explicitEncoding = true;
            if (str != null) {
                this._characterEncoding = str;
                str = this._contentType;
                if (str != null) {
                    str = str.indexOf(59);
                    String str2 = ";charset=";
                    String str3 = ";= ";
                    if (str < null) {
                        this._contentType = null;
                        str = this._cachedMimeType;
                        if (str != null) {
                            str = str.getAssociate(this._characterEncoding);
                            if (str != null) {
                                this._contentType = str.toString();
                                this._connection.getResponseFields().put(HttpHeaders.CONTENT_TYPE_BUFFER, str);
                            }
                        }
                        if (this._contentType == null) {
                            str = new StringBuilder();
                            str.append(this._mimeType);
                            str.append(str2);
                            str.append(QuotedStringTokenizer.quoteIfNeeded(this._characterEncoding, str3));
                            this._contentType = str.toString();
                            this._connection.getResponseFields().put(HttpHeaders.CONTENT_TYPE_BUFFER, this._contentType);
                        }
                    } else {
                        str = this._contentType.indexOf("charset=", str);
                        if (str < null) {
                            str = new StringBuilder();
                            str.append(this._contentType);
                            str.append(str2);
                            str.append(QuotedStringTokenizer.quoteIfNeeded(this._characterEncoding, str3));
                            this._contentType = str.toString();
                        } else {
                            str += 8;
                            int indexOf = this._contentType.indexOf(ConstantUtils.PLACEHOLDER_STR_ONE, str);
                            if (indexOf < 0) {
                                StringBuilder stringBuilder = new StringBuilder();
                                stringBuilder.append(this._contentType.substring(0, str));
                                stringBuilder.append(QuotedStringTokenizer.quoteIfNeeded(this._characterEncoding, str3));
                                this._contentType = stringBuilder.toString();
                            } else {
                                StringBuilder stringBuilder2 = new StringBuilder();
                                stringBuilder2.append(this._contentType.substring(0, str));
                                stringBuilder2.append(QuotedStringTokenizer.quoteIfNeeded(this._characterEncoding, str3));
                                stringBuilder2.append(this._contentType.substring(indexOf));
                                this._contentType = stringBuilder2.toString();
                            }
                        }
                        this._connection.getResponseFields().put(HttpHeaders.CONTENT_TYPE_BUFFER, this._contentType);
                    }
                }
            } else if (this._characterEncoding != null) {
                this._characterEncoding = null;
                str = this._cachedMimeType;
                if (str != null) {
                    this._contentType = str.toString();
                } else {
                    str = this._mimeType;
                    if (str != null) {
                        this._contentType = str;
                    } else {
                        this._contentType = null;
                    }
                }
                if (this._contentType == null) {
                    this._connection.getResponseFields().remove(HttpHeaders.CONTENT_TYPE_BUFFER);
                } else {
                    this._connection.getResponseFields().put(HttpHeaders.CONTENT_TYPE_BUFFER, this._contentType);
                }
            }
        }
    }

    public void setContentLength(int i) {
        if (!isCommitted()) {
            if (!this._connection.isIncluding()) {
                long j = (long) i;
                this._connection._generator.setContentLength(j);
                if (i > 0) {
                    this._connection.getResponseFields().putLongField("Content-Length", j);
                    if (this._connection._generator.isAllContentWritten() == 0) {
                        return;
                    }
                    if (this._outputState == 2) {
                        this._writer.close();
                    } else if (this._outputState == 1) {
                        try {
                            getOutputStream().close();
                        } catch (int i2) {
                            throw new RuntimeException(i2);
                        }
                    }
                }
            }
        }
    }

    public void setLongContentLength(long j) {
        if (!isCommitted()) {
            if (!this._connection.isIncluding()) {
                this._connection._generator.setContentLength(j);
                this._connection.getResponseFields().putLongField("Content-Length", j);
            }
        }
    }

    public void setContentType(String str) {
        if (!isCommitted()) {
            if (!this._connection.isIncluding()) {
                if (str == null) {
                    if (this._locale == null) {
                        this._characterEncoding = null;
                    }
                    this._mimeType = null;
                    this._cachedMimeType = null;
                    this._contentType = null;
                    this._connection.getResponseFields().remove(HttpHeaders.CONTENT_TYPE_BUFFER);
                    return;
                }
                int indexOf = str.indexOf(59);
                String str2 = ";= ";
                String str3 = ";charset=";
                StringBuilder stringBuilder;
                if (indexOf > 0) {
                    this._mimeType = str.substring(0, indexOf).trim();
                    this._cachedMimeType = MimeTypes.CACHE.get(this._mimeType);
                    int i = indexOf + 1;
                    int indexOf2 = str.indexOf("charset=", i);
                    if (indexOf2 >= 0) {
                        this._explicitEncoding = true;
                        int i2 = indexOf2 + 8;
                        int indexOf3 = str.indexOf(32, i2);
                        if (this._outputState == 2) {
                            if ((indexOf2 == i && indexOf3 < 0) || (indexOf2 == indexOf + 2 && indexOf3 < 0 && str.charAt(i) == ' ')) {
                                str = this._cachedMimeType;
                                if (str != null) {
                                    str = str.getAssociate(this._characterEncoding);
                                    if (str != null) {
                                        this._contentType = str.toString();
                                        this._connection.getResponseFields().put(HttpHeaders.CONTENT_TYPE_BUFFER, str);
                                        return;
                                    }
                                    str = new StringBuilder();
                                    str.append(this._mimeType);
                                    str.append(str3);
                                    str.append(this._characterEncoding);
                                    this._contentType = str.toString();
                                    this._connection.getResponseFields().put(HttpHeaders.CONTENT_TYPE_BUFFER, this._contentType);
                                    return;
                                }
                                str = new StringBuilder();
                                str.append(this._mimeType);
                                str.append(str3);
                                str.append(this._characterEncoding);
                                this._contentType = str.toString();
                                this._connection.getResponseFields().put(HttpHeaders.CONTENT_TYPE_BUFFER, this._contentType);
                                return;
                            } else if (indexOf3 < 0) {
                                stringBuilder = new StringBuilder();
                                stringBuilder.append(str.substring(0, indexOf2));
                                stringBuilder.append(str3);
                                stringBuilder.append(QuotedStringTokenizer.quoteIfNeeded(this._characterEncoding, str2));
                                this._contentType = stringBuilder.toString();
                                this._connection.getResponseFields().put(HttpHeaders.CONTENT_TYPE_BUFFER, this._contentType);
                                return;
                            } else {
                                stringBuilder = new StringBuilder();
                                stringBuilder.append(str.substring(0, indexOf2));
                                stringBuilder.append(str.substring(indexOf3));
                                stringBuilder.append(str3);
                                stringBuilder.append(QuotedStringTokenizer.quoteIfNeeded(this._characterEncoding, str2));
                                this._contentType = stringBuilder.toString();
                                this._connection.getResponseFields().put(HttpHeaders.CONTENT_TYPE_BUFFER, this._contentType);
                                return;
                            }
                        } else if ((indexOf2 == i && indexOf3 < 0) || (indexOf2 == indexOf + 2 && indexOf3 < 0 && str.charAt(i) == ' ')) {
                            this._cachedMimeType = MimeTypes.CACHE.get(this._mimeType);
                            this._characterEncoding = QuotedStringTokenizer.unquote(str.substring(i2));
                            CachedBuffer cachedBuffer = this._cachedMimeType;
                            if (cachedBuffer != null) {
                                Buffer associate = cachedBuffer.getAssociate(this._characterEncoding);
                                if (associate != null) {
                                    this._contentType = associate.toString();
                                    this._connection.getResponseFields().put(HttpHeaders.CONTENT_TYPE_BUFFER, associate);
                                    return;
                                }
                                this._contentType = str;
                                this._connection.getResponseFields().put(HttpHeaders.CONTENT_TYPE_BUFFER, this._contentType);
                                return;
                            }
                            this._contentType = str;
                            this._connection.getResponseFields().put(HttpHeaders.CONTENT_TYPE_BUFFER, this._contentType);
                            return;
                        } else if (indexOf3 > 0) {
                            this._characterEncoding = QuotedStringTokenizer.unquote(str.substring(i2, indexOf3));
                            this._contentType = str;
                            this._connection.getResponseFields().put(HttpHeaders.CONTENT_TYPE_BUFFER, this._contentType);
                            return;
                        } else {
                            this._characterEncoding = QuotedStringTokenizer.unquote(str.substring(i2));
                            this._contentType = str;
                            this._connection.getResponseFields().put(HttpHeaders.CONTENT_TYPE_BUFFER, this._contentType);
                            return;
                        }
                    }
                    this._cachedMimeType = null;
                    if (this._characterEncoding != null) {
                        stringBuilder = new StringBuilder();
                        stringBuilder.append(str);
                        stringBuilder.append(str3);
                        stringBuilder.append(QuotedStringTokenizer.quoteIfNeeded(this._characterEncoding, str2));
                        str = stringBuilder.toString();
                    }
                    this._contentType = str;
                    this._connection.getResponseFields().put(HttpHeaders.CONTENT_TYPE_BUFFER, this._contentType);
                    return;
                }
                this._mimeType = str;
                this._cachedMimeType = MimeTypes.CACHE.get(this._mimeType);
                String str4 = this._characterEncoding;
                if (str4 != null) {
                    CachedBuffer cachedBuffer2 = this._cachedMimeType;
                    if (cachedBuffer2 != null) {
                        str = cachedBuffer2.getAssociate(str4);
                        if (str != null) {
                            this._contentType = str.toString();
                            this._connection.getResponseFields().put(HttpHeaders.CONTENT_TYPE_BUFFER, str);
                            return;
                        }
                        str = new StringBuilder();
                        str.append(this._mimeType);
                        str.append(str3);
                        str.append(QuotedStringTokenizer.quoteIfNeeded(this._characterEncoding, str2));
                        this._contentType = str.toString();
                        this._connection.getResponseFields().put(HttpHeaders.CONTENT_TYPE_BUFFER, this._contentType);
                        return;
                    }
                    stringBuilder = new StringBuilder();
                    stringBuilder.append(str);
                    stringBuilder.append(str3);
                    stringBuilder.append(QuotedStringTokenizer.quoteIfNeeded(this._characterEncoding, str2));
                    this._contentType = stringBuilder.toString();
                    this._connection.getResponseFields().put(HttpHeaders.CONTENT_TYPE_BUFFER, this._contentType);
                    return;
                }
                AbstractBuffer abstractBuffer = this._cachedMimeType;
                if (abstractBuffer != null) {
                    this._contentType = abstractBuffer.toString();
                    this._connection.getResponseFields().put(HttpHeaders.CONTENT_TYPE_BUFFER, this._cachedMimeType);
                    return;
                }
                this._contentType = str;
                this._connection.getResponseFields().put(HttpHeaders.CONTENT_TYPE_BUFFER, this._contentType);
            }
        }
    }

    public void setBufferSize(int i) {
        if (isCommitted() || getContentCount() > 0) {
            throw new IllegalStateException("Committed or content written");
        }
        this._connection.getGenerator().increaseContentBufferSize(i);
    }

    public int getBufferSize() {
        return this._connection.getGenerator().getContentBufferSize();
    }

    public void flushBuffer() throws IOException {
        this._connection.flushResponse();
    }

    public void reset() {
        resetBuffer();
        fwdReset();
        this._status = 200;
        this._reason = null;
        HttpFields responseFields = this._connection.getResponseFields();
        responseFields.clear();
        String stringField = this._connection.getRequestFields().getStringField(HttpHeaders.CONNECTION_BUFFER);
        if (stringField != null) {
            String[] split = stringField.split(",");
            int i = 0;
            while (split != null && i < split.length) {
                CachedBuffer cachedBuffer = HttpHeaderValues.CACHE.get(split[0].trim());
                if (cachedBuffer != null) {
                    int ordinal = cachedBuffer.getOrdinal();
                    if (ordinal == 1) {
                        responseFields.put(HttpHeaders.CONNECTION_BUFFER, HttpHeaderValues.CLOSE_BUFFER);
                    } else if (ordinal == 5) {
                        if (HttpVersions.HTTP_1_0.equalsIgnoreCase(this._connection.getRequest().getProtocol())) {
                            responseFields.put(HttpHeaders.CONNECTION_BUFFER, HttpHeaderValues.KEEP_ALIVE);
                        }
                    } else if (ordinal == 8) {
                        responseFields.put(HttpHeaders.CONNECTION_BUFFER, "TE");
                    }
                }
                i++;
            }
        }
    }

    public void reset(boolean z) {
        if (z) {
            z = this._connection.getResponseFields();
            ArrayList arrayList = new ArrayList(5);
            String str = HttpHeaders.SET_COOKIE;
            Enumeration values = z.getValues(str);
            while (values.hasMoreElements()) {
                arrayList.add((String) values.nextElement());
            }
            reset();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                z.add(str, (String) it.next());
            }
            return;
        }
        reset();
    }

    public void fwdReset() {
        resetBuffer();
        this._writer = null;
        this._outputState = 0;
    }

    public void resetBuffer() {
        if (isCommitted()) {
            throw new IllegalStateException("Committed");
        }
        this._connection.getGenerator().resetBuffer();
    }

    public boolean isCommitted() {
        return this._connection.isResponseCommitted();
    }

    public void setLocale(Locale locale) {
        if (!(locale == null || isCommitted())) {
            if (!this._connection.isIncluding()) {
                this._locale = locale;
                this._connection.getResponseFields().put(HttpHeaders.CONTENT_LANGUAGE_BUFFER, locale.toString().replace('_', '-'));
                if (!this._explicitEncoding) {
                    if (this._outputState == 0) {
                        if (this._connection.getRequest().getContext() != null) {
                            locale = this._connection.getRequest().getContext().getContextHandler().getLocaleEncoding(locale);
                            if (locale != null && locale.length() > 0) {
                                this._characterEncoding = locale;
                                String contentType = getContentType();
                                if (contentType != null) {
                                    this._characterEncoding = locale;
                                    int indexOf = contentType.indexOf(59);
                                    String str = ";charset=";
                                    if (indexOf < 0) {
                                        this._mimeType = contentType;
                                        StringBuilder stringBuilder = new StringBuilder();
                                        stringBuilder.append(contentType);
                                        stringBuilder.append(str);
                                        stringBuilder.append(locale);
                                        this._contentType = stringBuilder.toString();
                                    } else {
                                        this._mimeType = contentType.substring(0, indexOf);
                                        StringBuilder stringBuilder2 = new StringBuilder();
                                        stringBuilder2.append(this._mimeType);
                                        stringBuilder2.append(str);
                                        stringBuilder2.append(locale);
                                        locale = stringBuilder2.toString();
                                        this._mimeType = locale;
                                        this._contentType = locale;
                                    }
                                    this._cachedMimeType = MimeTypes.CACHE.get(this._mimeType);
                                    this._connection.getResponseFields().put(HttpHeaders.CONTENT_TYPE_BUFFER, this._contentType);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public Locale getLocale() {
        Locale locale = this._locale;
        return locale == null ? Locale.getDefault() : locale;
    }

    public int getStatus() {
        return this._status;
    }

    public String getReason() {
        return this._reason;
    }

    public void complete() throws IOException {
        this._connection.completeResponse();
    }

    public long getContentCount() {
        AbstractHttpConnection abstractHttpConnection = this._connection;
        if (abstractHttpConnection != null) {
            if (abstractHttpConnection.getGenerator() != null) {
                return this._connection.getGenerator().getContentWritten();
            }
        }
        return -1;
    }

    public HttpFields getHttpFields() {
        return this._connection.getResponseFields();
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("HTTP/1.1 ");
        stringBuilder.append(this._status);
        stringBuilder.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        String str = this._reason;
        if (str == null) {
            str = "";
        }
        stringBuilder.append(str);
        stringBuilder.append(System.getProperty("line.separator"));
        stringBuilder.append(this._connection.getResponseFields().toString());
        return stringBuilder.toString();
    }
}
