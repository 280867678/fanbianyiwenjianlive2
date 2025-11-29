package org.eclipse.jetty.util.log;

import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.net.URL;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.eclipse.jetty.util.IO;
import org.eclipse.jetty.util.Loader;

public class Log {
    public static final String EXCEPTION = "EXCEPTION ";
    public static final String IGNORED = "IGNORED ";
    private static Logger LOG;
    public static boolean __ignored;
    private static boolean __initialized;
    public static String __logClass;
    private static final ConcurrentMap<String, Logger> __loggers = new ConcurrentHashMap();
    protected static Properties __props = new Properties();

    static {
        AccessController.doPrivileged(new PrivilegedAction<Object>() {
            public Object run() {
                IOException e;
                PrintStream printStream;
                StringBuilder stringBuilder;
                Enumeration propertyNames;
                String str;
                String property;
                Throwable th;
                URL resource = Loader.getResource(Log.class, "jetty-logging.properties", true);
                if (resource != null) {
                    InputStream openStream;
                    try {
                        openStream = resource.openStream();
                        try {
                            Log.__props.load(openStream);
                        } catch (IOException e2) {
                            e = e2;
                            try {
                                printStream = System.err;
                                stringBuilder = new StringBuilder();
                                stringBuilder.append("Unable to load ");
                                stringBuilder.append(resource);
                                printStream.println(stringBuilder.toString());
                                e.printStackTrace(System.err);
                                IO.close(openStream);
                                propertyNames = System.getProperties().propertyNames();
                                while (propertyNames.hasMoreElements()) {
                                    str = (String) propertyNames.nextElement();
                                    property = System.getProperty(str);
                                    if (property == null) {
                                        Log.__props.setProperty(str, property);
                                    }
                                }
                                Log.__logClass = Log.__props.getProperty("org.eclipse.jetty.util.log.class", "org.eclipse.jetty.util.log.Slf4jLog");
                                Log.__ignored = Boolean.parseBoolean(Log.__props.getProperty("org.eclipse.jetty.util.log.IGNORED", "false"));
                                return null;
                            } catch (Throwable th2) {
                                th = th2;
                                IO.close(openStream);
                                throw th;
                            }
                        }
                    } catch (IOException e3) {
                        e = e3;
                        openStream = null;
                        printStream = System.err;
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("Unable to load ");
                        stringBuilder.append(resource);
                        printStream.println(stringBuilder.toString());
                        e.printStackTrace(System.err);
                        IO.close(openStream);
                        propertyNames = System.getProperties().propertyNames();
                        while (propertyNames.hasMoreElements()) {
                            str = (String) propertyNames.nextElement();
                            property = System.getProperty(str);
                            if (property == null) {
                                Log.__props.setProperty(str, property);
                            }
                        }
                        Log.__logClass = Log.__props.getProperty("org.eclipse.jetty.util.log.class", "org.eclipse.jetty.util.log.Slf4jLog");
                        Log.__ignored = Boolean.parseBoolean(Log.__props.getProperty("org.eclipse.jetty.util.log.IGNORED", "false"));
                        return null;
                    } catch (Throwable th3) {
                        th = th3;
                        openStream = null;
                        IO.close(openStream);
                        throw th;
                    }
                    IO.close(openStream);
                }
                propertyNames = System.getProperties().propertyNames();
                while (propertyNames.hasMoreElements()) {
                    str = (String) propertyNames.nextElement();
                    property = System.getProperty(str);
                    if (property == null) {
                        Log.__props.setProperty(str, property);
                    }
                }
                Log.__logClass = Log.__props.getProperty("org.eclipse.jetty.util.log.class", "org.eclipse.jetty.util.log.Slf4jLog");
                Log.__ignored = Boolean.parseBoolean(Log.__props.getProperty("org.eclipse.jetty.util.log.IGNORED", "false"));
                return null;
            }
        });
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean initialized() {
        /*
        r0 = org.eclipse.jetty.util.log.Log.class;
        r1 = LOG;
        r2 = 1;
        if (r1 == 0) goto L_0x0008;
    L_0x0007:
        return r2;
    L_0x0008:
        monitor-enter(r0);
        r1 = __initialized;	 Catch:{ all -> 0x0057 }
        r3 = 0;
        if (r1 == 0) goto L_0x0016;
    L_0x000e:
        r1 = LOG;	 Catch:{ all -> 0x0057 }
        if (r1 == 0) goto L_0x0013;
    L_0x0012:
        goto L_0x0014;
    L_0x0013:
        r2 = 0;
    L_0x0014:
        monitor-exit(r0);	 Catch:{ all -> 0x0057 }
        return r2;
    L_0x0016:
        __initialized = r2;	 Catch:{ all -> 0x0057 }
        monitor-exit(r0);	 Catch:{ all -> 0x0057 }
        r1 = __logClass;	 Catch:{ all -> 0x004c }
        r0 = org.eclipse.jetty.util.Loader.loadClass(r0, r1);	 Catch:{ all -> 0x004c }
        r1 = LOG;	 Catch:{ all -> 0x004c }
        if (r1 == 0) goto L_0x002f;
    L_0x0023:
        r1 = LOG;	 Catch:{ all -> 0x004c }
        r1 = r1.getClass();	 Catch:{ all -> 0x004c }
        r1 = r1.equals(r0);	 Catch:{ all -> 0x004c }
        if (r1 != 0) goto L_0x0050;
    L_0x002f:
        r1 = r0.newInstance();	 Catch:{ all -> 0x004c }
        r1 = (org.eclipse.jetty.util.log.Logger) r1;	 Catch:{ all -> 0x004c }
        LOG = r1;	 Catch:{ all -> 0x004c }
        r1 = LOG;	 Catch:{ all -> 0x004c }
        r4 = "Logging to {} via {}";
        r5 = 2;
        r5 = new java.lang.Object[r5];	 Catch:{ all -> 0x004c }
        r6 = LOG;	 Catch:{ all -> 0x004c }
        r5[r3] = r6;	 Catch:{ all -> 0x004c }
        r0 = r0.getName();	 Catch:{ all -> 0x004c }
        r5[r2] = r0;	 Catch:{ all -> 0x004c }
        r1.debug(r4, r5);	 Catch:{ all -> 0x004c }
        goto L_0x0050;
    L_0x004c:
        r0 = move-exception;
        initStandardLogging(r0);
    L_0x0050:
        r0 = LOG;
        if (r0 == 0) goto L_0x0055;
    L_0x0054:
        goto L_0x0056;
    L_0x0055:
        r2 = 0;
    L_0x0056:
        return r2;
    L_0x0057:
        r1 = move-exception;
        monitor-exit(r0);	 Catch:{ all -> 0x0057 }
        throw r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.util.log.Log.initialized():boolean");
    }

    private static void initStandardLogging(Throwable th) {
        if (th != null && __ignored) {
            th.printStackTrace();
        }
        if (LOG == null) {
            LOG = new StdErrLog();
            LOG.debug("Logging to {} via {}", LOG, StdErrLog.class.getName());
        }
    }

    public static void setLog(Logger logger) {
        LOG = logger;
    }

    @Deprecated
    public static Logger getLog() {
        initialized();
        return LOG;
    }

    public static Logger getRootLogger() {
        initialized();
        return LOG;
    }

    static boolean isIgnored() {
        return __ignored;
    }

    public static void setLogToParent(String str) {
        ClassLoader classLoader = Log.class.getClassLoader();
        if (classLoader == null || classLoader.getParent() == null) {
            setLog(getLogger(str));
            return;
        }
        try {
            setLog(new LoggerLog(classLoader.getParent().loadClass("org.eclipse.jetty.util.log.Log").getMethod("getLogger", new Class[]{String.class}).invoke(null, new Object[]{str})));
        } catch (String str2) {
            str2.printStackTrace();
        }
    }

    @Deprecated
    public static void debug(Throwable th) {
        if (isDebugEnabled()) {
            LOG.debug(EXCEPTION, th);
        }
    }

    @Deprecated
    public static void debug(String str) {
        if (initialized()) {
            LOG.debug(str, new Object[0]);
        }
    }

    @Deprecated
    public static void debug(String str, Object obj) {
        if (initialized()) {
            LOG.debug(str, obj);
        }
    }

    @Deprecated
    public static void debug(String str, Object obj, Object obj2) {
        if (initialized()) {
            LOG.debug(str, obj, obj2);
        }
    }

    @Deprecated
    public static void ignore(Throwable th) {
        if (initialized()) {
            LOG.ignore(th);
        }
    }

    @Deprecated
    public static void info(String str) {
        if (initialized()) {
            LOG.info(str, new Object[0]);
        }
    }

    @Deprecated
    public static void info(String str, Object obj) {
        if (initialized()) {
            LOG.info(str, obj);
        }
    }

    @Deprecated
    public static void info(String str, Object obj, Object obj2) {
        if (initialized()) {
            LOG.info(str, obj, obj2);
        }
    }

    @Deprecated
    public static boolean isDebugEnabled() {
        if (initialized()) {
            return LOG.isDebugEnabled();
        }
        return false;
    }

    @Deprecated
    public static void warn(String str) {
        if (initialized()) {
            LOG.warn(str, new Object[0]);
        }
    }

    @Deprecated
    public static void warn(String str, Object obj) {
        if (initialized()) {
            LOG.warn(str, obj);
        }
    }

    @Deprecated
    public static void warn(String str, Object obj, Object obj2) {
        if (initialized()) {
            LOG.warn(str, obj, obj2);
        }
    }

    @Deprecated
    public static void warn(String str, Throwable th) {
        if (initialized()) {
            LOG.warn(str, th);
        }
    }

    @Deprecated
    public static void warn(Throwable th) {
        if (initialized()) {
            LOG.warn(EXCEPTION, th);
        }
    }

    public static Logger getLogger(Class<?> cls) {
        return getLogger(cls.getName());
    }

    public static Logger getLogger(String str) {
        if (!initialized()) {
            return null;
        }
        if (str == null) {
            return LOG;
        }
        Logger logger = (Logger) __loggers.get(str);
        if (logger == null) {
            logger = LOG.getLogger(str);
        }
        return logger;
    }

    static ConcurrentMap<String, Logger> getMutableLoggers() {
        return __loggers;
    }

    public static Map<String, Logger> getLoggers() {
        return Collections.unmodifiableMap(__loggers);
    }
}
