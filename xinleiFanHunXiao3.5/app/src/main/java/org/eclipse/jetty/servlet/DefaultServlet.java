package org.eclipse.jetty.servlet;

import androidx.exifinterface.media.ExifInterface;
import com.alipay.sdk.util.C1047i;
import com.seven.movie.common.utils.IOUtils;
import com.slzhibo.library.utils.ConstantUtils;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.MalformedURLException;
import java.util.Enumeration;
import java.util.List;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.UnavailableException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.eclipse.jetty.http.HttpContent;
import org.eclipse.jetty.http.HttpFields;
import org.eclipse.jetty.http.HttpHeaderValues;
import org.eclipse.jetty.http.HttpHeaders;
import org.eclipse.jetty.http.MimeTypes;
import org.eclipse.jetty.http.PathMap;
import org.eclipse.jetty.p144io.Buffer;
import org.eclipse.jetty.p144io.ByteArrayBuffer;
import org.eclipse.jetty.p144io.WriterOutputStream;
import org.eclipse.jetty.server.AbstractHttpConnection;
import org.eclipse.jetty.server.Connector;
import org.eclipse.jetty.server.HttpOutput;
import org.eclipse.jetty.server.InclusiveByteRange;
import org.eclipse.jetty.server.ResourceCache;
import org.eclipse.jetty.server.Response;
import org.eclipse.jetty.server.handler.ContextHandler;
import org.eclipse.jetty.server.nio.NIOConnector;
import org.eclipse.jetty.server.ssl.SslConnector;
import org.eclipse.jetty.util.C9742IO;
import org.eclipse.jetty.util.MultiPartOutputStream;
import org.eclipse.jetty.util.QuotedStringTokenizer;
import org.eclipse.jetty.util.URIUtil;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;
import org.eclipse.jetty.util.resource.FileResource;
import org.eclipse.jetty.util.resource.Resource;
import org.eclipse.jetty.util.resource.ResourceCollection;
import org.eclipse.jetty.util.resource.ResourceFactory;

/* loaded from: classes12.dex */
public class DefaultServlet extends HttpServlet implements ResourceFactory {
    private static final Logger LOG = Log.getLogger(DefaultServlet.class);
    private static final long serialVersionUID = 4930458713846881193L;
    private ResourceCache _cache;
    private ByteArrayBuffer _cacheControl;
    private ContextHandler _contextHandler;
    private ServletHolder _defaultHolder;
    private MimeTypes _mimeTypes;
    private String _relativeResourceBase;
    private Resource _resourceBase;
    private ServletContext _servletContext;
    private ServletHandler _servletHandler;
    private Resource _stylesheet;
    private String[] _welcomes;
    private boolean _acceptRanges = true;
    private boolean _dirAllowed = true;
    private boolean _welcomeServlets = false;
    private boolean _welcomeExactServlets = false;
    private boolean _redirectWelcome = false;
    private boolean _gzip = true;
    private boolean _pathInfoOnly = false;
    private boolean _etags = false;
    private boolean _useFileMappedBuffer = false;

