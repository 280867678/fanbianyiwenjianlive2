package org.eclipse.jetty.servlet;

import androidx.exifinterface.media.ExifInterface;
import com.alipay.sdk.util.i;
import com.seven.movie.common.utils.IOUtils;
import com.slzhibo.library.utils.ConstantUtils;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.MalformedURLException;
import java.util.Enumeration;
import java.util.Map.Entry;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.UnavailableException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.eclipse.jetty.http.HttpContent;
import org.eclipse.jetty.http.HttpContent.ResourceAsHttpContent;
import org.eclipse.jetty.http.HttpFields;
import org.eclipse.jetty.http.HttpHeaderValues;
import org.eclipse.jetty.http.HttpHeaders;
import org.eclipse.jetty.http.MimeTypes;
import org.eclipse.jetty.io.AbstractBuffer;
import org.eclipse.jetty.io.Buffer;
import org.eclipse.jetty.io.ByteArrayBuffer;
import org.eclipse.jetty.server.ResourceCache;
import org.eclipse.jetty.server.Response;
import org.eclipse.jetty.server.handler.ContextHandler;
import org.eclipse.jetty.server.handler.ContextHandler.Context;
import org.eclipse.jetty.util.QuotedStringTokenizer;
import org.eclipse.jetty.util.URIUtil;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;
import org.eclipse.jetty.util.resource.FileResource;
import org.eclipse.jetty.util.resource.Resource;
import org.eclipse.jetty.util.resource.ResourceCollection;
import org.eclipse.jetty.util.resource.ResourceFactory;

public class DefaultServlet extends HttpServlet implements ResourceFactory {
    private static final Logger LOG = Log.getLogger(DefaultServlet.class);
    private static final long serialVersionUID = 4930458713846881193L;
    private boolean _acceptRanges = true;
    private ResourceCache _cache;
    private ByteArrayBuffer _cacheControl;
    private ContextHandler _contextHandler;
    private ServletHolder _defaultHolder;
    private boolean _dirAllowed = true;
    private boolean _etags = false;
    private boolean _gzip = true;
    private MimeTypes _mimeTypes;
    private boolean _pathInfoOnly = false;
    private boolean _redirectWelcome = false;
    private String _relativeResourceBase;
    private Resource _resourceBase;
    private ServletContext _servletContext;
    private ServletHandler _servletHandler;
    private Resource _stylesheet;
    private boolean _useFileMappedBuffer = false;
    private boolean _welcomeExactServlets = false;
    private boolean _welcomeServlets = false;
    private String[] _welcomes;

    public void init() throws UnavailableException {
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
        String str = "welcomeServlets";
        if ("exact".equals(getInitParameter(str))) {
            this._welcomeExactServlets = true;
            this._welcomeServlets = false;
        } else {
            this._welcomeServlets = getInitBoolean(str, this._welcomeServlets);
        }
        str = "aliases";
        if (getInitParameter(str) != null) {
            this._contextHandler.setAliases(getInitBoolean(str, false));
        }
        boolean isAliases = this._contextHandler.isAliases();
        if (!isAliases) {
            if (!FileResource.getCheckAliases()) {
                throw new IllegalStateException("Alias checking disabled");
            }
        }
        if (isAliases) {
            this._servletContext.log("Aliases are enabled! Security constraints may be bypassed!!!");
        }
        this._useFileMappedBuffer = getInitBoolean("useFileMappedBuffer", this._useFileMappedBuffer);
        this._relativeResourceBase = getInitParameter("relativeResourceBase");
        str = getInitParameter("resourceBase");
        String str2 = Log.EXCEPTION;
        if (str != null) {
            if (this._relativeResourceBase == null) {
                try {
                    this._resourceBase = this._contextHandler.newResource(str);
                } catch (Throwable e) {
                    LOG.warn(str2, e);
                    throw new UnavailableException(e.toString());
                }
            }
            throw new UnavailableException("resourceBase & relativeResourceBase");
        }
        str = getInitParameter("stylesheet");
        if (str != null) {
            try {
                this._stylesheet = Resource.newResource(str);
                if (!this._stylesheet.exists()) {
                    Logger logger = LOG;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("!");
                    stringBuilder.append(str);
                    logger.warn(stringBuilder.toString(), new Object[0]);
                    this._stylesheet = null;
                }
            } catch (Throwable e2) {
                LOG.warn(e2.toString(), new Object[0]);
                LOG.debug(e2);
            }
        }
        if (this._stylesheet == null) {
            this._stylesheet = Resource.newResource(getClass().getResource("/jetty-dir.css"));
        }
        str = getInitParameter("cacheControl");
        if (str != null) {
            this._cacheControl = new ByteArrayBuffer(str);
        }
        str = getInitParameter("resourceCache");
        int initInt = getInitInt("maxCacheSize", -2);
        int initInt2 = getInitInt("maxCachedFileSize", -2);
        int initInt3 = getInitInt("maxCachedFiles", -2);
        if (str != null) {
            if (!(initInt == -1 && initInt2 == -2 && initInt3 == -2)) {
                LOG.debug("ignoring resource cache configuration, using resourceCache attribute", new Object[0]);
            }
            if (this._relativeResourceBase == null && this._resourceBase == null) {
                this._cache = (ResourceCache) this._servletContext.getAttribute(str);
                LOG.debug("Cache {}={}", new Object[]{str, this._cache});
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
                Logger logger2 = LOG;
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("resource base = ");
                stringBuilder2.append(this._resourceBase);
                logger2.debug(stringBuilder2.toString(), new Object[0]);
            }
        } catch (Throwable e22) {
            LOG.warn(str2, e22);
            throw new UnavailableException(e22.toString());
        }
    }

