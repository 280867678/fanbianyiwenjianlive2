package org.eclipse.jetty.server.handler;

import com.seven.movie.common.utils.IOUtils;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import okhttp3.CertificatePinner;
import org.eclipse.jetty.http.PathMap;
import org.eclipse.jetty.server.AsyncContinuation;
import org.eclipse.jetty.server.Handler;
import org.eclipse.jetty.server.HandlerContainer;
import org.eclipse.jetty.server.Request;
import org.eclipse.jetty.util.LazyList;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;

public class ContextHandlerCollection extends HandlerCollection {
    private static final Logger LOG = Log.getLogger(ContextHandlerCollection.class);
    private Class<? extends ContextHandler> _contextClass = ContextHandler.class;
    private volatile PathMap _contextMap;

    public ContextHandlerCollection() {
        super(true);
    }

    public void mapContexts() {
        HashMap pathMap = new PathMap();
        Handler[] handlers = getHandlers();
        int i = 0;
        while (handlers != null && i < handlers.length) {
            Handler[] handlerArr;
            if (handlers[i] instanceof ContextHandler) {
                handlerArr = new Handler[]{handlers[i]};
            } else if (handlers[i] instanceof HandlerContainer) {
                handlerArr = ((HandlerContainer) handlers[i]).getChildHandlersByClass(ContextHandler.class);
            } else {
                continue;
                i++;
            }
            int i2 = 0;
            while (i2 < handlerArr.length) {
                ContextHandler contextHandler = (ContextHandler) handlerArr[i2];
                Object contextPath = contextHandler.getContextPath();
                if (contextPath != null && contextPath.indexOf(44) < 0) {
                    String str = "*";
                    if (!contextPath.startsWith(str)) {
                        StringBuilder stringBuilder;
                        String str2 = "/";
                        if (!contextPath.startsWith(str2)) {
                            stringBuilder = new StringBuilder();
                            stringBuilder.append(IOUtils.DIR_SEPARATOR_UNIX);
                            stringBuilder.append(contextPath);
                            contextPath = stringBuilder.toString();
                        }
                        if (contextPath.length() > 1) {
                            if (contextPath.endsWith(str2)) {
                                StringBuilder stringBuilder2 = new StringBuilder();
                                stringBuilder2.append(contextPath);
                                stringBuilder2.append(str);
                                contextPath = stringBuilder2.toString();
                            } else {
                                str2 = "/*";
                                if (!contextPath.endsWith(str2)) {
                                    stringBuilder = new StringBuilder();
                                    stringBuilder.append(contextPath);
                                    stringBuilder.append(str2);
                                    contextPath = stringBuilder.toString();
                                }
                            }
                        }
                        Object obj = pathMap.get(contextPath);
                        String[] virtualHosts = contextHandler.getVirtualHosts();
                        Map map;
                        if (virtualHosts != null && virtualHosts.length > 0) {
                            if (obj instanceof Map) {
                                map = (Map) obj;
                            } else {
                                Map hashMap = new HashMap();
                                hashMap.put(str, obj);
                                pathMap.put(contextPath, hashMap);
                                map = hashMap;
                            }
                            for (Object obj2 : virtualHosts) {
                                map.put(obj2, LazyList.add(map.get(obj2), handlers[i]));
                            }
                        } else if (obj instanceof Map) {
                            map = (Map) obj;
                            map.put(str, LazyList.add(map.get(str), handlers[i]));
                        } else {
                            pathMap.put(contextPath, LazyList.add(obj, handlers[i]));
                        }
                        i2++;
                    }
                }
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append("Illegal context spec:");
                stringBuilder3.append(contextPath);
                throw new IllegalArgumentException(stringBuilder3.toString());
            }
            continue;
            i++;
        }
        this._contextMap = pathMap;
    }

    public void setHandlers(Handler[] handlerArr) {
        this._contextMap = null;
        super.setHandlers(handlerArr);
        if (isStarted() != null) {
            mapContexts();
        }
    }

    protected void doStart() throws Exception {
        mapContexts();
        super.doStart();
    }

    public void handle(String str, Request request, HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws IOException, ServletException {
        Handler[] handlers = getHandlers();
        if (handlers != null) {
            if (handlers.length != 0) {
                AsyncContinuation asyncContinuation = request.getAsyncContinuation();
                if (asyncContinuation.isAsync()) {
                    ScopedHandler contextHandler = asyncContinuation.getContextHandler();
                    if (contextHandler != null) {
                        contextHandler.handle(str, request, httpServletRequest, httpServletResponse);
                        return;
                    }
                }
                PathMap pathMap = this._contextMap;
                int i = 0;
                if (pathMap == null || str == null || !str.startsWith("/")) {
                    while (i < handlers.length) {
                        handlers[i].handle(str, request, httpServletRequest, httpServletResponse);
                        if (!request.isHandled()) {
                            i++;
                        } else {
                            return;
                        }
                    }
                }
                Object lazyMatches = pathMap.getLazyMatches(str);
                for (int i2 = 0; i2 < LazyList.size(lazyMatches); i2++) {
                    Object value = ((Entry) LazyList.get(lazyMatches, i2)).getValue();
                    int i3;
                    if (value instanceof Map) {
                        Map map = (Map) value;
                        String normalizeHostname = normalizeHostname(httpServletRequest.getServerName());
                        Object obj = map.get(normalizeHostname);
                        int i4 = 0;
                        while (i4 < LazyList.size(obj)) {
                            ((Handler) LazyList.get(obj, i4)).handle(str, request, httpServletRequest, httpServletResponse);
                            if (!request.isHandled()) {
                                i4++;
                            } else {
                                return;
                            }
                        }
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append(CertificatePinner.WILDCARD);
                        stringBuilder.append(normalizeHostname.substring(normalizeHostname.indexOf(".") + 1));
                        Object obj2 = map.get(stringBuilder.toString());
                        int i5 = 0;
                        while (i5 < LazyList.size(obj2)) {
                            ((Handler) LazyList.get(obj2, i5)).handle(str, request, httpServletRequest, httpServletResponse);
                            if (!request.isHandled()) {
                                i5++;
                            } else {
                                return;
                            }
                        }
                        value = map.get("*");
                        i3 = 0;
                        while (i3 < LazyList.size(value)) {
                            ((Handler) LazyList.get(value, i3)).handle(str, request, httpServletRequest, httpServletResponse);
                            if (!request.isHandled()) {
                                i3++;
                            } else {
                                return;
                            }
                        }
                        continue;
                    } else {
                        i3 = 0;
                        while (i3 < LazyList.size(value)) {
                            ((Handler) LazyList.get(value, i3)).handle(str, request, httpServletRequest, httpServletResponse);
                            if (!request.isHandled()) {
                                i3++;
                            } else {
                                return;
                            }
                        }
                        continue;
                    }
                }
            }
        }
    }

    public ContextHandler addContext(String str, String str2) {
        try {
            ContextHandler contextHandler = (ContextHandler) this._contextClass.newInstance();
            contextHandler.setContextPath(str);
            contextHandler.setResourceBase(str2);
            addHandler(contextHandler);
            return contextHandler;
        } catch (String str3) {
            LOG.debug(str3);
            throw new Error(str3);
        }
    }

    public Class getContextClass() {
        return this._contextClass;
    }

    public void setContextClass(Class cls) {
        if (cls == null || !ContextHandler.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException();
        }
        this._contextClass = cls;
    }

    private String normalizeHostname(String str) {
        if (str == null) {
            return null;
        }
        if (str.endsWith(".")) {
            str = str.substring(0, str.length() - 1);
        }
        return str;
    }
}
