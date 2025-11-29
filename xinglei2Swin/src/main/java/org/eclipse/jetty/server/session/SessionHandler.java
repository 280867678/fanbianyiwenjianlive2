package org.eclipse.jetty.server.session;

import com.seven.movie.common.utils.IOUtils;
import java.io.IOException;
import java.util.EnumSet;
import java.util.EventListener;
import javax.servlet.DispatcherType;
import javax.servlet.ServletException;
import javax.servlet.SessionTrackingMode;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import org.eclipse.jetty.http.HttpCookie;
import org.eclipse.jetty.server.Handler;
import org.eclipse.jetty.server.Request;
import org.eclipse.jetty.server.Server;
import org.eclipse.jetty.server.SessionManager;
import org.eclipse.jetty.server.handler.ScopedHandler;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;

public class SessionHandler extends ScopedHandler {
    public static final EnumSet<SessionTrackingMode> DEFAULT_TRACKING = EnumSet.of(SessionTrackingMode.COOKIE, SessionTrackingMode.URL);
    static final Logger LOG = Log.getLogger("org.eclipse.jetty.server.session");
    private SessionManager _sessionManager;

    public SessionHandler() {
        this(new HashSessionManager());
    }

    public SessionHandler(SessionManager sessionManager) {
        setSessionManager(sessionManager);
    }

    public SessionManager getSessionManager() {
        return this._sessionManager;
    }

    public void setSessionManager(SessionManager sessionManager) {
        if (isStarted()) {
            throw new IllegalStateException();
        }
        SessionManager sessionManager2 = this._sessionManager;
        if (getServer() != null) {
            getServer().getContainer().update(this, sessionManager2, sessionManager, "sessionManager", true);
        }
        if (sessionManager != null) {
            sessionManager.setSessionHandler(this);
        }
        this._sessionManager = sessionManager;
        if (sessionManager2 != null) {
            sessionManager2.setSessionHandler(null);
        }
    }

    public void setServer(Server server) {
        Server server2 = getServer();
        if (!(server2 == null || server2 == server)) {
            server2.getContainer().update(this, this._sessionManager, null, "sessionManager", true);
        }
        super.setServer(server);
        if (server != null && server != server2) {
            server.getContainer().update(this, null, this._sessionManager, "sessionManager", true);
        }
    }

    protected void doStart() throws Exception {
        this._sessionManager.start();
        super.doStart();
    }

    protected void doStop() throws Exception {
        this._sessionManager.stop();
        super.doStop();
    }

