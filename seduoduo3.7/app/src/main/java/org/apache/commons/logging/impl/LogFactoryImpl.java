package org.apache.commons.logging.impl;

import com.shuyu.gsyvideoplayer.utils.NetInfoModule;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.Hashtable;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogConfigurationException;
import org.apache.commons.logging.LogFactory;

/* loaded from: classes3.dex */
public class LogFactoryImpl extends LogFactory {

    /* renamed from: f */
    public static final int f42509f = 32;

    /* renamed from: g */
    public static final String[] f42510g = {"org.apache.commons.logging.impl.Log4JLogger", "org.apache.commons.logging.impl.Jdk14Logger", "org.apache.commons.logging.impl.Jdk13LumberjackLogger", "org.apache.commons.logging.impl.SimpleLog"};

    /* renamed from: h */
    public static /* synthetic */ Class f42511h;

    /* renamed from: i */
    public static /* synthetic */ Class f42512i;

    /* renamed from: j */
    public static /* synthetic */ Class f42513j;

    /* renamed from: k */
    public static /* synthetic */ Class f42514k;

    /* renamed from: m */
    public String f42516m;

    /* renamed from: p */
    public String f42519p;

    /* renamed from: r */
    public Class[] f42521r;

    /* renamed from: s */
    public Method f42522s;

    /* renamed from: t */
    public Class[] f42523t;

    /* renamed from: u */
    public boolean f42524u;

    /* renamed from: v */
    public boolean f42525v;

    /* renamed from: w */
    public boolean f42526w;

    /* renamed from: l */
    public boolean f42515l = true;

    /* renamed from: n */
    public Hashtable f42517n = new Hashtable();

    /* renamed from: o */
    public Hashtable f42518o = new Hashtable();

    /* renamed from: q */
    public Constructor f42520q = null;

    public LogFactoryImpl() {
        Class[] clsArr = new Class[1];
        Class cls = f42511h;
        if (cls == null) {
            cls = m2161b("java.lang.String");
            f42511h = cls;
        }
        clsArr[0] = cls;
        this.f42521r = clsArr;
        this.f42522s = null;
        Class[] clsArr2 = new Class[1];
        Class cls2 = f42512i;
        if (cls2 == null) {
            cls2 = m2161b("org.apache.commons.logging.LogFactory");
            f42512i = cls2;
        }
        clsArr2[0] = cls2;
        this.f42523t = clsArr2;
        m2158e();
        if (m2156f()) {
            m2157e("Instance created.");
        }
    }

