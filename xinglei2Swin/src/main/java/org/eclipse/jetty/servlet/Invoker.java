package org.eclipse.jetty.servlet;

import com.seven.movie.common.utils.IOUtils;
import java.io.IOException;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import javax.servlet.RequestDispatcher;
import javax.servlet.Servlet;
import javax.servlet.ServletException;
import javax.servlet.UnavailableException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletRequestWrapper;
import javax.servlet.http.HttpServletResponse;
import org.eclipse.jetty.server.AbstractHttpConnection;
import org.eclipse.jetty.server.Handler;
import org.eclipse.jetty.server.Request;
import org.eclipse.jetty.server.handler.ContextHandler;
import org.eclipse.jetty.server.handler.ContextHandler.Context;
import org.eclipse.jetty.server.handler.HandlerWrapper;
import org.eclipse.jetty.util.LazyList;
import org.eclipse.jetty.util.URIUtil;
import org.eclipse.jetty.util.component.AbstractLifeCycle;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;

public class Invoker extends HttpServlet {
    private static final Logger LOG = Log.getLogger(Invoker.class);
    private ContextHandler _contextHandler;
    private Entry _invokerEntry;
    private boolean _nonContextServlets;
    private Map _parameters;
    private ServletHandler _servletHandler;
    private boolean _verbose;

    class InvokedRequest extends HttpServletRequestWrapper {
        boolean _included;
        String _pathInfo;
        String _servletPath;

        InvokedRequest(HttpServletRequest httpServletRequest, boolean z, String str, String str2, String str3) {
            super(httpServletRequest);
            this._included = z;
            this._servletPath = URIUtil.addPaths(str2, str);
            this._pathInfo = str3.substring(str.length() + 1);
            if (this._pathInfo.length() == null) {
                this._pathInfo = null;
            }
        }

        public String getServletPath() {
            if (this._included) {
                return super.getServletPath();
            }
            return this._servletPath;
        }

        public String getPathInfo() {
            if (this._included) {
                return super.getPathInfo();
            }
            return this._pathInfo;
        }

        public Object getAttribute(String str) {
            if (this._included) {
                if (str.equals(RequestDispatcher.INCLUDE_REQUEST_URI)) {
                    return URIUtil.addPaths(URIUtil.addPaths(getContextPath(), this._servletPath), this._pathInfo);
                }
                if (str.equals(RequestDispatcher.INCLUDE_PATH_INFO)) {
                    return this._pathInfo;
                }
                if (str.equals(RequestDispatcher.INCLUDE_SERVLET_PATH)) {
                    return this._servletPath;
                }
            }
            return super.getAttribute(str);
        }
    }

    public void init() {
        this._contextHandler = ((Context) getServletContext()).getContextHandler();
        Handler handler = this._contextHandler.getHandler();
        while (handler != null && !(handler instanceof ServletHandler) && (handler instanceof HandlerWrapper)) {
            handler = ((HandlerWrapper) handler).getHandler();
        }
        this._servletHandler = (ServletHandler) handler;
        Enumeration initParameterNames = getInitParameterNames();
        while (initParameterNames.hasMoreElements()) {
            String str = (String) initParameterNames.nextElement();
            String initParameter = getInitParameter(str);
            String toLowerCase = initParameter.toLowerCase(Locale.ENGLISH);
            boolean z = true;
            String str2 = "t";
            if ("nonContextServlets".equals(str)) {
                boolean z2 = initParameter.length() > 0 && toLowerCase.startsWith(str2);
                this._nonContextServlets = z2;
            }
            if ("verbose".equals(str)) {
                if (initParameter.length() <= 0 || !toLowerCase.startsWith(str2)) {
                    z = false;
                }
                this._verbose = z;
            } else {
                if (this._parameters == null) {
                    this._parameters = new HashMap();
                }
                this._parameters.put(str, initParameter);
            }
        }
    }

