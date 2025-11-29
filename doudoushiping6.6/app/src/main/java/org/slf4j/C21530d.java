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
import org.slf4j.event.C21537d;
import org.slf4j.helpers.C21544e;
import org.slf4j.helpers.C21546g;
import org.slf4j.helpers.C21547h;
import org.slf4j.helpers.C21548i;
import org.slf4j.impl.C21552b;

/* renamed from: org.slf4j.d */
/* loaded from: classes.dex */
public final class C21530d {

    /* renamed from: a */
    static final String f66675a = "http://www.slf4j.org/codes.html";

    /* renamed from: b */
    static final String f66676b = "http://www.slf4j.org/codes.html#StaticLoggerBinder";

    /* renamed from: c */
    static final String f66677c = "http://www.slf4j.org/codes.html#multiple_bindings";

    /* renamed from: d */
    static final String f66678d = "http://www.slf4j.org/codes.html#null_LF";

    /* renamed from: e */
    static final String f66679e = "http://www.slf4j.org/codes.html#version_mismatch";

    /* renamed from: f */
    static final String f66680f = "http://www.slf4j.org/codes.html#substituteLogger";

    /* renamed from: g */
    static final String f66681g = "http://www.slf4j.org/codes.html#loggerNameMismatch";

    /* renamed from: h */
    static final String f66682h = "http://www.slf4j.org/codes.html#replay";

    /* renamed from: i */
    static final String f66683i = "http://www.slf4j.org/codes.html#unsuccessfulInit";

    /* renamed from: j */
    static final String f66684j = "org.slf4j.LoggerFactory could not be successfully initialized. See also http://www.slf4j.org/codes.html#unsuccessfulInit";

    /* renamed from: k */
    static final int f66685k = 0;

    /* renamed from: l */
    static final int f66686l = 1;

    /* renamed from: m */
    static final int f66687m = 2;

    /* renamed from: n */
    static final int f66688n = 3;

    /* renamed from: o */
    static final int f66689o = 4;

    /* renamed from: p */
    static volatile int f66690p = 0;

    /* renamed from: t */
    static final String f66694t = "java.vendor.url";

    /* renamed from: q */
    static C21547h f66691q = new C21547h();

    /* renamed from: r */
    static C21544e f66692r = new C21544e();

    /* renamed from: s */
    static final String f66693s = "slf4j.detectLoggerNameMismatch";

    /* renamed from: u */
    static boolean f66695u = C21548i.m1020b(f66693s);

    /* renamed from: v */
    private static final String[] f66696v = {"1.6", "1.7"};

    /* renamed from: w */
    private static String f66697w = "org/slf4j/impl/StaticLoggerBinder.class";

    private C21530d() {
    }

    /* renamed from: a */
    static void m1124a() {
        f66690p = 0;
    }

    /* renamed from: d */
    private static final void m1110d() {
        m1109e();
        if (f66690p == 3) {
            m1105i();
        }
    }

    /* renamed from: b */
    private static boolean m1114b(String str) {
        if (str == null) {
            return false;
        }
        return str.contains("org/slf4j/impl/StaticLoggerBinder") || str.contains("org.slf4j.impl.StaticLoggerBinder");
    }

    /* renamed from: e */
    private static final void m1109e() {
        Set<URL> set = null;
        try {
            if (!m1104j()) {
                set = m1115b();
                m1113b(set);
            }
            C21552b.m1010a();
            f66690p = 3;
            m1111c(set);
            m1108f();
            m1107g();
            f66691q.m1025e();
        } catch (Exception e) {
            m1119a(e);
            throw new IllegalStateException("Unexpected initialization failure", e);
        } catch (NoClassDefFoundError e2) {
            if (m1114b(e2.getMessage())) {
                f66690p = 4;
                C21548i.m1018c("Failed to load class \"org.slf4j.impl.StaticLoggerBinder\".");
                C21548i.m1018c("Defaulting to no-operation (NOP) logger implementation");
                C21548i.m1018c("See http://www.slf4j.org/codes.html#StaticLoggerBinder for further details.");
                return;
            }
            m1119a(e2);
            throw e2;
        } catch (NoSuchMethodError e3) {
            String message = e3.getMessage();
            if (message != null && message.contains("org.slf4j.impl.StaticLoggerBinder.getSingleton()")) {
                f66690p = 2;
                C21548i.m1018c("slf4j-api 1.6.x (or later) is incompatible with this binding.");
                C21548i.m1018c("Your binding is version 1.5.5 or earlier.");
                C21548i.m1018c("Upgrade your binding to version 1.6.x.");
            }
            throw e3;
        }
    }

    /* renamed from: f */
    private static void m1108f() {
        synchronized (f66691q) {
            f66691q.m1026d();
            for (C21546g gVar : f66691q.m1028b()) {
                gVar.m1035a(m1120a(gVar.getName()));
            }
        }
    }

    /* renamed from: a */
    static void m1119a(Throwable th) {
        f66690p = 2;
        C21548i.m1022a("Failed to instantiate SLF4J LoggerFactory", th);
    }

    /* renamed from: g */
    private static void m1107g() {
        LinkedBlockingQueue<C21537d> c = f66691q.m1027c();
        int size = c.size();
        ArrayList<C21537d> arrayList = new ArrayList(128);
        int i = 0;
        while (c.drainTo(arrayList, 128) != 0) {
            for (C21537d dVar : arrayList) {
                m1117a(dVar);
                i++;
                if (i == 0) {
                    m1116a(dVar, size);
                }
            }
            arrayList.clear();
        }
    }

