package org.eclipse.jetty.util.p574c;

import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.Collections;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.eclipse.jetty.util.C20958m;

/* renamed from: org.eclipse.jetty.util.c.d */
/* loaded from: classes.dex */
public class C20902d {

    /* renamed from: a */
    public static final String f65082a = "EXCEPTION ";

    /* renamed from: b */
    public static final String f65083b = "IGNORED ";

    /* renamed from: d */
    public static String f65085d;

    /* renamed from: e */
    public static boolean f65086e;

    /* renamed from: g */
    private static AbstractC20904e f65088g;

    /* renamed from: h */
    private static boolean f65089h;

    /* renamed from: f */
    private static final ConcurrentMap<String, AbstractC20904e> f65087f = new ConcurrentHashMap();

    /* renamed from: c */
    protected static Properties f65084c = new Properties();

    static {
        AccessController.doPrivileged(new PrivilegedAction<Object>() { // from class: org.eclipse.jetty.util.c.d.1
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:19:0x0050  */
            /* JADX WARN: Type inference failed for: r2v0 */
            /* JADX WARN: Type inference failed for: r2v1, types: [java.io.InputStream] */
            /* JADX WARN: Type inference failed for: r2v13 */
            /* JADX WARN: Type inference failed for: r2v14 */
            /* JADX WARN: Type inference failed for: r2v2 */
            /* JADX WARN: Type inference failed for: r2v5 */
            /* JADX WARN: Type inference failed for: r2v6, types: [java.io.InputStream] */
            @Override // java.security.PrivilegedAction
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public java.lang.Object run() {
                /*
                    r7 = this;
                    java.lang.Class<org.eclipse.jetty.util.c.d> r0 = org.eclipse.jetty.util.p574c.C20902d.class
                    java.lang.String r1 = "jetty-logging.properties"
                    r2 = 1
                    java.net.URL r0 = org.eclipse.jetty.util.C20958m.m3063a(r0, r1, r2)
                    r1 = 0
                    if (r0 == 0) goto L42
                    java.io.InputStream r2 = r0.openStream()     // Catch: java.lang.Throwable -> L1d java.io.IOException -> L20
                    java.util.Properties r3 = org.eclipse.jetty.util.p574c.C20902d.f65084c     // Catch: java.lang.Throwable -> L19 java.io.IOException -> L1b
                    r3.load(r2)     // Catch: java.lang.Throwable -> L19 java.io.IOException -> L1b
                L15:
                    org.eclipse.jetty.util.C20950k.m3084b(r2)
                    goto L42
                L19:
                    r0 = move-exception
                    goto L3e
                L1b:
                    r3 = move-exception
                    goto L22
                L1d:
                    r0 = move-exception
                    r2 = r1
                    goto L3e
                L20:
                    r3 = move-exception
                    r2 = r1
                L22:
                    java.io.PrintStream r4 = java.lang.System.err     // Catch: java.lang.Throwable -> L19
                    java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L19
                    r5.<init>()     // Catch: java.lang.Throwable -> L19
                    java.lang.String r6 = "Unable to load "
                    r5.append(r6)     // Catch: java.lang.Throwable -> L19
                    r5.append(r0)     // Catch: java.lang.Throwable -> L19
                    java.lang.String r0 = r5.toString()     // Catch: java.lang.Throwable -> L19
                    r4.println(r0)     // Catch: java.lang.Throwable -> L19
                    java.io.PrintStream r0 = java.lang.System.err     // Catch: java.lang.Throwable -> L19
                    r3.printStackTrace(r0)     // Catch: java.lang.Throwable -> L19
                    goto L15
                L3e:
                    org.eclipse.jetty.util.C20950k.m3084b(r2)
                    throw r0
                L42:
                    java.util.Properties r0 = java.lang.System.getProperties()
                    java.util.Enumeration r0 = r0.propertyNames()
                L4a:
                    boolean r2 = r0.hasMoreElements()
                    if (r2 == 0) goto L62
                    java.lang.Object r2 = r0.nextElement()
                    java.lang.String r2 = (java.lang.String) r2
                    java.lang.String r3 = java.lang.System.getProperty(r2)
                    if (r3 == 0) goto L4a
                    java.util.Properties r4 = org.eclipse.jetty.util.p574c.C20902d.f65084c
                    r4.setProperty(r2, r3)
                    goto L4a
                L62:
                    java.util.Properties r0 = org.eclipse.jetty.util.p574c.C20902d.f65084c
                    java.lang.String r2 = "org.eclipse.jetty.util.log.class"
                    java.lang.String r3 = "org.eclipse.jetty.util.log.Slf4jLog"
                    java.lang.String r0 = r0.getProperty(r2, r3)
                    org.eclipse.jetty.util.p574c.C20902d.f65085d = r0
                    java.util.Properties r0 = org.eclipse.jetty.util.p574c.C20902d.f65084c
                    java.lang.String r2 = "org.eclipse.jetty.util.log.IGNORED"
                    java.lang.String r3 = "false"
                    java.lang.String r0 = r0.getProperty(r2, r3)
                    boolean r0 = java.lang.Boolean.parseBoolean(r0)
                    org.eclipse.jetty.util.p574c.C20902d.f65086e = r0
                    return r1
                */
                throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.util.p574c.C20902d.C209031.run():java.lang.Object");
            }
        });
    }

