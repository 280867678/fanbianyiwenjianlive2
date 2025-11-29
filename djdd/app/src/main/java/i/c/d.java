package i.c;

import e.a.a.c.b;
import i.c.h.e;
import i.c.i.h;
import i.c.i.k;
import i.c.i.l;
import i.c.i.m;
import i.c.j.c;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.LinkedBlockingQueue;

/* compiled from: LoggerFactory.java */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    static final String f12707a = "http://www.slf4j.org/codes.html";

    /* renamed from: b  reason: collision with root package name */
    static final String f12708b = "http://www.slf4j.org/codes.html#StaticLoggerBinder";

    /* renamed from: c  reason: collision with root package name */
    static final String f12709c = "http://www.slf4j.org/codes.html#multiple_bindings";

    /* renamed from: d  reason: collision with root package name */
    static final String f12710d = "http://www.slf4j.org/codes.html#null_LF";

    /* renamed from: e  reason: collision with root package name */
    static final String f12711e = "http://www.slf4j.org/codes.html#version_mismatch";

    /* renamed from: f  reason: collision with root package name */
    static final String f12712f = "http://www.slf4j.org/codes.html#substituteLogger";

    /* renamed from: g  reason: collision with root package name */
    static final String f12713g = "http://www.slf4j.org/codes.html#loggerNameMismatch";

    /* renamed from: h  reason: collision with root package name */
    static final String f12714h = "http://www.slf4j.org/codes.html#replay";

    /* renamed from: i  reason: collision with root package name */
    static final String f12715i = "http://www.slf4j.org/codes.html#unsuccessfulInit";

    /* renamed from: j  reason: collision with root package name */
    static final String f12716j = "org.slf4j.LoggerFactory could not be successfully initialized. See also http://www.slf4j.org/codes.html#unsuccessfulInit";

    /* renamed from: k  reason: collision with root package name */
    static final int f12717k = 0;
    static final int l = 1;
    static final int m = 2;
    static final int n = 3;
    static final int o = 4;
    static volatile int p = 0;
    static final String t = "java.vendor.url";
    static l q = new l();
    static h r = new h();
    static final String s = "slf4j.detectLoggerNameMismatch";
    static boolean u = m.b(s);
    private static final String[] v = {"1.6", "1.7"};
    private static String w = "org/slf4j/impl/StaticLoggerBinder.class";

    private d() {
    }

    private static final void a() {
        Set<URL> set = null;
        try {
            if (!f()) {
                set = c();
                c(set);
            }
            c.c();
            p = 3;
            b(set);
            d();
            h();
            q.a();
        } catch (Exception e2) {
            a(e2);
            throw new IllegalStateException("Unexpected initialization failure", e2);
        } catch (NoClassDefFoundError e3) {
            if (b(e3.getMessage())) {
                p = 4;
                m.a("Failed to load class \"org.slf4j.impl.StaticLoggerBinder\".");
                m.a("Defaulting to no-operation (NOP) logger implementation");
                m.a("See http://www.slf4j.org/codes.html#StaticLoggerBinder for further details.");
                return;
            }
            a(e3);
            throw e3;
        } catch (NoSuchMethodError e4) {
            String message = e4.getMessage();
            if (message != null && message.contains("org.slf4j.impl.StaticLoggerBinder.getSingleton()")) {
                p = 2;
                m.a("slf4j-api 1.6.x (or later) is incompatible with this binding.");
                m.a("Your binding is version 1.5.5 or earlier.");
                m.a("Upgrade your binding to version 1.6.x.");
            }
            throw e4;
        }
    }

    private static boolean b(String str) {
        if (str == null) {
            return false;
        }
        return str.contains("org/slf4j/impl/StaticLoggerBinder") || str.contains("org.slf4j.impl.StaticLoggerBinder");
    }

    static Set<URL> c() {
        Enumeration<URL> enumeration;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        try {
            ClassLoader classLoader = d.class.getClassLoader();
            if (classLoader == null) {
                enumeration = ClassLoader.getSystemResources(w);
            } else {
                enumeration = classLoader.getResources(w);
            }
            while (enumeration.hasMoreElements()) {
                linkedHashSet.add(enumeration.nextElement());
            }
        } catch (IOException e2) {
            m.a("Error getting resources from path", e2);
        }
        return linkedHashSet;
    }

    private static void d() {
        synchronized (q) {
            q.e();
            for (k kVar : q.d()) {
                kVar.a(a(kVar.getName()));
            }
        }
    }

    public static a e() {
        if (p == 0) {
            synchronized (d.class) {
                if (p == 0) {
                    p = 1;
                    g();
                }
            }
        }
        int i2 = p;
        if (i2 == 1) {
            return q;
        }
        if (i2 == 2) {
            throw new IllegalStateException(f12716j);
        } else if (i2 == 3) {
            return c.c().a();
        } else {
            if (i2 == 4) {
                return r;
            }
            throw new IllegalStateException("Unreachable code");
        }
    }

    private static boolean f() {
        String c2 = m.c(t);
        if (c2 == null) {
            return false;
        }
        return c2.toLowerCase().contains("android");
    }

    private static final void g() {
        a();
        if (p == 3) {
            j();
        }
    }

    private static void h() {
        LinkedBlockingQueue<e> b2 = q.b();
        int size = b2.size();
        ArrayList<e> arrayList = new ArrayList((int) b.FILTER_TYPE_DUPLICATE_MERGE);
        int i2 = 0;
        while (b2.drainTo(arrayList, b.FILTER_TYPE_DUPLICATE_MERGE) != 0) {
            for (e eVar : arrayList) {
                a(eVar);
                i2++;
                if (i2 == 0) {
                    a(eVar, size);
                }
            }
            arrayList.clear();
        }
    }

    static void i() {
        p = 0;
    }

    private static final void j() {
        try {
            String str = c.REQUESTED_API_VERSION;
            boolean z = false;
            for (String str2 : v) {
                if (str.startsWith(str2)) {
                    z = true;
                }
            }
            if (!z) {
                m.a("The requested version " + str + " by your slf4j binding is not compatible with " + Arrays.asList(v).toString());
                m.a("See http://www.slf4j.org/codes.html#version_mismatch for further details.");
            }
        } catch (NoSuchFieldError unused) {
        } catch (Throwable th) {
            m.a("Unexpected problem occured during version sanity check", th);
        }
    }

    private static void b() {
        m.a("The following set of substitute loggers may have been accessed");
        m.a("during the initialization phase. Logging calls during this");
        m.a("phase were not honored. However, subsequent logging calls to these");
        m.a("loggers will work as normally expected.");
        m.a("See also http://www.slf4j.org/codes.html#substituteLogger");
    }

    private static void b(Set<URL> set) {
        if (set != null && a(set)) {
            m.a("Actual binding is of type [" + c.c().b() + "]");
        }
    }

    private static void c(Set<URL> set) {
        if (a(set)) {
            m.a("Class path contains multiple SLF4J bindings.");
            Iterator<URL> it = set.iterator();
            while (it.hasNext()) {
                m.a("Found binding in [" + it.next() + "]");
            }
            m.a("See http://www.slf4j.org/codes.html#multiple_bindings for an explanation.");
        }
    }

    static void a(Throwable th) {
        p = 2;
        m.a("Failed to instantiate SLF4J LoggerFactory", th);
    }

    private static void a(e eVar, int i2) {
        if (eVar.i().g()) {
            a(i2);
        } else if (!eVar.i().h()) {
            b();
        }
    }

    private static void a(e eVar) {
        if (eVar != null) {
            k i2 = eVar.i();
            String name = i2.getName();
            if (i2.i()) {
                throw new IllegalStateException("Delegate logger cannot be null at this state.");
            } else if (!i2.h()) {
                if (i2.g()) {
                    i2.a(eVar);
                } else {
                    m.a(name);
                }
            }
        }
    }

    private static void a(int i2) {
        m.a("A number (" + i2 + ") of logging calls during the initialization phase have been intercepted and are");
        m.a("now being replayed. These are subject to the filtering rules of the underlying logging system.");
        m.a("See also http://www.slf4j.org/codes.html#replay");
    }

    private static boolean a(Set<URL> set) {
        return set.size() > 1;
    }

    public static c a(String str) {
        return e().a(str);
    }

    public static c a(Class<?> cls) {
        Class<?> a2;
        c a3 = a(cls.getName());
        if (u && (a2 = m.a()) != null && a(cls, a2)) {
            m.a(String.format("Detected logger name mismatch. Given name: \"%s\"; computed name: \"%s\".", a3.getName(), a2.getName()));
            m.a("See http://www.slf4j.org/codes.html#loggerNameMismatch for an explanation");
        }
        return a3;
    }

    private static boolean a(Class<?> cls, Class<?> cls2) {
        return !cls2.isAssignableFrom(cls);
    }
}