    /* renamed from: a */
    private static void m1116a(C21537d dVar, int i) {
        if (dVar.m1075i().m1033b()) {
            m1123a(i);
        } else if (!dVar.m1075i().m1031d()) {
            m1106h();
        }
    }

    /* renamed from: a */
    private static void m1117a(C21537d dVar) {
        if (dVar != null) {
            C21546g i = dVar.m1075i();
            String name = i.getName();
            if (i.m1032c()) {
                throw new IllegalStateException("Delegate logger cannot be null at this state.");
            } else if (!i.m1031d()) {
                if (i.m1033b()) {
                    i.m1034a(dVar);
                } else {
                    C21548i.m1018c(name);
                }
            }
        }
    }

    /* renamed from: h */
    private static void m1106h() {
        C21548i.m1018c("The following set of substitute loggers may have been accessed");
        C21548i.m1018c("during the initialization phase. Logging calls during this");
        C21548i.m1018c("phase were not honored. However, subsequent logging calls to these");
        C21548i.m1018c("loggers will work as normally expected.");
        C21548i.m1018c("See also http://www.slf4j.org/codes.html#substituteLogger");
    }

    /* renamed from: a */
    private static void m1123a(int i) {
        C21548i.m1018c("A number (" + i + ") of logging calls during the initialization phase have been intercepted and are");
        C21548i.m1018c("now being replayed. These are subject to the filtering rules of the underlying logging system.");
        C21548i.m1018c("See also http://www.slf4j.org/codes.html#replay");
    }

    /* renamed from: i */
    private static final void m1105i() {
        try {
            String str = C21552b.f66751a;
            boolean z = false;
            for (String str2 : f66696v) {
                if (str.startsWith(str2)) {
                    z = true;
                }
            }
            if (!z) {
                C21548i.m1018c("The requested version " + str + " by your slf4j binding is not compatible with " + Arrays.asList(f66696v).toString());
                C21548i.m1018c("See http://www.slf4j.org/codes.html#version_mismatch for further details.");
            }
        } catch (NoSuchFieldError unused) {
        } catch (Throwable th) {
            C21548i.m1022a("Unexpected problem occured during version sanity check", th);
        }
    }

    /* renamed from: b */
    static Set<URL> m1115b() {
        Enumeration<URL> enumeration;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        try {
            ClassLoader classLoader = C21530d.class.getClassLoader();
            if (classLoader == null) {
                enumeration = ClassLoader.getSystemResources(f66697w);
            } else {
                enumeration = classLoader.getResources(f66697w);
            }
            while (enumeration.hasMoreElements()) {
                linkedHashSet.add(enumeration.nextElement());
            }
        } catch (IOException e) {
            C21548i.m1022a("Error getting resources from path", e);
        }
        return linkedHashSet;
    }

    /* renamed from: a */
    private static boolean m1118a(Set<URL> set) {
        return set.size() > 1;
    }

    /* renamed from: b */
    private static void m1113b(Set<URL> set) {
        if (m1118a(set)) {
            C21548i.m1018c("Class path contains multiple SLF4J bindings.");
            Iterator<URL> it2 = set.iterator();
            while (it2.hasNext()) {
                C21548i.m1018c("Found binding in [" + it2.next() + "]");
            }
            C21548i.m1018c("See http://www.slf4j.org/codes.html#multiple_bindings for an explanation.");
        }
    }

    /* renamed from: j */
    private static boolean m1104j() {
        String a = C21548i.m1023a(f66694t);
        if (a == null) {
            return false;
        }
        return a.toLowerCase().contains("android");
    }

    /* renamed from: c */
    private static void m1111c(Set<URL> set) {
        if (set != null && m1118a(set)) {
            C21548i.m1018c("Actual binding is of type [" + C21552b.m1010a().mo1008c() + "]");
        }
    }

    /* renamed from: a */
    public static AbstractC21529c m1120a(String str) {
        return m1112c().mo1013a(str);
    }

    /* renamed from: a */
    public static AbstractC21529c m1122a(Class<?> cls) {
        Class<?> a;
        AbstractC21529c a2 = m1120a(cls.getName());
        if (f66695u && (a = C21548i.m1024a()) != null && m1121a(cls, a)) {
            C21548i.m1018c(String.format("Detected logger name mismatch. Given name: \"%s\"; computed name: \"%s\".", a2.getName(), a.getName()));
            C21548i.m1018c("See http://www.slf4j.org/codes.html#loggerNameMismatch for an explanation");
        }
        return a2;
    }

    /* renamed from: a */
    private static boolean m1121a(Class<?> cls, Class<?> cls2) {
        return !cls2.isAssignableFrom(cls);
    }

    /* renamed from: c */
    public static AbstractC21523a m1112c() {
        if (f66690p == 0) {
            synchronized (C21530d.class) {
                if (f66690p == 0) {
                    f66690p = 1;
                    m1110d();
                }
            }
        }
        int i = f66690p;
        if (i == 1) {
            return f66691q;
        }
        if (i == 2) {
            throw new IllegalStateException(f66684j);
        } else if (i == 3) {
            return C21552b.m1010a().mo1009b();
        } else {
            if (i == 4) {
                return f66692r;
            }
            throw new IllegalStateException("Unreachable code");
        }
    }
}