    protected void service(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws ServletException, IOException {
        String servletPath;
        boolean z;
        String str = (String) httpServletRequest.getAttribute(RequestDispatcher.INCLUDE_SERVLET_PATH);
        int i = 1;
        if (str == null) {
            servletPath = httpServletRequest.getServletPath();
            z = false;
        } else {
            servletPath = str;
            z = true;
        }
        str = (String) httpServletRequest.getAttribute(RequestDispatcher.INCLUDE_PATH_INFO);
        if (str == null) {
            str = httpServletRequest.getPathInfo();
        }
        String str2 = str;
        if (str2 != null) {
            if (str2.length() > 1) {
                String str3;
                ServletHolder servletHolder;
                if (str2.charAt(0) != IOUtils.DIR_SEPARATOR_UNIX) {
                    i = 0;
                }
                int indexOf = str2.indexOf(47, i);
                String substring = indexOf < 0 ? str2.substring(i) : str2.substring(i, indexOf);
                ServletHolder holder = getHolder(this._servletHandler.getServlets(), substring);
                ServletHandler servletHandler;
                if (holder != null) {
                    StringBuilder stringBuilder;
                    if (LOG.isDebugEnabled()) {
                        Logger logger = LOG;
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("Adding servlet mapping for named servlet:");
                        stringBuilder.append(substring);
                        stringBuilder.append(":");
                        stringBuilder.append(URIUtil.addPaths(servletPath, substring));
                        stringBuilder.append("/*");
                        logger.debug(stringBuilder.toString(), new Object[0]);
                    }
                    ServletMapping servletMapping = new ServletMapping();
                    servletMapping.setServletName(substring);
                    stringBuilder = new StringBuilder();
                    stringBuilder.append(URIUtil.addPaths(servletPath, substring));
                    stringBuilder.append("/*");
                    servletMapping.setPathSpec(stringBuilder.toString());
                    servletHandler = this._servletHandler;
                    servletHandler.setServletMappings((ServletMapping[]) LazyList.addToArray(servletHandler.getServletMappings(), servletMapping, ServletMapping.class));
                    str3 = substring;
                    servletHolder = holder;
                } else {
                    if (substring.endsWith(".class")) {
                        substring = substring.substring(0, substring.length() - 6);
                    }
                    if (substring != null) {
                        if (substring.length() != 0) {
                            ServletHolder servletHolder2;
                            synchronized (this._servletHandler) {
                                this._invokerEntry = this._servletHandler.getHolderEntry(servletPath);
                                String addPaths = URIUtil.addPaths(servletPath, substring);
                                Entry holderEntry = this._servletHandler.getHolderEntry(addPaths);
                                if (holderEntry == null || holderEntry.equals(this._invokerEntry)) {
                                    StringBuilder stringBuilder2;
                                    if (LOG.isDebugEnabled()) {
                                        Logger logger2 = LOG;
                                        stringBuilder2 = new StringBuilder();
                                        stringBuilder2.append("Making new servlet=");
                                        stringBuilder2.append(substring);
                                        stringBuilder2.append(" with path=");
                                        stringBuilder2.append(addPaths);
                                        stringBuilder2.append("/*");
                                        logger2.debug(stringBuilder2.toString(), new Object[0]);
                                    }
                                    servletHandler = this._servletHandler;
                                    stringBuilder2 = new StringBuilder();
                                    stringBuilder2.append(addPaths);
                                    stringBuilder2.append("/*");
                                    AbstractLifeCycle addServletWithMapping = servletHandler.addServletWithMapping(substring, stringBuilder2.toString());
                                    if (this._parameters != null) {
                                        addServletWithMapping.setInitParameters(this._parameters);
                                    }
                                    try {
                                        addServletWithMapping.start();
                                        if (!this._nonContextServlets) {
                                            Servlet servlet = addServletWithMapping.getServlet();
                                            if (this._contextHandler.getClassLoader() != servlet.getClass().getClassLoader()) {
                                                addServletWithMapping.stop();
                                                httpServletResponse = LOG;
                                                StringBuilder stringBuilder3 = new StringBuilder();
                                                stringBuilder3.append("Dynamic servlet ");
                                                stringBuilder3.append(servlet);
                                                stringBuilder3.append(" not loaded from context ");
                                                stringBuilder3.append(httpServletRequest.getContextPath());
                                                httpServletResponse.warn(stringBuilder3.toString(), new Object[0]);
                                                throw new UnavailableException("Not in context");
                                            }
                                        }
                                        if (this._verbose && LOG.isDebugEnabled()) {
                                            Logger logger3 = LOG;
                                            StringBuilder stringBuilder4 = new StringBuilder();
                                            stringBuilder4.append("Dynamic load '");
                                            stringBuilder4.append(substring);
                                            stringBuilder4.append("' at ");
                                            stringBuilder4.append(addPaths);
                                            logger3.debug(stringBuilder4.toString(), new Object[0]);
                                        }
                                        servletHolder2 = addServletWithMapping;
                                    } catch (HttpServletRequest httpServletRequest2) {
                                        LOG.debug(httpServletRequest2);
                                        throw new UnavailableException(httpServletRequest2.toString());
                                    } catch (HttpServletResponse httpServletResponse2) {
                                        LOG.ignore(httpServletResponse2);
                                    }
                                } else {
                                    servletHolder2 = (ServletHolder) holderEntry.getValue();
                                }
                            }
                            str3 = substring;
                            servletHolder = servletHolder2;
                        }
                    }
                    httpServletResponse2.sendError(404);
                    return;
                }
                if (servletHolder != null) {
                    servletHolder.handle(httpServletRequest2 instanceof Request ? (Request) httpServletRequest2 : AbstractHttpConnection.getCurrentConnection().getRequest(), new InvokedRequest(httpServletRequest2, z, str3, servletPath, str2), httpServletResponse2);
                } else {
                    httpServletRequest2 = LOG;
                    StringBuilder stringBuilder5 = new StringBuilder();
                    stringBuilder5.append("Can't find holder for servlet: ");
                    stringBuilder5.append(str3);
                    httpServletRequest2.info(stringBuilder5.toString(), new Object[0]);
                    httpServletResponse2.sendError(404);
                }
                return;
            }
        }
        httpServletResponse2.sendError(404);
    }

    private ServletHolder getHolder(ServletHolder[] servletHolderArr, String str) {
        ServletHolder servletHolder = null;
        if (servletHolderArr == null) {
            return null;
        }
        int i = 0;
        while (servletHolder == null && i < servletHolderArr.length) {
            if (servletHolderArr[i].getName().equals(str)) {
                servletHolder = servletHolderArr[i];
            }
            i++;
        }
        return servletHolder;
    }
}
