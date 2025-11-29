package org.eclipse.jetty.servlet;

import com.google.android.exoplayer2.DefaultRenderersFactory;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.Stack;
import javax.servlet.MultipartConfigElement;
import javax.servlet.RequestDispatcher;
import javax.servlet.Servlet;
import javax.servlet.ServletConfig;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.ServletRegistration.Dynamic;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.ServletSecurityElement;
import javax.servlet.SingleThreadModel;
import javax.servlet.UnavailableException;
import org.apache.commons.cli.HelpFormatter;
import org.eclipse.jetty.security.IdentityService;
import org.eclipse.jetty.security.RunAsToken;
import org.eclipse.jetty.server.Dispatcher;
import org.eclipse.jetty.server.Request;
import org.eclipse.jetty.server.Request.MultiPartCleanerListener;
import org.eclipse.jetty.server.UserIdentity.Scope;
import org.eclipse.jetty.server.handler.ContextHandler;
import org.eclipse.jetty.server.handler.ContextHandler.Context;
import org.eclipse.jetty.servlet.Holder.Source;
import org.eclipse.jetty.util.Loader;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;

public class ServletHolder extends Holder<Servlet> implements Scope, Comparable {
    private static final Logger LOG = Log.getLogger(ServletHolder.class);
    public static final Map<String, String> NO_MAPPED_ROLES = Collections.emptyMap();
    private transient Config _config;
    private transient boolean _enabled;
    private String _forcedPath;
    private IdentityService _identityService;
    private boolean _initOnStartup;
    private int _initOrder;
    private Dynamic _registration;
    private Map<String, String> _roleMap;
    private String _runAsRole;
    private RunAsToken _runAsToken;
    private transient Servlet _servlet;
    private transient long _unavailable;
    private transient UnavailableException _unavailableEx;

    protected class Config extends HolderConfig implements ServletConfig {
        protected Config() {
            super();
        }

        public String getServletName() {
            return ServletHolder.this.getName();
        }
    }

    public class Registration extends HolderRegistration implements Dynamic {
        protected MultipartConfigElement _multipartConfig;

        public Registration() {
            super();
        }

        public /* bridge */ /* synthetic */ String getClassName() {
            return super.getClassName();
        }

        public /* bridge */ /* synthetic */ String getInitParameter(String str) {
            return super.getInitParameter(str);
        }

        public /* bridge */ /* synthetic */ Map getInitParameters() {
            return super.getInitParameters();
        }

        public /* bridge */ /* synthetic */ String getName() {
            return super.getName();
        }

        public /* bridge */ /* synthetic */ void setAsyncSupported(boolean z) {
            super.setAsyncSupported(z);
        }

        public /* bridge */ /* synthetic */ void setDescription(String str) {
            super.setDescription(str);
        }

        public /* bridge */ /* synthetic */ boolean setInitParameter(String str, String str2) {
            return super.setInitParameter(str, str2);
        }

        public /* bridge */ /* synthetic */ Set setInitParameters(Map map) {
            return super.setInitParameters(map);
        }

        public Set<String> addMapping(String... strArr) {
            ServletHolder.this.illegalStateIfContextStarted();
            Set<String> set = null;
            for (String str : strArr) {
                ServletMapping servletMapping = ServletHolder.this._servletHandler.getServletMapping(str);
                if (!(servletMapping == null || servletMapping.isDefault())) {
                    if (set == null) {
                        set = new HashSet();
                    }
                    set.add(str);
                }
            }
            if (set != null) {
                return set;
            }
            ServletMapping servletMapping2 = new ServletMapping();
            servletMapping2.setServletName(ServletHolder.this.getName());
            servletMapping2.setPathSpecs(strArr);
            ServletHolder.this._servletHandler.addServletMapping(servletMapping2);
            return Collections.emptySet();
        }