    /* renamed from: b */
    public static /* synthetic */ Class m2161b(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw new NoClassDefFoundError(e.getMessage());
        }
    }

    /* renamed from: f */
    public static boolean m2156f() {
        return LogFactory.m2183f();
    }

    @Override // org.apache.commons.logging.LogFactory
    /* renamed from: a */
    public void mo2168a(String str, Object obj) {
        if (this.f42520q != null) {
            m2157e("setAttribute: call too late; configuration already performed.");
        }
        if (obj == null) {
            this.f42517n.remove(str);
        } else {
            this.f42517n.put(str, obj);
        }
        if (str.equals("use_tccl")) {
            this.f42515l = obj != null && Boolean.valueOf(obj.toString()).booleanValue();
        }
    }

    @Override // org.apache.commons.logging.LogFactory
    /* renamed from: c */
    public Log mo2159c(String str) throws LogConfigurationException {
        Log log = (Log) this.f42518o.get(str);
        if (log != null) {
            return log;
        }
        Log k = m2148k(str);
        this.f42518o.put(str, k);
        return k;
    }

    /* renamed from: e */
    public final void m2158e() {
        String str;
        ClassLoader a = m2172a(LogFactoryImpl.class);
        if (a == null) {
            str = "BOOTLOADER";
        } else {
            try {
                str = LogFactory.m2203a((Object) a);
            } catch (SecurityException unused) {
                str = NetInfoModule.CONNECTION_TYPE_UNKNOWN;
            }
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("[LogFactoryImpl@");
        stringBuffer.append(System.identityHashCode(this));
        stringBuffer.append(" from ");
        stringBuffer.append(str);
        stringBuffer.append("] ");
        this.f42516m = stringBuffer.toString();
    }

    /* renamed from: h */
    public final Log m2153h(String str) throws LogConfigurationException {
        if (m2156f()) {
            m2157e("Discovering a Log implementation...");
        }
        m2150j();
        Log log = null;
        String h = m2154h();
        if (h != null) {
            if (m2156f()) {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("Attempting to load user-specified log class '");
                stringBuffer.append(h);
                stringBuffer.append("'...");
                m2157e(stringBuffer.toString());
            }
            Log a = m2166a(h, str, true);
            if (a != null) {
                return a;
            }
            StringBuffer stringBuffer2 = new StringBuffer("User-specified log class '");
            stringBuffer2.append(h);
            stringBuffer2.append("' cannot be found or is not useable.");
            m2164a(stringBuffer2, h, "org.apache.commons.logging.impl.Log4JLogger");
            m2164a(stringBuffer2, h, "org.apache.commons.logging.impl.Jdk14Logger");
            m2164a(stringBuffer2, h, "org.apache.commons.logging.impl.Jdk13LumberjackLogger");
            m2164a(stringBuffer2, h, "org.apache.commons.logging.impl.SimpleLog");
            throw new LogConfigurationException(stringBuffer2.toString());
        }
        if (m2156f()) {
            m2157e("No user-specified Log implementation; performing discovery using the standard supported logging implementations...");
        }
        int i = 0;
        while (true) {
            String[] strArr = f42510g;
            if (i >= strArr.length || log != null) {
                break;
            }
            log = m2166a(strArr[i], str, true);
            i++;
        }
        if (log != null) {
            return log;
        }
        throw new LogConfigurationException("No suitable Log implementation");
    }

    /* renamed from: i */
    public Object m2151i(String str) {
        return this.f42517n.get(str);
    }

    /* renamed from: j */
    public final String m2149j(String str) {
        String a;
        if (m2156f()) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("[ENV] Trying to get configuration for item ");
            stringBuffer.append(str);
            m2157e(stringBuffer.toString());
        }
        Object i = m2151i(str);
        if (i != null) {
            if (m2156f()) {
                StringBuffer stringBuffer2 = new StringBuffer();
                stringBuffer2.append("[ENV] Found LogFactory attribute [");
                stringBuffer2.append(i);
                stringBuffer2.append("] for ");
                stringBuffer2.append(str);
                m2157e(stringBuffer2.toString());
            }
            return i.toString();
        }
        if (m2156f()) {
            StringBuffer stringBuffer3 = new StringBuffer();
            stringBuffer3.append("[ENV] No LogFactory attribute found for ");
            stringBuffer3.append(str);
            m2157e(stringBuffer3.toString());
        }
        try {
            a = m2167a(str, (String) null);
        } catch (SecurityException unused) {
            if (m2156f()) {
                StringBuffer stringBuffer4 = new StringBuffer();
                stringBuffer4.append("[ENV] Security prevented reading system property ");
                stringBuffer4.append(str);
                m2157e(stringBuffer4.toString());
            }
        }
        if (a != null) {
            if (m2156f()) {
                StringBuffer stringBuffer5 = new StringBuffer();
                stringBuffer5.append("[ENV] Found system property [");
                stringBuffer5.append(a);
                stringBuffer5.append("] for ");
                stringBuffer5.append(str);
                m2157e(stringBuffer5.toString());
            }
            return a;
        }
        if (m2156f()) {
            StringBuffer stringBuffer6 = new StringBuffer();
            stringBuffer6.append("[ENV] No system property found for property ");
            stringBuffer6.append(str);
            m2157e(stringBuffer6.toString());
        }
        if (m2156f()) {
            StringBuffer stringBuffer7 = new StringBuffer();
            stringBuffer7.append("[ENV] No configuration defined for item ");
            stringBuffer7.append(str);
            m2157e(stringBuffer7.toString());
        }
        return null;
    }

    /* renamed from: k */
    public Log m2148k(String str) throws LogConfigurationException {
        Log log;
        try {
            if (this.f42520q == null) {
                log = m2153h(str);
            } else {
                log = (Log) this.f42520q.newInstance(str);
            }
            if (this.f42522s != null) {
                this.f42522s.invoke(log, this);
            }
            return log;
        } catch (InvocationTargetException e) {
            e = e;
            Throwable targetException = e.getTargetException();
            if (targetException != null) {
                e = targetException;
            }
            throw new LogConfigurationException(e);
        } catch (LogConfigurationException e2) {
            throw e2;
        } catch (Throwable th) {
            LogFactory.m2198a(th);
            throw new LogConfigurationException(th);
        }
    }

    @Override // org.apache.commons.logging.LogFactory
    /* renamed from: b */
    public Log mo2163b(Class cls) throws LogConfigurationException {
        return mo2159c(cls.getName());
    }

    /* renamed from: i */
    public final ClassLoader m2152i() throws LogConfigurationException {
        Class cls = f42513j;
        if (cls == null) {
            cls = m2161b("org.apache.commons.logging.impl.LogFactoryImpl");
            f42513j = cls;
        }
        ClassLoader a = m2172a(cls);
        if (!this.f42515l) {
            return a;
        }
        ClassLoader c = m2160c();
        ClassLoader a2 = m2170a(c, a);
        if (a2 != null) {
            if (a2 != c) {
                if (!this.f42524u) {
                    throw new LogConfigurationException("Bad classloader hierarchy; LogFactoryImpl was loaded via a classloader that is not related to the current context classloader.");
                } else if (m2156f()) {
                    m2157e("Warning: the context classloader is an ancestor of the classloader that loaded LogFactoryImpl; it should be the same or a descendant. The application using commons-logging should ensure the context classloader is used correctly.");
                }
            }
            return a2;
        } else if (this.f42524u) {
            if (m2156f()) {
                m2157e("[WARNING] the context classloader is not part of a parent-child relationship with the classloader that loaded LogFactoryImpl.");
            }
            return c;
        } else {
            throw new LogConfigurationException("Bad classloader hierarchy; LogFactoryImpl was loaded via a classloader that is not related to the current context classloader.");
        }
    }

    /* renamed from: b */
    public final ClassLoader m2162b(final ClassLoader classLoader) {
        try {
            return (ClassLoader) AccessController.doPrivileged(new PrivilegedAction() { // from class: org.apache.commons.logging.impl.LogFactoryImpl.3
                @Override // java.security.PrivilegedAction
                public Object run() {
                    return classLoader.getParent();
                }
            });
        } catch (SecurityException unused) {
            m2157e("[SECURITY] Unable to obtain parent classloader");
            return null;
        }
    }

    /* renamed from: c */
    public static ClassLoader m2160c() throws LogConfigurationException {
        return (ClassLoader) AccessController.doPrivileged(new PrivilegedAction() { // from class: org.apache.commons.logging.impl.LogFactoryImpl.1
            @Override // java.security.PrivilegedAction
            public Object run() {
                return LogFactory.m2196b();
            }
        });
    }

    /* renamed from: e */
    public void m2157e(String str) {
        if (m2156f()) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(this.f42516m);
            stringBuffer.append(str);
            LogFactory.m2182f(stringBuffer.toString());
        }
    }

    /* renamed from: a */
    public static ClassLoader m2172a(Class cls) {
        return LogFactory.m2207a(cls);
    }

    /* renamed from: a */
    public static String m2167a(final String str, final String str2) throws SecurityException {
        return (String) AccessController.doPrivileged(new PrivilegedAction() { // from class: org.apache.commons.logging.impl.LogFactoryImpl.2
            @Override // java.security.PrivilegedAction
            public Object run() {
                return System.getProperty(str, str2);
            }
        });
    }

    /* renamed from: a */
    public final boolean m2165a(String str, boolean z) {
        String j = m2149j(str);
        return j == null ? z : Boolean.valueOf(j).booleanValue();
    }

    /* renamed from: a */
    public final void m2164a(StringBuffer stringBuffer, String str, String str2) {
        if (!str.equals(str2) && str.regionMatches(true, 0, str2, 0, f42509f + 5)) {
            stringBuffer.append(" Did you mean '");
            stringBuffer.append(str2);
            stringBuffer.append("'?");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0158 A[LOOP:0: B:6:0x0037->B:39:0x0158, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01be A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01bb A[EDGE_INSN: B:65:0x01bb->B:46:0x01bb ?: BREAK  , SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final org.apache.commons.logging.Log m2166a(java.lang.String r17, java.lang.String r18, boolean r19) throws org.apache.commons.logging.LogConfigurationException {
        /*
            Method dump skipped, instructions count: 572
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.logging.impl.LogFactoryImpl.m2166a(java.lang.String, java.lang.String, boolean):org.apache.commons.logging.Log");
    }

    /* renamed from: j */
    public final void m2150j() {
        this.f42524u = m2165a("org.apache.commons.logging.Log.allowFlawedContext", true);
        this.f42525v = m2165a("org.apache.commons.logging.Log.allowFlawedDiscovery", true);
        this.f42526w = m2165a("org.apache.commons.logging.Log.allowFlawedHierarchy", true);
    }

    /* renamed from: h */
    public final String m2154h() {
        if (m2156f()) {
            m2157e("Trying to get log class from attribute 'org.apache.commons.logging.Log'");
        }
        String str = (String) m2151i("org.apache.commons.logging.Log");
        if (str == null) {
            if (m2156f()) {
                m2157e("Trying to get log class from attribute 'org.apache.commons.logging.log'");
            }
            str = (String) m2151i("org.apache.commons.logging.log");
        }
        if (str == null) {
            if (m2156f()) {
                m2157e("Trying to get log class from system property 'org.apache.commons.logging.Log'");
            }
            try {
                str = m2167a("org.apache.commons.logging.Log", (String) null);
            } catch (SecurityException e) {
                if (m2156f()) {
                    StringBuffer stringBuffer = new StringBuffer();
                    stringBuffer.append("No access allowed to system property 'org.apache.commons.logging.Log' - ");
                    stringBuffer.append(e.getMessage());
                    m2157e(stringBuffer.toString());
                }
            }
        }
        if (str == null) {
            if (m2156f()) {
                m2157e("Trying to get log class from system property 'org.apache.commons.logging.log'");
            }
            try {
                str = m2167a("org.apache.commons.logging.log", (String) null);
            } catch (SecurityException e2) {
                if (m2156f()) {
                    StringBuffer stringBuffer2 = new StringBuffer();
                    stringBuffer2.append("No access allowed to system property 'org.apache.commons.logging.log' - ");
                    stringBuffer2.append(e2.getMessage());
                    m2157e(stringBuffer2.toString());
                }
            }
        }
        return str != null ? str.trim() : str;
    }

    /* renamed from: a */
    public final ClassLoader m2170a(ClassLoader classLoader, ClassLoader classLoader2) {
        if (classLoader == null) {
            return classLoader2;
        }
        if (classLoader2 == null) {
            return classLoader;
        }
        ClassLoader classLoader3 = classLoader;
        while (classLoader3 != null) {
            if (classLoader3 == classLoader2) {
                return classLoader;
            }
            classLoader3 = m2162b(classLoader3);
        }
        ClassLoader classLoader4 = classLoader2;
        while (classLoader4 != null) {
            if (classLoader4 == classLoader) {
                return classLoader2;
            }
            classLoader4 = m2162b(classLoader4);
        }
        return null;
    }

    /* renamed from: a */
    public final void m2169a(String str, ClassLoader classLoader, Throwable th) {
        Throwable targetException;
        Throwable exception;
        if (m2156f()) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("Could not instantiate Log '");
            stringBuffer.append(str);
            stringBuffer.append("' -- ");
            stringBuffer.append(th.getClass().getName());
            stringBuffer.append(": ");
            stringBuffer.append(th.getLocalizedMessage());
            m2157e(stringBuffer.toString());
            if ((th instanceof InvocationTargetException) && (targetException = ((InvocationTargetException) th).getTargetException()) != null) {
                StringBuffer stringBuffer2 = new StringBuffer();
                stringBuffer2.append("... InvocationTargetException: ");
                stringBuffer2.append(targetException.getClass().getName());
                stringBuffer2.append(": ");
                stringBuffer2.append(targetException.getLocalizedMessage());
                m2157e(stringBuffer2.toString());
                if ((targetException instanceof ExceptionInInitializerError) && (exception = ((ExceptionInInitializerError) targetException).getException()) != null) {
                    StringWriter stringWriter = new StringWriter();
                    exception.printStackTrace(new PrintWriter((Writer) stringWriter, true));
                    StringBuffer stringBuffer3 = new StringBuffer();
                    stringBuffer3.append("... ExceptionInInitializerError: ");
                    stringBuffer3.append(stringWriter.toString());
                    m2157e(stringBuffer3.toString());
                }
            }
        }
        if (!this.f42525v) {
            throw new LogConfigurationException(th);
        }
    }

    /* renamed from: a */
    public final void m2171a(ClassLoader classLoader, Class cls) throws LogConfigurationException {
        Class cls2;
        Class cls3 = f42514k;
        if (cls3 == null) {
            cls3 = m2161b("org.apache.commons.logging.Log");
            f42514k = cls3;
        }
        String name = cls3.getName();
        Class<?>[] interfaces = cls.getInterfaces();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= interfaces.length) {
                break;
            } else if (name.equals(interfaces[i].getName())) {
                z = true;
                break;
            } else {
                i++;
            }
        }
        if (z) {
            if (m2156f()) {
                try {
                    if (f42514k == null) {
                        cls2 = m2161b("org.apache.commons.logging.Log");
                        f42514k = cls2;
                    } else {
                        cls2 = f42514k;
                    }
                    ClassLoader a = m2172a(cls2);
                    StringBuffer stringBuffer = new StringBuffer();
                    stringBuffer.append("Class '");
                    stringBuffer.append(cls.getName());
                    stringBuffer.append("' was found in classloader ");
                    stringBuffer.append(LogFactory.m2203a((Object) classLoader));
                    stringBuffer.append(". It is bound to a Log interface which is not");
                    stringBuffer.append(" the one loaded from classloader ");
                    stringBuffer.append(LogFactory.m2203a((Object) a));
                    m2157e(stringBuffer.toString());
                } catch (Throwable th) {
                    LogFactory.m2198a(th);
                    StringBuffer stringBuffer2 = new StringBuffer();
                    stringBuffer2.append("Error while trying to output diagnostics about bad class '");
                    stringBuffer2.append(cls);
                    stringBuffer2.append("'");
                    m2157e(stringBuffer2.toString());
                }
            }
            if (!this.f42526w) {
                StringBuffer stringBuffer3 = new StringBuffer();
                stringBuffer3.append("Terminating logging for this context ");
                stringBuffer3.append("due to bad log hierarchy. ");
                stringBuffer3.append("You have more than one version of '");
                Class cls4 = f42514k;
                if (cls4 == null) {
                    cls4 = m2161b("org.apache.commons.logging.Log");
                    f42514k = cls4;
                }
                stringBuffer3.append(cls4.getName());
                stringBuffer3.append("' visible.");
                if (m2156f()) {
                    m2157e(stringBuffer3.toString());
                }
                throw new LogConfigurationException(stringBuffer3.toString());
            } else if (m2156f()) {
                StringBuffer stringBuffer4 = new StringBuffer();
                stringBuffer4.append("Warning: bad log hierarchy. ");
                stringBuffer4.append("You have more than one version of '");
                Class cls5 = f42514k;
                if (cls5 == null) {
                    cls5 = m2161b("org.apache.commons.logging.Log");
                    f42514k = cls5;
                }
                stringBuffer4.append(cls5.getName());
                stringBuffer4.append("' visible.");
                m2157e(stringBuffer4.toString());
            }
        } else if (!this.f42525v) {
            StringBuffer stringBuffer5 = new StringBuffer();
            stringBuffer5.append("Terminating logging for this context. ");
            stringBuffer5.append("Log class '");
            stringBuffer5.append(cls.getName());
            stringBuffer5.append("' does not implement the Log interface.");
            if (m2156f()) {
                m2157e(stringBuffer5.toString());
            }
            throw new LogConfigurationException(stringBuffer5.toString());
        } else if (m2156f()) {
            StringBuffer stringBuffer6 = new StringBuffer();
            stringBuffer6.append("[WARNING] Log class '");
            stringBuffer6.append(cls.getName());
            stringBuffer6.append("' does not implement the Log interface.");
            m2157e(stringBuffer6.toString());
        }
    }
}
