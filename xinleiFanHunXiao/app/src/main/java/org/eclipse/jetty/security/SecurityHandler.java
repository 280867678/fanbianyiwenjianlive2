package org.eclipse.jetty.security;

import java.io.IOException;
import java.security.Principal;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.servlet.DispatcherType;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSessionEvent;
import javax.servlet.http.HttpSessionListener;
import org.eclipse.jetty.security.Authenticator;
import org.eclipse.jetty.security.authentication.DeferredAuthentication;
import org.eclipse.jetty.server.AbstractHttpConnection;
import org.eclipse.jetty.server.Authentication;
import org.eclipse.jetty.server.Handler;
import org.eclipse.jetty.server.Request;
import org.eclipse.jetty.server.Response;
import org.eclipse.jetty.server.UserIdentity;
import org.eclipse.jetty.server.handler.ContextHandler;
import org.eclipse.jetty.server.handler.HandlerWrapper;
import org.eclipse.jetty.server.session.AbstractSessionManager;
import org.eclipse.jetty.util.component.LifeCycle;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;

/* loaded from: classes6.dex */
public abstract class SecurityHandler extends HandlerWrapper implements Authenticator.AuthConfiguration {
    private String _authMethod;
    private Authenticator _authenticator;
    private IdentityService _identityService;
    private LoginService _loginService;
    private boolean _loginServiceShared;
    private String _realmName;
    private static final Logger LOG = Log.getLogger(SecurityHandler.class);
    public static Principal __NO_USER = new Principal() { // from class: org.eclipse.jetty.security.SecurityHandler.2
        @Override // java.security.Principal
        public String getName() {
            return null;
        }

        @Override // java.security.Principal
        public String toString() {
            return "No User";
        }
    };
    public static Principal __NOBODY = new Principal() { // from class: org.eclipse.jetty.security.SecurityHandler.3
        @Override // java.security.Principal
        public String getName() {
            return "Nobody";
        }

        @Override // java.security.Principal
        public String toString() {
            return getName();
        }
    };
    private boolean _checkWelcomeFiles = false;
    private Authenticator.Factory _authenticatorFactory = new DefaultAuthenticatorFactory();
    private final Map<String, String> _initParameters = new HashMap();
    private boolean _renewSession = true;

    protected abstract boolean checkUserDataPermissions(String str, Request request, Response response, Object obj) throws IOException;

    protected abstract boolean checkWebResourcePermissions(String str, Request request, Response response, Object obj, UserIdentity userIdentity) throws IOException;

    protected abstract boolean isAuthMandatory(Request request, Response response, Object obj);

    protected abstract Object prepareConstraintInfo(String str, Request request);

    @Override // org.eclipse.jetty.security.Authenticator.AuthConfiguration
    public IdentityService getIdentityService() {
        return this._identityService;
    }

    public void setIdentityService(IdentityService identityService) {
        if (!isStarted()) {
            this._identityService = identityService;
            return;
        }
        throw new IllegalStateException("Started");
    }

    @Override // org.eclipse.jetty.security.Authenticator.AuthConfiguration
    public LoginService getLoginService() {
        return this._loginService;
    }

    public void setLoginService(LoginService loginService) {
        if (!isStarted()) {
            this._loginService = loginService;
            this._loginServiceShared = false;
            return;
        }
        throw new IllegalStateException("Started");
    }

    public Authenticator getAuthenticator() {
        return this._authenticator;
    }

    public void setAuthenticator(Authenticator authenticator) {
        if (!isStarted()) {
            this._authenticator = authenticator;
            return;
        }
        throw new IllegalStateException("Started");
    }

    public Authenticator.Factory getAuthenticatorFactory() {
        return this._authenticatorFactory;
    }

    public void setAuthenticatorFactory(Authenticator.Factory factory) {
        if (!isRunning()) {
            this._authenticatorFactory = factory;
            return;
        }
        throw new IllegalStateException("running");
    }

    @Override // org.eclipse.jetty.security.Authenticator.AuthConfiguration
    public String getRealmName() {
        return this._realmName;
    }

    public void setRealmName(String str) {
        if (!isRunning()) {
            this._realmName = str;
            return;
        }
        throw new IllegalStateException("running");
    }

    @Override // org.eclipse.jetty.security.Authenticator.AuthConfiguration
    public String getAuthMethod() {
        return this._authMethod;
    }

    public void setAuthMethod(String str) {
        if (!isRunning()) {
            this._authMethod = str;
            return;
        }
        throw new IllegalStateException("running");
    }

    public boolean isCheckWelcomeFiles() {
        return this._checkWelcomeFiles;
    }

    public void setCheckWelcomeFiles(boolean z) {
        if (!isRunning()) {
            this._checkWelcomeFiles = z;
            return;
        }
        throw new IllegalStateException("running");
    }

