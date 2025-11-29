package org.eclipse.jetty.server.handler;

import java.io.IOException;
import java.net.URL;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.eclipse.jetty.http.HttpMethods;
import org.eclipse.jetty.server.Handler;
import org.eclipse.jetty.server.Request;
import org.eclipse.jetty.util.ByteArrayISO8859Writer;
import org.eclipse.jetty.util.IO;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;
import org.eclipse.jetty.util.resource.Resource;

public class DefaultHandler extends AbstractHandler {
    private static final Logger LOG = Log.getLogger(DefaultHandler.class);
    byte[] _favicon;
    final long _faviconModified = ((System.currentTimeMillis() / 1000) * 1000);
    boolean _serveIcon = true;
    boolean _showContexts = true;

    public DefaultHandler() {
        try {
            URL resource = getClass().getClassLoader().getResource("org/eclipse/jetty/favicon.ico");
            if (resource != null) {
                this._favicon = IO.readBytes(Resource.newResource(resource).getInputStream());
            }
        } catch (Throwable e) {
            LOG.warn(e);
        }
    }

    public void handle(String str, Request request, HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws IOException, ServletException {
        if (httpServletResponse.isCommitted() == null) {
            if (request.isHandled() == null) {
                request.setHandled(true);
                request = httpServletRequest.getMethod();
                boolean z = this._serveIcon;
                String str2 = HttpMethods.GET;
                if (z && this._favicon != null && request.equals(str2) && httpServletRequest.getRequestURI().equals("/favicon.ico")) {
                    if (httpServletRequest.getDateHeader("If-Modified-Since") == this._faviconModified) {
                        httpServletResponse.setStatus(304);
                    } else {
                        httpServletResponse.setStatus(200);
                        httpServletResponse.setContentType("image/x-icon");
                        httpServletResponse.setContentLength(this._favicon.length);
                        httpServletResponse.setDateHeader("Last-Modified", this._faviconModified);
                        httpServletResponse.setHeader("Cache-Control", "max-age=360000,public");
                        httpServletResponse.getOutputStream().write(this._favicon);
                    }
                    return;
                }
                if (request.equals(str2) != null) {
                    str2 = "/";
                    if (httpServletRequest.getRequestURI().equals(str2) != null) {
                        httpServletResponse.setStatus(404);
                        httpServletResponse.setContentType("text/html");
                        request = new ByteArrayISO8859Writer(1500);
                        request.write("<HTML>\n<HEAD>\n<TITLE>Error 404 - Not Found");
                        request.write("</TITLE>\n<BODY>\n<H2>Error 404 - Not Found.</H2>\n");
                        request.write("No context on this server matched or handled this request.<BR>");
                        int i = 0;
                        if (this._showContexts) {
                            Handler[] handlerArr;
                            request.write("Contexts known to this server are: <ul>");
                            AbstractHandlerContainer server = getServer();
                            if (server == null) {
                                handlerArr = null;
                            } else {
                                handlerArr = server.getChildHandlersByClass(ContextHandler.class);
                            }
                            int i2 = 0;
                            while (handlerArr != null && i2 < handlerArr.length) {
                                ContextHandler contextHandler = (ContextHandler) handlerArr[i2];
                                String str3 = "&nbsp;@&nbsp;";
                                String str4 = "&nbsp;--->&nbsp;";
                                String str5 = ":";
                                StringBuilder stringBuilder;
                                if (contextHandler.isRunning()) {
                                    request.write("<li><a href=\"");
                                    if (contextHandler.getVirtualHosts() != null && contextHandler.getVirtualHosts().length > 0) {
                                        stringBuilder = new StringBuilder();
                                        stringBuilder.append("http://");
                                        stringBuilder.append(contextHandler.getVirtualHosts()[0]);
                                        stringBuilder.append(str5);
                                        stringBuilder.append(httpServletRequest.getLocalPort());
                                        request.write(stringBuilder.toString());
                                    }
                                    request.write(contextHandler.getContextPath());
                                    if (contextHandler.getContextPath().length() > 1 && contextHandler.getContextPath().endsWith(str2)) {
                                        request.write(str2);
                                    }
                                    request.write("\">");
                                    request.write(contextHandler.getContextPath());
                                    if (contextHandler.getVirtualHosts() != null && contextHandler.getVirtualHosts().length > 0) {
                                        stringBuilder = new StringBuilder();
                                        stringBuilder.append(str3);
                                        stringBuilder.append(contextHandler.getVirtualHosts()[0]);
                                        stringBuilder.append(str5);
                                        stringBuilder.append(httpServletRequest.getLocalPort());
                                        request.write(stringBuilder.toString());
                                    }
                                    request.write(str4);
                                    request.write(contextHandler.toString());
                                    request.write("</a></li>\n");
                                } else {
                                    request.write("<li>");
                                    request.write(contextHandler.getContextPath());
                                    if (contextHandler.getVirtualHosts() != null && contextHandler.getVirtualHosts().length > 0) {
                                        stringBuilder = new StringBuilder();
                                        stringBuilder.append(str3);
                                        stringBuilder.append(contextHandler.getVirtualHosts()[0]);
                                        stringBuilder.append(str5);
                                        stringBuilder.append(httpServletRequest.getLocalPort());
                                        request.write(stringBuilder.toString());
                                    }
                                    request.write(str4);
                                    request.write(contextHandler.toString());
                                    if (contextHandler.isFailed()) {
                                        request.write(" [failed]");
                                    }
                                    if (contextHandler.isStopped()) {
                                        request.write(" [stopped]");
                                    }
                                    request.write("</li>\n");
                                }
                                i2++;
                            }
                        }
                        while (i < 10) {
                            request.write("\n<!-- Padding for IE                  -->");
                            i++;
                        }
                        request.write("\n</BODY>\n</HTML>\n");
                        request.flush();
                        httpServletResponse.setContentLength(request.size());
                        str = httpServletResponse.getOutputStream();
                        request.writeTo(str);
                        str.close();
                        return;
                    }
                }
                httpServletResponse.sendError(404);
            }
        }
    }

    public boolean getServeIcon() {
        return this._serveIcon;
    }

    public void setServeIcon(boolean z) {
        this._serveIcon = z;
    }

    public boolean getShowContexts() {
        return this._showContexts;
    }

    public void setShowContexts(boolean z) {
        this._showContexts = z;
    }
}