    @Override // javax.servlet.GenericServlet
    public void init() throws UnavailableException {
        ServletHolder[] servlets;
        this._servletContext = getServletContext();
        this._contextHandler = initContextHandler(this._servletContext);
        this._mimeTypes = this._contextHandler.getMimeTypes();
        this._welcomes = this._contextHandler.getWelcomeFiles();
        if (this._welcomes == null) {
            this._welcomes = new String[]{"index.html", "index.jsp"};
        }
        this._acceptRanges = getInitBoolean("acceptRanges", this._acceptRanges);
        this._dirAllowed = getInitBoolean("dirAllowed", this._dirAllowed);
        this._redirectWelcome = getInitBoolean("redirectWelcome", this._redirectWelcome);
        this._gzip = getInitBoolean(HttpHeaderValues.GZIP, this._gzip);
        this._pathInfoOnly = getInitBoolean("pathInfoOnly", this._pathInfoOnly);
        if ("exact".equals(getInitParameter("welcomeServlets"))) {
            this._welcomeExactServlets = true;
            this._welcomeServlets = false;
        } else {
            this._welcomeServlets = getInitBoolean("welcomeServlets", this._welcomeServlets);
        }
        if (getInitParameter("aliases") != null) {
            this._contextHandler.setAliases(getInitBoolean("aliases", false));
        }
        boolean isAliases = this._contextHandler.isAliases();
        if (isAliases || FileResource.getCheckAliases()) {
            if (isAliases) {
                this._servletContext.log("Aliases are enabled! Security constraints may be bypassed!!!");
            }
            this._useFileMappedBuffer = getInitBoolean("useFileMappedBuffer", this._useFileMappedBuffer);
            this._relativeResourceBase = getInitParameter("relativeResourceBase");
            String initParameter = getInitParameter("resourceBase");
            if (initParameter != null) {
                if (this._relativeResourceBase == null) {
                    try {
                        this._resourceBase = this._contextHandler.newResource(initParameter);
                    } catch (Exception e) {
                        LOG.warn(Log.EXCEPTION, e);
                        throw new UnavailableException(e.toString());
                    }
                } else {
                    throw new UnavailableException("resourceBase & relativeResourceBase");
                }
            }
            String initParameter2 = getInitParameter("stylesheet");
            if (initParameter2 != null) {
                try {
                    this._stylesheet = Resource.newResource(initParameter2);
                    if (!this._stylesheet.exists()) {
                        LOG.warn("!" + initParameter2, new Object[0]);
                        this._stylesheet = null;
                    }
                } catch (Exception e2) {
                    LOG.warn(e2.toString(), new Object[0]);
                    LOG.debug(e2);
                }
            }
            if (this._stylesheet == null) {
                this._stylesheet = Resource.newResource(getClass().getResource("/jetty-dir.css"));
            }
            String initParameter3 = getInitParameter("cacheControl");
            if (initParameter3 != null) {
                this._cacheControl = new ByteArrayBuffer(initParameter3);
            }
            String initParameter4 = getInitParameter("resourceCache");
            int initInt = getInitInt("maxCacheSize", -2);
            int initInt2 = getInitInt("maxCachedFileSize", -2);
            int initInt3 = getInitInt("maxCachedFiles", -2);
            if (initParameter4 != null) {
                if (!(initInt == -1 && initInt2 == -2 && initInt3 == -2)) {
                    LOG.debug("ignoring resource cache configuration, using resourceCache attribute", new Object[0]);
                }
                if (this._relativeResourceBase == null && this._resourceBase == null) {
                    this._cache = (ResourceCache) this._servletContext.getAttribute(initParameter4);
                    LOG.debug("Cache {}={}", initParameter4, this._cache);
                } else {
                    throw new UnavailableException("resourceCache specified with resource bases");
                }
            }
            this._etags = getInitBoolean("etags", this._etags);
            try {
                if (this._cache == null && initInt3 > 0) {
                    this._cache = new ResourceCache(null, this, this._mimeTypes, this._useFileMappedBuffer, this._etags);
                    if (initInt > 0) {
                        this._cache.setMaxCacheSize(initInt);
                    }
                    if (initInt2 >= -1) {
                        this._cache.setMaxCachedFileSize(initInt2);
                    }
                    if (initInt3 >= -1) {
                        this._cache.setMaxCachedFiles(initInt3);
                    }
                }
                this._servletHandler = (ServletHandler) this._contextHandler.getChildHandlerByClass(ServletHandler.class);
                for (ServletHolder servletHolder : this._servletHandler.getServlets()) {
                    if (servletHolder.getServletInstance() == this) {
                        this._defaultHolder = servletHolder;
                    }
                }
                if (LOG.isDebugEnabled()) {
                    LOG.debug("resource base = " + this._resourceBase, new Object[0]);
                }
            } catch (Exception e3) {
                LOG.warn(Log.EXCEPTION, e3);
                throw new UnavailableException(e3.toString());
            }
        } else {
            throw new IllegalStateException("Alias checking disabled");
        }
    }

    protected ContextHandler initContextHandler(ServletContext servletContext) {
        if (ContextHandler.getCurrentContext() != null) {
            return ContextHandler.getCurrentContext().getContextHandler();
        }
        if (servletContext instanceof ContextHandler.Context) {
            return ((ContextHandler.Context) servletContext).getContextHandler();
        }
        throw new IllegalArgumentException("The servletContext " + servletContext + ConstantUtils.PLACEHOLDER_STR_ONE + servletContext.getClass().getName() + " is not " + ContextHandler.Context.class.getName());
    }

    @Override // javax.servlet.GenericServlet, javax.servlet.ServletConfig
    public String getInitParameter(String str) {
        ServletContext servletContext = getServletContext();
        String initParameter = servletContext.getInitParameter("org.eclipse.jetty.servlet.Default." + str);
        return initParameter == null ? super.getInitParameter(str) : initParameter;
    }

    private boolean getInitBoolean(String str, boolean z) {
        String initParameter = getInitParameter(str);
        return (initParameter == null || initParameter.length() == 0) ? z : initParameter.startsWith("t") || initParameter.startsWith(ExifInterface.GPS_DIRECTION_TRUE) || initParameter.startsWith("y") || initParameter.startsWith("Y") || initParameter.startsWith("1");
    }

    private int getInitInt(String str, int i) {
        String initParameter = getInitParameter(str);
        if (initParameter == null) {
            initParameter = getInitParameter(str);
        }
        return (initParameter == null || initParameter.length() <= 0) ? i : Integer.parseInt(initParameter);
    }

