package org.apache.commons.logging;

import com.shuyu.gsyvideoplayer.utils.NetInfoModule;
import java.io.BufferedReader;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.io.UnsupportedEncodingException;
import java.net.URL;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Properties;

/* loaded from: classes3.dex */
public abstract class LogFactory {

    /* renamed from: a */
    public static PrintStream f42477a;

    /* renamed from: b */
    public static final String f42478b;

    /* renamed from: c */
    public static Hashtable f42479c;

    /* renamed from: d */
    public static volatile LogFactory f42480d;

    /* renamed from: e */
    public static /* synthetic */ Class f42481e;
    public static final ClassLoader thisClassLoader;

    static {
        String str;
        Class cls = f42481e;
        if (cls == null) {
            cls = m2194b("org.apache.commons.logging.LogFactory");
            f42481e = cls;
        }
        thisClassLoader = m2207a(cls);
        try {
            str = thisClassLoader == null ? "BOOTLOADER" : m2203a((Object) thisClassLoader);
        } catch (SecurityException unused) {
            str = NetInfoModule.CONNECTION_TYPE_UNKNOWN;
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("[LogFactory from ");
        stringBuffer.append(str);
        stringBuffer.append("] ");
        f42478b = stringBuffer.toString();
        f42477a = m2186e();
        Class cls2 = f42481e;
        if (cls2 == null) {
            cls2 = m2194b("org.apache.commons.logging.LogFactory");
            f42481e = cls2;
        }
        m2185e(cls2);
        f42479c = m2208a();
        if (m2183f()) {
            m2184e("BOOTSTRAP COMPLETED");
        }
    }

    /* renamed from: b */
    public static ClassLoader m2196b() throws LogConfigurationException {
        try {
            return Thread.currentThread().getContextClassLoader();
        } catch (SecurityException unused) {
            return null;
        }
    }

    /* renamed from: c */
    public static Log m2191c(Class cls) throws LogConfigurationException {
        return m2189d().mo2163b(cls);
    }

    /* renamed from: d */
    public static LogFactory m2189d() throws LogConfigurationException {
        BufferedReader bufferedReader;
        String property;
        ClassLoader c = m2192c();
        if (c == null && m2183f()) {
            m2184e("Context classloader is null.");
        }
        LogFactory a = m2206a(c);
        if (a != null) {
            return a;
        }
        if (m2183f()) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("[LOOKUP] LogFactory implementation requested for the first time for context classloader ");
            stringBuffer.append(m2203a((Object) c));
            m2184e(stringBuffer.toString());
            m2193b("[LOOKUP] ", c);
        }
        Properties a2 = m2205a(c, "commons-logging.properties");
        ClassLoader classLoader = (a2 == null || (property = a2.getProperty("use_tccl")) == null || Boolean.valueOf(property).booleanValue()) ? c : thisClassLoader;
        if (m2183f()) {
            m2184e("[LOOKUP] Looking for system property [org.apache.commons.logging.LogFactory] to define the LogFactory subclass to use...");
        }
        try {
            String a3 = m2199a("org.apache.commons.logging.LogFactory", (String) null);
            if (a3 != null) {
                if (m2183f()) {
                    StringBuffer stringBuffer2 = new StringBuffer();
                    stringBuffer2.append("[LOOKUP] Creating an instance of LogFactory class '");
                    stringBuffer2.append(a3);
                    stringBuffer2.append("' as specified by system property ");
                    stringBuffer2.append("org.apache.commons.logging.LogFactory");
                    m2184e(stringBuffer2.toString());
                }
                a = m2200a(a3, classLoader, c);
            } else if (m2183f()) {
                m2184e("[LOOKUP] No system property [org.apache.commons.logging.LogFactory] defined.");
            }
        } catch (SecurityException e) {
            if (m2183f()) {
                StringBuffer stringBuffer3 = new StringBuffer();
                stringBuffer3.append("[LOOKUP] A security exception occurred while trying to create an instance of the custom factory class: [");
                stringBuffer3.append(m2181g(e.getMessage()));
                stringBuffer3.append("]. Trying alternative implementations...");
                m2184e(stringBuffer3.toString());
            }
        } catch (RuntimeException e2) {
            if (m2183f()) {
                StringBuffer stringBuffer4 = new StringBuffer();
                stringBuffer4.append("[LOOKUP] An exception occurred while trying to create an instance of the custom factory class: [");
                stringBuffer4.append(m2181g(e2.getMessage()));
                stringBuffer4.append("] as specified by a system property.");
                m2184e(stringBuffer4.toString());
            }
            throw e2;
        }
        if (a == null) {
            if (m2183f()) {
                m2184e("[LOOKUP] Looking for a resource file of name [META-INF/services/org.apache.commons.logging.LogFactory] to define the LogFactory subclass to use...");
            }
            try {
                InputStream b = m2195b(c, "META-INF/services/org.apache.commons.logging.LogFactory");
                if (b != null) {
                    try {
                        bufferedReader = new BufferedReader(new InputStreamReader(b, "UTF-8"));
                    } catch (UnsupportedEncodingException unused) {
                        bufferedReader = new BufferedReader(new InputStreamReader(b));
                    }
                    String readLine = bufferedReader.readLine();
                    bufferedReader.close();
                    if (readLine != null && !"".equals(readLine)) {
                        if (m2183f()) {
                            StringBuffer stringBuffer5 = new StringBuffer();
                            stringBuffer5.append("[LOOKUP]  Creating an instance of LogFactory class ");
                            stringBuffer5.append(readLine);
                            stringBuffer5.append(" as specified by file '");
                            stringBuffer5.append("META-INF/services/org.apache.commons.logging.LogFactory");
                            stringBuffer5.append("' which was present in the path of the context classloader.");
                            m2184e(stringBuffer5.toString());
                        }
                        a = m2200a(readLine, classLoader, c);
                    }
                } else if (m2183f()) {
                    m2184e("[LOOKUP] No resource file with name 'META-INF/services/org.apache.commons.logging.LogFactory' found.");
                }
            } catch (Exception e3) {
                if (m2183f()) {
                    StringBuffer stringBuffer6 = new StringBuffer();
                    stringBuffer6.append("[LOOKUP] A security exception occurred while trying to create an instance of the custom factory class: [");
                    stringBuffer6.append(m2181g(e3.getMessage()));
                    stringBuffer6.append("]. Trying alternative implementations...");
                    m2184e(stringBuffer6.toString());
                }
            }
        }
        if (a == null) {
            if (a2 != null) {
                if (m2183f()) {
                    m2184e("[LOOKUP] Looking in properties file for entry with key 'org.apache.commons.logging.LogFactory' to define the LogFactory subclass to use...");
                }
                String property2 = a2.getProperty("org.apache.commons.logging.LogFactory");
                if (property2 != null) {
                    if (m2183f()) {
                        StringBuffer stringBuffer7 = new StringBuffer();
                        stringBuffer7.append("[LOOKUP] Properties file specifies LogFactory subclass '");
                        stringBuffer7.append(property2);
                        stringBuffer7.append("'");
                        m2184e(stringBuffer7.toString());
                    }
                    a = m2200a(property2, classLoader, c);
                } else if (m2183f()) {
                    m2184e("[LOOKUP] Properties file has no entry specifying LogFactory subclass.");
                }
            } else if (m2183f()) {
                m2184e("[LOOKUP] No properties file available to determine LogFactory subclass from..");
            }
        }
        if (a == null) {
            if (m2183f()) {
                m2184e("[LOOKUP] Loading the default LogFactory implementation 'org.apache.commons.logging.impl.LogFactoryImpl' via the same classloader that loaded this LogFactory class (ie not looking in the context classloader).");
            }
            a = m2200a("org.apache.commons.logging.impl.LogFactoryImpl", thisClassLoader, c);
        }
        if (a != null) {
            m2204a(c, a);
            if (a2 != null) {
                Enumeration<?> propertyNames = a2.propertyNames();
                while (propertyNames.hasMoreElements()) {
                    String str = (String) propertyNames.nextElement();
                    a.mo2168a(str, (Object) a2.getProperty(str));
                }
            }
        }
        return a;
    }