        public Collection<String> getMappings() {
            ServletMapping[] servletMappings = ServletHolder.this._servletHandler.getServletMappings();
            Collection arrayList = new ArrayList();
            if (servletMappings != null) {
                for (ServletMapping servletMapping : servletMappings) {
                    if (servletMapping.getServletName().equals(getName())) {
                        String[] pathSpecs = servletMapping.getPathSpecs();
                        if (pathSpecs != null && pathSpecs.length > 0) {
                            arrayList.addAll(Arrays.asList(pathSpecs));
                        }
                    }
                }
            }
            return arrayList;
        }

        public String getRunAsRole() {
            return ServletHolder.this._runAsRole;
        }

        public void setLoadOnStartup(int i) {
            ServletHolder.this.illegalStateIfContextStarted();
            ServletHolder.this.setInitOrder(i);
        }

        public int getInitOrder() {
            return ServletHolder.this.getInitOrder();
        }

        public void setMultipartConfig(MultipartConfigElement multipartConfigElement) {
            this._multipartConfig = multipartConfigElement;
        }

        public MultipartConfigElement getMultipartConfig() {
            return this._multipartConfig;
        }

        public void setRunAsRole(String str) {
            ServletHolder.this._runAsRole = str;
        }

        public Set<String> setServletSecurity(ServletSecurityElement servletSecurityElement) {
            return ServletHolder.this._servletHandler.setServletSecurity(this, servletSecurityElement);
        }
    }

    private class SingleThreadedWrapper implements Servlet {
        Stack<Servlet> _stack;

        public String getServletInfo() {
            return null;
        }

        private SingleThreadedWrapper() {
            this._stack = new Stack();
        }

        public void destroy() {
            synchronized (this) {
                while (this._stack.size() > 0) {
                    try {
                        ((Servlet) this._stack.pop()).destroy();
                    } catch (Throwable e) {
                        ServletHolder.LOG.warn(e);
                    }
                }
            }
        }

        public ServletConfig getServletConfig() {
            return ServletHolder.this._config;
        }

        public void init(ServletConfig servletConfig) throws ServletException {
            synchronized (this) {
                if (this._stack.size() == 0) {
                    try {
                        Servlet newInstance = ServletHolder.this.newInstance();
                        newInstance.init(servletConfig);
                        this._stack.push(newInstance);
                    } catch (ServletConfig servletConfig2) {
                        throw servletConfig2;
                    } catch (ServletConfig servletConfig22) {
                        throw new ServletException(servletConfig22);
                    }
                }
            }
        }