    public void doScope(String str, Request request, HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws IOException, ServletException {
        SessionManager sessionManager;
        HttpSession session;
        Object obj = null;
        try {
            sessionManager = request.getSessionManager();
            try {
                session = request.getSession(false);
            } catch (Throwable th) {
                str = th;
                session = null;
                if (obj != null) {
                    this._sessionManager.complete(obj);
                }
                httpServletRequest = request.getSession(false);
                if (!(httpServletRequest == null || session != null || httpServletRequest == obj)) {
                    this._sessionManager.complete(httpServletRequest);
                }
                if (!(sessionManager == null || sessionManager == this._sessionManager)) {
                    request.setSessionManager(sessionManager);
                    request.setSession(session);
                }
                throw str;
            }
            try {
                Object session2;
                if (sessionManager != this._sessionManager) {
                    request.setSessionManager(this._sessionManager);
                    request.setSession(null);
                    checkRequestedSessionId(request, httpServletRequest);
                }
                if (this._sessionManager != null) {
                    session2 = request.getSession(false);
                    if (session2 == null) {
                        session2 = request.recoverNewSession(this._sessionManager);
                        if (session2 != null) {
                            request.setSession(session2);
                        }
                    } else if (session2 != session) {
                        try {
                            HttpCookie access = this._sessionManager.access(session2, httpServletRequest.isSecure());
                            if (access != null) {
                                request.getResponse().addCookie(access);
                            }
                            obj = session2;
                        } catch (Throwable th2) {
                            str = th2;
                            obj = session2;
                            if (obj != null) {
                                this._sessionManager.complete(obj);
                            }
                            httpServletRequest = request.getSession(false);
                            this._sessionManager.complete(httpServletRequest);
                            request.setSessionManager(sessionManager);
                            request.setSession(session);
                            throw str;
                        }
                    }
                }
                session2 = null;
                if (LOG.isDebugEnabled()) {
                    Logger logger = LOG;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("sessionManager=");
                    stringBuilder.append(this._sessionManager);
                    logger.debug(stringBuilder.toString(), new Object[0]);
                    logger = LOG;
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("session=");
                    stringBuilder.append(session2);
                    logger.debug(stringBuilder.toString(), new Object[0]);
                }
                if (this._nextScope != null) {
                    this._nextScope.doScope(str, request, httpServletRequest, httpServletResponse);
                } else if (this._outerScope != null) {
                    this._outerScope.doHandle(str, request, httpServletRequest, httpServletResponse);
                } else {
                    doHandle(str, request, httpServletRequest, httpServletResponse);
                }
                if (obj != null) {
                    this._sessionManager.complete(obj);
                }
                str = request.getSession(false);
                if (!(str == null || session != null || str == obj)) {
                    this._sessionManager.complete(str);
                }
                if (sessionManager != null && sessionManager != this._sessionManager) {
                    request.setSessionManager(sessionManager);
                    request.setSession(session);
                }
            } catch (Throwable th3) {
                str = th3;
                if (obj != null) {
                    this._sessionManager.complete(obj);
                }
                httpServletRequest = request.getSession(false);
                this._sessionManager.complete(httpServletRequest);
                request.setSessionManager(sessionManager);
                request.setSession(session);
                throw str;
            }
        } catch (Throwable th4) {
            str = th4;
            sessionManager = null;
            session = sessionManager;
            if (obj != null) {
                this._sessionManager.complete(obj);
            }
            httpServletRequest = request.getSession(false);
            this._sessionManager.complete(httpServletRequest);
            request.setSessionManager(sessionManager);
            request.setSession(session);
            throw str;
        }
    }

    public void doHandle(String str, Request request, HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws IOException, ServletException {
        if (never()) {
            nextHandle(str, request, httpServletRequest, httpServletResponse);
            return;
        }
        ScopedHandler scopedHandler = this._nextScope;
        if (scopedHandler == null || scopedHandler != this._handler) {
            Handler handler = this._handler;
            if (handler != null) {
                handler.handle(str, request, httpServletRequest, httpServletResponse);
                return;
            }
            return;
        }
        scopedHandler.doHandle(str, request, httpServletRequest, httpServletResponse);
    }

    protected void checkRequestedSessionId(Request request, HttpServletRequest httpServletRequest) {
        String requestedSessionId = httpServletRequest.getRequestedSessionId();
        SessionManager sessionManager = getSessionManager();
        if (requestedSessionId != null && sessionManager != null) {
            httpServletRequest = sessionManager.getHttpSession(requestedSessionId);
            if (httpServletRequest != null && sessionManager.isValid(httpServletRequest)) {
                request.setSession(httpServletRequest);
            }
        } else if (DispatcherType.REQUEST.equals(request.getDispatcherType())) {
            String name;
            int i;
            Object obj;
            int indexOf;
            char charAt;
            HttpSession httpSession = null;
            boolean z = true;
            if (this._sessionManager.isUsingCookies()) {
                Cookie[] cookies = httpServletRequest.getCookies();
                if (cookies != null && cookies.length > 0) {
                    name = sessionManager.getSessionCookieConfig().getName();
                    String str = requestedSessionId;
                    HttpSession httpSession2 = null;
                    Object obj2 = null;
                    for (i = 0; i < cookies.length; i++) {
                        if (name.equalsIgnoreCase(cookies[i].getName())) {
                            String value = cookies[i].getValue();
                            LOG.debug("Got Session ID {} from cookie", new Object[]{value});
                            if (value != null) {
                                HttpSession httpSession3 = sessionManager.getHttpSession(value);
                                if (httpSession3 != null && sessionManager.isValid(httpSession3)) {
                                    requestedSessionId = value;
                                    httpSession = httpSession3;
                                    obj = 1;
                                    break;
                                }
                                httpSession2 = httpSession3;
                            } else {
                                LOG.warn("null session id from cookie", new Object[0]);
                            }
                            str = value;
                            obj2 = 1;
                        }
                    }
                    obj = obj2;
                    requestedSessionId = str;
                    httpSession = httpSession2;
                    if (requestedSessionId == null || r2 == null) {
                        httpServletRequest = httpServletRequest.getRequestURI();
                        name = sessionManager.getSessionIdPathParameterNamePrefix();
                        if (name != null) {
                            indexOf = httpServletRequest.indexOf(name);
                            if (indexOf >= 0) {
                                indexOf += name.length();
                                i = indexOf;
                                while (i < httpServletRequest.length()) {
                                    charAt = httpServletRequest.charAt(i);
                                    if (charAt == ';' || charAt == '#' || charAt == '?') {
                                        break;
                                    } else if (charAt == IOUtils.DIR_SEPARATOR_UNIX) {
                                        break;
                                    } else {
                                        i++;
                                    }
                                }
                                requestedSessionId = httpServletRequest.substring(indexOf, i);
                                httpSession = sessionManager.getHttpSession(requestedSessionId);
                                if (LOG.isDebugEnabled() != null) {
                                    LOG.debug("Got Session ID {} from URL", new Object[]{requestedSessionId});
                                }
                                obj = null;
                            }
                        }
                    }
                    request.setRequestedSessionId(requestedSessionId);
                    if (requestedSessionId != null || r3 == null) {
                        z = false;
                    }
                    request.setRequestedSessionIdFromCookie(z);
                    if (!(httpSession == null || sessionManager.isValid(httpSession) == null)) {
                        request.setSession(httpSession);
                    }
                }
            }
            obj = null;
            httpServletRequest = httpServletRequest.getRequestURI();
            name = sessionManager.getSessionIdPathParameterNamePrefix();
            if (name != null) {
                indexOf = httpServletRequest.indexOf(name);
                if (indexOf >= 0) {
                    indexOf += name.length();
                    i = indexOf;
                    while (i < httpServletRequest.length()) {
                        charAt = httpServletRequest.charAt(i);
                        if (charAt == IOUtils.DIR_SEPARATOR_UNIX) {
                            break;
                        }
                        i++;
                    }
                    requestedSessionId = httpServletRequest.substring(indexOf, i);
                    httpSession = sessionManager.getHttpSession(requestedSessionId);
                    if (LOG.isDebugEnabled() != null) {
                        LOG.debug("Got Session ID {} from URL", new Object[]{requestedSessionId});
                    }
                    obj = null;
                }
            }
            request.setRequestedSessionId(requestedSessionId);
            if (requestedSessionId != null) {
            }
            z = false;
            request.setRequestedSessionIdFromCookie(z);
            request.setSession(httpSession);
        }
    }

    public void addEventListener(EventListener eventListener) {
        SessionManager sessionManager = this._sessionManager;
        if (sessionManager != null) {
            sessionManager.addEventListener(eventListener);
        }
    }

    public void clearEventListeners() {
        SessionManager sessionManager = this._sessionManager;
        if (sessionManager != null) {
            sessionManager.clearEventListeners();
        }
    }
}
