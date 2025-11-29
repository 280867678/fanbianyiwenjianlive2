package org.eclipse.jetty.server.handler;

import java.io.IOException;
import java.net.MalformedURLException;
import javax.servlet.RequestDispatcher;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.eclipse.jetty.http.HttpHeaders;
import org.eclipse.jetty.http.MimeTypes;
import org.eclipse.jetty.io.ByteArrayBuffer;
import org.eclipse.jetty.server.Response;
import org.eclipse.jetty.server.handler.ContextHandler.Context;
import org.eclipse.jetty.util.URIUtil;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;
import org.eclipse.jetty.util.resource.FileResource;
import org.eclipse.jetty.util.resource.Resource;

public class ResourceHandler extends HandlerWrapper {
    private static final Logger LOG = Log.getLogger(ResourceHandler.class);
    boolean _aliases;
    Resource _baseResource;
    ByteArrayBuffer _cacheControl;
    ContextHandler _context;
    Resource _defaultStylesheet;
    boolean _directory;
    boolean _etags;
    MimeTypes _mimeTypes = new MimeTypes();
    Resource _stylesheet;
    String[] _welcomeFiles = new String[]{"index.html"};

    public MimeTypes getMimeTypes() {
        return this._mimeTypes;
    }

    public void setMimeTypes(MimeTypes mimeTypes) {
        this._mimeTypes = mimeTypes;
    }

    public boolean isAliases() {
        return this._aliases;
    }

    public void setAliases(boolean z) {
        this._aliases = z;
    }

    public boolean isDirectoriesListed() {
        return this._directory;
    }

    public void setDirectoriesListed(boolean z) {
        this._directory = z;
    }

    public boolean isEtags() {
        return this._etags;
    }

    public void setEtags(boolean z) {
        this._etags = z;
    }

    public void doStart() throws Exception {
        ContextHandler contextHandler;
        Context currentContext = ContextHandler.getCurrentContext();
        if (currentContext == null) {
            contextHandler = null;
        } else {
            contextHandler = currentContext.getContextHandler();
        }
        this._context = contextHandler;
        contextHandler = this._context;
        if (contextHandler != null) {
            this._aliases = contextHandler.isAliases();
        }
        if (!this._aliases) {
            if (!FileResource.getCheckAliases()) {
                throw new IllegalStateException("Alias checking disabled");
            }
        }
        super.doStart();
    }

    public Resource getBaseResource() {
        Resource resource = this._baseResource;
        return resource == null ? null : resource;
    }

    public String getResourceBase() {
        Resource resource = this._baseResource;
        if (resource == null) {
            return null;
        }
        return resource.toString();
    }

    public void setBaseResource(Resource resource) {
        this._baseResource = resource;
    }

    public void setResourceBase(String str) {
        try {
            setBaseResource(Resource.newResource(str));
        } catch (Throwable e) {
            LOG.warn(e.toString(), new Object[0]);
            LOG.debug(e);
            throw new IllegalArgumentException(str);
        }
    }

    public Resource getStylesheet() {
        Resource resource = this._stylesheet;
        if (resource != null) {
            return resource;
        }
        if (this._defaultStylesheet == null) {
            try {
                this._defaultStylesheet = Resource.newResource(getClass().getResource("/jetty-dir.css"));
            } catch (Throwable e) {
                LOG.warn(e.toString(), new Object[0]);
                LOG.debug(e);
            }
        }
        return this._defaultStylesheet;
    }

    public void setStylesheet(String str) {
        try {
            this._stylesheet = Resource.newResource(str);
            if (!this._stylesheet.exists()) {
                Logger logger = LOG;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("unable to find custom stylesheet: ");
                stringBuilder.append(str);
                logger.warn(stringBuilder.toString(), new Object[0]);
                this._stylesheet = null;
            }
        } catch (Throwable e) {
            LOG.warn(e.toString(), new Object[0]);
            LOG.debug(e);
            throw new IllegalArgumentException(str.toString());
        }
    }

    public String getCacheControl() {
        return this._cacheControl.toString();
    }

    public void setCacheControl(String str) {
        this._cacheControl = str == null ? null : new ByteArrayBuffer(str);
    }

    public Resource getResource(String str) throws MalformedURLException {
        if (str == null || !str.startsWith("/")) {
            throw new MalformedURLException(str);
        }
        Resource resource = this._baseResource;
        if (resource == null) {
            ContextHandler contextHandler = this._context;
            if (contextHandler == null) {
                return null;
            }
            resource = contextHandler.getBaseResource();
            if (resource == null) {
                return null;
            }
        }
        try {
            return resource.addPath(URIUtil.canonicalPath(str));
        } catch (String str2) {
            LOG.ignore(str2);
            return null;
        }
    }