        public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
            Servlet servlet;
            synchronized (this) {
                if (this._stack.size() > 0) {
                    servlet = (Servlet) this._stack.pop();
                } else {
                    try {
                        servlet = ServletHolder.this.newInstance();
                        servlet.init(ServletHolder.this._config);
                    } catch (ServletRequest servletRequest2) {
                        throw servletRequest2;
                    } catch (ServletRequest servletRequest22) {
                        throw new ServletException(servletRequest22);
                    }
                }
            }
            try {
                servlet.service(servletRequest22, servletResponse);
                synchronized (this) {
                    this._stack.push(servlet);
                }
            } catch (Throwable th) {
                synchronized (this) {
                    this._stack.push(servlet);
                }
            }
        }
    }

    public ServletHolder() {
        this(Source.EMBEDDED);
    }

    public ServletHolder(Source source) {
        super(source);
        this._initOnStartup = null;
        this._enabled = true;
    }

    public ServletHolder(Servlet servlet) {
        this(Source.EMBEDDED);
        setServlet(servlet);
    }

    public ServletHolder(String str, Class<? extends Servlet> cls) {
        this(Source.EMBEDDED);
        setName(str);
        setHeldClass(cls);
    }

    public ServletHolder(String str, Servlet servlet) {
        this(Source.EMBEDDED);
        setName(str);
        setServlet(servlet);
    }

    public ServletHolder(Class<? extends Servlet> cls) {
        this(Source.EMBEDDED);
        setHeldClass(cls);
    }

    public UnavailableException getUnavailableException() {
        return this._unavailableEx;
    }

    public synchronized void setServlet(Servlet servlet) {
        if (servlet != null) {
            if (!(servlet instanceof SingleThreadModel)) {
                this._extInstance = true;
                this._servlet = servlet;
                setHeldClass(servlet.getClass());
                if (getName() == null) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(servlet.getClass().getName());
                    stringBuilder.append(HelpFormatter.DEFAULT_OPT_PREFIX);
                    stringBuilder.append(super.hashCode());
                    setName(stringBuilder.toString());
                }
            }
        }
        throw new IllegalArgumentException();
    }

    public int getInitOrder() {
        return this._initOrder;
    }

    public void setInitOrder(int i) {
        this._initOnStartup = true;
        this._initOrder = i;
    }

    public boolean isSetInitOrder() {
        return this._initOnStartup;
    }

    public int compareTo(Object obj) {
        if (!(obj instanceof ServletHolder)) {
            return 1;
        }
        ServletHolder servletHolder = (ServletHolder) obj;
        int i = 0;
        if (servletHolder == this) {
            return 0;
        }
        int i2 = servletHolder._initOrder;
        int i3 = this._initOrder;
        if (i2 < i3) {
            return 1;
        }
        if (i2 > i3) {
            return -1;
        }
        String str = this._className;
        if (str != null) {
            String str2 = servletHolder._className;
            if (str2 != null) {
                i = str.compareTo(str2);
            }
        }
        if (i == 0) {
            i = this._name.compareTo(servletHolder._name);
        }
        if (i == 0) {
            i = hashCode() > obj.hashCode() ? 1 : -1;
        }
        return i;
    }

    public boolean equals(Object obj) {
        return compareTo(obj) == null ? true : null;
    }

    public int hashCode() {
        String str = this._name;
        return str == null ? System.identityHashCode(this) : str.hashCode();
    }

    public synchronized void setUserRoleLink(String str, String str2) {
        if (this._roleMap == null) {
            this._roleMap = new HashMap();
        }
        this._roleMap.put(str, str2);
    }

    public String getUserRoleLink(String str) {
        Map map = this._roleMap;
        if (map == null) {
            return str;
        }
        String str2 = (String) map.get(str);
        if (str2 != null) {
            str = str2;
        }
        return str;
    }

    public Map<String, String> getRoleMap() {
        Map<String, String> map = this._roleMap;
        return map == null ? NO_MAPPED_ROLES : map;
    }

    public String getForcedPath() {
        return this._forcedPath;
    }

    public void setForcedPath(String str) {
        this._forcedPath = str;
    }

    public boolean isEnabled() {
        return this._enabled;
    }

    public void setEnabled(boolean z) {
        this._enabled = z;
    }

    public void doStart() throws Exception {
        this._unavailable = 0;
        if (this._enabled) {
            try {
                super.doStart();
                try {
                    checkServletType();
                    this._identityService = this._servletHandler.getIdentityService();
                    IdentityService identityService = this._identityService;
                    if (identityService != null) {
                        String str = this._runAsRole;
                        if (str != null) {
                            this._runAsToken = identityService.newRunAsToken(str);
                        }
                    }
                    this._config = new Config();
                    Class cls = this._class;
                    if (cls != null && SingleThreadModel.class.isAssignableFrom(cls)) {
                        this._servlet = new SingleThreadedWrapper();
                    }
                    if (this._extInstance || this._initOnStartup) {
                        try {
                            initServlet();
                        } catch (Throwable e) {
                            if (this._servletHandler.isStartWithUnavailable()) {
                                LOG.ignore(e);
                            } else {
                                throw e;
                            }
                        }
                    }
                } catch (UnavailableException e2) {
                    makeUnavailable(e2);
                    if (this._servletHandler.isStartWithUnavailable()) {
                        LOG.ignore(e2);
                        return;
                    }
                    throw e2;
                }
            } catch (UnavailableException e22) {
                makeUnavailable(e22);
                if (this._servletHandler.isStartWithUnavailable()) {
                    LOG.ignore(e22);
                    return;
                }
                throw e22;
            }
        }
    }

    public void doStop() throws Exception {
        IdentityService identityService;
        Throwable th;
        Object obj;
        Throwable th2;
        IdentityService identityService2;
        Object obj2 = null;
        if (this._servlet != null) {
            try {
                Object runAs = this._identityService != null ? this._identityService.setRunAs(this._identityService.getSystemUserIdentity(), this._runAsToken) : null;
                try {
                    destroyInstance(this._servlet);
                    identityService = this._identityService;
                    if (identityService != null) {
                        identityService.unsetRunAs(runAs);
                    }
                } catch (Throwable e) {
                    th = e;
                    obj = runAs;
                    th2 = th;
                    try {
                        LOG.warn(th2);
                        identityService2 = this._identityService;
                        if (identityService2 != null) {
                            identityService2.unsetRunAs(obj);
                        }
                        if (!this._extInstance) {
                            this._servlet = null;
                        }
                        this._config = null;
                    } catch (Throwable th3) {
                        th2 = th3;
                        obj2 = obj;
                        identityService = this._identityService;
                        if (identityService != null) {
                            identityService.unsetRunAs(obj2);
                        }
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    obj2 = runAs;
                    th2 = th;
                    identityService = this._identityService;
                    if (identityService != null) {
                        identityService.unsetRunAs(obj2);
                    }
                    throw th2;
                }
            } catch (Exception e2) {
                th2 = e2;
                obj = null;
                LOG.warn(th2);
                identityService2 = this._identityService;
                if (identityService2 != null) {
                    identityService2.unsetRunAs(obj);
                }
                if (this._extInstance) {
                    this._servlet = null;
                }
                this._config = null;
            } catch (Throwable th5) {
                th2 = th5;
                identityService = this._identityService;
                if (identityService != null) {
                    identityService.unsetRunAs(obj2);
                }
                throw th2;
            }
        }
        if (this._extInstance) {
            this._servlet = null;
        }
        this._config = null;
    }

    public void destroyInstance(Object obj) throws Exception {
        if (obj != null) {
            Servlet servlet = (Servlet) obj;
            getServletHandler().destroyServlet(servlet);
            servlet.destroy();
        }
    }

    public synchronized Servlet getServlet() throws ServletException {
        if (this._unavailable != 0) {
            if (this._unavailable < 0 || (this._unavailable > 0 && System.currentTimeMillis() < this._unavailable)) {
                throw this._unavailableEx;
            }
            this._unavailable = 0;
            this._unavailableEx = null;
        }
        if (this._servlet == null) {
            initServlet();
        }
        return this._servlet;
    }

    public Servlet getServletInstance() {
        return this._servlet;
    }

    public void checkServletType() throws UnavailableException {
        Class cls = this._class;
        if (cls == null || !Servlet.class.isAssignableFrom(cls)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Servlet ");
            stringBuilder.append(this._class);
            stringBuilder.append(" is not a javax.servlet.Servlet");
            throw new UnavailableException(stringBuilder.toString());
        }
    }

    public boolean isAvailable() {
        boolean z = true;
        if (isStarted() && this._unavailable == 0) {
            return true;
        }
        try {
            getServlet();
        } catch (Throwable e) {
            LOG.ignore(e);
        }
        if (!isStarted() || this._unavailable != 0) {
            z = false;
        }
        return z;
    }

    private void makeUnavailable(UnavailableException unavailableException) {
        if (this._unavailableEx != unavailableException || this._unavailable == 0) {
            this._servletHandler.getServletContext().log("unavailable", unavailableException);
            this._unavailableEx = unavailableException;
            this._unavailable = -1;
            if (unavailableException.isPermanent() != null) {
                this._unavailable = -1;
            } else if (this._unavailableEx.getUnavailableSeconds() > null) {
                this._unavailable = System.currentTimeMillis() + ((long) (this._unavailableEx.getUnavailableSeconds() * 1000));
            } else {
                this._unavailable = System.currentTimeMillis() + DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS;
            }
        }
    }

    private void makeUnavailable(final Throwable th) {
        if (th instanceof UnavailableException) {
            makeUnavailable((UnavailableException) th);
            return;
        }
        ServletContext servletContext = this._servletHandler.getServletContext();
        String str = "unavailable";
        if (servletContext == null) {
            LOG.info(str, th);
        } else {
            servletContext.log(str, th);
        }
        this._unavailableEx = new UnavailableException(String.valueOf(th), -1) {
        };
        this._unavailable = -1;
    }

    private void initServlet() throws ServletException {
        IdentityService identityService;
        Object obj;
        UnavailableException unavailableException;
        Throwable th;
        Throwable th2;
        try {
            if (this._servlet == null) {
                this._servlet = newInstance();
            }
            if (this._config == null) {
                this._config = new Config();
            }
            Object runAs = this._identityService != null ? this._identityService.setRunAs(this._identityService.getSystemUserIdentity(), this._runAsToken) : null;
            try {
                if (isJspServlet()) {
                    initJspServlet();
                }
                initMultiPart();
                this._servlet.init(this._config);
                identityService = this._identityService;
                if (identityService != null) {
                    identityService.unsetRunAs(runAs);
                }
            } catch (UnavailableException e) {
                UnavailableException unavailableException2 = e;
                obj = runAs;
                unavailableException = unavailableException2;
                makeUnavailable(unavailableException);
                this._servlet = null;
                this._config = null;
                throw unavailableException;
            } catch (Throwable e2) {
                th = e2;
                obj = runAs;
                th2 = th;
                makeUnavailable(th2.getCause() != null ? th2 : th2.getCause());
                this._servlet = null;
                this._config = null;
                throw th2;
            } catch (Throwable e22) {
                th = e22;
                obj = runAs;
                th2 = th;
                makeUnavailable(th2);
                this._servlet = null;
                this._config = null;
                throw new ServletException(toString(), th2);
            } catch (Throwable th3) {
                obj = runAs;
                th2 = th3;
                identityService = this._identityService;
                if (identityService != null) {
                    identityService.unsetRunAs(obj);
                }
                throw th2;
            }
        } catch (UnavailableException e3) {
            unavailableException = e3;
            obj = null;
            makeUnavailable(unavailableException);
            this._servlet = null;
            this._config = null;
            throw unavailableException;
        } catch (ServletException e4) {
            th2 = e4;
            obj = null;
            if (th2.getCause() != null) {
            }
            makeUnavailable(th2.getCause() != null ? th2 : th2.getCause());
            this._servlet = null;
            this._config = null;
            throw th2;
        } catch (Exception e5) {
            th2 = e5;
            obj = null;
            makeUnavailable(th2);
            this._servlet = null;
            this._config = null;
            throw new ServletException(toString(), th2);
        } catch (Throwable th4) {
            th2 = th4;
            identityService = this._identityService;
            if (identityService != null) {
                identityService.unsetRunAs(obj);
            }
            throw th2;
        }
    }

    protected void initJspServlet() throws Exception {
        ContextHandler contextHandler = ((Context) getServletHandler().getServletContext()).getContextHandler();
        contextHandler.setAttribute("org.apache.catalina.jsp_classpath", contextHandler.getClassPath());
        setInitParameter("com.sun.appserv.jsp.classpath", Loader.getClassPath(contextHandler.getClassLoader().getParent()));
        String str = "classpath";
        if ("?".equals(getInitParameter(str))) {
            String classPath = contextHandler.getClassPath();
            Logger logger = LOG;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("classpath=");
            stringBuilder.append(classPath);
            logger.debug(stringBuilder.toString(), new Object[0]);
            if (classPath != null) {
                setInitParameter(str, classPath);
            }
        }
    }

    protected void initMultiPart() throws Exception {
        if (((Registration) getRegistration()).getMultipartConfig() != null) {
            ((Context) getServletHandler().getServletContext()).getContextHandler().addEventListener(new MultiPartCleanerListener());
        }
    }

    public String getContextPath() {
        return this._config.getServletContext().getContextPath();
    }

    public Map<String, String> getRoleRefMap() {
        return this._roleMap;
    }

    public String getRunAsRole() {
        return this._runAsRole;
    }

    public void setRunAsRole(String str) {
        this._runAsRole = str;
    }

    public void handle(Request request, ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, UnavailableException, IOException {
        if (this._class != null) {
            Servlet servlet = this._servlet;
            synchronized (this) {
                if (isStarted()) {
                    if (!(this._unavailable == 0 && this._initOnStartup)) {
                        servlet = getServlet();
                    }
                    if (servlet != null) {
                    } else {
                        servletRequest = new StringBuilder();
                        servletRequest.append("Could not instantiate ");
                        servletRequest.append(this._class);
                        throw new UnavailableException(servletRequest.toString());
                    }
                }
                throw new UnavailableException("Servlet not initialized", -1);
            }
            Object obj = null;
            boolean isAsyncSupported = request.isAsyncSupported();
            try {
                if (this._forcedPath != null) {
                    servletRequest.setAttribute(Dispatcher.__JSP_FILE, this._forcedPath);
                }
                if (this._identityService != null) {
                    obj = this._identityService.setRunAs(request.getResolvedUserIdentity(), this._runAsToken);
                }
                if (!isAsyncSupported()) {
                    request.setAsyncSupported(false);
                }
                MultipartConfigElement multipartConfig = ((Registration) getRegistration()).getMultipartConfig();
                if (multipartConfig != null) {
                    servletRequest.setAttribute(Request.__MULTIPART_CONFIG_ELEMENT, multipartConfig);
                }
                servlet.service(servletRequest, servletResponse);
                request.setAsyncSupported(isAsyncSupported);
                request = this._identityService;
                if (request != null) {
                    request.unsetRunAs(obj);
                }
            } catch (UnavailableException e) {
                makeUnavailable(e);
                throw this._unavailableEx;
            } catch (Throwable th) {
                request.setAsyncSupported(isAsyncSupported);
                request = this._identityService;
                if (request != null) {
                    request.unsetRunAs(null);
                }
                servletRequest.setAttribute(RequestDispatcher.ERROR_SERVLET_NAME, getName());
            }
        } else {
            throw new UnavailableException("Servlet Not Initialized");
        }
    }

    private boolean isJspServlet() {
        Servlet servlet = this._servlet;
        boolean z = false;
        if (servlet == null) {
            return false;
        }
        for (Class cls = servlet.getClass(); cls != null && !z; cls = cls.getSuperclass()) {
            z = isJspServlet(cls.getName());
        }
        return z;
    }

    private boolean isJspServlet(String str) {
        return str == null ? null : "org.apache.jasper.servlet.JspServlet".equals(str);
    }

    public Dynamic getRegistration() {
        if (this._registration == null) {
            this._registration = new Registration();
        }
        return this._registration;
    }

    protected Servlet newInstance() throws ServletException, IllegalAccessException, InstantiationException {
        try {
            ServletContext servletContext = getServletHandler().getServletContext();
            if (servletContext == null) {
                return (Servlet) getHeldClass().newInstance();
            }
            return ((ServletContextHandler.Context) servletContext).createServlet(getHeldClass());
        } catch (ServletException e) {
            Throwable rootCause = e.getRootCause();
            if (rootCause instanceof InstantiationException) {
                throw ((InstantiationException) rootCause);
            } else if (rootCause instanceof IllegalAccessException) {
                throw ((IllegalAccessException) rootCause);
            } else {
                throw e;
            }
        }
    }
}