    @Override // org.eclipse.jetty.security.Authenticator.AuthConfiguration
    public String getInitParameter(String str) {
        return this._initParameters.get(str);
    }

    @Override // org.eclipse.jetty.security.Authenticator.AuthConfiguration
    public Set<String> getInitParameterNames() {
        return this._initParameters.keySet();
    }

    public String setInitParameter(String str, String str2) {
        if (!isRunning()) {
            return this._initParameters.put(str, str2);
        }
        throw new IllegalStateException("running");
    }

    protected LoginService findLoginService() {
        List<LoginService> beans = getServer().getBeans(LoginService.class);
        String realmName = getRealmName();
        if (realmName != null) {
            for (LoginService loginService : beans) {
                if (loginService.getName() != null && loginService.getName().equals(realmName)) {
                    return loginService;
                }
            }
            return null;
        } else if (beans.size() == 1) {
            return (LoginService) beans.get(0);
        } else {
            return null;
        }
    }

    protected IdentityService findIdentityService() {
        return (IdentityService) getServer().getBean(IdentityService.class);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.server.handler.HandlerWrapper, org.eclipse.jetty.server.handler.AbstractHandler, org.eclipse.jetty.util.component.AggregateLifeCycle, org.eclipse.jetty.util.component.AbstractLifeCycle
    public void doStart() throws Exception {
        Authenticator.Factory factory;
        ContextHandler.Context currentContext = ContextHandler.getCurrentContext();
        if (currentContext != null) {
            Enumeration initParameterNames = currentContext.getInitParameterNames();
            while (initParameterNames != null && initParameterNames.hasMoreElements()) {
                String str = (String) initParameterNames.nextElement();
                if (str.startsWith("org.eclipse.jetty.security.") && getInitParameter(str) == null) {
                    setInitParameter(str, currentContext.getInitParameter(str));
                }
            }
            currentContext.getContextHandler().addEventListener(new HttpSessionListener() { // from class: org.eclipse.jetty.security.SecurityHandler.1
                @Override // javax.servlet.http.HttpSessionListener
                public void sessionDestroyed(HttpSessionEvent httpSessionEvent) {
                }

                @Override // javax.servlet.http.HttpSessionListener
                public void sessionCreated(HttpSessionEvent httpSessionEvent) {
                    Request request;
                    AbstractHttpConnection currentConnection = AbstractHttpConnection.getCurrentConnection();
                    if (currentConnection != null && (request = currentConnection.getRequest()) != null && request.isSecure()) {
                        httpSessionEvent.getSession().setAttribute(AbstractSessionManager.SESSION_KNOWN_ONLY_TO_AUTHENTICATED, Boolean.TRUE);
                    }
                }
            });
        }
        if (this._loginService == null) {
            this._loginService = findLoginService();
            if (this._loginService != null) {
                this._loginServiceShared = true;
            }
        }
        if (this._identityService == null) {
            LoginService loginService = this._loginService;
            if (loginService != null) {
                this._identityService = loginService.getIdentityService();
            }
            if (this._identityService == null) {
                this._identityService = findIdentityService();
            }
            if (this._identityService == null && this._realmName != null) {
                this._identityService = new DefaultIdentityService();
            }
        }
        LoginService loginService2 = this._loginService;
        if (loginService2 != null) {
            if (loginService2.getIdentityService() == null) {
                this._loginService.setIdentityService(this._identityService);
            } else if (this._loginService.getIdentityService() != this._identityService) {
                throw new IllegalStateException("LoginService has different IdentityService to " + this);
            }
        }
        if (!this._loginServiceShared) {
            LoginService loginService3 = this._loginService;
            if (loginService3 instanceof LifeCycle) {
                ((LifeCycle) loginService3).start();
            }
        }
        if (!(this._authenticator != null || (factory = this._authenticatorFactory) == null || this._identityService == null)) {
            this._authenticator = factory.getAuthenticator(getServer(), ContextHandler.getCurrentContext(), this, this._identityService, this._loginService);
            Authenticator authenticator = this._authenticator;
            if (authenticator != null) {
                this._authMethod = authenticator.getAuthMethod();
            }
        }
        Authenticator authenticator2 = this._authenticator;
        if (authenticator2 != null) {
            authenticator2.setConfiguration(this);
            Authenticator authenticator3 = this._authenticator;
            if (authenticator3 instanceof LifeCycle) {
                ((LifeCycle) authenticator3).start();
            }
        } else if (this._realmName != null) {
            Logger logger = LOG;
            logger.warn("No ServerAuthentication for " + this, new Object[0]);
            throw new IllegalStateException("No ServerAuthentication");
        }
        super.doStart();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.server.handler.HandlerWrapper, org.eclipse.jetty.server.handler.AbstractHandler, org.eclipse.jetty.util.component.AggregateLifeCycle, org.eclipse.jetty.util.component.AbstractLifeCycle
    public void doStop() throws Exception {
        super.doStop();
        if (!this._loginServiceShared) {
            LoginService loginService = this._loginService;
            if (loginService instanceof LifeCycle) {
                ((LifeCycle) loginService).stop();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: org.eclipse.jetty.security.SecurityHandler$4  reason: invalid class name */
    /* loaded from: classes6.dex */
    public static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] $SwitchMap$javax$servlet$DispatcherType = new int[DispatcherType.values().length];

        static {
            try {
                $SwitchMap$javax$servlet$DispatcherType[DispatcherType.REQUEST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$javax$servlet$DispatcherType[DispatcherType.ASYNC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$javax$servlet$DispatcherType[DispatcherType.FORWARD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    protected boolean checkSecurity(Request request) {
        int i = AnonymousClass4.$SwitchMap$javax$servlet$DispatcherType[request.getDispatcherType().ordinal()];
        if (i == 1 || i == 2) {
            return true;
        }
        if (i != 3 || !this._checkWelcomeFiles || request.getAttribute("org.eclipse.jetty.server.welcome") == null) {
            return false;
        }
        request.removeAttribute("org.eclipse.jetty.server.welcome");
        return true;
    }

    @Override // org.eclipse.jetty.security.Authenticator.AuthConfiguration
    public boolean isSessionRenewedOnAuthentication() {
        return this._renewSession;
    }

    public void setSessionRenewedOnAuthentication(boolean z) {
        this._renewSession = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [org.eclipse.jetty.security.IdentityService] */
    /* JADX WARN: Type inference failed for: r0v8, types: [org.eclipse.jetty.security.IdentityService] */
    /* JADX WARN: Type inference failed for: r1v1, types: [org.eclipse.jetty.security.IdentityService] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v20, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v41 */
    /* JADX WARN: Type inference failed for: r1v42 */
    /* JADX WARN: Type inference failed for: r1v43 */
    /* JADX WARN: Type inference failed for: r1v44 */
    /* JADX WARN: Type inference failed for: r1v45 */
    /* JADX WARN: Type inference failed for: r1v46 */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Unknown variable types count: 3 */
    @Override // org.eclipse.jetty.server.handler.HandlerWrapper, org.eclipse.jetty.server.Handler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void handle(String str, Request request, HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws IOException, ServletException {
        Throwable th;
        ServerAuthException e;
        Authentication.User user;
        Object obj;
        HttpServletRequest httpServletRequest2 = httpServletRequest;
        HttpServletResponse httpServletResponse2 = httpServletResponse;
        Response response = request.getResponse();
        Handler handler = getHandler();
        if (handler != null) {
            Authenticator authenticator = this._authenticator;
            if (checkSecurity(request)) {
                Object prepareConstraintInfo = prepareConstraintInfo(str, request);
                if (checkUserDataPermissions(str, request, response, prepareConstraintInfo)) {
                    boolean isAuthMandatory = isAuthMandatory(request, response, prepareConstraintInfo);
                    if (!isAuthMandatory || authenticator != null) {
                        Object obj2 = 0;
                        obj2 = 0;
                        obj2 = 0;
                        try {
                            try {
                                Authentication authentication = request.getAuthentication();
                                if (authentication == null || authentication == Authentication.NOT_CHECKED) {
                                    authentication = authenticator == null ? Authentication.UNAUTHENTICATED : authenticator.validateRequest(httpServletRequest2, httpServletResponse2, isAuthMandatory);
                                }
                                if (authentication instanceof Authentication.Wrapped) {
                                    httpServletRequest2 = ((Authentication.Wrapped) authentication).getHttpServletRequest();
                                    httpServletResponse2 = ((Authentication.Wrapped) authentication).getHttpServletResponse();
                                }
                                try {
                                    if (authentication instanceof Authentication.ResponseSent) {
                                        request.setHandled(true);
                                        obj2 = 0;
                                    } else {
                                        obj2 = authentication instanceof Authentication.User;
                                        try {
                                            if (obj2 != 0) {
                                                Authentication.User user2 = (Authentication.User) authentication;
                                                request.setAuthentication(authentication);
                                                Object associate = this._identityService != null ? this._identityService.associate(user2.getUserIdentity()) : null;
                                                if (isAuthMandatory) {
                                                    try {
                                                        user = user2;
                                                        try {
                                                            if (!checkWebResourcePermissions(str, request, response, prepareConstraintInfo, user2.getUserIdentity())) {
                                                                httpServletResponse2.sendError(403, "!role");
                                                                request.setHandled(true);
                                                                IdentityService identityService = this._identityService;
                                                                if (identityService != null) {
                                                                    identityService.disassociate(associate);
                                                                    return;
                                                                }
                                                                return;
                                                            }
                                                            obj = associate;
                                                        } catch (ServerAuthException e2) {
                                                            e = e2;
                                                            obj2 = associate;
                                                            httpServletResponse2.sendError(500, e.getMessage());
                                                            ?? r0 = this._identityService;
                                                            if (r0 != 0) {
                                                                r0.disassociate(obj2);
                                                                return;
                                                            }
                                                            return;
                                                        } catch (Throwable th2) {
                                                            th = th2;
                                                            obj2 = associate;
                                                            ?? r1 = this._identityService;
                                                            if (r1 != 0) {
                                                                r1.disassociate(obj2);
                                                            }
                                                            throw th;
                                                        }
                                                    } catch (ServerAuthException e3) {
                                                        e = e3;
                                                        obj2 = associate;
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                        obj2 = associate;
                                                    }
                                                } else {
                                                    user = user2;
                                                    obj = associate;
                                                }
                                                handler.handle(str, request, httpServletRequest2, httpServletResponse2);
                                                obj2 = obj;
                                                if (authenticator != null) {
                                                    authenticator.secureResponse(httpServletRequest2, httpServletResponse2, isAuthMandatory, user);
                                                    obj2 = obj;
                                                }
                                            } else if (authentication instanceof Authentication.Deferred) {
                                                DeferredAuthentication deferredAuthentication = (DeferredAuthentication) authentication;
                                                request.setAuthentication(authentication);
                                                try {
                                                    handler.handle(str, request, httpServletRequest2, httpServletResponse2);
                                                    obj2 = deferredAuthentication.getPreviousAssociation();
                                                    if (authenticator != null) {
                                                        Authentication authentication2 = request.getAuthentication();
                                                        if (authentication2 instanceof Authentication.User) {
                                                            authenticator.secureResponse(httpServletRequest2, httpServletResponse2, isAuthMandatory, (Authentication.User) authentication2);
                                                            obj2 = obj2;
                                                        } else {
                                                            authenticator.secureResponse(httpServletRequest2, httpServletResponse2, isAuthMandatory, null);
                                                            obj2 = obj2;
                                                        }
                                                    }
                                                } catch (Throwable th4) {
                                                    deferredAuthentication.getPreviousAssociation();
                                                    throw th4;
                                                }
                                            } else {
                                                request.setAuthentication(authentication);
                                                Object associate2 = this._identityService != null ? this._identityService.associate(null) : null;
                                                handler.handle(str, request, httpServletRequest2, httpServletResponse2);
                                                obj2 = associate2;
                                                if (authenticator != null) {
                                                    authenticator.secureResponse(httpServletRequest2, httpServletResponse2, isAuthMandatory, null);
                                                    obj2 = associate2;
                                                }
                                            }
                                        } catch (ServerAuthException e4) {
                                            e = e4;
                                        } catch (Throwable th5) {
                                            th = th5;
                                        }
                                    }
                                    ?? r02 = this._identityService;
                                    if (r02 != 0) {
                                        r02.disassociate(obj2);
                                    }
                                } catch (ServerAuthException e5) {
                                    e = e5;
                                }
                            } catch (Throwable th6) {
                                th = th6;
                            }
                        } catch (ServerAuthException e6) {
                            e = e6;
                            httpServletResponse2 = httpServletResponse2;
                        }
                    } else {
                        LOG.warn("No authenticator for: " + prepareConstraintInfo, new Object[0]);
                        if (!request.isHandled()) {
                            httpServletResponse2.sendError(403);
                            request.setHandled(true);
                        }
                    }
                } else if (!request.isHandled()) {
                    httpServletResponse2.sendError(403);
                    request.setHandled(true);
                }
            } else {
                handler.handle(str, request, httpServletRequest2, httpServletResponse2);
            }
        }
    }

    public static SecurityHandler getCurrentSecurityHandler() {
        ContextHandler.Context currentContext = ContextHandler.getCurrentContext();
        if (currentContext == null) {
            return null;
        }
        return (SecurityHandler) currentContext.getContextHandler().getChildHandlerByClass(SecurityHandler.class);
    }

    public void logout(Authentication.User user) {
        LOG.debug("logout {}", user);
        LoginService loginService = getLoginService();
        if (loginService != null) {
            loginService.logout(user.getUserIdentity());
        }
        IdentityService identityService = getIdentityService();
        if (identityService != null) {
            identityService.disassociate(null);
        }
    }

    /* loaded from: classes6.dex */
    public class NotChecked implements Principal {
        @Override // java.security.Principal
        public String getName() {
            return null;
        }

        @Override // java.security.Principal
        public String toString() {
            return "NOT CHECKED";
        }

        public NotChecked() {
        }

        public SecurityHandler getSecurityHandler() {
            return SecurityHandler.this;
        }
    }
}
