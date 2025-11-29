package org.eclipse.jetty.server.handler;

import com.seven.movie.common.utils.IOUtils;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLClassLoader;
import java.security.AccessController;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Enumeration;
import java.util.EventListener;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.servlet.DispatcherType;
import javax.servlet.Filter;
import javax.servlet.FilterRegistration;
import javax.servlet.FilterRegistration.Dynamic;
import javax.servlet.RequestDispatcher;
import javax.servlet.Servlet;
import javax.servlet.ServletContext;
import javax.servlet.ServletContextAttributeEvent;
import javax.servlet.ServletContextAttributeListener;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.ServletException;
import javax.servlet.ServletRegistration;
import javax.servlet.ServletRequestAttributeListener;
import javax.servlet.ServletRequestEvent;
import javax.servlet.ServletRequestListener;
import javax.servlet.SessionCookieConfig;
import javax.servlet.SessionTrackingMode;
import javax.servlet.descriptor.JspConfigDescriptor;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import okhttp3.CertificatePinner;
import org.eclipse.jetty.http.HttpException;
import org.eclipse.jetty.http.MimeTypes;
import org.eclipse.jetty.server.AbstractHttpConnection;
import org.eclipse.jetty.server.Dispatcher;
import org.eclipse.jetty.server.Handler;
import org.eclipse.jetty.server.HandlerContainer;
import org.eclipse.jetty.server.Request;
import org.eclipse.jetty.server.Server;
import org.eclipse.jetty.server.Server.Graceful;
import org.eclipse.jetty.util.Attributes;
import org.eclipse.jetty.util.AttributesMap;
import org.eclipse.jetty.util.LazyList;
import org.eclipse.jetty.util.Loader;
import org.eclipse.jetty.util.StringUtil;
import org.eclipse.jetty.util.TypeUtil;
import org.eclipse.jetty.util.URIUtil;
import org.eclipse.jetty.util.component.AbstractLifeCycle;
import org.eclipse.jetty.util.component.AggregateLifeCycle;
import org.eclipse.jetty.util.component.Dumpable;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;
import org.eclipse.jetty.util.resource.Resource;

public class ContextHandler extends ScopedHandler implements Attributes, Graceful {
    private static final Logger LOG = Log.getLogger(ContextHandler.class);
    public static final String MANAGED_ATTRIBUTES = "org.eclipse.jetty.server.context.ManagedAttributes";
    private static final int __AVAILABLE = 1;
    private static final int __SHUTDOWN = 2;
    private static final int __STOPPED = 0;
    private static final int __UNAVAILABLE = 3;
    private static final ThreadLocal<Context> __context = new ThreadLocal();
    private final CopyOnWriteArrayList<AliasCheck> _aliasChecks;
    private boolean _aliases;
    private boolean _allowNullPathInfo;
    private final AttributesMap _attributes;
    private volatile int _availability;
    private boolean _available;
    private Resource _baseResource;
    private ClassLoader _classLoader;
    private boolean _compactPath;
    private Set<String> _connectors;
    private Object _contextAttributeListeners;
    private final AttributesMap _contextAttributes;
    private Object _contextListeners;
    private String _contextPath;
    private String _displayName;
    private Object _durableListeners;
    private ErrorHandler _errorHandler;
    private EventListener[] _eventListeners;
    private final Map<String, String> _initParams;
    private Map<String, String> _localeEncodingMap;
    private Logger _logger;
    private Map<String, Object> _managedAttributes;
    private int _maxFormContentSize;
    private int _maxFormKeys;
    private MimeTypes _mimeTypes;
    private String[] _protectedTargets;
    private Object _requestAttributeListeners;
    private Object _requestListeners;
    protected Context _scontext;
    private boolean _shutdown;
    private String[] _vhosts;
    private String[] _welcomeFiles;

    public interface AliasCheck {
        boolean check(String str, Resource resource);
    }

    public static class ApproveNonExistentDirectoryAliases implements AliasCheck {
        public boolean check(String str, Resource resource) {
            int lastIndexOf = str.lastIndexOf(47);
            if (lastIndexOf >= 0) {
                if (!resource.exists()) {
                    return resource.getAlias().toString().endsWith(str.substring(lastIndexOf));
                }
            }
            return null;
        }
    }

    public static class ApprovePathPrefixAliases implements AliasCheck {
        public boolean check(String str, Resource resource) {
            int lastIndexOf = str.lastIndexOf(47);
            if (lastIndexOf >= 0) {
                if (lastIndexOf != str.length() - 1) {
                    return resource.toString().endsWith(str.substring(lastIndexOf));
                }
            }
            return null;
        }
    }

    public static class ApproveSameSuffixAliases implements AliasCheck {
        public boolean check(String str, Resource resource) {
            int lastIndexOf = str.lastIndexOf(46);
            if (lastIndexOf < 0) {
                return null;
            }
            return resource.toString().endsWith(str.substring(lastIndexOf));
        }
    }

    private static class CLDump implements Dumpable {
        final ClassLoader _loader;

        CLDump(ClassLoader classLoader) {
            this._loader = classLoader;
        }

        public String dump() {
            return AggregateLifeCycle.dump(this);
        }

        public void dump(Appendable appendable, String str) throws IOException {
            appendable.append(String.valueOf(this._loader)).append(IOUtils.LINE_SEPARATOR_UNIX);
            ClassLoader classLoader = this._loader;
            if (classLoader != null) {
                Object parent = classLoader.getParent();
                if (parent != null) {
                    if (!(parent instanceof Dumpable)) {
                        parent = new CLDump(parent);
                    }
                    if (this._loader instanceof URLClassLoader) {
                        AggregateLifeCycle.dump(appendable, str, new Collection[]{TypeUtil.asList(((URLClassLoader) this._loader).getURLs()), Collections.singleton(parent)});
                        return;
                    }
                    AggregateLifeCycle.dump(appendable, str, new Collection[]{Collections.singleton(parent)});
                }
            }
        }
    }

    public class Context implements ServletContext {
        private static final String __unimplmented = "Unimplemented - use org.eclipse.jetty.servlet.ServletContextHandler";
        protected boolean _enabled = true;
        protected int _majorVersion = 3;
        protected int _minorVersion = null;

        public int getMajorVersion() {
            return 3;
        }

        public int getMinorVersion() {
            return 0;
        }

        public RequestDispatcher getNamedDispatcher(String str) {
            return null;
        }

        @Deprecated
        public Servlet getServlet(String str) throws ServletException {
            return null;
        }

        public void setJspConfigDescriptor(JspConfigDescriptor jspConfigDescriptor) {
        }

        protected Context() {
        }

        public ContextHandler getContextHandler() {
            return ContextHandler.this;
        }

        public ServletContext getContext(String str) {
            String str2 = str;
            List arrayList = new ArrayList();
            Handler[] childHandlersByClass = ContextHandler.this.getServer().getChildHandlersByClass(ContextHandler.class);
            int length = childHandlersByClass.length;
            int i = 0;
            String str3 = null;
            while (true) {
                String str4 = "/";
                if (i >= length) {
                    break;
                }
                Context context;
                Handler handler = childHandlersByClass[i];
                if (handler != null) {
                    ContextHandler contextHandler = (ContextHandler) handler;
                    String contextPath = contextHandler.getContextPath();
                    if (str2.equals(contextPath) || ((str2.startsWith(contextPath) && str2.charAt(contextPath.length()) == IOUtils.DIR_SEPARATOR_UNIX) || str4.equals(contextPath))) {
                        if (ContextHandler.this.getVirtualHosts() == null || ContextHandler.this.getVirtualHosts().length <= 0) {
                            if (str3 == null || contextPath.length() > str3.length()) {
                                arrayList.clear();
                                str3 = contextPath;
                            }
                            if (str3.equals(contextPath)) {
                                arrayList.add(contextHandler);
                            }
                        } else if (contextHandler.getVirtualHosts() != null && contextHandler.getVirtualHosts().length > 0) {
                            String[] virtualHosts = ContextHandler.this.getVirtualHosts();
                            int length2 = virtualHosts.length;
                            String str5 = str3;
                            int i2 = 0;
                            while (i2 < length2) {
                                String str6 = virtualHosts[i2];
                                String[] virtualHosts2 = contextHandler.getVirtualHosts();
                                int length3 = virtualHosts2.length;
                                String str7 = str5;
                                int i3 = 0;
                                while (i3 < length3) {
                                    if (str6.equals(virtualHosts2[i3])) {
                                        String str8;
                                        if (str7 != null) {
                                            if (contextPath.length() <= str7.length()) {
                                                str8 = str7;
                                                if (str8.equals(contextPath)) {
                                                    arrayList.add(contextHandler);
                                                }
                                                str7 = str8;
                                            }
                                        }
                                        arrayList.clear();
                                        str8 = contextPath;
                                        if (str8.equals(contextPath)) {
                                            arrayList.add(contextHandler);
                                        }
                                        str7 = str8;
                                    }
                                    i3++;
                                    context = this;
                                }
                                i2++;
                                context = this;
                                str5 = str7;
                            }
                            str3 = str5;
                        }
                    }
                }
                i++;
                context = this;
            }
            if (arrayList.size() > 0) {
                return ((ContextHandler) arrayList.get(0))._scontext;
            }
            String str9 = null;
            for (Handler handler2 : childHandlersByClass) {
                if (handler2 != null) {
                    ContextHandler contextHandler2 = (ContextHandler) handler2;
                    String contextPath2 = contextHandler2.getContextPath();
                    if (str2.equals(contextPath2) || ((str2.startsWith(contextPath2) && str2.charAt(contextPath2.length()) == IOUtils.DIR_SEPARATOR_UNIX) || str4.equals(contextPath2))) {
                        if (str9 == null || contextPath2.length() > str9.length()) {
                            arrayList.clear();
                            str9 = contextPath2;
                        }
                        if (str9.equals(contextPath2)) {
                            arrayList.add(contextHandler2);
                        }
                    }
                }
            }
            return arrayList.size() > 0 ? ((ContextHandler) arrayList.get(0))._scontext : null;
        }