    /* renamed from: a */
    public static boolean m3445a() {
        boolean z = true;
        if (f65088g != null) {
            return true;
        }
        synchronized (C20902d.class) {
            if (f65089h) {
                if (f65088g == null) {
                    z = false;
                }
                return z;
            }
            f65089h = true;
            try {
                Class a = C20958m.m3064a(C20902d.class, f65085d);
                if (f65088g == null || !f65088g.getClass().equals(a)) {
                    f65088g = (AbstractC20904e) a.newInstance();
                    f65088g.mo3394c("Logging to {} via {}", f65088g, a.getName());
                }
            } catch (Throwable th) {
                m3425d(th);
            }
            return f65088g != null;
        }
    }

    /* renamed from: d */
    private static void m3425d(Throwable th) {
        if (th != null && f65086e) {
            th.printStackTrace();
        }
        if (f65088g == null) {
            f65088g = new C20907h();
            AbstractC20904e eVar = f65088g;
            eVar.mo3394c("Logging to {} via {}", eVar, C20907h.class.getName());
        }
    }

    /* renamed from: a */
    public static void m3438a(AbstractC20904e eVar) {
        f65088g = eVar;
    }

    @Deprecated
    /* renamed from: b */
    public static AbstractC20904e m3437b() {
        m3445a();
        return f65088g;
    }

    /* renamed from: c */
    public static AbstractC20904e m3432c() {
        m3445a();
        return f65088g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static boolean m3427d() {
        return f65086e;
    }

    /* renamed from: a */
    public static void m3443a(String str) {
        ClassLoader classLoader = C20902d.class.getClassLoader();
        if (classLoader == null || classLoader.getParent() == null) {
            m3438a(m3423e(str));
            return;
        }
        try {
            m3438a(new C20905f(classLoader.getParent().loadClass("org.eclipse.jetty.util.log.Log").getMethod("getLogger", String.class).invoke(null, str)));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Deprecated
    /* renamed from: a */
    public static void m3439a(Throwable th) {
        if (m3424e()) {
            f65088g.mo3395c(f65082a, th);
        }
    }

    @Deprecated
    /* renamed from: b */
    public static void m3436b(String str) {
        if (m3445a()) {
            f65088g.mo3394c(str, new Object[0]);
        }
    }

    @Deprecated
    /* renamed from: a */
    public static void m3442a(String str, Object obj) {
        if (m3445a()) {
            f65088g.mo3394c(str, obj);
        }
    }

    @Deprecated
    /* renamed from: a */
    public static void m3441a(String str, Object obj, Object obj2) {
        if (m3445a()) {
            f65088g.mo3394c(str, obj, obj2);
        }
    }

    @Deprecated
    /* renamed from: b */
    public static void m3433b(Throwable th) {
        if (m3445a()) {
            f65088g.mo3390d(th);
        }
    }

    @Deprecated
    /* renamed from: c */
    public static void m3431c(String str) {
        if (m3445a()) {
            f65088g.mo3400b(str, new Object[0]);
        }
    }

    @Deprecated
    /* renamed from: b */
    public static void m3435b(String str, Object obj) {
        if (m3445a()) {
            f65088g.mo3400b(str, obj);
        }
    }

    @Deprecated
    /* renamed from: b */
    public static void m3434b(String str, Object obj, Object obj2) {
        if (m3445a()) {
            f65088g.mo3400b(str, obj, obj2);
        }
    }

    @Deprecated
    /* renamed from: e */
    public static boolean m3424e() {
        if (!m3445a()) {
            return false;
        }
        return f65088g.mo3403b();
    }

    @Deprecated
    /* renamed from: d */
    public static void m3426d(String str) {
        if (m3445a()) {
            f65088g.mo3414a(str, new Object[0]);
        }
    }

    @Deprecated
    /* renamed from: c */
    public static void m3430c(String str, Object obj) {
        if (m3445a()) {
            f65088g.mo3414a(str, obj);
        }
    }

    @Deprecated
    /* renamed from: c */
    public static void m3429c(String str, Object obj, Object obj2) {
        if (m3445a()) {
            f65088g.mo3414a(str, obj, obj2);
        }
    }

    @Deprecated
    /* renamed from: a */
    public static void m3440a(String str, Throwable th) {
        if (m3445a()) {
            f65088g.mo3415a(str, th);
        }
    }

    @Deprecated
    /* renamed from: c */
    public static void m3428c(Throwable th) {
        if (m3445a()) {
            f65088g.mo3415a(f65082a, th);
        }
    }

    /* renamed from: a */
    public static AbstractC20904e m3444a(Class<?> cls) {
        return m3423e(cls.getName());
    }

    /* renamed from: e */
    public static AbstractC20904e m3423e(String str) {
        if (!m3445a()) {
            return null;
        }
        if (str == null) {
            return f65088g;
        }
        AbstractC20904e eVar = f65087f.get(str);
        return eVar == null ? f65088g.mo3420a(str) : eVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: f */
    public static ConcurrentMap<String, AbstractC20904e> m3422f() {
        return f65087f;
    }

    /* renamed from: g */
    public static Map<String, AbstractC20904e> m3421g() {
        return Collections.unmodifiableMap(f65087f);
    }
}