    protected ContextHandler initContextHandler(ServletContext servletContext) {
        if (ContextHandler.getCurrentContext() != null) {
            return ContextHandler.getCurrentContext().getContextHandler();
        }
        if (servletContext instanceof Context) {
            return ((Context) servletContext).getContextHandler();
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("The servletContext ");
        stringBuilder.append(servletContext);
        stringBuilder.append(ConstantUtils.PLACEHOLDER_STR_ONE);
        stringBuilder.append(servletContext.getClass().getName());
        stringBuilder.append(" is not ");
        stringBuilder.append(Context.class.getName());
        throw new IllegalArgumentException(stringBuilder.toString());
    }

    public String getInitParameter(String str) {
        ServletContext servletContext = getServletContext();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("org.eclipse.jetty.servlet.Default.");
        stringBuilder.append(str);
        String initParameter = servletContext.getInitParameter(stringBuilder.toString());
        return initParameter == null ? super.getInitParameter(str) : initParameter;
    }

    private boolean getInitBoolean(String str, boolean z) {
        str = getInitParameter(str);
        if (str != null) {
            if (str.length() != 0) {
                if (!(str.startsWith("t") || str.startsWith(ExifInterface.GPS_DIRECTION_TRUE) || str.startsWith("y") || str.startsWith("Y"))) {
                    if (str.startsWith("1") == null) {
                        str = null;
                        return str;
                    }
                }
                str = true;
                return str;
            }
        }
        return z;
    }

    private int getInitInt(String str, int i) {
        String initParameter = getInitParameter(str);
        if (initParameter == null) {
            initParameter = getInitParameter(str);
        }
        return (initParameter == null || initParameter.length() <= null) ? i : Integer.parseInt(initParameter);
    }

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
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Resource ");
                stringBuilder.append(str);
                stringBuilder.append("=");
                stringBuilder.append(resource);
                logger.debug(stringBuilder.toString(), new Object[0]);
            }
        } catch (Throwable e) {
            LOG.ignore(e);
        }
        return ((resource == null || !resource.exists()) && str.endsWith("/jetty-dir.css") != null) ? this._stylesheet : resource;
    }

    protected void doGet(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws ServletException, IOException {
        String servletPath;
        String pathInfo;
        Enumeration headers;
        boolean endsWith;
        Resource resource;
        Throwable e;
        Resource resource2;
        Object obj;
        Logger logger;
        StringBuilder stringBuilder;
        HttpContent httpContent;
        DefaultServlet defaultServlet = this;
        HttpServletRequest httpServletRequest2 = httpServletRequest;
        HttpServletResponse httpServletResponse2 = httpServletResponse;
        Boolean valueOf = Boolean.valueOf(httpServletRequest2.getAttribute(RequestDispatcher.INCLUDE_REQUEST_URI) != null);
        HttpContent httpContent2 = null;
        HttpContent httpContent3;
        String queryString;
        StringBuilder stringBuilder2;
        RequestDispatcher requestDispatcher;
        StringBuffer requestURL;
        int lastIndexOf;
        String mimeType;
        if (valueOf == null || !valueOf.booleanValue()) {
            valueOf = Boolean.FALSE;
            servletPath = defaultServlet._pathInfoOnly ? "/" : httpServletRequest.getServletPath();
            pathInfo = httpServletRequest.getPathInfo();
            headers = httpServletRequest2.getHeaders("Range");
            if (!hasDefinedRange(headers)) {
            }
            servletPath = URIUtil.addPaths(servletPath, pathInfo);
            if (pathInfo == null) {
                pathInfo = httpServletRequest.getServletPath();
            }
            endsWith = pathInfo.endsWith("/");
            if (valueOf.booleanValue() && defaultServlet._gzip && headers == null && !endsWith) {
                Resource resource3;
                HttpContent httpContent4;
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append(servletPath);
                stringBuilder3.append(".gz");
                String stringBuilder4 = stringBuilder3.toString();
                if (defaultServlet._cache == null) {
                    resource3 = getResource(stringBuilder4);
                    httpContent4 = null;
                } else {
                    HttpContent lookup = defaultServlet._cache.lookup(stringBuilder4);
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
                                    httpServletResponse2.sendError(500, e.getMessage());
                                }
                                if (httpContent3 != null) {
                                    httpContent3.release();
                                } else if (resource2 != null) {
                                    resource2.release();
                                }
                            } catch (Throwable th) {
                                e = th;
                                resource = resource2;
                                httpContent2 = httpContent3;
                                if (httpContent2 == null) {
                                    httpContent2.release();
                                } else if (resource != null) {
                                    resource.release();
                                }
                                throw e;
                            }
                        } catch (Throwable th2) {
                            e = th2;
                            resource = null;
                            httpContent2 = lookup;
                            if (httpContent2 == null) {
                                httpContent2.release();
                            } else if (resource != null) {
                                resource.release();
                            }
                            throw e;
                        }
                    }
                    Resource resource4 = resource;
                    httpContent4 = lookup;
                    resource3 = resource4;
                }
                if (resource3 != null) {
                    try {
                        if (resource3.exists() && !resource3.isDirectory()) {
                            httpServletResponse2.addHeader(HttpHeaders.VARY, HttpHeaders.ACCEPT_ENCODING);
                            String header = httpServletRequest2.getHeader(HttpHeaders.ACCEPT_ENCODING);
                            if (header != null && header.indexOf(HttpHeaderValues.GZIP) >= 0) {
                                httpContent3 = httpContent4;
                                resource = resource3;
                                obj = 1;
                                if (obj == null) {
                                    try {
                                        if (defaultServlet._cache == null) {
                                            resource2 = getResource(servletPath);
                                        } else {
                                            httpContent3 = defaultServlet._cache.lookup(servletPath);
                                            if (httpContent3 == null) {
                                                resource2 = httpContent3.getResource();
                                            }
                                        }
                                        resource = resource2;
                                    } catch (IllegalArgumentException e3) {
                                        e = e3;
                                        resource2 = resource;
                                        LOG.warn(Log.EXCEPTION, e);
                                        if (httpServletResponse.isCommitted()) {
                                            httpServletResponse2.sendError(500, e.getMessage());
                                        }
                                        if (httpContent3 != null) {
                                            httpContent3.release();
                                        } else if (resource2 != null) {
                                            resource2.release();
                                        }
                                    } catch (Throwable th3) {
                                        e = th3;
                                        httpContent2 = httpContent3;
                                        if (httpContent2 == null) {
                                            httpContent2.release();
                                        } else if (resource != null) {
                                            resource.release();
                                        }
                                        throw e;
                                    }
                                }
                                httpContent2 = httpContent3;
                                if (LOG.isDebugEnabled()) {
                                    logger = LOG;
                                    stringBuilder = new StringBuilder();
                                    stringBuilder.append("uri=");
                                    stringBuilder.append(httpServletRequest.getRequestURI());
                                    stringBuilder.append(" resource=");
                                    stringBuilder.append(resource);
                                    stringBuilder.append(httpContent2 != null ? " content" : "");
                                    logger.debug(stringBuilder.toString(), new Object[0]);
                                }
                                if (resource != null) {
                                    if (!resource.exists()) {
                                        if (resource.isDirectory()) {
                                            if (endsWith) {
                                                if (servletPath.length() == 1 || httpServletRequest2.getAttribute("org.eclipse.jetty.server.nullPathInfo") == null) {
                                                    pathInfo = getWelcomeFile(servletPath);
                                                    if (pathInfo != null) {
                                                        LOG.debug("welcome={}", new Object[]{pathInfo});
                                                        if (defaultServlet._redirectWelcome) {
                                                            httpServletResponse2.setContentLength(0);
                                                            queryString = httpServletRequest.getQueryString();
                                                            if (queryString != null || queryString.length() == 0) {
                                                                httpServletResponse2.sendRedirect(httpServletResponse2.encodeRedirectURL(URIUtil.addPaths(defaultServlet._servletContext.getContextPath(), pathInfo)));
                                                            } else {
                                                                stringBuilder2 = new StringBuilder();
                                                                stringBuilder2.append(URIUtil.addPaths(defaultServlet._servletContext.getContextPath(), pathInfo));
                                                                stringBuilder2.append("?");
                                                                stringBuilder2.append(queryString);
                                                                httpServletResponse2.sendRedirect(httpServletResponse2.encodeRedirectURL(stringBuilder2.toString()));
                                                            }
                                                        } else {
                                                            requestDispatcher = httpServletRequest2.getRequestDispatcher(pathInfo);
                                                            if (requestDispatcher != null) {
                                                                if (valueOf.booleanValue()) {
                                                                    requestDispatcher.include(httpServletRequest2, httpServletResponse2);
                                                                } else {
                                                                    httpServletRequest2.setAttribute("org.eclipse.jetty.server.welcome", pathInfo);
                                                                    requestDispatcher.forward(httpServletRequest2, httpServletResponse2);
                                                                }
                                                            }
                                                        }
                                                        httpContent = httpContent2;
                                                        if (httpContent == null) {
                                                            httpContent.release();
                                                            return;
                                                        } else if (resource == null) {
                                                            resource.release();
                                                            return;
                                                        } else {
                                                            return;
                                                        }
                                                    }
                                                    httpContent = new ResourceAsHttpContent(resource, defaultServlet._mimeTypes.getMimeByExtension(resource.toString()), defaultServlet._etags);
                                                    try {
                                                        if (valueOf.booleanValue() || passConditionalHeaders(httpServletRequest2, httpServletResponse2, resource, httpContent)) {
                                                            sendDirectory(httpServletRequest2, httpServletResponse2, resource, servletPath);
                                                        }
                                                        if (httpContent == null) {
                                                            httpContent.release();
                                                            return;
                                                        } else if (resource == null) {
                                                            resource.release();
                                                            return;
                                                        } else {
                                                            return;
                                                        }
                                                    } catch (IllegalArgumentException e4) {
                                                        e = e4;
                                                        httpContent3 = httpContent;
                                                        resource2 = resource;
                                                        LOG.warn(Log.EXCEPTION, e);
                                                        if (httpServletResponse.isCommitted()) {
                                                            httpServletResponse2.sendError(500, e.getMessage());
                                                        }
                                                        if (httpContent3 != null) {
                                                            httpContent3.release();
                                                        } else if (resource2 != null) {
                                                            resource2.release();
                                                        }
                                                    } catch (Throwable th4) {
                                                        e = th4;
                                                        httpContent2 = httpContent;
                                                        if (httpContent2 == null) {
                                                            httpContent2.release();
                                                        } else if (resource != null) {
                                                            resource.release();
                                                        }
                                                        throw e;
                                                    }
                                                }
                                            }
                                            requestURL = httpServletRequest.getRequestURL();
                                            synchronized (requestURL) {
                                                lastIndexOf = requestURL.lastIndexOf(i.b);
                                                if (lastIndexOf < 0) {
                                                    requestURL.append(IOUtils.DIR_SEPARATOR_UNIX);
                                                } else {
                                                    requestURL.insert(lastIndexOf, IOUtils.DIR_SEPARATOR_UNIX);
                                                }
                                                queryString = httpServletRequest.getQueryString();
                                                if (!(queryString == null || queryString.length() == 0)) {
                                                    requestURL.append('?');
                                                    requestURL.append(queryString);
                                                }
                                                httpServletResponse2.setContentLength(0);
                                                httpServletResponse2.sendRedirect(httpServletResponse2.encodeRedirectURL(requestURL.toString()));
                                            }
                                            httpContent = httpContent2;
                                            if (httpContent == null) {
                                                httpContent.release();
                                                return;
                                            } else if (resource == null) {
                                                resource.release();
                                                return;
                                            } else {
                                                return;
                                            }
                                        } else if (endsWith || !defaultServlet._contextHandler.isAliases() || servletPath.length() <= 1) {
                                            httpContent3 = httpContent2 == null ? new ResourceAsHttpContent(resource, defaultServlet._mimeTypes.getMimeByExtension(resource.toString()), httpServletResponse.getBufferSize(), defaultServlet._etags) : httpContent2;
                                            if (valueOf.booleanValue() || passConditionalHeaders(httpServletRequest2, httpServletResponse2, resource, httpContent3)) {
                                                if (obj != null) {
                                                    httpServletResponse2.setHeader("Content-Encoding", HttpHeaderValues.GZIP);
                                                    mimeType = defaultServlet._servletContext.getMimeType(servletPath);
                                                    if (mimeType != null) {
                                                        httpServletResponse2.setContentType(mimeType);
                                                    }
                                                }
                                                sendData(httpServletRequest, httpServletResponse, valueOf.booleanValue(), resource, httpContent3, headers);
                                            }
                                            httpContent = httpContent3;
                                            if (httpContent == null) {
                                                httpContent.release();
                                                return;
                                            } else if (resource == null) {
                                                resource.release();
                                                return;
                                            } else {
                                                return;
                                            }
                                        } else {
                                            queryString = httpServletRequest.getQueryString();
                                            String substring = servletPath.substring(0, servletPath.length() - 1);
                                            if (!(queryString == null || queryString.length() == 0)) {
                                                StringBuilder stringBuilder5 = new StringBuilder();
                                                stringBuilder5.append(substring);
                                                stringBuilder5.append("?");
                                                stringBuilder5.append(queryString);
                                                substring = stringBuilder5.toString();
                                            }
                                            httpServletResponse2.sendRedirect(httpServletResponse2.encodeRedirectURL(URIUtil.addPaths(defaultServlet._servletContext.getContextPath(), substring)));
                                            httpContent = httpContent2;
                                            if (httpContent == null) {
                                                httpContent.release();
                                                return;
                                            } else if (resource == null) {
                                                resource.release();
                                                return;
                                            } else {
                                                return;
                                            }
                                        }
                                    }
                                }
                                if (valueOf.booleanValue()) {
                                    stringBuilder2 = new StringBuilder();
                                    stringBuilder2.append("!");
                                    stringBuilder2.append(servletPath);
                                    throw new FileNotFoundException(stringBuilder2.toString());
                                }
                                httpServletResponse2.sendError(404);
                                httpContent = httpContent2;
                                if (httpContent == null) {
                                    httpContent.release();
                                    return;
                                } else if (resource == null) {
                                    resource.release();
                                    return;
                                } else {
                                    return;
                                }
                            }
                        }
                    } catch (IllegalArgumentException e5) {
                        e = e5;
                        resource2 = resource3;
                        httpContent3 = httpContent4;
                        LOG.warn(Log.EXCEPTION, e);
                        if (httpServletResponse.isCommitted()) {
                            httpServletResponse2.sendError(500, e.getMessage());
                        }
                        if (httpContent3 != null) {
                            httpContent3.release();
                        } else if (resource2 != null) {
                            resource2.release();
                        }
                    } catch (Throwable th5) {
                        e = th5;
                        httpContent2 = httpContent4;
                        resource = resource3;
                        if (httpContent2 == null) {
                            httpContent2.release();
                        } else if (resource != null) {
                            resource.release();
                        }
                        throw e;
                    }
                }
                httpContent3 = httpContent4;
                resource = resource3;
            } else {
                resource = null;
                httpContent3 = resource;
            }
            obj = null;
            if (obj == null) {
                if (defaultServlet._cache == null) {
                    httpContent3 = defaultServlet._cache.lookup(servletPath);
                    if (httpContent3 == null) {
                        resource2 = httpContent3.getResource();
                    }
                } else {
                    resource2 = getResource(servletPath);
                }
                resource = resource2;
            }
            httpContent2 = httpContent3;
            if (LOG.isDebugEnabled()) {
                logger = LOG;
                stringBuilder = new StringBuilder();
                stringBuilder.append("uri=");
                stringBuilder.append(httpServletRequest.getRequestURI());
                stringBuilder.append(" resource=");
                stringBuilder.append(resource);
                if (httpContent2 != null) {
                }
                stringBuilder.append(httpContent2 != null ? " content" : "");
                logger.debug(stringBuilder.toString(), new Object[0]);
            }
            if (resource != null) {
                if (!resource.exists()) {
                    if (resource.isDirectory()) {
                        if (endsWith) {
                            if (servletPath.length() == 1) {
                            }
                            pathInfo = getWelcomeFile(servletPath);
                            if (pathInfo != null) {
                                httpContent = new ResourceAsHttpContent(resource, defaultServlet._mimeTypes.getMimeByExtension(resource.toString()), defaultServlet._etags);
                                sendDirectory(httpServletRequest2, httpServletResponse2, resource, servletPath);
                                if (httpContent == null) {
                                    httpContent.release();
                                    return;
                                } else if (resource == null) {
                                    resource.release();
                                    return;
                                } else {
                                    return;
                                }
                            }
                            LOG.debug("welcome={}", new Object[]{pathInfo});
                            if (defaultServlet._redirectWelcome) {
                                requestDispatcher = httpServletRequest2.getRequestDispatcher(pathInfo);
                                if (requestDispatcher != null) {
                                    if (valueOf.booleanValue()) {
                                        httpServletRequest2.setAttribute("org.eclipse.jetty.server.welcome", pathInfo);
                                        requestDispatcher.forward(httpServletRequest2, httpServletResponse2);
                                    } else {
                                        requestDispatcher.include(httpServletRequest2, httpServletResponse2);
                                    }
                                }
                            } else {
                                httpServletResponse2.setContentLength(0);
                                queryString = httpServletRequest.getQueryString();
                                if (queryString != null) {
                                }
                                httpServletResponse2.sendRedirect(httpServletResponse2.encodeRedirectURL(URIUtil.addPaths(defaultServlet._servletContext.getContextPath(), pathInfo)));
                            }
                            httpContent = httpContent2;
                            if (httpContent == null) {
                                httpContent.release();
                                return;
                            } else if (resource == null) {
                                resource.release();
                                return;
                            } else {
                                return;
                            }
                        }
                        requestURL = httpServletRequest.getRequestURL();
                        synchronized (requestURL) {
                            lastIndexOf = requestURL.lastIndexOf(i.b);
                            if (lastIndexOf < 0) {
                                requestURL.insert(lastIndexOf, IOUtils.DIR_SEPARATOR_UNIX);
                            } else {
                                requestURL.append(IOUtils.DIR_SEPARATOR_UNIX);
                            }
                            queryString = httpServletRequest.getQueryString();
                            requestURL.append('?');
                            requestURL.append(queryString);
                            httpServletResponse2.setContentLength(0);
                            httpServletResponse2.sendRedirect(httpServletResponse2.encodeRedirectURL(requestURL.toString()));
                        }
                        httpContent = httpContent2;
                        if (httpContent == null) {
                            httpContent.release();
                            return;
                        } else if (resource == null) {
                            resource.release();
                            return;
                        } else {
                            return;
                        }
                    }
                    if (endsWith) {
                    }
                    if (httpContent2 == null) {
                    }
                    if (obj != null) {
                        httpServletResponse2.setHeader("Content-Encoding", HttpHeaderValues.GZIP);
                        mimeType = defaultServlet._servletContext.getMimeType(servletPath);
                        if (mimeType != null) {
                            httpServletResponse2.setContentType(mimeType);
                        }
                    }
                    sendData(httpServletRequest, httpServletResponse, valueOf.booleanValue(), resource, httpContent3, headers);
                    httpContent = httpContent3;
                    if (httpContent == null) {
                        httpContent.release();
                        return;
                    } else if (resource == null) {
                        resource.release();
                        return;
                    } else {
                        return;
                    }
                }
            }
            if (valueOf.booleanValue()) {
                stringBuilder2 = new StringBuilder();
                stringBuilder2.append("!");
                stringBuilder2.append(servletPath);
                throw new FileNotFoundException(stringBuilder2.toString());
            }
            httpServletResponse2.sendError(404);
            httpContent = httpContent2;
            if (httpContent == null) {
                httpContent.release();
                return;
            } else if (resource == null) {
                resource.release();
                return;
            } else {
                return;
            }
        }
        servletPath = (String) httpServletRequest2.getAttribute(RequestDispatcher.INCLUDE_SERVLET_PATH);
        pathInfo = (String) httpServletRequest2.getAttribute(RequestDispatcher.INCLUDE_PATH_INFO);
        if (servletPath == null) {
            servletPath = httpServletRequest.getServletPath();
            pathInfo = httpServletRequest.getPathInfo();
        }
        headers = null;
        servletPath = URIUtil.addPaths(servletPath, pathInfo);
        if (pathInfo == null) {
            pathInfo = httpServletRequest.getServletPath();
        }
        endsWith = pathInfo.endsWith("/");
        try {
            if (valueOf.booleanValue()) {
            }
            resource = null;
            httpContent3 = resource;
            obj = null;
            if (obj == null) {
                if (defaultServlet._cache == null) {
                    resource2 = getResource(servletPath);
                } else {
                    httpContent3 = defaultServlet._cache.lookup(servletPath);
                    if (httpContent3 == null) {
                        resource2 = httpContent3.getResource();
                    }
                }
                resource = resource2;
            }
            httpContent2 = httpContent3;
            try {
                if (LOG.isDebugEnabled()) {
                    logger = LOG;
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("uri=");
                    stringBuilder.append(httpServletRequest.getRequestURI());
                    stringBuilder.append(" resource=");
                    stringBuilder.append(resource);
                    if (httpContent2 != null) {
                    }
                    stringBuilder.append(httpContent2 != null ? " content" : "");
                    logger.debug(stringBuilder.toString(), new Object[0]);
                }
                if (resource != null) {
                    if (!resource.exists()) {
                        if (resource.isDirectory()) {
                            if (endsWith) {
                            }
                            if (httpContent2 == null) {
                            }
                            if (obj != null) {
                                httpServletResponse2.setHeader("Content-Encoding", HttpHeaderValues.GZIP);
                                mimeType = defaultServlet._servletContext.getMimeType(servletPath);
                                if (mimeType != null) {
                                    httpServletResponse2.setContentType(mimeType);
                                }
                            }
                            sendData(httpServletRequest, httpServletResponse, valueOf.booleanValue(), resource, httpContent3, headers);
                            httpContent = httpContent3;
                            if (httpContent == null) {
                                httpContent.release();
                                return;
                            } else if (resource == null) {
                                resource.release();
                                return;
                            } else {
                                return;
                            }
                        }
                        if (endsWith) {
                            if (servletPath.length() == 1) {
                            }
                            pathInfo = getWelcomeFile(servletPath);
                            if (pathInfo != null) {
                                LOG.debug("welcome={}", new Object[]{pathInfo});
                                if (defaultServlet._redirectWelcome) {
                                    httpServletResponse2.setContentLength(0);
                                    queryString = httpServletRequest.getQueryString();
                                    if (queryString != null) {
                                    }
                                    httpServletResponse2.sendRedirect(httpServletResponse2.encodeRedirectURL(URIUtil.addPaths(defaultServlet._servletContext.getContextPath(), pathInfo)));
                                } else {
                                    requestDispatcher = httpServletRequest2.getRequestDispatcher(pathInfo);
                                    if (requestDispatcher != null) {
                                        if (valueOf.booleanValue()) {
                                            requestDispatcher.include(httpServletRequest2, httpServletResponse2);
                                        } else {
                                            httpServletRequest2.setAttribute("org.eclipse.jetty.server.welcome", pathInfo);
                                            requestDispatcher.forward(httpServletRequest2, httpServletResponse2);
                                        }
                                    }
                                }
                                httpContent = httpContent2;
                                if (httpContent == null) {
                                    httpContent.release();
                                    return;
                                } else if (resource == null) {
                                    resource.release();
                                    return;
                                } else {
                                    return;
                                }
                            }
                            httpContent = new ResourceAsHttpContent(resource, defaultServlet._mimeTypes.getMimeByExtension(resource.toString()), defaultServlet._etags);
                            sendDirectory(httpServletRequest2, httpServletResponse2, resource, servletPath);
                            if (httpContent == null) {
                                httpContent.release();
                                return;
                            } else if (resource == null) {
                                resource.release();
                                return;
                            } else {
                                return;
                            }
                        }
                        requestURL = httpServletRequest.getRequestURL();
                        synchronized (requestURL) {
                            lastIndexOf = requestURL.lastIndexOf(i.b);
                            if (lastIndexOf < 0) {
                                requestURL.append(IOUtils.DIR_SEPARATOR_UNIX);
                            } else {
                                requestURL.insert(lastIndexOf, IOUtils.DIR_SEPARATOR_UNIX);
                            }
                            queryString = httpServletRequest.getQueryString();
                            requestURL.append('?');
                            requestURL.append(queryString);
                            httpServletResponse2.setContentLength(0);
                            httpServletResponse2.sendRedirect(httpServletResponse2.encodeRedirectURL(requestURL.toString()));
                        }
                        httpContent = httpContent2;
                        if (httpContent == null) {
                            httpContent.release();
                            return;
                        } else if (resource == null) {
                            resource.release();
                            return;
                        } else {
                            return;
                        }
                    }
                }
                if (valueOf.booleanValue()) {
                    httpServletResponse2.sendError(404);
                    httpContent = httpContent2;
                    if (httpContent == null) {
                        httpContent.release();
                        return;
                    } else if (resource == null) {
                        resource.release();
                        return;
                    } else {
                        return;
                    }
                }
                stringBuilder2 = new StringBuilder();
                stringBuilder2.append("!");
                stringBuilder2.append(servletPath);
                throw new FileNotFoundException(stringBuilder2.toString());
            } catch (IllegalArgumentException e6) {
                e = e6;
                httpContent3 = httpContent2;
                resource2 = resource;
                LOG.warn(Log.EXCEPTION, e);
                if (httpServletResponse.isCommitted()) {
                    httpServletResponse2.sendError(500, e.getMessage());
                }
                if (httpContent3 != null) {
                    httpContent3.release();
                } else if (resource2 != null) {
                    resource2.release();
                }
            } catch (Throwable th6) {
                e = th6;
                if (httpContent2 == null) {
                    httpContent2.release();
                } else if (resource != null) {
                    resource.release();
                }
                throw e;
            }
        } catch (IllegalArgumentException e7) {
            e = e7;
            httpContent3 = null;
            LOG.warn(Log.EXCEPTION, e);
            if (httpServletResponse.isCommitted()) {
                httpServletResponse2.sendError(500, e.getMessage());
            }
            if (httpContent3 != null) {
                httpContent3.release();
            } else if (resource2 != null) {
                resource2.release();
            }
        } catch (Throwable th7) {
            e = th7;
            resource = null;
            if (httpContent2 == null) {
                httpContent2.release();
            } else if (resource != null) {
                resource.release();
            }
            throw e;
        }
    }

    private boolean hasDefinedRange(Enumeration<String> enumeration) {
        return (enumeration == null || enumeration.hasMoreElements() == null) ? null : true;
    }

    protected void doPost(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws ServletException, IOException {
        doGet(httpServletRequest, httpServletResponse);
    }

    protected void doTrace(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws ServletException, IOException {
        httpServletResponse.sendError(405);
    }

    protected void doOptions(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws ServletException, IOException {
        httpServletResponse.setHeader("Allow", "GET,HEAD,POST,OPTIONS");
    }

    private String getWelcomeFile(String str) throws MalformedURLException, IOException {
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
            if ((this._welcomeServlets || this._welcomeExactServlets) && str2 == null) {
                Entry holderEntry = this._servletHandler.getHolderEntry(addPaths);
                if (!(holderEntry == null || holderEntry.getValue() == this._defaultHolder || (!this._welcomeServlets && (!this._welcomeExactServlets || !holderEntry.getKey().equals(addPaths))))) {
                    str2 = addPaths;
                }
            }
            i++;
        }
    }

    protected boolean passConditionalHeaders(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse, Resource resource, HttpContent httpContent) throws IOException {
        DefaultServlet defaultServlet = this;
        HttpServletRequest httpServletRequest2 = httpServletRequest;
        HttpServletResponse httpServletResponse2 = httpServletResponse;
        String str = "If-Modified-Since";
        try {
            if (!httpServletRequest.getMethod().equals("HEAD")) {
                String header;
                long dateHeader;
                if (defaultServlet._etags) {
                    Response response;
                    header = httpServletRequest2.getHeader("If-Match");
                    String str2 = ", ";
                    if (header != null) {
                        Object obj;
                        if (httpContent != null) {
                            if (httpContent.getETag() != null) {
                                QuotedStringTokenizer quotedStringTokenizer = new QuotedStringTokenizer(header, str2, false, true);
                                obj = null;
                                while (obj == null && quotedStringTokenizer.hasMoreTokens()) {
                                    if (httpContent.getETag().toString().equals(quotedStringTokenizer.nextToken())) {
                                        obj = 1;
                                    }
                                }
                                if (obj == null) {
                                    response = Response.getResponse(httpServletResponse);
                                    response.reset(true);
                                    response.setStatus(412);
                                    return false;
                                }
                            }
                        }
                        obj = null;
                        if (obj == null) {
                            response = Response.getResponse(httpServletResponse);
                            response.reset(true);
                            response.setStatus(412);
                            return false;
                        }
                    }
                    header = httpServletRequest2.getHeader("If-None-Match");
                    if (!(header == null || httpContent == null || httpContent.getETag() == null)) {
                        if (httpContent.getETag().toString().equals(httpServletRequest2.getAttribute("o.e.j.s.GzipFilter.ETag"))) {
                            response = Response.getResponse(httpServletResponse);
                            response.reset(true);
                            response.setStatus(304);
                            response.getHttpFields().put(HttpHeaders.ETAG_BUFFER, header);
                            return false;
                        } else if (httpContent.getETag().toString().equals(header)) {
                            response = Response.getResponse(httpServletResponse);
                            response.reset(true);
                            response.setStatus(304);
                            response.getHttpFields().put(HttpHeaders.ETAG_BUFFER, httpContent.getETag());
                            return false;
                        } else {
                            QuotedStringTokenizer quotedStringTokenizer2 = new QuotedStringTokenizer(header, str2, false, true);
                            while (quotedStringTokenizer2.hasMoreTokens()) {
                                if (httpContent.getETag().toString().equals(quotedStringTokenizer2.nextToken())) {
                                    response = Response.getResponse(httpServletResponse);
                                    response.reset(true);
                                    response.setStatus(304);
                                    response.getHttpFields().put(HttpHeaders.ETAG_BUFFER, httpContent.getETag());
                                    return false;
                                }
                            }
                            return true;
                        }
                    }
                }
                header = httpServletRequest2.getHeader(str);
                if (header != null) {
                    Response response2 = Response.getResponse(httpServletResponse);
                    if (httpContent != null) {
                        Buffer lastModified = httpContent.getLastModified();
                        if (lastModified != null && header.equals(lastModified.toString())) {
                            response2.reset(true);
                            response2.setStatus(304);
                            if (defaultServlet._etags) {
                                response2.getHttpFields().add(HttpHeaders.ETAG_BUFFER, httpContent.getETag());
                            }
                            response2.flushBuffer();
                            return false;
                        }
                    }
                    dateHeader = httpServletRequest2.getDateHeader(str);
                    if (dateHeader != -1 && resource.lastModified() / 1000 <= dateHeader / 1000) {
                        response2.reset(true);
                        response2.setStatus(304);
                        if (defaultServlet._etags) {
                            response2.getHttpFields().add(HttpHeaders.ETAG_BUFFER, httpContent.getETag());
                        }
                        response2.flushBuffer();
                        return false;
                    }
                }
                dateHeader = httpServletRequest2.getDateHeader("If-Unmodified-Since");
                if (dateHeader != -1 && resource.lastModified() / 1000 > dateHeader / 1000) {
                    httpServletResponse2.sendError(412);
                    return false;
                }
            }
            return true;
        } catch (IllegalArgumentException e) {
            if (!httpServletResponse.isCommitted()) {
                httpServletResponse2.sendError(400, e.getMessage());
            }
            throw e;
        }
    }

    protected void sendDirectory(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse, Resource resource, String str) throws IOException {
        if (this._dirAllowed) {
            httpServletRequest = URIUtil.addPaths(httpServletRequest.getRequestURI(), "/");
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
            httpServletRequest = resource.getListHTML(httpServletRequest, z);
            if (httpServletRequest == null) {
                httpServletResponse.sendError(403, "No directory");
                return;
            }
            httpServletRequest = httpServletRequest.getBytes("UTF-8");
            httpServletResponse.setContentType("text/html; charset=UTF-8");
            httpServletResponse.setContentLength(httpServletRequest.length);
            httpServletResponse.getOutputStream().write(httpServletRequest);
            return;
        }
        httpServletResponse.sendError(403);
    }

    protected void sendData(javax.servlet.http.HttpServletRequest r25, javax.servlet.http.HttpServletResponse r26, boolean r27, org.eclipse.jetty.util.resource.Resource r28, org.eclipse.jetty.http.HttpContent r29, java.util.Enumeration r30) throws java.io.IOException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r24 = this;
        r0 = r24;
        r1 = r26;
        r2 = r29;
        r3 = r30;
        r4 = 1;
        r5 = 0;
        if (r2 != 0) goto L_0x0012;
    L_0x000c:
        r6 = r28.length();
        r8 = 0;
        goto L_0x0037;
    L_0x0012:
        r6 = org.eclipse.jetty.server.AbstractHttpConnection.getCurrentConnection();
        r6 = r6.getConnector();
        r7 = r6 instanceof org.eclipse.jetty.server.nio.NIOConnector;
        if (r7 == 0) goto L_0x002d;
    L_0x001e:
        r7 = r6;
        r7 = (org.eclipse.jetty.server.nio.NIOConnector) r7;
        r7 = r7.getUseDirectBuffers();
        if (r7 == 0) goto L_0x002d;
    L_0x0027:
        r6 = r6 instanceof org.eclipse.jetty.server.ssl.SslConnector;
        if (r6 != 0) goto L_0x002d;
    L_0x002b:
        r6 = 1;
        goto L_0x002e;
    L_0x002d:
        r6 = 0;
    L_0x002e:
        r7 = r29.getContentLength();
        r22 = r7;
        r8 = r6;
        r6 = r22;
    L_0x0037:
        r9 = r26.getOutputStream();	 Catch:{ IllegalStateException -> 0x0054 }
        r10 = r9 instanceof org.eclipse.jetty.server.HttpOutput;	 Catch:{ IllegalStateException -> 0x0054 }
        if (r10 == 0) goto L_0x0047;	 Catch:{ IllegalStateException -> 0x0054 }
    L_0x003f:
        r10 = r9;	 Catch:{ IllegalStateException -> 0x0054 }
        r10 = (org.eclipse.jetty.server.HttpOutput) r10;	 Catch:{ IllegalStateException -> 0x0054 }
        r10 = r10.isWritten();	 Catch:{ IllegalStateException -> 0x0054 }
        goto L_0x005e;	 Catch:{ IllegalStateException -> 0x0054 }
    L_0x0047:
        r10 = org.eclipse.jetty.server.AbstractHttpConnection.getCurrentConnection();	 Catch:{ IllegalStateException -> 0x0054 }
        r10 = r10.getGenerator();	 Catch:{ IllegalStateException -> 0x0054 }
        r10 = r10.isWritten();	 Catch:{ IllegalStateException -> 0x0054 }
        goto L_0x005e;
    L_0x0054:
        r9 = new org.eclipse.jetty.io.WriterOutputStream;
        r10 = r26.getWriter();
        r9.<init>(r10);
        r10 = 1;
    L_0x005e:
        r12 = -1;
        if (r3 == 0) goto L_0x0212;
    L_0x0062:
        r14 = r30.hasMoreElements();
        if (r14 == 0) goto L_0x0212;
    L_0x0068:
        r14 = 0;
        r16 = (r6 > r14 ? 1 : (r6 == r14 ? 0 : -1));
        if (r16 >= 0) goto L_0x0070;
    L_0x006e:
        goto L_0x0212;
    L_0x0070:
        r3 = org.eclipse.jetty.server.InclusiveByteRange.satisfiableRanges(r3, r6);
        r8 = "Content-Range";
        if (r3 == 0) goto L_0x01f5;
    L_0x0078:
        r10 = r3.size();
        if (r10 != 0) goto L_0x0080;
    L_0x007e:
        goto L_0x01f5;
    L_0x0080:
        r10 = r3.size();
        r11 = 206; // 0xce float:2.89E-43 double:1.02E-321;
        if (r10 != r4) goto L_0x00af;
    L_0x0088:
        r3 = r3.get(r5);
        r3 = (org.eclipse.jetty.server.InclusiveByteRange) r3;
        r4 = r3.getSize(r6);
        r0.writeHeaders(r1, r2, r4);
        r1.setStatus(r11);
        r2 = r3.toHeaderRangeString(r6);
        r1.setHeader(r8, r2);
        r1 = r3.getFirst(r6);
        r25 = r28;
        r26 = r9;
        r27 = r1;
        r29 = r4;
        r25.writeTo(r26, r27, r29);
        return;
    L_0x00af:
        r0.writeHeaders(r1, r2, r12);
        r8 = r29.getContentType();
        if (r8 != 0) goto L_0x00ba;
    L_0x00b8:
        r2 = 0;
        goto L_0x00c2;
    L_0x00ba:
        r2 = r29.getContentType();
        r2 = r2.toString();
    L_0x00c2:
        if (r2 != 0) goto L_0x00e0;
    L_0x00c4:
        r8 = LOG;
        r10 = new java.lang.StringBuilder;
        r10.<init>();
        r12 = "Unknown mimetype for ";
        r10.append(r12);
        r12 = r25.getRequestURI();
        r10.append(r12);
        r10 = r10.toString();
        r12 = new java.lang.Object[r5];
        r8.warn(r10, r12);
    L_0x00e0:
        r8 = new org.eclipse.jetty.util.MultiPartOutputStream;
        r8.<init>(r9);
        r1.setStatus(r11);
        r9 = "Request-Range";
        r10 = r25;
        r9 = r10.getHeader(r9);
        if (r9 == 0) goto L_0x00f5;
    L_0x00f2:
        r9 = "multipart/x-byteranges; boundary=";
        goto L_0x00f7;
    L_0x00f5:
        r9 = "multipart/byteranges; boundary=";
    L_0x00f7:
        r10 = new java.lang.StringBuilder;
        r10.<init>();
        r10.append(r9);
        r9 = r8.getBoundary();
        r10.append(r9);
        r9 = r10.toString();
        r1.setContentType(r9);
        r9 = r28.getInputStream();
        r10 = r3.size();
        r10 = new java.lang.String[r10];
        r11 = 0;
        r12 = 0;
    L_0x0119:
        r13 = r3.size();
        r16 = 2;
        if (r11 >= r13) goto L_0x017b;
    L_0x0121:
        r13 = r3.get(r11);
        r13 = (org.eclipse.jetty.server.InclusiveByteRange) r13;
        r17 = r13.toHeaderRangeString(r6);
        r10[r11] = r17;
        r14 = (long) r12;
        if (r11 <= 0) goto L_0x0132;
    L_0x0130:
        r12 = 2;
        goto L_0x0133;
    L_0x0132:
        r12 = 0;
    L_0x0133:
        r12 = r12 + 2;
        r17 = r8.getBoundary();
        r17 = r17.length();
        r12 = r12 + r17;
        r12 = r12 + 2;
        if (r2 != 0) goto L_0x0146;
    L_0x0143:
        r17 = 0;
        goto L_0x014e;
    L_0x0146:
        r17 = 14;
        r18 = r2.length();
        r17 = r17 + r18;
    L_0x014e:
        r12 = r12 + r17;
        r12 = r12 + 2;
        r12 = r12 + 13;
        r12 = r12 + 2;
        r17 = r10[r11];
        r17 = r17.length();
        r12 = r12 + r17;
        r12 = r12 + 2;
        r12 = r12 + 2;
        r4 = (long) r12;
        r16 = r13.getLast(r6);
        r12 = r13.getFirst(r6);
        r16 = r16 - r12;
        r4 = r4 + r16;
        r12 = 1;
        r4 = r4 + r12;
        r14 = r14 + r4;
        r12 = (int) r14;
        r11 = r11 + 1;
        r4 = 1;
        r5 = 0;
        r14 = 0;
        goto L_0x0119;
    L_0x017b:
        r4 = r8.getBoundary();
        r4 = r4.length();
        r4 = r4 + 4;
        r4 = r4 + 2;
        r4 = r4 + 2;
        r12 = r12 + r4;
        r1.setContentLength(r12);
        r1 = 0;
        r14 = 0;
    L_0x0190:
        r4 = r3.size();
        if (r1 >= r4) goto L_0x01eb;
    L_0x0196:
        r4 = r3.get(r1);
        r4 = (org.eclipse.jetty.server.InclusiveByteRange) r4;
        r5 = 1;
        r11 = new java.lang.String[r5];
        r12 = new java.lang.StringBuilder;
        r12.<init>();
        r13 = "Content-Range: ";
        r12.append(r13);
        r13 = r10[r1];
        r12.append(r13);
        r12 = r12.toString();
        r13 = 0;
        r11[r13] = r12;
        r8.startPart(r2, r11);
        r18 = r4.getFirst(r6);
        r11 = r4.getSize(r6);
        if (r9 == 0) goto L_0x01df;
    L_0x01c2:
        r4 = (r18 > r14 ? 1 : (r18 == r14 ? 0 : -1));
        if (r4 >= 0) goto L_0x01cf;
    L_0x01c6:
        r9.close();
        r9 = r28.getInputStream();
        r14 = 0;
    L_0x01cf:
        r4 = (r14 > r18 ? 1 : (r14 == r18 ? 0 : -1));
        if (r4 >= 0) goto L_0x01da;
    L_0x01d3:
        r14 = r18 - r14;
        r9.skip(r14);
        r14 = r18;
    L_0x01da:
        org.eclipse.jetty.util.IO.copy(r9, r8, r11);
        r14 = r14 + r11;
        goto L_0x01e8;
    L_0x01df:
        r16 = r28;
        r17 = r8;
        r20 = r11;
        r16.writeTo(r17, r18, r20);
    L_0x01e8:
        r1 = r1 + 1;
        goto L_0x0190;
    L_0x01eb:
        if (r9 == 0) goto L_0x01f0;
    L_0x01ed:
        r9.close();
    L_0x01f0:
        r8.close();
        goto L_0x0287;
    L_0x01f5:
        r0.writeHeaders(r1, r2, r6);
        r2 = 416; // 0x1a0 float:5.83E-43 double:2.055E-321;
        r1.setStatus(r2);
        r2 = org.eclipse.jetty.server.InclusiveByteRange.to416HeaderRangeString(r6);
        r1.setHeader(r8, r2);
        r1 = 0;
        r25 = r28;
        r26 = r9;
        r27 = r1;
        r29 = r6;
        r25.writeTo(r26, r27, r29);
        return;
    L_0x0212:
        if (r27 == 0) goto L_0x0223;
    L_0x0214:
        r1 = 0;
        r25 = r28;
        r26 = r9;
        r27 = r1;
        r29 = r6;
        r25.writeTo(r26, r27, r29);
        goto L_0x0287;
    L_0x0223:
        if (r2 == 0) goto L_0x0265;
    L_0x0225:
        if (r10 != 0) goto L_0x0265;
    L_0x0227:
        r3 = r9 instanceof org.eclipse.jetty.server.HttpOutput;
        if (r3 == 0) goto L_0x0265;
    L_0x022b:
        r3 = r1 instanceof org.eclipse.jetty.server.Response;
        if (r3 == 0) goto L_0x023e;
    L_0x022f:
        r1 = (org.eclipse.jetty.server.Response) r1;
        r1 = r1.getHttpFields();
        r0.writeOptionHeaders(r1);
        r9 = (org.eclipse.jetty.server.AbstractHttpConnection.Output) r9;
        r9.sendContent(r2);
        goto L_0x0287;
    L_0x023e:
        if (r8 == 0) goto L_0x0245;
    L_0x0240:
        r3 = r29.getDirectBuffer();
        goto L_0x0249;
    L_0x0245:
        r3 = r29.getIndirectBuffer();
    L_0x0249:
        if (r3 == 0) goto L_0x0254;
    L_0x024b:
        r0.writeHeaders(r1, r2, r6);
        r9 = (org.eclipse.jetty.server.AbstractHttpConnection.Output) r9;
        r9.sendContent(r3);
        goto L_0x0287;
    L_0x0254:
        r0.writeHeaders(r1, r2, r6);
        r1 = 0;
        r25 = r28;
        r26 = r9;
        r27 = r1;
        r29 = r6;
        r25.writeTo(r26, r27, r29);
        goto L_0x0287;
    L_0x0265:
        if (r10 == 0) goto L_0x0268;
    L_0x0267:
        goto L_0x0269;
    L_0x0268:
        r12 = r6;
    L_0x0269:
        r0.writeHeaders(r1, r2, r12);
        if (r2 != 0) goto L_0x0270;
    L_0x026e:
        r11 = 0;
        goto L_0x0274;
    L_0x0270:
        r11 = r29.getIndirectBuffer();
    L_0x0274:
        if (r11 == 0) goto L_0x027a;
    L_0x0276:
        r11.writeTo(r9);
        goto L_0x0287;
    L_0x027a:
        r1 = 0;
        r25 = r28;
        r26 = r9;
        r27 = r1;
        r29 = r6;
        r25.writeTo(r26, r27, r29);
    L_0x0287:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.servlet.DefaultServlet.sendData(javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse, boolean, org.eclipse.jetty.util.resource.Resource, org.eclipse.jetty.http.HttpContent, java.util.Enumeration):void");
    }

    protected void writeHeaders(HttpServletResponse httpServletResponse, HttpContent httpContent, long j) throws IOException {
        if (httpContent.getContentType() != null && httpServletResponse.getContentType() == null) {
            httpServletResponse.setContentType(httpContent.getContentType().toString());
        }
        long lastModified;
        if (httpServletResponse instanceof Response) {
            Response response = (Response) httpServletResponse;
            HttpFields httpFields = response.getHttpFields();
            if (httpContent.getLastModified() != null) {
                httpFields.put(HttpHeaders.LAST_MODIFIED_BUFFER, httpContent.getLastModified());
            } else if (httpContent.getResource() != null) {
                lastModified = httpContent.getResource().lastModified();
                if (lastModified != -1) {
                    httpFields.putDateField(HttpHeaders.LAST_MODIFIED_BUFFER, lastModified);
                }
            }
            if (j != -1) {
                response.setLongContentLength(j);
            }
            writeOptionHeaders(httpFields);
            if (this._etags != null) {
                httpFields.put(HttpHeaders.ETAG_BUFFER, httpContent.getETag());
                return;
            }
            return;
        }
        lastModified = httpContent.getResource().lastModified();
        if (lastModified >= 0) {
            httpServletResponse.setDateHeader("Last-Modified", lastModified);
        }
        if (j != -1) {
            if (j < 2147483647L) {
                httpServletResponse.setContentLength((int) j);
            } else {
                httpServletResponse.setHeader("Content-Length", Long.toString(j));
            }
        }
        writeOptionHeaders(httpServletResponse);
        if (this._etags != null) {
            httpServletResponse.setHeader("ETag", httpContent.getETag().toString());
        }
    }

    protected void writeOptionHeaders(HttpFields httpFields) throws IOException {
        if (this._acceptRanges) {
            httpFields.put(HttpHeaders.ACCEPT_RANGES_BUFFER, HttpHeaderValues.BYTES_BUFFER);
        }
        Buffer buffer = this._cacheControl;
        if (buffer != null) {
            httpFields.put(HttpHeaders.CACHE_CONTROL_BUFFER, buffer);
        }
    }

    protected void writeOptionHeaders(HttpServletResponse httpServletResponse) throws IOException {
        if (this._acceptRanges) {
            httpServletResponse.setHeader("Accept-Ranges", HttpHeaderValues.BYTES);
        }
        AbstractBuffer abstractBuffer = this._cacheControl;
        if (abstractBuffer != null) {
            httpServletResponse.setHeader("Cache-Control", abstractBuffer.toString());
        }
    }

    public void destroy() {
        ResourceCache resourceCache = this._cache;
        if (resourceCache != null) {
            resourceCache.flushCache();
        }
        super.destroy();
    }
}