        public String getMimeType(String str) {
            if (ContextHandler.this._mimeTypes == null) {
                return null;
            }
            str = ContextHandler.this._mimeTypes.getMimeByExtension(str);
            if (str != null) {
                return str.toString();
            }
            return null;
        }

        public RequestDispatcher getRequestDispatcher(String str) {
            if (str == null || !str.startsWith("/")) {
                return null;
            }
            try {
                String substring;
                int indexOf = str.indexOf(63);
                if (indexOf > 0) {
                    substring = str.substring(indexOf + 1);
                    str = str.substring(0, indexOf);
                } else {
                    substring = null;
                }
                String canonicalPath = URIUtil.canonicalPath(URIUtil.decodePath(str));
                if (canonicalPath != null) {
                    return new Dispatcher(ContextHandler.this, URIUtil.addPaths(getContextPath(), str), canonicalPath, substring);
                }
            } catch (String str2) {
                ContextHandler.LOG.ignore(str2);
            }
            return null;
        }

        public String getRealPath(String str) {
            if (str == null) {
                return null;
            }
            String str2 = "/";
            if (str.length() == 0) {
                str = str2;
            } else if (str.charAt(0) != IOUtils.DIR_SEPARATOR_UNIX) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(str2);
                stringBuilder.append(str);
                str = stringBuilder.toString();
            }
            try {
                str = ContextHandler.this.getResource(str);
                if (str != null) {
                    str = str.getFile();
                    if (str != null) {
                        return str.getCanonicalPath();
                    }
                }
            } catch (String str3) {
                ContextHandler.LOG.ignore(str3);
            }
            return null;
        }

        public URL getResource(String str) throws MalformedURLException {
            str = ContextHandler.this.getResource(str);
            return (str == null || !str.exists()) ? null : str.getURL();
        }

        public InputStream getResourceAsStream(String str) {
            try {
                str = getResource(str);
                if (str == null) {
                    return null;
                }
                return Resource.newResource(str).getInputStream();
            } catch (String str2) {
                ContextHandler.LOG.ignore(str2);
                return null;
            }
        }

        public Set getResourcePaths(String str) {
            return ContextHandler.this.getResourcePaths(str);
        }

