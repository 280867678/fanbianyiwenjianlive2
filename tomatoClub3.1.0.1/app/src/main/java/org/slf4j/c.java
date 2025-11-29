package org.slf4j;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.LinkedBlockingQueue;
import org.slf4j.helpers.d;
import org.slf4j.helpers.e;
import org.slf4j.helpers.f;
import org.slf4j.impl.b;

/* compiled from: LoggerFactory.java */
/* loaded from: classes2.dex */
public final class c {
    static volatile int a;
    static e b = new e();
    static org.slf4j.helpers.c c = new org.slf4j.helpers.c();
    private static final String[] d = {"1.6", "1.7"};
    private static String e = "org/slf4j/impl/StaticLoggerBinder.class";

    static {
        f.b("slf4j.detectLoggerNameMismatch");
    }

    private c() {
    }

    private static final void a() {
        Set<URL> set = null;
        try {
            if (!f()) {
                set = c();
                c(set);
            }
            b.c();
            a = 3;
            b(set);
            d();
            h();
            b.a();
        } catch (Exception e2) {
            a(e2);
            throw new IllegalStateException("Unexpected initialization failure", e2);
        } catch (NoClassDefFoundError e3) {
            if (b(e3.getMessage())) {
                a = 4;
                f.a("Failed to load class \"org.slf4j.impl.StaticLoggerBinder\".");
                f.a("Defaulting to no-operation (NOP) logger implementation");
                f.a("See http://www.slf4j.org/codes.html#StaticLoggerBinder for further details.");
                return;
            }
            a(e3);
            throw e3;
        } catch (NoSuchMethodError e4) {
            String message = e4.getMessage();
            if (message != null && message.contains("org.slf4j.impl.StaticLoggerBinder.getSingleton()")) {
                a = 2;
                f.a("slf4j-api 1.6.x (or later) is incompatible with this binding.");
                f.a("Your binding is version 1.5.5 or earlier.");
                f.a("Upgrade your binding to version 1.6.x.");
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
            ClassLoader classLoader = c.class.getClassLoader();
            if (classLoader == null) {
                enumeration = ClassLoader.getSystemResources(e);
            } else {
                enumeration = classLoader.getResources(e);
            }
            while (enumeration.hasMoreElements()) {
                linkedHashSet.add(enumeration.nextElement());
            }
        } catch (IOException e2) {
            f.a("Error getting resources from path", e2);
        }
        return linkedHashSet;
    }

    private static void d() {
        synchronized (b) {
            b.d();
            for (d dVar : b.c()) {
                dVar.a(a(dVar.b()));
            }
        }
    }

    public static a e() {
        if (a == 0) {
            synchronized (c.class) {
                if (a == 0) {
                    a = 1;
                    g();
                }
            }
        }
        int i = a;
        if (i == 1) {
            return b;
        }
        if (i == 2) {
            throw new IllegalStateException("org.slf4j.LoggerFactory could not be successfully initialized. See also http://www.slf4j.org/codes.html#unsuccessfulInit");
        } else if (i == 3) {
            return b.c().a();
        } else {
            if (i == 4) {
                return c;
            }
            throw new IllegalStateException("Unreachable code");
        }
    }

    private static boolean f() {
        String c2 = f.c("java.vendor.url");
        if (c2 == null) {
            return false;
        }
        return c2.toLowerCase().contains("android");
    }

    private static final void g() {
        a();
        if (a == 3) {
            i();
        }
    }

    private static void h() {
        LinkedBlockingQueue<org.slf4j.event.c> b2 = b.b();
        int size = b2.size();
        ArrayList<org.slf4j.event.c> arrayList = new ArrayList(128);
        int i = 0;
        while (b2.drainTo(arrayList, 128) != 0) {
            for (org.slf4j.event.c cVar : arrayList) {
                a(cVar);
                i++;
                if (i == 0) {
                    a(cVar, size);
                }
            }
            arrayList.clear();
        }
    }

    private static final void i() {
        try {
            String str = b.c;
            boolean z = false;
            for (String str2 : d) {
                if (str.startsWith(str2)) {
                    z = true;
                }
            }
            if (!z) {
                f.a("The requested version " + str + " by your slf4j binding is not compatible with " + Arrays.asList(d).toString());
                f.a("See http://www.slf4j.org/codes.html#version_mismatch for further details.");
            }
        } catch (NoSuchFieldError unused) {
        } catch (Throwable th) {
            f.a("Unexpected problem occured during version sanity check", th);
        }
    }

    private static void b() {
        f.a("The following set of substitute loggers may have been accessed");
        f.a("during the initialization phase. Logging calls during this");
        f.a("phase were not honored. However, subsequent logging calls to these");
        f.a("loggers will work as normally expected.");
        f.a("See also http://www.slf4j.org/codes.html#substituteLogger");
    }

    private static void b(Set<URL> set) {
        if (set != null && a(set)) {
            f.a("Actual binding is of type [" + b.c().b() + "]");
        }
    }

    private static void c(Set<URL> set) {
        if (a(set)) {
            f.a("Class path contains multiple SLF4J bindings.");
            Iterator<URL> it2 = set.iterator();
            while (it2.hasNext()) {
                f.a("Found binding in [" + it2.next() + "]");
            }
            f.a("See http://www.slf4j.org/codes.html#multiple_bindings for an explanation.");
        }
    }

    static void a(Throwable th) {
        a = 2;
        f.a("Failed to instantiate SLF4J LoggerFactory", th);
    }

    private static void a(org.slf4j.event.c cVar, int i) {
        if (cVar.a().c()) {
            a(i);
        } else if (!cVar.a().d()) {
            b();
        }
    }

    private static void a(org.slf4j.event.c cVar) {
        if (cVar != null) {
            d a2 = cVar.a();
            String b2 = a2.b();
            if (a2.e()) {
                throw new IllegalStateException("Delegate logger cannot be null at this state.");
            } else if (!a2.d()) {
                if (a2.c()) {
                    a2.a(cVar);
                } else {
                    f.a(b2);
                }
            }
        }
    }

    private static void a(int i) {
        f.a("A number (" + i + ") of logging calls during the initialization phase have been intercepted and are");
        f.a("now being replayed. These are subject to the filtering rules of the underlying logging system.");
        f.a("See also http://www.slf4j.org/codes.html#replay");
    }

    private static boolean a(Set<URL> set) {
        return set.size() > 1;
    }

    public static b a(String str) {
        return e().a(str);
    }
}