    @Override // org.eclipse.jetty.util.resource.ResourceFactory
    public Resource getResource(String str) {
        String str2 = this._relativeResourceBase;
        if (str2 != null) {
            str = URIUtil.addPaths(str2, str);
        }
        Resource resource = null;
        try {
            if (this._resourceBase != null) {
                resource = this._resourceBase.addPath(str);
            } else {
                resource = this._contextHandler.newResource(this._servletContext.getResource(str));
            }
            if (LOG.isDebugEnabled()) {
                Logger logger = LOG;
                logger.debug("Resource " + str + "=" + resource, new Object[0]);
            }
        } catch (IOException e) {
            LOG.ignore(e);
        }
        return ((resource == null || !resource.exists()) && str.endsWith("/jetty-dir.css")) ? this._stylesheet : resource;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0057, code lost:
        if (hasDefinedRange(r7) == false) goto L_0x003a;
     */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02dc A[Catch: all -> 0x0305, IllegalArgumentException -> 0x0307, TRY_LEAVE, TryCatch #10 {IllegalArgumentException -> 0x0307, all -> 0x0305, blocks: (B:71:0x0107, B:73:0x010f, B:77:0x0131, B:79:0x013f, B:82:0x0147, B:85:0x014f, B:87:0x0157, B:89:0x015d, B:91:0x016c, B:93:0x0172, B:94:0x0186, B:96:0x019b, B:110:0x01e7, B:112:0x01ed, B:115:0x01f7, B:117:0x01fd, B:119:0x020c, B:121:0x0215, B:123:0x021b, B:124:0x0242, B:125:0x0255, B:127:0x025b, B:129:0x0261, B:130:0x0266, B:131:0x0270, B:141:0x0299, B:142:0x029d, B:155:0x02d6, B:157:0x02dc, B:163:0x02ee, B:164:0x0304, B:143:0x029e, B:145:0x02a8, B:146:0x02ac, B:147:0x02af, B:149:0x02b5, B:151:0x02bb, B:152:0x02c3, B:153:0x02d1), top: B:198:0x0107 }] */
    /* JADX WARN: Removed duplicated region for block: B:160:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x02ee A[Catch: all -> 0x0305, IllegalArgumentException -> 0x0307, TRY_ENTER, TryCatch #10 {IllegalArgumentException -> 0x0307, all -> 0x0305, blocks: (B:71:0x0107, B:73:0x010f, B:77:0x0131, B:79:0x013f, B:82:0x0147, B:85:0x014f, B:87:0x0157, B:89:0x015d, B:91:0x016c, B:93:0x0172, B:94:0x0186, B:96:0x019b, B:110:0x01e7, B:112:0x01ed, B:115:0x01f7, B:117:0x01fd, B:119:0x020c, B:121:0x0215, B:123:0x021b, B:124:0x0242, B:125:0x0255, B:127:0x025b, B:129:0x0261, B:130:0x0266, B:131:0x0270, B:141:0x0299, B:142:0x029d, B:155:0x02d6, B:157:0x02dc, B:163:0x02ee, B:164:0x0304, B:143:0x029e, B:145:0x02a8, B:146:0x02ac, B:147:0x02af, B:149:0x02b5, B:151:0x02bb, B:152:0x02c3, B:153:0x02d1), top: B:198:0x0107 }] */
    /* JADX WARN: Removed duplicated region for block: B:175:0x031d A[Catch: all -> 0x0332, TRY_LEAVE, TryCatch #9 {all -> 0x0332, blocks: (B:173:0x0310, B:175:0x031d), top: B:189:0x0310 }] */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x00e8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x010f A[Catch: all -> 0x0305, IllegalArgumentException -> 0x0307, TryCatch #10 {IllegalArgumentException -> 0x0307, all -> 0x0305, blocks: (B:71:0x0107, B:73:0x010f, B:77:0x0131, B:79:0x013f, B:82:0x0147, B:85:0x014f, B:87:0x0157, B:89:0x015d, B:91:0x016c, B:93:0x0172, B:94:0x0186, B:96:0x019b, B:110:0x01e7, B:112:0x01ed, B:115:0x01f7, B:117:0x01fd, B:119:0x020c, B:121:0x0215, B:123:0x021b, B:124:0x0242, B:125:0x0255, B:127:0x025b, B:129:0x0261, B:130:0x0266, B:131:0x0270, B:141:0x0299, B:142:0x029d, B:155:0x02d6, B:157:0x02dc, B:163:0x02ee, B:164:0x0304, B:143:0x029e, B:145:0x02a8, B:146:0x02ac, B:147:0x02af, B:149:0x02b5, B:151:0x02bb, B:152:0x02c3, B:153:0x02d1), top: B:198:0x0107 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x014d  */
    @Override // javax.servlet.http.HttpServlet
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void doGet(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws ServletException, IOException {
        Enumeration<String> enumeration;
        String str;
        String str2;
        IllegalArgumentException e;
        boolean z;
        HttpContent httpContent;
        HttpContent httpContent2;
        Resource resource;
        Boolean valueOf = Boolean.valueOf(httpServletRequest.getAttribute(RequestDispatcher.INCLUDE_REQUEST_URI) != null);
        Resource resource2 = null;
        resource2 = null;
        resource2 = null;
        HttpContent httpContent3 = null;
        if (valueOf == null || !valueOf.booleanValue()) {
            valueOf = Boolean.FALSE;
            str2 = this._pathInfoOnly ? "/" : httpServletRequest.getServletPath();
            str = httpServletRequest.getPathInfo();
            enumeration = httpServletRequest.getHeaders("Range");
        } else {
            str2 = (String) httpServletRequest.getAttribute(RequestDispatcher.INCLUDE_SERVLET_PATH);
            str = (String) httpServletRequest.getAttribute(RequestDispatcher.INCLUDE_PATH_INFO);
            if (str2 == null) {
                str2 = httpServletRequest.getServletPath();
                str = httpServletRequest.getPathInfo();
            }
        }
        enumeration = null;
        String addPaths = URIUtil.addPaths(str2, str);
        if (str == null) {
            str = httpServletRequest.getServletPath();
        }
        boolean endsWith = str.endsWith("/");
        try {
            try {
                if (valueOf.booleanValue() || !this._gzip || enumeration != null || endsWith) {
                    resource2 = null;
                    httpContent3 = null;
                } else {
                    String str3 = addPaths + ".gz";
                    if (this._cache == null) {
                        resource = getResource(str3);
                        httpContent2 = null;
                    } else {
                        HttpContent lookup = this._cache.lookup(str3);
                        if (lookup == null) {
                            resource = null;
                        } else {
                            try {
                                resource = lookup.getResource();
                            } catch (IllegalArgumentException e2) {
                                e = e2;
                                httpContent3 = lookup;
                                try {
                                    LOG.warn(Log.EXCEPTION, e);
                                    if (!httpServletResponse.isCommitted()) {
                                    }
                                    if (httpContent3 == null) {
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    resource2 = resource2;
                                    if (httpContent3 != null) {
                                        httpContent3.release();
                                    } else if (resource2 != null) {
                                        resource2.release();
                                    }
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                resource2 = null;
                                httpContent3 = lookup;
                                if (httpContent3 != null) {
                                }
                                throw th;
                            }
                        }
                        httpContent2 = lookup;
                    }
                    if (resource != null) {
                        try {
                            if (resource.exists() && !resource.isDirectory()) {
                                httpServletResponse.addHeader(HttpHeaders.VARY, HttpHeaders.ACCEPT_ENCODING);
                                String header = httpServletRequest.getHeader(HttpHeaders.ACCEPT_ENCODING);
                                if (header != null) {
                                    if (header.indexOf(HttpHeaderValues.GZIP) >= 0) {
                                        httpContent3 = httpContent2;
                                        resource2 = resource;
                                        z = true;
                                        if (!z) {
                                            try {
                                                if (this._cache == null) {
                                                    resource2 = getResource(addPaths);
                                                } else {
                                                    httpContent3 = this._cache.lookup(addPaths);
                                                    if (httpContent3 != null) {
                                                        resource2 = httpContent3.getResource();
                                                    }
                                                }
                                            } catch (IllegalArgumentException e3) {
                                                e = e3;
                                                LOG.warn(Log.EXCEPTION, e);
                                                if (!httpServletResponse.isCommitted()) {
                                                    httpServletResponse.sendError(500, e.getMessage());
                                                }
                                                if (httpContent3 == null) {
                                                    httpContent3.release();
                                                    return;
                                                } else if (resource2 != null) {
                                                    resource2.release();
                                                    return;
                                                } else {
                                                    return;
                                                }
                                            } catch (Throwable th3) {
                                                th = th3;
                                                if (httpContent3 != null) {
                                                }
                                                throw th;
                                            }
                                        }
                                        if (LOG.isDebugEnabled()) {
                                            Logger logger = LOG;
                                            StringBuilder sb = new StringBuilder();
                                            sb.append("uri=");
                                            sb.append(httpServletRequest.getRequestURI());
                                            sb.append(" resource=");
                                            sb.append(resource2);
                                            sb.append(httpContent3 != null ? " content" : "");
                                            logger.debug(sb.toString(), new Object[0]);
                                        }
                                        if (resource2 != null && resource2.exists()) {
                                            if (!resource2.isDirectory()) {
                                                if (endsWith && (addPaths.length() != 1 || httpServletRequest.getAttribute("org.eclipse.jetty.server.nullPathInfo") == null)) {
                                                    String welcomeFile = getWelcomeFile(addPaths);
                                                    if (welcomeFile != null) {
                                                        LOG.debug("welcome={}", welcomeFile);
                                                        if (this._redirectWelcome) {
                                                            httpServletResponse.setContentLength(0);
                                                            String queryString = httpServletRequest.getQueryString();
                                                            if (queryString == null || queryString.length() == 0) {
                                                                httpServletResponse.sendRedirect(httpServletResponse.encodeRedirectURL(URIUtil.addPaths(this._servletContext.getContextPath(), welcomeFile)));
                                                            } else {
                                                                httpServletResponse.sendRedirect(httpServletResponse.encodeRedirectURL(URIUtil.addPaths(this._servletContext.getContextPath(), welcomeFile) + "?" + queryString));
                                                            }
                                                        } else {
                                                            RequestDispatcher requestDispatcher = httpServletRequest.getRequestDispatcher(welcomeFile);
                                                            if (requestDispatcher != null) {
                                                                if (valueOf.booleanValue()) {
                                                                    requestDispatcher.include(httpServletRequest, httpServletResponse);
                                                                } else {
                                                                    httpServletRequest.setAttribute("org.eclipse.jetty.server.welcome", welcomeFile);
                                                                    requestDispatcher.forward(httpServletRequest, httpServletResponse);
                                                                }
                                                            }
                                                        }
                                                        httpContent = httpContent3;
                                                        if (httpContent == null) {
                                                        }
                                                    } else {
                                                        httpContent = new HttpContent.ResourceAsHttpContent(resource2, this._mimeTypes.getMimeByExtension(resource2.toString()), this._etags);
                                                        try {
                                                            if (valueOf.booleanValue() || passConditionalHeaders(httpServletRequest, httpServletResponse, resource2, httpContent)) {
                                                                sendDirectory(httpServletRequest, httpServletResponse, resource2, addPaths);
                                                            }
                                                            if (httpContent == null) {
                                                            }
                                                        } catch (IllegalArgumentException e4) {
                                                            e = e4;
                                                            httpContent3 = httpContent;
                                                            LOG.warn(Log.EXCEPTION, e);
                                                            if (!httpServletResponse.isCommitted()) {
                                                            }
                                                            if (httpContent3 == null) {
                                                            }
                                                        } catch (Throwable th4) {
                                                            th = th4;
                                                            httpContent3 = httpContent;
                                                            if (httpContent3 != null) {
                                                            }
                                                            throw th;
                                                        }
                                                    }
                                                }
                                                StringBuffer requestURL = httpServletRequest.getRequestURL();
                                                synchronized (requestURL) {
                                                    int lastIndexOf = requestURL.lastIndexOf(C1047i.f649b);
                                                    if (lastIndexOf < 0) {
                                                        requestURL.append(IOUtils.DIR_SEPARATOR_UNIX);
                                                    } else {
                                                        requestURL.insert(lastIndexOf, IOUtils.DIR_SEPARATOR_UNIX);
                                                    }
                                                    String queryString2 = httpServletRequest.getQueryString();
                                                    if (!(queryString2 == null || queryString2.length() == 0)) {
                                                        requestURL.append('?');
                                                        requestURL.append(queryString2);
                                                    }
                                                    httpServletResponse.setContentLength(0);
                                                    httpServletResponse.sendRedirect(httpServletResponse.encodeRedirectURL(requestURL.toString()));
                                                }
                                                httpContent = httpContent3;
                                                if (httpContent == null) {
                                                }
                                            } else if (!endsWith || !this._contextHandler.isAliases() || addPaths.length() <= 1) {
                                                httpContent3 = httpContent3 == null ? new HttpContent.ResourceAsHttpContent(resource2, this._mimeTypes.getMimeByExtension(resource2.toString()), httpServletResponse.getBufferSize(), this._etags) : httpContent3;
                                                if (valueOf.booleanValue() || passConditionalHeaders(httpServletRequest, httpServletResponse, resource2, httpContent3)) {
                                                    if (z) {
                                                        httpServletResponse.setHeader("Content-Encoding", HttpHeaderValues.GZIP);
                                                        String mimeType = this._servletContext.getMimeType(addPaths);
                                                        if (mimeType != null) {
                                                            httpServletResponse.setContentType(mimeType);
                                                        }
                                                    }
                                                    sendData(httpServletRequest, httpServletResponse, valueOf.booleanValue(), resource2, httpContent3, enumeration);
                                                }
                                                httpContent = httpContent3;
                                                if (httpContent == null) {
                                                    httpContent.release();
                                                    return;
                                                } else if (resource2 != null) {
                                                    resource2.release();
                                                    return;
                                                } else {
                                                    return;
                                                }
                                            } else {
                                                String queryString3 = httpServletRequest.getQueryString();
                                                String substring = addPaths.substring(0, addPaths.length() - 1);
                                                if (!(queryString3 == null || queryString3.length() == 0)) {
                                                    substring = substring + "?" + queryString3;
                                                }
                                                httpServletResponse.sendRedirect(httpServletResponse.encodeRedirectURL(URIUtil.addPaths(this._servletContext.getContextPath(), substring)));
                                                httpContent = httpContent3;
                                                if (httpContent == null) {
                                                }
                                            }
                                        }
                                        if (valueOf.booleanValue()) {
                                            httpServletResponse.sendError(404);
                                            httpContent = httpContent3;
                                            if (httpContent == null) {
                                            }
                                        } else {
                                            throw new FileNotFoundException("!" + addPaths);
                                        }
                                    }
                                }
                            }
                        } catch (IllegalArgumentException e5) {
                            e = e5;
                            resource2 = resource;
                            httpContent3 = httpContent2;
                            LOG.warn(Log.EXCEPTION, e);
                            if (!httpServletResponse.isCommitted()) {
                            }
                            if (httpContent3 == null) {
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            httpContent3 = httpContent2;
                            resource2 = resource;
                            if (httpContent3 != null) {
                            }
                            throw th;
                        }
                    }
                    httpContent3 = httpContent2;
                    resource2 = resource;
                }
                if (LOG.isDebugEnabled()) {
                }
                if (resource2 != null) {
                    if (!resource2.isDirectory()) {
                    }
                }
                if (valueOf.booleanValue()) {
                }
            } catch (IllegalArgumentException e6) {
                e = e6;
                httpContent3 = httpContent3;
            } catch (Throwable th6) {
                th = th6;
            }
            z = false;
            if (!z) {
            }
        } catch (IllegalArgumentException e7) {
            e = e7;
            httpContent3 = null;
        } catch (Throwable th7) {
            th = th7;
            resource2 = null;
        }
    }

    private boolean hasDefinedRange(Enumeration<String> enumeration) {
        return enumeration != null && enumeration.hasMoreElements();
    }

    @Override // javax.servlet.http.HttpServlet
    protected void doPost(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws ServletException, IOException {
        doGet(httpServletRequest, httpServletResponse);
    }

    @Override // javax.servlet.http.HttpServlet
    protected void doTrace(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws ServletException, IOException {
        httpServletResponse.sendError(405);
    }

    @Override // javax.servlet.http.HttpServlet
    protected void doOptions(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws ServletException, IOException {
        httpServletResponse.setHeader("Allow", "GET,HEAD,POST,OPTIONS");
    }

    private String getWelcomeFile(String str) throws MalformedURLException, IOException {
        PathMap.Entry holderEntry;
        String str2 = null;
        if (this._welcomes == null) {
            return null;
        }
        int i = 0;
        while (true) {
            String[] strArr = this._welcomes;
            if (i >= strArr.length) {
                return str2;
            }
            String addPaths = URIUtil.addPaths(str, strArr[i]);
            Resource resource = getResource(addPaths);
            if (resource != null && resource.exists()) {
                return this._welcomes[i];
            }
            if ((this._welcomeServlets || this._welcomeExactServlets) && str2 == null && (holderEntry = this._servletHandler.getHolderEntry(addPaths)) != null && holderEntry.getValue() != this._defaultHolder && (this._welcomeServlets || (this._welcomeExactServlets && holderEntry.getKey().equals(addPaths)))) {
                str2 = addPaths;
            }
            i++;
        }
    }

    protected boolean passConditionalHeaders(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse, Resource resource, HttpContent httpContent) throws IOException {
        Buffer lastModified;
        boolean z;
        try {
            if (!httpServletRequest.getMethod().equals("HEAD")) {
                if (this._etags) {
                    String header = httpServletRequest.getHeader("If-Match");
                    if (header != null) {
                        if (httpContent == null || httpContent.getETag() == null) {
                            z = false;
                        } else {
                            QuotedStringTokenizer quotedStringTokenizer = new QuotedStringTokenizer(header, ", ", false, true);
                            z = false;
                            while (!z && quotedStringTokenizer.hasMoreTokens()) {
                                if (httpContent.getETag().toString().equals(quotedStringTokenizer.nextToken())) {
                                    z = true;
                                }
                            }
                        }
                        if (!z) {
                            Response response = Response.getResponse(httpServletResponse);
                            response.reset(true);
                            response.setStatus(412);
                            return false;
                        }
                    }
                    String header2 = httpServletRequest.getHeader("If-None-Match");
                    if (!(header2 == null || httpContent == null || httpContent.getETag() == null)) {
                        if (httpContent.getETag().toString().equals(httpServletRequest.getAttribute("o.e.j.s.GzipFilter.ETag"))) {
                            Response response2 = Response.getResponse(httpServletResponse);
                            response2.reset(true);
                            response2.setStatus(304);
                            response2.getHttpFields().put(HttpHeaders.ETAG_BUFFER, header2);
                            return false;
                        } else if (httpContent.getETag().toString().equals(header2)) {
                            Response response3 = Response.getResponse(httpServletResponse);
                            response3.reset(true);
                            response3.setStatus(304);
                            response3.getHttpFields().put(HttpHeaders.ETAG_BUFFER, httpContent.getETag());
                            return false;
                        } else {
                            QuotedStringTokenizer quotedStringTokenizer2 = new QuotedStringTokenizer(header2, ", ", false, true);
                            while (quotedStringTokenizer2.hasMoreTokens()) {
                                if (httpContent.getETag().toString().equals(quotedStringTokenizer2.nextToken())) {
                                    Response response4 = Response.getResponse(httpServletResponse);
                                    response4.reset(true);
                                    response4.setStatus(304);
                                    response4.getHttpFields().put(HttpHeaders.ETAG_BUFFER, httpContent.getETag());
                                    return false;
                                }
                            }
                            return true;
                        }
                    }
                }
                String header3 = httpServletRequest.getHeader("If-Modified-Since");
                if (header3 != null) {
                    Response response5 = Response.getResponse(httpServletResponse);
                    if (httpContent == null || (lastModified = httpContent.getLastModified()) == null || !header3.equals(lastModified.toString())) {
                        long dateHeader = httpServletRequest.getDateHeader("If-Modified-Since");
                        if (dateHeader != -1 && resource.lastModified() / 1000 <= dateHeader / 1000) {
                            response5.reset(true);
                            response5.setStatus(304);
                            if (this._etags) {
                                response5.getHttpFields().add(HttpHeaders.ETAG_BUFFER, httpContent.getETag());
                            }
                            response5.flushBuffer();
                            return false;
                        }
                    } else {
                        response5.reset(true);
                        response5.setStatus(304);
                        if (this._etags) {
                            response5.getHttpFields().add(HttpHeaders.ETAG_BUFFER, httpContent.getETag());
                        }
                        response5.flushBuffer();
                        return false;
                    }
                }
                long dateHeader2 = httpServletRequest.getDateHeader("If-Unmodified-Since");
                if (dateHeader2 != -1 && resource.lastModified() / 1000 > dateHeader2 / 1000) {
                    httpServletResponse.sendError(412);
                    return false;
                }
            }
            return true;
        } catch (IllegalArgumentException e) {
            if (!httpServletResponse.isCommitted()) {
                httpServletResponse.sendError(400, e.getMessage());
            }
            throw e;
        }
    }

    protected void sendDirectory(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse, Resource resource, String str) throws IOException {
        if (!this._dirAllowed) {
            httpServletResponse.sendError(403);
            return;
        }
        String addPaths = URIUtil.addPaths(httpServletRequest.getRequestURI(), "/");
        Resource resource2 = this._resourceBase;
        if (resource2 != null) {
            if (resource2 instanceof ResourceCollection) {
                resource = resource2.addPath(str);
            }
        } else if (this._contextHandler.getBaseResource() instanceof ResourceCollection) {
            resource = this._contextHandler.getBaseResource().addPath(str);
        }
        boolean z = true;
        if (str.length() <= 1) {
            z = false;
        }
        String listHTML = resource.getListHTML(addPaths, z);
        if (listHTML == null) {
            httpServletResponse.sendError(403, "No directory");
            return;
        }
        byte[] bytes = listHTML.getBytes("UTF-8");
        httpServletResponse.setContentType("text/html; charset=UTF-8");
        httpServletResponse.setContentLength(bytes.length);
        httpServletResponse.getOutputStream().write(bytes);
    }

    protected void sendData(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse, boolean z, Resource resource, HttpContent httpContent, Enumeration enumeration) throws IOException {
        boolean z2;
        long j;
        boolean z3;
        OutputStream outputStream;
        if (httpContent == null) {
            j = resource.length();
            z2 = false;
        } else {
            Connector connector = AbstractHttpConnection.getCurrentConnection().getConnector();
            z2 = (connector instanceof NIOConnector) && ((NIOConnector) connector).getUseDirectBuffers() && !(connector instanceof SslConnector);
            j = httpContent.getContentLength();
        }
        try {
            outputStream = httpServletResponse.getOutputStream();
            z3 = outputStream instanceof HttpOutput ? ((HttpOutput) outputStream).isWritten() : AbstractHttpConnection.getCurrentConnection().getGenerator().isWritten();
        } catch (IllegalStateException unused) {
            outputStream = new WriterOutputStream(httpServletResponse.getWriter());
            z3 = true;
        }
        long j2 = -1;
        if (enumeration != null && enumeration.hasMoreElements() && j >= 0) {
            List satisfiableRanges = InclusiveByteRange.satisfiableRanges(enumeration, j);
            if (satisfiableRanges == null || satisfiableRanges.size() == 0) {
                writeHeaders(httpServletResponse, httpContent, j);
                httpServletResponse.setStatus(416);
                httpServletResponse.setHeader("Content-Range", InclusiveByteRange.to416HeaderRangeString(j));
                resource.writeTo(outputStream, 0L, j);
            } else if (satisfiableRanges.size() == 1) {
                InclusiveByteRange inclusiveByteRange = (InclusiveByteRange) satisfiableRanges.get(0);
                long size = inclusiveByteRange.getSize(j);
                writeHeaders(httpServletResponse, httpContent, size);
                httpServletResponse.setStatus(206);
                httpServletResponse.setHeader("Content-Range", inclusiveByteRange.toHeaderRangeString(j));
                resource.writeTo(outputStream, inclusiveByteRange.getFirst(j), size);
            } else {
                writeHeaders(httpServletResponse, httpContent, -1L);
                String obj = httpContent.getContentType() == null ? null : httpContent.getContentType().toString();
                if (obj == null) {
                    Logger logger = LOG;
                    logger.warn("Unknown mimetype for " + httpServletRequest.getRequestURI(), new Object[0]);
                }
                MultiPartOutputStream multiPartOutputStream = new MultiPartOutputStream(outputStream);
                httpServletResponse.setStatus(206);
                String str = httpServletRequest.getHeader(HttpHeaders.REQUEST_RANGE) != null ? "multipart/x-byteranges; boundary=" : "multipart/byteranges; boundary=";
                httpServletResponse.setContentType(str + multiPartOutputStream.getBoundary());
                InputStream inputStream = resource.getInputStream();
                String[] strArr = new String[satisfiableRanges.size()];
                int i = 0;
                int i2 = 0;
                while (i < satisfiableRanges.size()) {
                    InclusiveByteRange inclusiveByteRange2 = (InclusiveByteRange) satisfiableRanges.get(i);
                    strArr[i] = inclusiveByteRange2.toHeaderRangeString(j);
                    i2 = (int) (i2 + (i > 0 ? 2 : 0) + 2 + multiPartOutputStream.getBoundary().length() + 2 + (obj == null ? 0 : 14 + obj.length()) + 2 + 13 + 2 + strArr[i].length() + 2 + 2 + (inclusiveByteRange2.getLast(j) - inclusiveByteRange2.getFirst(j)) + 1);
                    i++;
                }
                httpServletResponse.setContentLength(i2 + multiPartOutputStream.getBoundary().length() + 4 + 2 + 2);
                long j3 = 0;
                for (int i3 = 0; i3 < satisfiableRanges.size(); i3++) {
                    InclusiveByteRange inclusiveByteRange3 = (InclusiveByteRange) satisfiableRanges.get(i3);
                    multiPartOutputStream.startPart(obj, new String[]{"Content-Range: " + strArr[i3]});
                    long first = inclusiveByteRange3.getFirst(j);
                    long size2 = inclusiveByteRange3.getSize(j);
                    if (inputStream != null) {
                        if (first < j3) {
                            inputStream.close();
                            inputStream = resource.getInputStream();
                            j3 = 0;
                        }
                        if (j3 < first) {
                            inputStream.skip(first - j3);
                            j3 = first;
                        }
                        C9742IO.copy(inputStream, multiPartOutputStream, size2);
                        j3 += size2;
                    } else {
                        resource.writeTo(multiPartOutputStream, first, size2);
                    }
                }
                if (inputStream != null) {
                    inputStream.close();
                }
                multiPartOutputStream.close();
            }
        } else if (z) {
            resource.writeTo(outputStream, 0L, j);
        } else if (httpContent == null || z3 || !(outputStream instanceof HttpOutput)) {
            if (!z3) {
                j2 = j;
            }
            writeHeaders(httpServletResponse, httpContent, j2);
            Buffer indirectBuffer = httpContent == null ? null : httpContent.getIndirectBuffer();
            if (indirectBuffer != null) {
                indirectBuffer.writeTo(outputStream);
            } else {
                resource.writeTo(outputStream, 0L, j);
            }
        } else if (httpServletResponse instanceof Response) {
            writeOptionHeaders(((Response) httpServletResponse).getHttpFields());
            ((AbstractHttpConnection.Output) outputStream).sendContent(httpContent);
        } else {
            Buffer directBuffer = z2 ? httpContent.getDirectBuffer() : httpContent.getIndirectBuffer();
            if (directBuffer != null) {
                writeHeaders(httpServletResponse, httpContent, j);
                ((AbstractHttpConnection.Output) outputStream).sendContent(directBuffer);
                return;
            }
            writeHeaders(httpServletResponse, httpContent, j);
            resource.writeTo(outputStream, 0L, j);
        }
    }

    protected void writeHeaders(HttpServletResponse httpServletResponse, HttpContent httpContent, long j) throws IOException {
        if (httpContent.getContentType() != null && httpServletResponse.getContentType() == null) {
            httpServletResponse.setContentType(httpContent.getContentType().toString());
        }
        if (httpServletResponse instanceof Response) {
            Response response = (Response) httpServletResponse;
            HttpFields httpFields = response.getHttpFields();
            if (httpContent.getLastModified() != null) {
                httpFields.put(HttpHeaders.LAST_MODIFIED_BUFFER, httpContent.getLastModified());
            } else if (httpContent.getResource() != null) {
                long lastModified = httpContent.getResource().lastModified();
                if (lastModified != -1) {
                    httpFields.putDateField(HttpHeaders.LAST_MODIFIED_BUFFER, lastModified);
                }
            }
            if (j != -1) {
                response.setLongContentLength(j);
            }
            writeOptionHeaders(httpFields);
            if (this._etags) {
                httpFields.put(HttpHeaders.ETAG_BUFFER, httpContent.getETag());
                return;
            }
            return;
        }
        long lastModified2 = httpContent.getResource().lastModified();
        if (lastModified2 >= 0) {
            httpServletResponse.setDateHeader("Last-Modified", lastModified2);
        }
        if (j != -1) {
            if (j < 2147483647L) {
                httpServletResponse.setContentLength((int) j);
            } else {
                httpServletResponse.setHeader("Content-Length", Long.toString(j));
            }
        }
        writeOptionHeaders(httpServletResponse);
        if (this._etags) {
            httpServletResponse.setHeader("ETag", httpContent.getETag().toString());
        }
    }

    protected void writeOptionHeaders(HttpFields httpFields) throws IOException {
        if (this._acceptRanges) {
            httpFields.put(HttpHeaders.ACCEPT_RANGES_BUFFER, HttpHeaderValues.BYTES_BUFFER);
        }
        ByteArrayBuffer byteArrayBuffer = this._cacheControl;
        if (byteArrayBuffer != null) {
            httpFields.put(HttpHeaders.CACHE_CONTROL_BUFFER, byteArrayBuffer);
        }
    }

    protected void writeOptionHeaders(HttpServletResponse httpServletResponse) throws IOException {
        if (this._acceptRanges) {
            httpServletResponse.setHeader("Accept-Ranges", HttpHeaderValues.BYTES);
        }
        ByteArrayBuffer byteArrayBuffer = this._cacheControl;
        if (byteArrayBuffer != null) {
            httpServletResponse.setHeader("Cache-Control", byteArrayBuffer.toString());
        }
    }

    @Override // javax.servlet.GenericServlet, javax.servlet.Servlet
    public void destroy() {
        ResourceCache resourceCache = this._cache;
        if (resourceCache != null) {
            resourceCache.flushCache();
        }
        super.destroy();
    }
}