        public String getServerInfo() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("jetty/");
            stringBuilder.append(Server.getVersion());
            return stringBuilder.toString();
        }

        @Deprecated
        public Enumeration getServletNames() {
            return Collections.enumeration(Collections.EMPTY_LIST);
        }

        @Deprecated
        public Enumeration getServlets() {
            return Collections.enumeration(Collections.EMPTY_LIST);
        }

        public void log(Exception exception, String str) {
            ContextHandler.this._logger.warn(str, exception);
        }

        public void log(String str) {
            ContextHandler.this._logger.info(str, new Object[0]);
        }

        public void log(String str, Throwable th) {
            ContextHandler.this._logger.warn(str, th);
        }

        public String getInitParameter(String str) {
            return ContextHandler.this.getInitParameter(str);
        }

        public Enumeration getInitParameterNames() {
            return ContextHandler.this.getInitParameterNames();
        }

        public synchronized Object getAttribute(String str) {
            Object attribute;
            attribute = ContextHandler.this.getAttribute(str);
            if (attribute == null && ContextHandler.this._contextAttributes != null) {
                attribute = ContextHandler.this._contextAttributes.getAttribute(str);
            }
            return attribute;
        }

        public synchronized Enumeration getAttributeNames() {
            Collection hashSet;
            Enumeration attributeNames;
            hashSet = new HashSet();
            if (ContextHandler.this._contextAttributes != null) {
                attributeNames = ContextHandler.this._contextAttributes.getAttributeNames();
                while (attributeNames.hasMoreElements()) {
                    hashSet.add(attributeNames.nextElement());
                }
            }
            attributeNames = ContextHandler.this._attributes.getAttributeNames();
            while (attributeNames.hasMoreElements()) {
                hashSet.add(attributeNames.nextElement());
            }
            return Collections.enumeration(hashSet);
        }

        public synchronized void setAttribute(String str, Object obj) {
            ContextHandler.this.checkManagedAttribute(str, obj);
            Object attribute = ContextHandler.this._contextAttributes.getAttribute(str);
            if (obj == null) {
                ContextHandler.this._contextAttributes.removeAttribute(str);
            } else {
                ContextHandler.this._contextAttributes.setAttribute(str, obj);
            }
            if (ContextHandler.this._contextAttributeListeners != null) {
                ServletContextAttributeEvent servletContextAttributeEvent = new ServletContextAttributeEvent(ContextHandler.this._scontext, str, attribute == null ? obj : attribute);
                for (str = null; str < LazyList.size(ContextHandler.this._contextAttributeListeners); str++) {
                    ServletContextAttributeListener servletContextAttributeListener = (ServletContextAttributeListener) LazyList.get(ContextHandler.this._contextAttributeListeners, str);
                    if (attribute == null) {
                        servletContextAttributeListener.attributeAdded(servletContextAttributeEvent);
                    } else if (obj == null) {
                        servletContextAttributeListener.attributeRemoved(servletContextAttributeEvent);
                    } else {
                        servletContextAttributeListener.attributeReplaced(servletContextAttributeEvent);
                    }
                }
            }
        }

        /* JADX WARNING: inconsistent code. */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public synchronized void removeAttribute(java.lang.String r4) {
            /*
            r3 = this;
            monitor-enter(r3);
            r0 = org.eclipse.jetty.server.handler.ContextHandler.this;	 Catch:{ all -> 0x0061 }
            r1 = 0;
            r0.checkManagedAttribute(r4, r1);	 Catch:{ all -> 0x0061 }
            r0 = org.eclipse.jetty.server.handler.ContextHandler.this;	 Catch:{ all -> 0x0061 }
            r0 = r0._contextAttributes;	 Catch:{ all -> 0x0061 }
            if (r0 != 0) goto L_0x001a;
        L_0x000f:
            r0 = org.eclipse.jetty.server.handler.ContextHandler.this;	 Catch:{ all -> 0x0061 }
            r0 = r0._attributes;	 Catch:{ all -> 0x0061 }
            r0.removeAttribute(r4);	 Catch:{ all -> 0x0061 }
            monitor-exit(r3);
            return;
        L_0x001a:
            r0 = org.eclipse.jetty.server.handler.ContextHandler.this;	 Catch:{ all -> 0x0061 }
            r0 = r0._contextAttributes;	 Catch:{ all -> 0x0061 }
            r0 = r0.getAttribute(r4);	 Catch:{ all -> 0x0061 }
            r1 = org.eclipse.jetty.server.handler.ContextHandler.this;	 Catch:{ all -> 0x0061 }
            r1 = r1._contextAttributes;	 Catch:{ all -> 0x0061 }
            r1.removeAttribute(r4);	 Catch:{ all -> 0x0061 }
            if (r0 == 0) goto L_0x005f;
        L_0x002f:
            r1 = org.eclipse.jetty.server.handler.ContextHandler.this;	 Catch:{ all -> 0x0061 }
            r1 = r1._contextAttributeListeners;	 Catch:{ all -> 0x0061 }
            if (r1 == 0) goto L_0x005f;
        L_0x0037:
            r1 = new javax.servlet.ServletContextAttributeEvent;	 Catch:{ all -> 0x0061 }
            r2 = org.eclipse.jetty.server.handler.ContextHandler.this;	 Catch:{ all -> 0x0061 }
            r2 = r2._scontext;	 Catch:{ all -> 0x0061 }
            r1.<init>(r2, r4, r0);	 Catch:{ all -> 0x0061 }
            r4 = 0;
        L_0x0041:
            r0 = org.eclipse.jetty.server.handler.ContextHandler.this;	 Catch:{ all -> 0x0061 }
            r0 = r0._contextAttributeListeners;	 Catch:{ all -> 0x0061 }
            r0 = org.eclipse.jetty.util.LazyList.size(r0);	 Catch:{ all -> 0x0061 }
            if (r4 >= r0) goto L_0x005f;
        L_0x004d:
            r0 = org.eclipse.jetty.server.handler.ContextHandler.this;	 Catch:{ all -> 0x0061 }
            r0 = r0._contextAttributeListeners;	 Catch:{ all -> 0x0061 }
            r0 = org.eclipse.jetty.util.LazyList.get(r0, r4);	 Catch:{ all -> 0x0061 }
            r0 = (javax.servlet.ServletContextAttributeListener) r0;	 Catch:{ all -> 0x0061 }
            r0.attributeRemoved(r1);	 Catch:{ all -> 0x0061 }
            r4 = r4 + 1;
            goto L_0x0041;
        L_0x005f:
            monitor-exit(r3);
            return;
        L_0x0061:
            r4 = move-exception;
            monitor-exit(r3);
            goto L_0x0065;
        L_0x0064:
            throw r4;
        L_0x0065:
            goto L_0x0064;
            */
            throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.server.handler.ContextHandler.Context.removeAttribute(java.lang.String):void");
        }

        public String getServletContextName() {
            String displayName = ContextHandler.this.getDisplayName();
            return displayName == null ? ContextHandler.this.getContextPath() : displayName;
        }

        public String getContextPath() {
            if (ContextHandler.this._contextPath == null || !ContextHandler.this._contextPath.equals("/")) {
                return ContextHandler.this._contextPath;
            }
            return "";
        }

        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("ServletContext@");
            stringBuilder.append(ContextHandler.this.toString());
            return stringBuilder.toString();
        }

        public boolean setInitParameter(String str, String str2) {
            if (ContextHandler.this.getInitParameter(str) != null) {
                return null;
            }
            ContextHandler.this.getInitParams().put(str, str2);
            return true;
        }

        public Dynamic addFilter(String str, Class<? extends Filter> cls) {
            ContextHandler.LOG.warn(__unimplmented, new Object[null]);
            return null;
        }

        public Dynamic addFilter(String str, Filter filter) {
            ContextHandler.LOG.warn(__unimplmented, new Object[null]);
            return null;
        }

        public Dynamic addFilter(String str, String str2) {
            ContextHandler.LOG.warn(__unimplmented, new Object[null]);
            return null;
        }

        public ServletRegistration.Dynamic addServlet(String str, Class<? extends Servlet> cls) {
            ContextHandler.LOG.warn(__unimplmented, new Object[null]);
            return null;
        }

        public ServletRegistration.Dynamic addServlet(String str, Servlet servlet) {
            ContextHandler.LOG.warn(__unimplmented, new Object[null]);
            return null;
        }

        public ServletRegistration.Dynamic addServlet(String str, String str2) {
            ContextHandler.LOG.warn(__unimplmented, new Object[null]);
            return null;
        }

        public <T extends Filter> T createFilter(Class<T> cls) throws ServletException {
            ContextHandler.LOG.warn(__unimplmented, new Object[0]);
            return null;
        }

        public <T extends Servlet> T createServlet(Class<T> cls) throws ServletException {
            ContextHandler.LOG.warn(__unimplmented, new Object[0]);
            return null;
        }

        public Set<SessionTrackingMode> getDefaultSessionTrackingModes() {
            ContextHandler.LOG.warn(__unimplmented, new Object[0]);
            return null;
        }

        public Set<SessionTrackingMode> getEffectiveSessionTrackingModes() {
            ContextHandler.LOG.warn(__unimplmented, new Object[0]);
            return null;
        }

        public FilterRegistration getFilterRegistration(String str) {
            ContextHandler.LOG.warn(__unimplmented, new Object[0]);
            return null;
        }

        public Map<String, ? extends FilterRegistration> getFilterRegistrations() {
            ContextHandler.LOG.warn(__unimplmented, new Object[0]);
            return null;
        }

        public ServletRegistration getServletRegistration(String str) {
            ContextHandler.LOG.warn(__unimplmented, new Object[0]);
            return null;
        }

        public Map<String, ? extends ServletRegistration> getServletRegistrations() {
            ContextHandler.LOG.warn(__unimplmented, new Object[0]);
            return null;
        }

        public SessionCookieConfig getSessionCookieConfig() {
            ContextHandler.LOG.warn(__unimplmented, new Object[0]);
            return null;
        }

        public void setSessionTrackingModes(Set<SessionTrackingMode> set) {
            ContextHandler.LOG.warn(__unimplmented, new Object[0]);
        }

        public void addListener(String str) {
            if (this._enabled) {
                try {
                    addListener(ContextHandler.this._classLoader == null ? Loader.loadClass(ContextHandler.class, str) : ContextHandler.this._classLoader.loadClass(str));
                    return;
                } catch (String str2) {
                    throw new IllegalArgumentException(str2);
                }
            }
            throw new UnsupportedOperationException();
        }

        public <T extends EventListener> void addListener(T t) {
            if (this._enabled) {
                ContextHandler.this.addEventListener(t);
                ContextHandler.this.restrictEventListener(t);
                return;
            }
            throw new UnsupportedOperationException();
        }

        public void addListener(Class<? extends EventListener> cls) {
            if (this._enabled) {
                try {
                    cls = createListener(cls);
                    ContextHandler.this.addEventListener(cls);
                    ContextHandler.this.restrictEventListener(cls);
                    return;
                } catch (Class<? extends EventListener> cls2) {
                    throw new IllegalArgumentException(cls2);
                }
            }
            throw new UnsupportedOperationException();
        }

        public <T extends EventListener> T createListener(Class<T> cls) throws ServletException {
            try {
                return (EventListener) cls.newInstance();
            } catch (Class<T> cls2) {
                throw new ServletException(cls2);
            } catch (Class<T> cls22) {
                throw new ServletException(cls22);
            }
        }

        public ClassLoader getClassLoader() {
            AccessController.checkPermission(new RuntimePermission("getClassLoader"));
            return ContextHandler.this._classLoader;
        }

        public int getEffectiveMajorVersion() {
            return this._majorVersion;
        }

        public int getEffectiveMinorVersion() {
            return this._minorVersion;
        }

        public void setEffectiveMajorVersion(int i) {
            this._majorVersion = i;
        }

        public void setEffectiveMinorVersion(int i) {
            this._minorVersion = i;
        }

        public JspConfigDescriptor getJspConfigDescriptor() {
            ContextHandler.LOG.warn(__unimplmented, new Object[0]);
            return null;
        }

        public void declareRoles(String... strArr) {
            if (ContextHandler.this.isStarting() == null) {
                throw new IllegalStateException();
            } else if (this._enabled == null) {
                throw new UnsupportedOperationException();
            }
        }

        public void setEnabled(boolean z) {
            this._enabled = z;
        }

        public boolean isEnabled() {
            return this._enabled;
        }
    }

    public void restrictEventListener(EventListener eventListener) {
    }

    public static Context getCurrentContext() {
        return (Context) __context.get();
    }

    public ContextHandler() {
        this._contextPath = "/";
        this._maxFormKeys = Integer.getInteger("org.eclipse.jetty.server.Request.maxFormKeys", -1).intValue();
        this._maxFormContentSize = Integer.getInteger("org.eclipse.jetty.server.Request.maxFormContentSize", -1).intValue();
        this._compactPath = false;
        this._aliases = false;
        this._aliasChecks = new CopyOnWriteArrayList();
        this._shutdown = false;
        this._available = true;
        this._scontext = new Context();
        this._attributes = new AttributesMap();
        this._contextAttributes = new AttributesMap();
        this._initParams = new HashMap();
        addAliasCheck(new ApproveNonExistentDirectoryAliases());
    }

    protected ContextHandler(Context context) {
        this._contextPath = "/";
        this._maxFormKeys = Integer.getInteger("org.eclipse.jetty.server.Request.maxFormKeys", -1).intValue();
        this._maxFormContentSize = Integer.getInteger("org.eclipse.jetty.server.Request.maxFormContentSize", -1).intValue();
        this._compactPath = false;
        this._aliases = false;
        this._aliasChecks = new CopyOnWriteArrayList();
        this._shutdown = false;
        this._available = true;
        this._scontext = context;
        this._attributes = new AttributesMap();
        this._contextAttributes = new AttributesMap();
        this._initParams = new HashMap();
        addAliasCheck(new ApproveNonExistentDirectoryAliases());
    }

    public ContextHandler(String str) {
        this();
        setContextPath(str);
    }

    public ContextHandler(HandlerContainer handlerContainer, String str) {
        this();
        setContextPath(str);
        if ((handlerContainer instanceof HandlerWrapper) != null) {
            ((HandlerWrapper) handlerContainer).setHandler(this);
        } else if ((handlerContainer instanceof HandlerCollection) != null) {
            ((HandlerCollection) handlerContainer).addHandler(this);
        }
    }

    public void dump(Appendable appendable, String str) throws IOException {
        dumpThis(appendable);
        AggregateLifeCycle.dump(appendable, str, new Collection[]{Collections.singletonList(new CLDump(getClassLoader())), TypeUtil.asList(getHandlers()), getBeans(), this._initParams.entrySet(), this._attributes.getAttributeEntrySet(), this._contextAttributes.getAttributeEntrySet()});
    }

    public Context getServletContext() {
        return this._scontext;
    }

    public boolean getAllowNullPathInfo() {
        return this._allowNullPathInfo;
    }

    public void setAllowNullPathInfo(boolean z) {
        this._allowNullPathInfo = z;
    }

    public void setServer(Server server) {
        if (this._errorHandler != null) {
            Server server2 = getServer();
            if (!(server2 == null || server2 == server)) {
                server2.getContainer().update(this, this._errorHandler, null, "error", true);
            }
            super.setServer(server);
            if (!(server == null || server == server2)) {
                server.getContainer().update(this, null, this._errorHandler, "error", true);
            }
            this._errorHandler.setServer(server);
            return;
        }
        super.setServer(server);
    }

    public void setVirtualHosts(String[] strArr) {
        if (strArr == null) {
            this._vhosts = strArr;
            return;
        }
        this._vhosts = new String[strArr.length];
        for (int i = 0; i < strArr.length; i++) {
            this._vhosts[i] = normalizeHostname(strArr[i]);
        }
    }

    public void addVirtualHosts(String[] strArr) {
        if (strArr != null) {
            List arrayList;
            String[] strArr2 = this._vhosts;
            if (strArr2 != null) {
                arrayList = new ArrayList(Arrays.asList(strArr2));
            } else {
                arrayList = new ArrayList();
            }
            for (String normalizeHostname : strArr) {
                String normalizeHostname2 = normalizeHostname(normalizeHostname2);
                if (!arrayList.contains(normalizeHostname2)) {
                    arrayList.add(normalizeHostname2);
                }
            }
            this._vhosts = (String[]) arrayList.toArray(new String[0]);
        }
    }

    public void removeVirtualHosts(String[] strArr) {
        if (strArr != null) {
            String[] strArr2 = this._vhosts;
            if (strArr2 != null) {
                if (strArr2.length != 0) {
                    List arrayList = new ArrayList(Arrays.asList(strArr2));
                    for (String normalizeHostname : strArr) {
                        String normalizeHostname2 = normalizeHostname(normalizeHostname2);
                        if (arrayList.contains(normalizeHostname2)) {
                            arrayList.remove(normalizeHostname2);
                        }
                    }
                    if (arrayList.isEmpty() != null) {
                        this._vhosts = null;
                    } else {
                        this._vhosts = (String[]) arrayList.toArray(new String[0]);
                    }
                }
            }
        }
    }

    public String[] getVirtualHosts() {
        return this._vhosts;
    }

    public String[] getConnectorNames() {
        Set set = this._connectors;
        if (set != null) {
            if (set.size() != 0) {
                set = this._connectors;
                return (String[]) set.toArray(new String[set.size()]);
            }
        }
        return null;
    }

    public void setConnectorNames(String[] strArr) {
        if (strArr != null) {
            if (strArr.length != 0) {
                this._connectors = new HashSet(Arrays.asList(strArr));
                return;
            }
        }
        this._connectors = null;
    }

    public Object getAttribute(String str) {
        return this._attributes.getAttribute(str);
    }

    public Enumeration getAttributeNames() {
        return AttributesMap.getAttributeNamesCopy(this._attributes);
    }

    public Attributes getAttributes() {
        return this._attributes;
    }

    public ClassLoader getClassLoader() {
        return this._classLoader;
    }

    public String getClassPath() {
        ClassLoader classLoader = this._classLoader;
        if (classLoader != null) {
            if (classLoader instanceof URLClassLoader) {
                URL[] uRLs = ((URLClassLoader) classLoader).getURLs();
                StringBuilder stringBuilder = new StringBuilder();
                for (URL newResource : uRLs) {
                    try {
                        File file = newResource(newResource).getFile();
                        if (file != null && file.exists()) {
                            if (stringBuilder.length() > 0) {
                                stringBuilder.append(File.pathSeparatorChar);
                            }
                            stringBuilder.append(file.getAbsolutePath());
                        }
                    } catch (Throwable e) {
                        LOG.debug(e);
                    }
                }
                if (stringBuilder.length() == 0) {
                    return null;
                }
                return stringBuilder.toString();
            }
        }
        return null;
    }

    public String getContextPath() {
        return this._contextPath;
    }

    public String getInitParameter(String str) {
        return (String) this._initParams.get(str);
    }

    public String setInitParameter(String str, String str2) {
        return (String) this._initParams.put(str, str2);
    }

    public Enumeration getInitParameterNames() {
        return Collections.enumeration(this._initParams.keySet());
    }

    public Map<String, String> getInitParams() {
        return this._initParams;
    }

    public String getDisplayName() {
        return this._displayName;
    }

    public EventListener[] getEventListeners() {
        return this._eventListeners;
    }

    public void setEventListeners(EventListener[] eventListenerArr) {
        this._contextListeners = null;
        this._contextAttributeListeners = null;
        this._requestListeners = null;
        this._requestAttributeListeners = null;
        this._eventListeners = eventListenerArr;
        int i = 0;
        while (eventListenerArr != null && i < eventListenerArr.length) {
            Object obj = this._eventListeners[i];
            if (obj instanceof ServletContextListener) {
                this._contextListeners = LazyList.add(this._contextListeners, obj);
            }
            if (obj instanceof ServletContextAttributeListener) {
                this._contextAttributeListeners = LazyList.add(this._contextAttributeListeners, obj);
            }
            if (obj instanceof ServletRequestListener) {
                this._requestListeners = LazyList.add(this._requestListeners, obj);
            }
            if (obj instanceof ServletRequestAttributeListener) {
                this._requestAttributeListeners = LazyList.add(this._requestAttributeListeners, obj);
            }
            i++;
        }
    }

    public void addEventListener(EventListener eventListener) {
        if (!(isStarted() || isStarting())) {
            this._durableListeners = LazyList.add(this._durableListeners, eventListener);
        }
        setEventListeners((EventListener[]) LazyList.addToArray(getEventListeners(), eventListener, EventListener.class));
    }

    public boolean isShutdown() {
        boolean z;
        synchronized (this) {
            z = !this._shutdown;
        }
        return z;
    }

    public void setShutdown(boolean z) {
        synchronized (this) {
            this._shutdown = z;
            z = isRunning() ? this._shutdown ? true : this._available ? true : true : false;
            this._availability = z;
        }
    }

    public boolean isAvailable() {
        boolean z;
        synchronized (this) {
            z = this._available;
        }
        return z;
    }

    public void setAvailable(boolean z) {
        synchronized (this) {
            this._available = z;
            z = isRunning() ? this._shutdown ? true : this._available ? true : true : false;
            this._availability = z;
        }
    }

    public Logger getLogger() {
        return this._logger;
    }

    public void setLogger(Logger logger) {
        this._logger = logger;
    }

    protected void doStart() throws Exception {
        Thread currentThread;
        ClassLoader contextClassLoader;
        Throwable th;
        this._availability = 0;
        if (this._contextPath != null) {
            this._logger = Log.getLogger(getDisplayName() == null ? getContextPath() : getDisplayName());
            Object obj = null;
            try {
                if (this._classLoader != null) {
                    currentThread = Thread.currentThread();
                    try {
                        contextClassLoader = currentThread.getContextClassLoader();
                        currentThread.setContextClassLoader(this._classLoader);
                    } catch (Throwable th2) {
                        th = th2;
                        __context.set(obj);
                        if (this._classLoader != null) {
                            currentThread.setContextClassLoader(contextClassLoader);
                        }
                        throw th;
                    }
                }
                currentThread = null;
                contextClassLoader = currentThread;
                if (this._mimeTypes == null) {
                    this._mimeTypes = new MimeTypes();
                }
                Context context = (Context) __context.get();
                try {
                    __context.set(this._scontext);
                    startContext();
                    synchronized (this) {
                        int i = this._shutdown ? 2 : this._available ? 1 : 3;
                        this._availability = i;
                    }
                    __context.set(context);
                    if (this._classLoader != null) {
                        currentThread.setContextClassLoader(contextClassLoader);
                        return;
                    }
                    return;
                } catch (Throwable th3) {
                    Context context2 = context;
                    th = th3;
                    obj = context2;
                }
            } catch (Throwable th4) {
                th = th4;
                currentThread = null;
                contextClassLoader = currentThread;
                __context.set(obj);
                if (this._classLoader != null) {
                    currentThread.setContextClassLoader(contextClassLoader);
                }
                throw th;
            }
        }
        throw new IllegalStateException("Null contextPath");
    }

    protected void startContext() throws Exception {
        String str = (String) this._initParams.get(MANAGED_ATTRIBUTES);
        if (str != null) {
            this._managedAttributes = new HashMap();
            for (Object put : str.split(",")) {
                this._managedAttributes.put(put, null);
            }
            Enumeration attributeNames = this._scontext.getAttributeNames();
            while (attributeNames.hasMoreElements()) {
                String str2 = (String) attributeNames.nextElement();
                checkManagedAttribute(str2, this._scontext.getAttribute(str2));
            }
        }
        super.doStart();
        AbstractLifeCycle abstractLifeCycle = this._errorHandler;
        if (abstractLifeCycle != null) {
            abstractLifeCycle.start();
        }
        if (this._contextListeners != null) {
            ServletContextEvent servletContextEvent = new ServletContextEvent(this._scontext);
            for (int i = 0; i < LazyList.size(this._contextListeners); i++) {
                callContextInitialized((ServletContextListener) LazyList.get(this._contextListeners, i), servletContextEvent);
            }
        }
    }

    public void callContextInitialized(ServletContextListener servletContextListener, ServletContextEvent servletContextEvent) {
        servletContextListener.contextInitialized(servletContextEvent);
    }

    public void callContextDestroyed(ServletContextListener servletContextListener, ServletContextEvent servletContextEvent) {
        servletContextListener.contextDestroyed(servletContextEvent);
    }

    protected void doStop() throws Exception {
        ClassLoader contextClassLoader;
        Throwable th;
        String str = "stopped {}";
        this._availability = 0;
        Context context = (Context) __context.get();
        __context.set(this._scontext);
        Thread currentThread;
        try {
            if (this._classLoader != null) {
                currentThread = Thread.currentThread();
                try {
                    contextClassLoader = currentThread.getContextClassLoader();
                    currentThread.setContextClassLoader(this._classLoader);
                } catch (Throwable th2) {
                    th = th2;
                    LOG.info(str, new Object[]{this});
                    __context.set(context);
                    if (this._classLoader != null) {
                        currentThread.setContextClassLoader(contextClassLoader);
                    }
                    throw th;
                }
            }
            currentThread = null;
            contextClassLoader = currentThread;
            super.doStop();
            if (this._contextListeners != null) {
                ServletContextEvent servletContextEvent = new ServletContextEvent(this._scontext);
                int size = LazyList.size(this._contextListeners);
                while (true) {
                    int i = size - 1;
                    if (size <= 0) {
                        break;
                    }
                    ((ServletContextListener) LazyList.get(this._contextListeners, i)).contextDestroyed(servletContextEvent);
                    size = i;
                }
            }
            setEventListeners((EventListener[]) LazyList.toArray(this._durableListeners, EventListener.class));
            this._durableListeners = null;
            if (this._errorHandler != null) {
                this._errorHandler.stop();
            }
            Enumeration attributeNames = this._scontext.getAttributeNames();
            while (attributeNames.hasMoreElements()) {
                checkManagedAttribute((String) attributeNames.nextElement(), null);
            }
            LOG.info(str, new Object[]{this});
            __context.set(context);
            if (this._classLoader != null) {
                currentThread.setContextClassLoader(contextClassLoader);
            }
            this._contextAttributes.clearAttributes();
        } catch (Throwable th3) {
            contextClassLoader = null;
            th = th3;
            currentThread = contextClassLoader;
            LOG.info(str, new Object[]{this});
            __context.set(context);
            if (this._classLoader != null) {
                currentThread.setContextClassLoader(contextClassLoader);
            }
            throw th;
        }
    }

    public boolean checkContext(String str, Request request, HttpServletResponse httpServletResponse) throws IOException, ServletException {
        DispatcherType dispatcherType = request.getDispatcherType();
        int i = this._availability;
        if (!(i == 0 || i == 2)) {
            if (i == 3) {
                request.setHandled(true);
                httpServletResponse.sendError(503);
            } else if (DispatcherType.REQUEST.equals(dispatcherType) && request.isHandled()) {
                return false;
            } else {
                String normalizeHostname;
                String[] strArr = this._vhosts;
                if (strArr != null && strArr.length > 0) {
                    normalizeHostname = normalizeHostname(request.getServerName());
                    boolean z = false;
                    int i2 = 0;
                    while (!z) {
                        String[] strArr2 = this._vhosts;
                        if (i2 >= strArr2.length) {
                            break;
                        }
                        String str2 = strArr2[i2];
                        if (str2 != null) {
                            if (str2.startsWith(CertificatePinner.WILDCARD)) {
                                z = str2.regionMatches(true, 2, normalizeHostname, normalizeHostname.indexOf(".") + 1, str2.length() - 2);
                            } else {
                                z = str2.equalsIgnoreCase(normalizeHostname);
                            }
                        }
                        i2++;
                    }
                    if (!z) {
                        return false;
                    }
                }
                Set set = this._connectors;
                if (set != null && set.size() > 0) {
                    normalizeHostname = AbstractHttpConnection.getCurrentConnection().getConnector().getName();
                    if (normalizeHostname == null || !this._connectors.contains(normalizeHostname)) {
                        return false;
                    }
                }
                if (this._contextPath.length() > 1) {
                    if (!str.startsWith(this._contextPath)) {
                        return false;
                    }
                    if (str.length() > this._contextPath.length() && str.charAt(this._contextPath.length()) != IOUtils.DIR_SEPARATOR_UNIX) {
                        return false;
                    }
                    if (!this._allowNullPathInfo && this._contextPath.length() == str.length()) {
                        request.setHandled(true);
                        normalizeHostname = "/";
                        if (request.getQueryString() != null) {
                            str = new StringBuilder();
                            str.append(URIUtil.addPaths(request.getRequestURI(), normalizeHostname));
                            str.append("?");
                            str.append(request.getQueryString());
                            httpServletResponse.sendRedirect(str.toString());
                        } else {
                            httpServletResponse.sendRedirect(URIUtil.addPaths(request.getRequestURI(), normalizeHostname));
                        }
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public void doScope(String str, Request request, HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws IOException, ServletException {
        Thread currentThread;
        ClassLoader classLoader;
        String contextPath;
        String servletPath;
        String pathInfo;
        Throwable th;
        ScopedHandler scopedHandler = this;
        Request request2 = request;
        HttpServletRequest httpServletRequest2 = httpServletRequest;
        HttpServletResponse httpServletResponse2 = httpServletResponse;
        if (LOG.isDebugEnabled()) {
            LOG.debug("scope {}|{}|{} @ {}", new Object[]{request.getContextPath(), request.getServletPath(), request.getPathInfo(), scopedHandler});
        }
        DispatcherType dispatcherType = request.getDispatcherType();
        Context context = request.getContext();
        String str2 = "/";
        String str3;
        String str4;
        if (context != scopedHandler._scontext) {
            ClassLoader contextClassLoader;
            if (!(DispatcherType.REQUEST.equals(dispatcherType) || DispatcherType.ASYNC.equals(dispatcherType))) {
                if (!DispatcherType.ERROR.equals(dispatcherType) || !request.getAsyncContinuation().isExpired()) {
                    str3 = str;
                    str4 = str3;
                    if (scopedHandler._classLoader != null) {
                        currentThread = Thread.currentThread();
                        contextClassLoader = currentThread.getContextClassLoader();
                        currentThread.setContextClassLoader(scopedHandler._classLoader);
                        classLoader = contextClassLoader;
                        contextPath = request.getContextPath();
                        servletPath = request.getServletPath();
                        try {
                            pathInfo = request.getPathInfo();
                            request2.setContext(scopedHandler._scontext);
                            __context.set(scopedHandler._scontext);
                            if (!DispatcherType.INCLUDE.equals(dispatcherType) && str3.startsWith(str2)) {
                                if (scopedHandler._contextPath.length() != 1) {
                                    request2.setContextPath("");
                                } else {
                                    request2.setContextPath(scopedHandler._contextPath);
                                }
                                request2.setServletPath(null);
                                request2.setPathInfo(str4);
                            }
                            if (LOG.isDebugEnabled()) {
                                LOG.debug("context={}|{}|{} @ {}", new Object[]{request.getContextPath(), request.getServletPath(), request.getPathInfo(), scopedHandler});
                            }
                            if (!never()) {
                                nextScope(str3, request2, httpServletRequest2, httpServletResponse2);
                            } else if (scopedHandler._nextScope == null) {
                                scopedHandler._nextScope.doScope(str3, request2, httpServletRequest2, httpServletResponse2);
                            } else if (scopedHandler._outerScope == null) {
                                scopedHandler._outerScope.doHandle(str3, request2, httpServletRequest2, httpServletResponse2);
                            } else {
                                doHandle(str3, request2, httpServletRequest2, httpServletResponse2);
                            }
                            if (context != scopedHandler._scontext) {
                                if (scopedHandler._classLoader != null) {
                                    currentThread.setContextClassLoader(classLoader);
                                }
                                request2.setContext(context);
                                __context.set(context);
                                request2.setContextPath(contextPath);
                                request2.setServletPath(servletPath);
                                request2.setPathInfo(pathInfo);
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            pathInfo = null;
                            if (context != scopedHandler._scontext) {
                                if (scopedHandler._classLoader != null) {
                                    currentThread.setContextClassLoader(classLoader);
                                }
                                request2.setContext(context);
                                __context.set(context);
                                request2.setContextPath(contextPath);
                                request2.setServletPath(servletPath);
                                request2.setPathInfo(pathInfo);
                            }
                            throw th;
                        }
                    }
                }
            }
            str3 = scopedHandler._compactPath ? URIUtil.compactPath(str) : str;
            if (checkContext(str3, request2, httpServletResponse2)) {
                if (str3.length() > scopedHandler._contextPath.length()) {
                    if (scopedHandler._contextPath.length() > 1) {
                        str3 = str3.substring(scopedHandler._contextPath.length());
                    }
                } else if (scopedHandler._contextPath.length() == 1) {
                    str3 = str2;
                } else {
                    str3 = str2;
                    str4 = null;
                    if (scopedHandler._classLoader != null) {
                        currentThread = Thread.currentThread();
                        contextClassLoader = currentThread.getContextClassLoader();
                        currentThread.setContextClassLoader(scopedHandler._classLoader);
                        classLoader = contextClassLoader;
                        contextPath = request.getContextPath();
                        servletPath = request.getServletPath();
                        pathInfo = request.getPathInfo();
                        request2.setContext(scopedHandler._scontext);
                        __context.set(scopedHandler._scontext);
                        if (scopedHandler._contextPath.length() != 1) {
                            request2.setContextPath(scopedHandler._contextPath);
                        } else {
                            request2.setContextPath("");
                        }
                        request2.setServletPath(null);
                        request2.setPathInfo(str4);
                        if (LOG.isDebugEnabled()) {
                            LOG.debug("context={}|{}|{} @ {}", new Object[]{request.getContextPath(), request.getServletPath(), request.getPathInfo(), scopedHandler});
                        }
                        if (!never()) {
                            nextScope(str3, request2, httpServletRequest2, httpServletResponse2);
                        } else if (scopedHandler._nextScope == null) {
                            scopedHandler._nextScope.doScope(str3, request2, httpServletRequest2, httpServletResponse2);
                        } else if (scopedHandler._outerScope == null) {
                            doHandle(str3, request2, httpServletRequest2, httpServletResponse2);
                        } else {
                            scopedHandler._outerScope.doHandle(str3, request2, httpServletRequest2, httpServletResponse2);
                        }
                        if (context != scopedHandler._scontext) {
                            if (scopedHandler._classLoader != null) {
                                currentThread.setContextClassLoader(classLoader);
                            }
                            request2.setContext(context);
                            __context.set(context);
                            request2.setContextPath(contextPath);
                            request2.setServletPath(servletPath);
                            request2.setPathInfo(pathInfo);
                        }
                    }
                }
                str4 = str3;
                if (scopedHandler._classLoader != null) {
                    currentThread = Thread.currentThread();
                    contextClassLoader = currentThread.getContextClassLoader();
                    currentThread.setContextClassLoader(scopedHandler._classLoader);
                    classLoader = contextClassLoader;
                    contextPath = request.getContextPath();
                    servletPath = request.getServletPath();
                    pathInfo = request.getPathInfo();
                    request2.setContext(scopedHandler._scontext);
                    __context.set(scopedHandler._scontext);
                    if (scopedHandler._contextPath.length() != 1) {
                        request2.setContextPath("");
                    } else {
                        request2.setContextPath(scopedHandler._contextPath);
                    }
                    request2.setServletPath(null);
                    request2.setPathInfo(str4);
                    if (LOG.isDebugEnabled()) {
                        LOG.debug("context={}|{}|{} @ {}", new Object[]{request.getContextPath(), request.getServletPath(), request.getPathInfo(), scopedHandler});
                    }
                    if (!never()) {
                        nextScope(str3, request2, httpServletRequest2, httpServletResponse2);
                    } else if (scopedHandler._nextScope == null) {
                        scopedHandler._nextScope.doScope(str3, request2, httpServletRequest2, httpServletResponse2);
                    } else if (scopedHandler._outerScope == null) {
                        scopedHandler._outerScope.doHandle(str3, request2, httpServletRequest2, httpServletResponse2);
                    } else {
                        doHandle(str3, request2, httpServletRequest2, httpServletResponse2);
                    }
                    if (context != scopedHandler._scontext) {
                        if (scopedHandler._classLoader != null) {
                            currentThread.setContextClassLoader(classLoader);
                        }
                        request2.setContext(context);
                        __context.set(context);
                        request2.setContextPath(contextPath);
                        request2.setServletPath(servletPath);
                        request2.setPathInfo(pathInfo);
                    }
                }
            }
            return;
        }
        str3 = str;
        str4 = str3;
        classLoader = null;
        currentThread = null;
        try {
            contextPath = request.getContextPath();
            try {
                servletPath = request.getServletPath();
                pathInfo = request.getPathInfo();
            } catch (Throwable th3) {
                th = th3;
                servletPath = null;
                pathInfo = servletPath;
                if (context != scopedHandler._scontext) {
                    if (scopedHandler._classLoader != null) {
                        currentThread.setContextClassLoader(classLoader);
                    }
                    request2.setContext(context);
                    __context.set(context);
                    request2.setContextPath(contextPath);
                    request2.setServletPath(servletPath);
                    request2.setPathInfo(pathInfo);
                }
                throw th;
            }
            try {
                request2.setContext(scopedHandler._scontext);
                __context.set(scopedHandler._scontext);
                if (scopedHandler._contextPath.length() != 1) {
                    request2.setContextPath(scopedHandler._contextPath);
                } else {
                    request2.setContextPath("");
                }
                request2.setServletPath(null);
                request2.setPathInfo(str4);
                if (LOG.isDebugEnabled()) {
                    LOG.debug("context={}|{}|{} @ {}", new Object[]{request.getContextPath(), request.getServletPath(), request.getPathInfo(), scopedHandler});
                }
                if (!never()) {
                    nextScope(str3, request2, httpServletRequest2, httpServletResponse2);
                } else if (scopedHandler._nextScope == null) {
                    scopedHandler._nextScope.doScope(str3, request2, httpServletRequest2, httpServletResponse2);
                } else if (scopedHandler._outerScope == null) {
                    doHandle(str3, request2, httpServletRequest2, httpServletResponse2);
                } else {
                    scopedHandler._outerScope.doHandle(str3, request2, httpServletRequest2, httpServletResponse2);
                }
                if (context != scopedHandler._scontext) {
                    if (scopedHandler._classLoader != null) {
                        currentThread.setContextClassLoader(classLoader);
                    }
                    request2.setContext(context);
                    __context.set(context);
                    request2.setContextPath(contextPath);
                    request2.setServletPath(servletPath);
                    request2.setPathInfo(pathInfo);
                }
            } catch (Throwable th4) {
                th = th4;
                if (context != scopedHandler._scontext) {
                    if (scopedHandler._classLoader != null) {
                        currentThread.setContextClassLoader(classLoader);
                    }
                    request2.setContext(context);
                    __context.set(context);
                    request2.setContextPath(contextPath);
                    request2.setServletPath(servletPath);
                    request2.setPathInfo(pathInfo);
                }
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            contextPath = null;
            servletPath = contextPath;
            pathInfo = servletPath;
            if (context != scopedHandler._scontext) {
                if (scopedHandler._classLoader != null) {
                    currentThread.setContextClassLoader(classLoader);
                }
                request2.setContext(context);
                __context.set(context);
                request2.setContextPath(contextPath);
                request2.setServletPath(servletPath);
                request2.setPathInfo(pathInfo);
            }
            throw th;
        }
    }

    public void doHandle(String str, Request request, HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws IOException, ServletException {
        Object obj;
        DispatcherType dispatcherType = request.getDispatcherType();
        boolean takeNewContext = request.takeNewContext();
        if (takeNewContext) {
            try {
                int size;
                if (this._requestAttributeListeners != null) {
                    size = LazyList.size(this._requestAttributeListeners);
                    for (int i = 0; i < size; i++) {
                        request.addEventListener((EventListener) LazyList.get(this._requestAttributeListeners, i));
                    }
                }
                if (this._requestListeners != null) {
                    size = LazyList.size(this._requestListeners);
                    ServletRequestEvent servletRequestEvent = new ServletRequestEvent(this._scontext, httpServletRequest);
                    for (int i2 = 0; i2 < size; i2++) {
                        ((ServletRequestListener) LazyList.get(this._requestListeners, i2)).requestInitialized(servletRequestEvent);
                    }
                }
            } catch (String str2) {
                LOG.debug(str2);
                request.setHandled(true);
                httpServletResponse.sendError(str2.getStatus(), str2.getReason());
                if (takeNewContext) {
                    if (this._requestListeners != null) {
                        str2 = new ServletRequestEvent(this._scontext, httpServletRequest);
                        httpServletRequest = LazyList.size(this._requestListeners);
                        while (true) {
                            httpServletResponse = httpServletRequest - 1;
                            if (httpServletRequest <= null) {
                                break;
                            }
                            ((ServletRequestListener) LazyList.get(this._requestListeners, httpServletResponse)).requestDestroyed(str2);
                            obj = httpServletResponse;
                        }
                    }
                    str2 = this._requestAttributeListeners;
                    if (str2 != null) {
                        str2 = LazyList.size(str2);
                        while (true) {
                            httpServletRequest = str2 - 1;
                            if (str2 > null) {
                                request.removeEventListener((EventListener) LazyList.get(this._requestAttributeListeners, httpServletRequest));
                                Object obj2 = httpServletRequest;
                            } else {
                                return;
                            }
                        }
                    }
                    return;
                }
                return;
            } catch (Throwable th) {
                if (takeNewContext) {
                    if (this._requestListeners != null) {
                        httpServletResponse = new ServletRequestEvent(this._scontext, httpServletRequest);
                        httpServletRequest = LazyList.size(this._requestListeners);
                        while (true) {
                            int i3 = httpServletRequest - 1;
                            if (httpServletRequest <= null) {
                                break;
                            }
                            ((ServletRequestListener) LazyList.get(this._requestListeners, i3)).requestDestroyed(httpServletResponse);
                            httpServletRequest = i3;
                        }
                    }
                    httpServletRequest = this._requestAttributeListeners;
                    if (httpServletRequest != null) {
                        httpServletRequest = LazyList.size(httpServletRequest);
                        while (true) {
                            httpServletResponse = httpServletRequest - 1;
                            if (httpServletRequest <= null) {
                                break;
                            }
                            request.removeEventListener((EventListener) LazyList.get(this._requestAttributeListeners, httpServletResponse));
                            obj = httpServletResponse;
                        }
                    }
                }
            }
        }
        if (DispatcherType.REQUEST.equals(dispatcherType)) {
            if (isProtectedTarget(str2)) {
                throw new HttpException(404);
            }
        }
        if (never()) {
            nextHandle(str2, request, httpServletRequest, httpServletResponse);
        } else if (this._nextScope != null && this._nextScope == this._handler) {
            this._nextScope.doHandle(str2, request, httpServletRequest, httpServletResponse);
        } else if (this._handler != null) {
            this._handler.handle(str2, request, httpServletRequest, httpServletResponse);
        }
        if (takeNewContext) {
            if (this._requestListeners != null) {
                str2 = new ServletRequestEvent(this._scontext, httpServletRequest);
                httpServletRequest = LazyList.size(this._requestListeners);
                while (true) {
                    httpServletResponse = httpServletRequest - 1;
                    if (httpServletRequest <= null) {
                        break;
                    }
                    ((ServletRequestListener) LazyList.get(this._requestListeners, httpServletResponse)).requestDestroyed(str2);
                    obj = httpServletResponse;
                }
            }
            str2 = this._requestAttributeListeners;
            if (str2 != null) {
                str2 = LazyList.size(str2);
                while (true) {
                    httpServletRequest = str2 - 1;
                    if (str2 > null) {
                        request.removeEventListener((EventListener) LazyList.get(this._requestAttributeListeners, httpServletRequest));
                        obj2 = httpServletRequest;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    public void handle(Runnable runnable) {
        ClassLoader classLoader = null;
        Object obj;
        Thread currentThread;
        try {
            obj = (Context) __context.get();
            try {
                __context.set(this._scontext);
                if (this._classLoader != null) {
                    currentThread = Thread.currentThread();
                    try {
                        classLoader = currentThread.getContextClassLoader();
                        currentThread.setContextClassLoader(this._classLoader);
                    } catch (Throwable th) {
                        runnable = th;
                        __context.set(obj);
                        if (null != null) {
                            currentThread.setContextClassLoader(null);
                        }
                        throw runnable;
                    }
                }
                currentThread = null;
                runnable.run();
                __context.set(obj);
                if (classLoader != null) {
                    currentThread.setContextClassLoader(classLoader);
                }
            } catch (Throwable th2) {
                runnable = th2;
                currentThread = null;
                __context.set(obj);
                if (null != null) {
                    currentThread.setContextClassLoader(null);
                }
                throw runnable;
            }
        } catch (Throwable th3) {
            runnable = th3;
            obj = null;
            currentThread = obj;
            __context.set(obj);
            if (null != null) {
                currentThread.setContextClassLoader(null);
            }
            throw runnable;
        }
    }

    public boolean isProtectedTarget(String str) {
        boolean z = false;
        if (str != null) {
            if (this._protectedTargets != null) {
                while (str.startsWith("//")) {
                    str = URIUtil.compactPath(str);
                }
                int i = 0;
                while (!z) {
                    String[] strArr = this._protectedTargets;
                    if (i >= strArr.length) {
                        break;
                    }
                    int i2 = i + 1;
                    boolean startsWithIgnoreCase = StringUtil.startsWithIgnoreCase(str, strArr[i]);
                    i = i2;
                    z = startsWithIgnoreCase;
                }
            }
        }
        return z;
    }

    public void setProtectedTargets(String[] strArr) {
        if (strArr == null) {
            this._protectedTargets = null;
            return;
        }
        this._protectedTargets = new String[strArr.length];
        System.arraycopy(strArr, 0, this._protectedTargets, 0, strArr.length);
    }

    public String[] getProtectedTargets() {
        Object obj = this._protectedTargets;
        if (obj == null) {
            return null;
        }
        Object obj2 = new String[obj.length];
        System.arraycopy(obj, 0, obj2, 0, obj.length);
        return obj2;
    }

    public void removeAttribute(String str) {
        checkManagedAttribute(str, null);
        this._attributes.removeAttribute(str);
    }

    public void setAttribute(String str, Object obj) {
        checkManagedAttribute(str, obj);
        this._attributes.setAttribute(str, obj);
    }

    public void setAttributes(Attributes attributes) {
        this._attributes.clearAttributes();
        this._attributes.addAll(attributes);
        Enumeration attributeNames = this._attributes.getAttributeNames();
        while (attributeNames.hasMoreElements()) {
            String str = (String) attributeNames.nextElement();
            checkManagedAttribute(str, attributes.getAttribute(str));
        }
    }

    public void clearAttributes() {
        Enumeration attributeNames = this._attributes.getAttributeNames();
        while (attributeNames.hasMoreElements()) {
            checkManagedAttribute((String) attributeNames.nextElement(), null);
        }
        this._attributes.clearAttributes();
    }

    public void checkManagedAttribute(String str, Object obj) {
        Map map = this._managedAttributes;
        if (map != null && map.containsKey(str)) {
            setManagedAttribute(str, obj);
        }
    }

    public void setManagedAttribute(String str, Object obj) {
        getServer().getContainer().update(this, this._managedAttributes.put(str, obj), obj, str, true);
    }

    public void setClassLoader(ClassLoader classLoader) {
        this._classLoader = classLoader;
    }

    public void setContextPath(String str) {
        if (str != null && str.length() > 1) {
            if (str.endsWith("/")) {
                throw new IllegalArgumentException("ends with /");
            }
        }
        this._contextPath = str;
        if (getServer() == null) {
            return;
        }
        if (getServer().isStarting() != null || getServer().isStarted() != null) {
            str = getServer().getChildHandlersByClass(ContextHandlerCollection.class);
            int i = 0;
            while (str != null && i < str.length) {
                ((ContextHandlerCollection) str[i]).mapContexts();
                i++;
            }
        }
    }

    public void setDisplayName(String str) {
        this._displayName = str;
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
            setBaseResource(newResource(str));
        } catch (Throwable e) {
            LOG.warn(e.toString(), new Object[0]);
            LOG.debug(e);
            throw new IllegalArgumentException(str);
        }
    }

    public boolean isAliases() {
        return this._aliases;
    }

    public void setAliases(boolean z) {
        this._aliases = z;
    }

    public MimeTypes getMimeTypes() {
        if (this._mimeTypes == null) {
            this._mimeTypes = new MimeTypes();
        }
        return this._mimeTypes;
    }

    public void setMimeTypes(MimeTypes mimeTypes) {
        this._mimeTypes = mimeTypes;
    }

    public void setWelcomeFiles(String[] strArr) {
        this._welcomeFiles = strArr;
    }

    public String[] getWelcomeFiles() {
        return this._welcomeFiles;
    }

    public ErrorHandler getErrorHandler() {
        return this._errorHandler;
    }

    public void setErrorHandler(ErrorHandler errorHandler) {
        if (errorHandler != null) {
            errorHandler.setServer(getServer());
        }
        if (getServer() != null) {
            getServer().getContainer().update(this, this._errorHandler, errorHandler, "errorHandler", true);
        }
        this._errorHandler = errorHandler;
    }

    public int getMaxFormContentSize() {
        return this._maxFormContentSize;
    }

    public void setMaxFormContentSize(int i) {
        this._maxFormContentSize = i;
    }

    public int getMaxFormKeys() {
        return this._maxFormKeys;
    }

    public void setMaxFormKeys(int i) {
        this._maxFormKeys = i;
    }

    public boolean isCompactPath() {
        return this._compactPath;
    }

    public void setCompactPath(boolean z) {
        this._compactPath = z;
    }

    public String toString() {
        String[] virtualHosts = getVirtualHosts();
        StringBuilder stringBuilder = new StringBuilder();
        Package packageR = getClass().getPackage();
        if (packageR != null) {
            String name = packageR.getName();
            if (name != null && name.length() > 0) {
                for (String charAt : name.split("\\.")) {
                    stringBuilder.append(charAt.charAt(0));
                    stringBuilder.append('.');
                }
            }
        }
        stringBuilder.append(getClass().getSimpleName());
        stringBuilder.append('{');
        stringBuilder.append(getContextPath());
        stringBuilder.append(',');
        stringBuilder.append(getBaseResource());
        if (virtualHosts != null && virtualHosts.length > 0) {
            stringBuilder.append(',');
            stringBuilder.append(virtualHosts[0]);
        }
        stringBuilder.append('}');
        return stringBuilder.toString();
    }

    public synchronized Class<?> loadClass(String str) throws ClassNotFoundException {
        if (str == null) {
            return null;
        }
        if (this._classLoader == null) {
            return Loader.loadClass(getClass(), str);
        }
        return this._classLoader.loadClass(str);
    }

    public void addLocaleEncoding(String str, String str2) {
        if (this._localeEncodingMap == null) {
            this._localeEncodingMap = new HashMap();
        }
        this._localeEncodingMap.put(str, str2);
    }

    public String getLocaleEncoding(String str) {
        Map map = this._localeEncodingMap;
        if (map == null) {
            return null;
        }
        return (String) map.get(str);
    }

    public String getLocaleEncoding(Locale locale) {
        Map map = this._localeEncodingMap;
        if (map == null) {
            return null;
        }
        String str = (String) map.get(locale.toString());
        if (str == null) {
            str = (String) this._localeEncodingMap.get(locale.getLanguage());
        }
        return str;
    }

    public Resource getResource(String str) throws MalformedURLException {
        if (str == null || !str.startsWith("/")) {
            throw new MalformedURLException(str);
        } else if (this._baseResource == null) {
            return null;
        } else {
            try {
                str = URIUtil.canonicalPath(str);
                Resource addPath = this._baseResource.addPath(str);
                if (this._aliases || addPath.getAlias() == null) {
                    return addPath;
                }
                String str2 = "Aliased resource: ";
                if (LOG.isDebugEnabled()) {
                    Logger logger = LOG;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(str2);
                    stringBuilder.append(addPath);
                    stringBuilder.append("~=");
                    stringBuilder.append(addPath.getAlias());
                    logger.debug(stringBuilder.toString(), new Object[0]);
                }
                Iterator it = this._aliasChecks.iterator();
                while (it.hasNext()) {
                    AliasCheck aliasCheck = (AliasCheck) it.next();
                    if (aliasCheck.check(str, addPath)) {
                        if (LOG.isDebugEnabled() != null) {
                            str = LOG;
                            StringBuilder stringBuilder2 = new StringBuilder();
                            stringBuilder2.append(str2);
                            stringBuilder2.append(addPath);
                            stringBuilder2.append(" approved by ");
                            stringBuilder2.append(aliasCheck);
                            str.debug(stringBuilder2.toString(), new Object[0]);
                        }
                        return addPath;
                    }
                }
                return null;
            } catch (String str3) {
                LOG.ignore(str3);
                return null;
            }
        }
    }

    public Resource newResource(URL url) throws IOException {
        return Resource.newResource(url);
    }

    public Resource newResource(String str) throws IOException {
        return Resource.newResource(str);
    }

    public Set<String> getResourcePaths(String str) {
        String str2 = "/";
        try {
            str = URIUtil.canonicalPath(str);
            Resource resource = getResource(str);
            if (resource != null && resource.exists()) {
                if (!str.endsWith(str2)) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(str);
                    stringBuilder.append(str2);
                    str = stringBuilder.toString();
                }
                String[] list = resource.list();
                if (list != null) {
                    Set hashSet = new HashSet();
                    for (String append : list) {
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append(str);
                        stringBuilder2.append(append);
                        hashSet.add(stringBuilder2.toString());
                    }
                    return hashSet;
                }
            }
        } catch (String str3) {
            LOG.ignore(str3);
        }
        return Collections.emptySet();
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

    public void addAliasCheck(AliasCheck aliasCheck) {
        this._aliasChecks.add(aliasCheck);
    }

    public List<AliasCheck> getAliasChecks() {
        return this._aliasChecks;
    }
}