    /* renamed from: e */
    public static PrintStream m2186e() {
        try {
            String a = m2199a("org.apache.commons.logging.diagnostics.dest", (String) null);
            if (a == null) {
                return null;
            }
            if (a.equals("STDOUT")) {
                return System.out;
            }
            if (a.equals("STDERR")) {
                return System.err;
            }
            return new PrintStream(new FileOutputStream(a, true));
        } catch (IOException | SecurityException unused) {
            return null;
        }
    }

    /* renamed from: f */
    public static boolean m2183f() {
        return f42477a != null;
    }

    /* renamed from: g */
    public static String m2181g(String str) {
        if (str == null) {
            return null;
        }
        return str.trim();
    }

    /* renamed from: a */
    public abstract void mo2168a(String str, Object obj);

    /* renamed from: b */
    public abstract Log mo2163b(Class cls) throws LogConfigurationException;

    /* renamed from: c */
    public abstract Log mo2159c(String str) throws LogConfigurationException;

    /* renamed from: a */
    public static final Hashtable m2208a() {
        String str;
        Hashtable hashtable = null;
        try {
            str = m2199a("org.apache.commons.logging.LogFactory.HashtableImpl", (String) null);
        } catch (SecurityException unused) {
            str = null;
        }
        if (str == null) {
            str = "org.apache.commons.logging.impl.WeakHashtable";
        }
        try {
            hashtable = (Hashtable) Class.forName(str).newInstance();
        } catch (Throwable th) {
            m2198a(th);
            if (!"org.apache.commons.logging.impl.WeakHashtable".equals(str)) {
                if (m2183f()) {
                    m2184e("[ERROR] LogFactory: Load of custom hashtable failed");
                } else {
                    System.err.println("[ERROR] LogFactory: Load of custom hashtable failed");
                }
            }
        }
        return hashtable == null ? new Hashtable() : hashtable;
    }