    protected Resource getResource(HttpServletRequest httpServletRequest) throws MalformedURLException {
        String servletPath;
        String pathInfo;
        Boolean valueOf = Boolean.valueOf(httpServletRequest.getAttribute(RequestDispatcher.INCLUDE_REQUEST_URI) != null);
        if (valueOf == null || !valueOf.booleanValue()) {
            servletPath = httpServletRequest.getServletPath();
            pathInfo = httpServletRequest.getPathInfo();
        } else {
            servletPath = (String) httpServletRequest.getAttribute(RequestDispatcher.INCLUDE_SERVLET_PATH);
            pathInfo = (String) httpServletRequest.getAttribute(RequestDispatcher.INCLUDE_PATH_INFO);
            if (servletPath == null && pathInfo == null) {
                servletPath = httpServletRequest.getServletPath();
                pathInfo = httpServletRequest.getPathInfo();
            }
        }
        return getResource(URIUtil.addPaths(servletPath, pathInfo));
    }

    public String[] getWelcomeFiles() {
        return this._welcomeFiles;
    }

    public void setWelcomeFiles(String[] strArr) {
        this._welcomeFiles = strArr;
    }

    protected Resource getWelcome(Resource resource) throws MalformedURLException, IOException {
        int i = 0;
        while (true) {
            String[] strArr = this._welcomeFiles;
            if (i >= strArr.length) {
                return null;
            }
            Resource addPath = resource.addPath(strArr[i]);
            if (addPath.exists() && !addPath.isDirectory()) {
                return addPath;
            }
            i++;
        }
    }