    /* renamed from: b */
    public static /* synthetic */ Class m2194b(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw new NoClassDefFoundError(e.getMessage());
        }
    }

    /* renamed from: c */
    public static ClassLoader m2192c() throws LogConfigurationException {
        return (ClassLoader) AccessController.doPrivileged(new PrivilegedAction() { // from class: org.apache.commons.logging.LogFactory.1
            @Override // java.security.PrivilegedAction
            public Object run() {
                return LogFactory.m2196b();
            }
        });
    }

    /* renamed from: f */
    public static final void m2182f(String str) {
        PrintStream printStream = f42477a;
        if (printStream != null) {
            printStream.println(str);
            f42477a.flush();
        }
    }

    /* renamed from: b */
    public static InputStream m2195b(final ClassLoader classLoader, final String str) {
        return (InputStream) AccessController.doPrivileged(new PrivilegedAction() { // from class: org.apache.commons.logging.LogFactory.3
            @Override // java.security.PrivilegedAction
            public Object run() {
                ClassLoader classLoader2 = classLoader;
                if (classLoader2 != null) {
                    return classLoader2.getResourceAsStream(str);
                }
                return ClassLoader.getSystemResourceAsStream(str);
            }
        });
    }

    /* renamed from: c */
    public static Enumeration m2190c(final ClassLoader classLoader, final String str) {
        return (Enumeration) AccessController.doPrivileged(new PrivilegedAction() { // from class: org.apache.commons.logging.LogFactory.4
            @Override // java.security.PrivilegedAction
            public Object run() {
                try {
                    if (classLoader != null) {
                        return classLoader.getResources(str);
                    }
                    return ClassLoader.getSystemResources(str);
                } catch (IOException e) {
                    if (LogFactory.m2183f()) {
                        StringBuffer stringBuffer = new StringBuffer();
                        stringBuffer.append("Exception while trying to find configuration file ");
                        stringBuffer.append(str);
                        stringBuffer.append(":");
                        stringBuffer.append(e.getMessage());
                        LogFactory.m2184e(stringBuffer.toString());
                    }
                    return null;
                } catch (NoSuchMethodError unused) {
                    return null;
                }
            }
        });
    }

    /* renamed from: b */
    public static void m2193b(String str, ClassLoader classLoader) {
        if (m2183f()) {
            if (classLoader != null) {
                String obj = classLoader.toString();
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append(str);
                stringBuffer.append(m2203a((Object) classLoader));
                stringBuffer.append(" == '");
                stringBuffer.append(obj);
                stringBuffer.append("'");
                m2184e(stringBuffer.toString());
            }
            try {
                ClassLoader systemClassLoader = ClassLoader.getSystemClassLoader();
                if (classLoader != null) {
                    StringBuffer stringBuffer2 = new StringBuffer();
                    stringBuffer2.append(str);
                    stringBuffer2.append("ClassLoader tree:");
                    StringBuffer stringBuffer3 = new StringBuffer(stringBuffer2.toString());
                    do {
                        stringBuffer3.append(m2203a((Object) classLoader));
                        if (classLoader == systemClassLoader) {
                            stringBuffer3.append(" (SYSTEM) ");
                        }
                        try {
                            classLoader = classLoader.getParent();
                            stringBuffer3.append(" --> ");
                        } catch (SecurityException unused) {
                            stringBuffer3.append(" --> SECRET");
                        }
                    } while (classLoader != null);
                    stringBuffer3.append("BOOT");
                    m2184e(stringBuffer3.toString());
                }
            } catch (SecurityException unused2) {
                StringBuffer stringBuffer4 = new StringBuffer();
                stringBuffer4.append(str);
                stringBuffer4.append("Security forbids determining the system classloader.");
                m2184e(stringBuffer4.toString());
            }
        }
    }

    /* renamed from: e */
    public static final void m2184e(String str) {
        PrintStream printStream = f42477a;
        if (printStream != null) {
            printStream.print(f42478b);
            f42477a.println(str);
            f42477a.flush();
        }
    }

    /* renamed from: a */
    public static void m2198a(Throwable th) {
        if (th instanceof ThreadDeath) {
            throw ((ThreadDeath) th);
        } else if (th instanceof VirtualMachineError) {
            throw ((VirtualMachineError) th);
        }
    }

    /* renamed from: e */
    public static void m2185e(Class cls) {
        if (m2183f()) {
            try {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("[ENV] Extension directories (java.ext.dir): ");
                stringBuffer.append(System.getProperty("java.ext.dir"));
                m2184e(stringBuffer.toString());
                StringBuffer stringBuffer2 = new StringBuffer();
                stringBuffer2.append("[ENV] Application classpath (java.class.path): ");
                stringBuffer2.append(System.getProperty("java.class.path"));
                m2184e(stringBuffer2.toString());
            } catch (SecurityException unused) {
                m2184e("[ENV] Security setting prevent interrogation of system classpaths.");
            }
            String name = cls.getName();
            try {
                ClassLoader a = m2207a(cls);
                StringBuffer stringBuffer3 = new StringBuffer();
                stringBuffer3.append("[ENV] Class ");
                stringBuffer3.append(name);
                stringBuffer3.append(" was loaded via classloader ");
                stringBuffer3.append(m2203a((Object) a));
                m2184e(stringBuffer3.toString());
                StringBuffer stringBuffer4 = new StringBuffer();
                stringBuffer4.append("[ENV] Ancestry of classloader which loaded ");
                stringBuffer4.append(name);
                stringBuffer4.append(" is ");
                m2193b(stringBuffer4.toString(), a);
            } catch (SecurityException unused2) {
                StringBuffer stringBuffer5 = new StringBuffer();
                stringBuffer5.append("[ENV] Security forbids determining the classloader for ");
                stringBuffer5.append(name);
                m2184e(stringBuffer5.toString());
            }
        }
    }

    /* renamed from: a */
    public static ClassLoader m2207a(Class cls) {
        try {
            return cls.getClassLoader();
        } catch (SecurityException e) {
            if (m2183f()) {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("Unable to get classloader for class '");
                stringBuffer.append(cls);
                stringBuffer.append("' due to security restrictions - ");
                stringBuffer.append(e.getMessage());
                m2184e(stringBuffer.toString());
            }
            throw e;
        }
    }

    /* renamed from: a */
    public static LogFactory m2206a(ClassLoader classLoader) {
        if (classLoader == null) {
            return f42480d;
        }
        return (LogFactory) f42479c.get(classLoader);
    }

    /* renamed from: a */
    public static void m2204a(ClassLoader classLoader, LogFactory logFactory) {
        if (logFactory == null) {
            return;
        }
        if (classLoader == null) {
            f42480d = logFactory;
        } else {
            f42479c.put(classLoader, logFactory);
        }
    }

    /* renamed from: a */
    public static LogFactory m2200a(final String str, final ClassLoader classLoader, ClassLoader classLoader2) throws LogConfigurationException {
        Object doPrivileged = AccessController.doPrivileged(new PrivilegedAction() { // from class: org.apache.commons.logging.LogFactory.2
            @Override // java.security.PrivilegedAction
            public Object run() {
                return LogFactory.m2201a(str, classLoader);
            }
        });
        if (doPrivileged instanceof LogConfigurationException) {
            LogConfigurationException logConfigurationException = (LogConfigurationException) doPrivileged;
            if (m2183f()) {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("An error occurred while loading the factory class:");
                stringBuffer.append(logConfigurationException.getMessage());
                m2184e(stringBuffer.toString());
            }
            throw logConfigurationException;
        }
        if (m2183f()) {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append("Created object ");
            stringBuffer2.append(m2203a(doPrivileged));
            stringBuffer2.append(" to manage classloader ");
            stringBuffer2.append(m2203a((Object) classLoader2));
            m2184e(stringBuffer2.toString());
        }
        return (LogFactory) doPrivileged;
    }

    /* renamed from: a */
    public static Object m2201a(String str, ClassLoader classLoader) {
        Class cls;
        Class cls2;
        Class cls3;
        Class<?> cls4 = null;
        try {
            if (classLoader != null) {
                try {
                    try {
                        try {
                            cls4 = classLoader.loadClass(str);
                            if (f42481e == null) {
                                cls2 = m2194b("org.apache.commons.logging.LogFactory");
                                f42481e = cls2;
                            } else {
                                cls2 = f42481e;
                            }
                            if (cls2.isAssignableFrom(cls4)) {
                                if (m2183f()) {
                                    StringBuffer stringBuffer = new StringBuffer();
                                    stringBuffer.append("Loaded class ");
                                    stringBuffer.append(cls4.getName());
                                    stringBuffer.append(" from classloader ");
                                    stringBuffer.append(m2203a((Object) classLoader));
                                    m2184e(stringBuffer.toString());
                                }
                            } else if (m2183f()) {
                                StringBuffer stringBuffer2 = new StringBuffer();
                                stringBuffer2.append("Factory class ");
                                stringBuffer2.append(cls4.getName());
                                stringBuffer2.append(" loaded from classloader ");
                                stringBuffer2.append(m2203a((Object) cls4.getClassLoader()));
                                stringBuffer2.append(" does not extend '");
                                if (f42481e == null) {
                                    cls3 = m2194b("org.apache.commons.logging.LogFactory");
                                    f42481e = cls3;
                                } else {
                                    cls3 = f42481e;
                                }
                                stringBuffer2.append(cls3.getName());
                                stringBuffer2.append("' as loaded by this classloader.");
                                m2184e(stringBuffer2.toString());
                                m2193b("[BAD CL TREE] ", classLoader);
                            }
                            return (LogFactory) cls4.newInstance();
                        } catch (ClassNotFoundException e) {
                            if (classLoader == thisClassLoader) {
                                if (m2183f()) {
                                    StringBuffer stringBuffer3 = new StringBuffer();
                                    stringBuffer3.append("Unable to locate any class called '");
                                    stringBuffer3.append(str);
                                    stringBuffer3.append("' via classloader ");
                                    stringBuffer3.append(m2203a((Object) classLoader));
                                    m2184e(stringBuffer3.toString());
                                }
                                throw e;
                            }
                        }
                    } catch (NoClassDefFoundError e2) {
                        if (classLoader == thisClassLoader) {
                            if (m2183f()) {
                                StringBuffer stringBuffer4 = new StringBuffer();
                                stringBuffer4.append("Class '");
                                stringBuffer4.append(str);
                                stringBuffer4.append("' cannot be loaded");
                                stringBuffer4.append(" via classloader ");
                                stringBuffer4.append(m2203a((Object) classLoader));
                                stringBuffer4.append(" - it depends on some other class that cannot be found.");
                                m2184e(stringBuffer4.toString());
                            }
                            throw e2;
                        }
                    }
                } catch (ClassCastException unused) {
                    if (classLoader == thisClassLoader) {
                        boolean d = m2188d(cls4);
                        StringBuffer stringBuffer5 = new StringBuffer();
                        stringBuffer5.append("The application has specified that a custom LogFactory implementation ");
                        stringBuffer5.append("should be used but Class '");
                        stringBuffer5.append(str);
                        stringBuffer5.append("' cannot be converted to '");
                        if (f42481e == null) {
                            cls = m2194b("org.apache.commons.logging.LogFactory");
                            f42481e = cls;
                        } else {
                            cls = f42481e;
                        }
                        stringBuffer5.append(cls.getName());
                        stringBuffer5.append("'. ");
                        if (d) {
                            stringBuffer5.append("The conflict is caused by the presence of multiple LogFactory classes ");
                            stringBuffer5.append("in incompatible classloaders. ");
                            stringBuffer5.append("Background can be found in http://commons.apache.org/logging/tech.html. ");
                            stringBuffer5.append("If you have not explicitly specified a custom LogFactory then it is likely ");
                            stringBuffer5.append("that the container has set one without your knowledge. ");
                            stringBuffer5.append("In this case, consider using the commons-logging-adapters.jar file or ");
                            stringBuffer5.append("specifying the standard LogFactory from the command line. ");
                        } else {
                            stringBuffer5.append("Please check the custom implementation. ");
                        }
                        stringBuffer5.append("Help can be found @http://commons.apache.org/logging/troubleshooting.html.");
                        if (m2183f()) {
                            m2184e(stringBuffer5.toString());
                        }
                        throw new ClassCastException(stringBuffer5.toString());
                    }
                }
            }
            if (m2183f()) {
                StringBuffer stringBuffer6 = new StringBuffer();
                stringBuffer6.append("Unable to load factory class via classloader ");
                stringBuffer6.append(m2203a((Object) classLoader));
                stringBuffer6.append(" - trying the classloader associated with this LogFactory.");
                m2184e(stringBuffer6.toString());
            }
            return (LogFactory) Class.forName(str).newInstance();
        } catch (Exception e3) {
            if (m2183f()) {
                m2184e("Unable to create LogFactory instance.");
            }
            if (cls4 != null) {
                Class cls5 = f42481e;
                if (cls5 == null) {
                    cls5 = m2194b("org.apache.commons.logging.LogFactory");
                    f42481e = cls5;
                }
                if (!cls5.isAssignableFrom(cls4)) {
                    return new LogConfigurationException("The chosen LogFactory implementation does not extend LogFactory. Please check your configuration.", e3);
                }
            }
            return new LogConfigurationException(e3);
        }
    }

    /* renamed from: d */
    public static Log m2187d(String str) throws LogConfigurationException {
        return m2189d().mo2159c(str);
    }

    /* renamed from: d */
    public static boolean m2188d(Class cls) {
        boolean z = false;
        if (cls != null) {
            try {
                ClassLoader classLoader = cls.getClassLoader();
                if (classLoader == null) {
                    m2184e("[CUSTOM LOG FACTORY] was loaded by the boot classloader");
                } else {
                    m2193b("[CUSTOM LOG FACTORY] ", classLoader);
                    z = Class.forName("org.apache.commons.logging.LogFactory", false, classLoader).isAssignableFrom(cls);
                    if (z) {
                        StringBuffer stringBuffer = new StringBuffer();
                        stringBuffer.append("[CUSTOM LOG FACTORY] ");
                        stringBuffer.append(cls.getName());
                        stringBuffer.append(" implements LogFactory but was loaded by an incompatible classloader.");
                        m2184e(stringBuffer.toString());
                    } else {
                        StringBuffer stringBuffer2 = new StringBuffer();
                        stringBuffer2.append("[CUSTOM LOG FACTORY] ");
                        stringBuffer2.append(cls.getName());
                        stringBuffer2.append(" does not implement LogFactory.");
                        m2184e(stringBuffer2.toString());
                    }
                }
            } catch (ClassNotFoundException unused) {
                m2184e("[CUSTOM LOG FACTORY] LogFactory class cannot be loaded by classloader which loaded the custom LogFactory implementation. Is the custom factory in the right classloader?");
            } catch (LinkageError e) {
                StringBuffer stringBuffer3 = new StringBuffer();
                stringBuffer3.append("[CUSTOM LOG FACTORY] LinkageError thrown whilst trying to determine whether the compatibility was caused by a classloader conflict: ");
                stringBuffer3.append(e.getMessage());
                m2184e(stringBuffer3.toString());
            } catch (SecurityException e2) {
                StringBuffer stringBuffer4 = new StringBuffer();
                stringBuffer4.append("[CUSTOM LOG FACTORY] SecurityException thrown whilst trying to determine whether the compatibility was caused by a classloader conflict: ");
                stringBuffer4.append(e2.getMessage());
                m2184e(stringBuffer4.toString());
            }
        }
        return z;
    }

    /* renamed from: a */
    public static Properties m2197a(final URL url) {
        return (Properties) AccessController.doPrivileged(new PrivilegedAction() { // from class: org.apache.commons.logging.LogFactory.5
            /* JADX WARN: Removed duplicated region for block: B:40:0x0078 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            @Override // java.security.PrivilegedAction
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public java.lang.Object run() {
                /*
                    r6 = this;
                    java.lang.String r0 = "Unable to close stream for URL "
                    r1 = 0
                    java.net.URL r2 = r1     // Catch: java.lang.Throwable -> L40 java.io.IOException -> L45
                    java.net.URLConnection r2 = r2.openConnection()     // Catch: java.lang.Throwable -> L40 java.io.IOException -> L45
                    r3 = 0
                    r2.setUseCaches(r3)     // Catch: java.lang.Throwable -> L40 java.io.IOException -> L45
                    java.io.InputStream r2 = r2.getInputStream()     // Catch: java.lang.Throwable -> L40 java.io.IOException -> L45
                    if (r2 == 0) goto L1f
                    java.util.Properties r3 = new java.util.Properties     // Catch: java.io.IOException -> L46 java.lang.Throwable -> L75
                    r3.<init>()     // Catch: java.io.IOException -> L46 java.lang.Throwable -> L75
                    r3.load(r2)     // Catch: java.io.IOException -> L46 java.lang.Throwable -> L75
                    r2.close()     // Catch: java.io.IOException -> L46 java.lang.Throwable -> L75
                    return r3
                L1f:
                    if (r2 == 0) goto L74
                    r2.close()     // Catch: java.io.IOException -> L25
                    goto L74
                L25:
                    boolean r2 = org.apache.commons.logging.LogFactory.m2183f()
                    if (r2 == 0) goto L74
                    java.lang.StringBuffer r2 = new java.lang.StringBuffer
                    r2.<init>()
                L30:
                    r2.append(r0)
                    java.net.URL r0 = r1
                    r2.append(r0)
                    java.lang.String r0 = r2.toString()
                    org.apache.commons.logging.LogFactory.m2202a(r0)
                    goto L74
                L40:
                    r2 = move-exception
                    r5 = r2
                    r2 = r1
                    r1 = r5
                    goto L76
                L45:
                    r2 = r1
                L46:
                    boolean r3 = org.apache.commons.logging.LogFactory.m2183f()     // Catch: java.lang.Throwable -> L75
                    if (r3 == 0) goto L62
                    java.lang.StringBuffer r3 = new java.lang.StringBuffer     // Catch: java.lang.Throwable -> L75
                    r3.<init>()     // Catch: java.lang.Throwable -> L75
                    java.lang.String r4 = "Unable to read URL "
                    r3.append(r4)     // Catch: java.lang.Throwable -> L75
                    java.net.URL r4 = r1     // Catch: java.lang.Throwable -> L75
                    r3.append(r4)     // Catch: java.lang.Throwable -> L75
                    java.lang.String r3 = r3.toString()     // Catch: java.lang.Throwable -> L75
                    org.apache.commons.logging.LogFactory.m2202a(r3)     // Catch: java.lang.Throwable -> L75
                L62:
                    if (r2 == 0) goto L74
                    r2.close()     // Catch: java.io.IOException -> L68
                    goto L74
                L68:
                    boolean r2 = org.apache.commons.logging.LogFactory.m2183f()
                    if (r2 == 0) goto L74
                    java.lang.StringBuffer r2 = new java.lang.StringBuffer
                    r2.<init>()
                    goto L30
                L74:
                    return r1
                L75:
                    r1 = move-exception
                L76:
                    if (r2 == 0) goto L96
                    r2.close()     // Catch: java.io.IOException -> L7c
                    goto L96
                L7c:
                    boolean r2 = org.apache.commons.logging.LogFactory.m2183f()
                    if (r2 == 0) goto L96
                    java.lang.StringBuffer r2 = new java.lang.StringBuffer
                    r2.<init>()
                    r2.append(r0)
                    java.net.URL r0 = r1
                    r2.append(r0)
                    java.lang.String r0 = r2.toString()
                    org.apache.commons.logging.LogFactory.m2202a(r0)
                L96:
                    throw r1
                */
                throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.logging.LogFactory.C52935.run():java.lang.Object");
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00ee  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.util.Properties m2205a(java.lang.ClassLoader r14, java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 300
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.logging.LogFactory.m2205a(java.lang.ClassLoader, java.lang.String):java.util.Properties");
    }

    /* renamed from: a */
    public static String m2199a(final String str, final String str2) throws SecurityException {
        return (String) AccessController.doPrivileged(new PrivilegedAction() { // from class: org.apache.commons.logging.LogFactory.6
            @Override // java.security.PrivilegedAction
            public Object run() {
                return System.getProperty(str, str2);
            }
        });
    }

    /* renamed from: a */
    public static String m2203a(Object obj) {
        if (obj == null) {
            return "null";
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(obj.getClass().getName());
        stringBuffer.append("@");
        stringBuffer.append(System.identityHashCode(obj));
        return stringBuffer.toString();
    }
}