    public void handle(java.lang.String r19, org.eclipse.jetty.server.Request r20, javax.servlet.http.HttpServletRequest r21, javax.servlet.http.HttpServletResponse r22) throws java.io.IOException, javax.servlet.ServletException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r18 = this;
        r0 = r18;
        r1 = r20;
        r2 = r21;
        r3 = r22;
        r4 = r20.isHandled();
        if (r4 == 0) goto L_0x000f;
    L_0x000e:
        return;
    L_0x000f:
        r4 = r21.getMethod();
        r5 = "GET";
        r4 = r5.equals(r4);
        r5 = 0;
        r6 = 1;
        if (r4 != 0) goto L_0x002f;
    L_0x001d:
        r4 = r21.getMethod();
        r7 = "HEAD";
        r4 = r7.equals(r4);
        if (r4 != 0) goto L_0x002d;
    L_0x0029:
        super.handle(r19, r20, r21, r22);
        return;
    L_0x002d:
        r4 = 1;
        goto L_0x0030;
    L_0x002f:
        r4 = 0;
    L_0x0030:
        r7 = r0.getResource(r2);
        if (r7 == 0) goto L_0x003c;
    L_0x0036:
        r8 = r7.exists();
        if (r8 != 0) goto L_0x0052;
    L_0x003c:
        r7 = "/jetty-dir.css";
        r8 = r19;
        r7 = r8.endsWith(r7);
        if (r7 == 0) goto L_0x0165;
    L_0x0046:
        r7 = r18.getStylesheet();
        if (r7 != 0) goto L_0x004d;
    L_0x004c:
        return;
    L_0x004d:
        r8 = "text/css";
        r3.setContentType(r8);
    L_0x0052:
        r8 = r0._aliases;
        if (r8 != 0) goto L_0x007c;
    L_0x0056:
        r8 = r7.getAlias();
        if (r8 == 0) goto L_0x007c;
    L_0x005c:
        r1 = LOG;
        r2 = new java.lang.StringBuilder;
        r2.<init>();
        r2.append(r7);
        r3 = " aliased to ";
        r2.append(r3);
        r3 = r7.getAlias();
        r2.append(r3);
        r2 = r2.toString();
        r3 = new java.lang.Object[r5];
        r1.info(r2, r3);
        return;
    L_0x007c:
        r1.setHandled(r6);
        r5 = r7.isDirectory();
        if (r5 == 0) goto L_0x00b6;
    L_0x0085:
        r5 = r21.getPathInfo();
        r8 = "/";
        r5 = r5.endsWith(r8);
        if (r5 != 0) goto L_0x00a1;
    L_0x0091:
        r1 = r21.getRequestURI();
        r1 = org.eclipse.jetty.util.URIUtil.addPaths(r1, r8);
        r1 = r3.encodeRedirectURL(r1);
        r3.sendRedirect(r1);
        return;
    L_0x00a1:
        r5 = r0.getWelcome(r7);
        if (r5 == 0) goto L_0x00af;
    L_0x00a7:
        r8 = r5.exists();
        if (r8 == 0) goto L_0x00af;
    L_0x00ad:
        r9 = r5;
        goto L_0x00b7;
    L_0x00af:
        r0.doDirectory(r2, r3, r7);
        r1.setHandled(r6);
        return;
    L_0x00b6:
        r9 = r7;
    L_0x00b7:
        r5 = r9.lastModified();
        r7 = r0._etags;
        r8 = 304; // 0x130 float:4.26E-43 double:1.5E-321;
        r10 = 0;
        if (r7 == 0) goto L_0x00e7;
    L_0x00c2:
        r7 = "If-None-Match";
        r7 = r2.getHeader(r7);
        r11 = r9.getWeakETag();
        if (r7 == 0) goto L_0x00e8;
    L_0x00ce:
        if (r9 == 0) goto L_0x00e8;
    L_0x00d0:
        r7 = r7.equals(r11);
        if (r7 == 0) goto L_0x00e8;
    L_0x00d6:
        r3.setStatus(r8);
        r1 = r20.getResponse();
        r1 = r1.getHttpFields();
        r2 = org.eclipse.jetty.http.HttpHeaders.ETAG_BUFFER;
        r1.put(r2, r11);
        return;
    L_0x00e7:
        r11 = r10;
    L_0x00e8:
        r12 = 0;
        r7 = (r5 > r12 ? 1 : (r5 == r12 ? 0 : -1));
        if (r7 <= 0) goto L_0x0105;
    L_0x00ee:
        r7 = "If-Modified-Since";
        r14 = r2.getDateHeader(r7);
        r7 = (r14 > r12 ? 1 : (r14 == r12 ? 0 : -1));
        if (r7 <= 0) goto L_0x0105;
    L_0x00f8:
        r12 = 1000; // 0x3e8 float:1.401E-42 double:4.94E-321;
        r16 = r5 / r12;
        r14 = r14 / r12;
        r7 = (r16 > r14 ? 1 : (r16 == r14 ? 0 : -1));
        if (r7 > 0) goto L_0x0105;
    L_0x0101:
        r3.setStatus(r8);
        return;
    L_0x0105:
        r7 = r0._mimeTypes;
        r8 = r9.toString();
        r7 = r7.getMimeByExtension(r8);
        if (r7 != 0) goto L_0x011b;
    L_0x0111:
        r7 = r0._mimeTypes;
        r2 = r21.getPathInfo();
        r7 = r7.getMimeByExtension(r2);
    L_0x011b:
        if (r7 == 0) goto L_0x0121;
    L_0x011d:
        r10 = r7.toString();
    L_0x0121:
        r0.doResponseHeaders(r3, r9, r10);
        r2 = "Last-Modified";
        r3.setDateHeader(r2, r5);
        r2 = r0._etags;
        if (r2 == 0) goto L_0x013a;
    L_0x012d:
        r1 = r20.getResponse();
        r1 = r1.getHttpFields();
        r2 = org.eclipse.jetty.http.HttpHeaders.ETAG_BUFFER;
        r1.put(r2, r11);
    L_0x013a:
        if (r4 == 0) goto L_0x013d;
    L_0x013c:
        return;
    L_0x013d:
        r1 = r22.getOutputStream();	 Catch:{ IllegalStateException -> 0x0143 }
    L_0x0141:
        r10 = r1;
        goto L_0x014d;
    L_0x0143:
        r1 = new org.eclipse.jetty.io.WriterOutputStream;
        r2 = r22.getWriter();
        r1.<init>(r2);
        goto L_0x0141;
    L_0x014d:
        r1 = r10 instanceof org.eclipse.jetty.server.AbstractHttpConnection.Output;
        if (r1 == 0) goto L_0x015b;
    L_0x0151:
        r10 = (org.eclipse.jetty.server.AbstractHttpConnection.Output) r10;
        r1 = r9.getInputStream();
        r10.sendContent(r1);
        goto L_0x0164;
    L_0x015b:
        r11 = 0;
        r13 = r9.length();
        r9.writeTo(r10, r11, r13);
    L_0x0164:
        return;
    L_0x0165:
        super.handle(r19, r20, r21, r22);
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.server.handler.ResourceHandler.handle(java.lang.String, org.eclipse.jetty.server.Request, javax.servlet.http.HttpServletRequest, javax.servlet.http.HttpServletResponse):void");
    }

    protected void doDirectory(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse, Resource resource) throws IOException {
        if (this._directory) {
            httpServletRequest = resource.getListHTML(httpServletRequest.getRequestURI(), httpServletRequest.getPathInfo().lastIndexOf("/") > null ? true : null);
            httpServletResponse.setContentType("text/html; charset=UTF-8");
            httpServletResponse.getWriter().println(httpServletRequest);
            return;
        }
        httpServletResponse.sendError(403);
    }

    protected void doResponseHeaders(HttpServletResponse httpServletResponse, Resource resource, String str) {
        if (str != null) {
            httpServletResponse.setContentType(str);
        }
        resource = resource.length();
        if (httpServletResponse instanceof Response) {
            httpServletResponse = ((Response) httpServletResponse).getHttpFields();
            if (resource > null) {
                httpServletResponse.putLongField(HttpHeaders.CONTENT_LENGTH_BUFFER, resource);
            }
            resource = this._cacheControl;
            if (resource != null) {
                httpServletResponse.put(HttpHeaders.CACHE_CONTROL_BUFFER, resource);
                return;
            }
            return;
        }
        if (resource > null) {
            httpServletResponse.setHeader("Content-Length", Long.toString(resource));
        }
        resource = this._cacheControl;
        if (resource != null) {
            httpServletResponse.setHeader("Cache-Control", resource.toString());
        }
    }
}
