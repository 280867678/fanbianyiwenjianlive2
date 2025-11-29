package org.slf4j;

import java.io.IOException;
import java.net.URL;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import org.slf4j.helpers.NOPLoggerFactory;
import org.slf4j.helpers.SubstituteLoggerFactory;
import org.slf4j.helpers.Util;
import org.slf4j.impl.StaticLoggerBinder;

/* loaded from: classes3.dex */
public final class LoggerFactory {

    /* renamed from: a */
    public static int f44420a;

    /* renamed from: b */
    public static SubstituteLoggerFactory f44421b = new SubstituteLoggerFactory();

    /* renamed from: c */
    public static NOPLoggerFactory f44422c = new NOPLoggerFactory();

    /* renamed from: d */
    public static final String[] f44423d = {"1.6", "1.7"};

    /* renamed from: e */
    public static String f44424e = "org/slf4j/impl/StaticLoggerBinder.class";

    /* renamed from: a */
    public static final void m286a() {
        try {
            Set c = m278c();
            m277c(c);
            StaticLoggerBinder.getSingleton();
            f44420a = 3;
            m279b(c);
            m281b();
        } catch (Exception e) {
            m283a(e);
            throw new IllegalStateException("Unexpected initialization failure", e);
        } catch (NoClassDefFoundError e2) {
            if (m280b(e2.getMessage())) {
                f44420a = 4;
                Util.m265a("Failed to load class \"org.slf4j.impl.StaticLoggerBinder\".");
                Util.m265a("Defaulting to no-operation (NOP) logger implementation");
                Util.m265a("See http://www.slf4j.org/codes.html#StaticLoggerBinder for further details.");
                return;
            }
            m283a(e2);
            throw e2;
        } catch (NoSuchMethodError e3) {
            String message = e3.getMessage();
            if (!(message == null || message.indexOf("org.slf4j.impl.StaticLoggerBinder.getSingleton()") == -1)) {
                f44420a = 2;
                Util.m265a("slf4j-api 1.6.x (or later) is incompatible with this binding.");
                Util.m265a("Your binding is version 1.5.5 or earlier.");
                Util.m265a("Upgrade your binding to version 1.6.x.");
            }
            throw e3;
        }
    }

    /* renamed from: b */
    public static boolean m280b(String str) {
        if (str == null) {
            return false;
        }
        return (str.indexOf("org/slf4j/impl/StaticLoggerBinder") == -1 && str.indexOf("org.slf4j.impl.StaticLoggerBinder") == -1) ? false : true;
    }

    /* renamed from: c */
    public static Set m278c() {
        Enumeration<URL> enumeration;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        try {
            ClassLoader classLoader = LoggerFactory.class.getClassLoader();
            if (classLoader == null) {
                enumeration = ClassLoader.getSystemResources(f44424e);
            } else {
                enumeration = classLoader.getResources(f44424e);
            }
            while (enumeration.hasMoreElements()) {
                linkedHashSet.add(enumeration.nextElement());
            }
        } catch (IOException e) {
            Util.m264a("Error getting resources from path", e);
        }
        return linkedHashSet;
    }

    /* renamed from: d */
    public static ILoggerFactory m276d() {
        if (f44420a == 0) {
            f44420a = 1;
            m275e();
        }
        int i = f44420a;
        if (i == 1) {
            return f44421b;
        }
        if (i == 2) {
            throw new IllegalStateException("org.slf4j.LoggerFactory could not be successfully initialized. See also http://www.slf4j.org/codes.html#unsuccessfulInit");
        } else if (i == 3) {
            return StaticLoggerBinder.getSingleton().getLoggerFactory();
        } else {
            if (i == 4) {
                return f44422c;
            }
            throw new IllegalStateException("Unreachable code");
        }
    }

    /* renamed from: e */
    public static final void m275e() {
        m286a();
        if (f44420a == 3) {
            m274f();
        }
    }

    /* renamed from: f */
    public static final void m274f() {
        try {
            String str = StaticLoggerBinder.REQUESTED_API_VERSION;
            boolean z = false;
            for (int i = 0; i < f44423d.length; i++) {
                if (str.startsWith(f44423d[i])) {
                    z = true;
                }
            }
            if (!z) {
                Util.m265a("The requested version " + str + " by your slf4j binding is not compatible with " + Arrays.asList(f44423d).toString());
                Util.m265a("See http://www.slf4j.org/codes.html#version_mismatch for further details.");
            }
        } catch (NoSuchFieldError unused) {
        } catch (Throwable th) {
            Util.m264a("Unexpected problem occured during version sanity check", th);
        }
    }

    /* renamed from: b */
    public static final void m281b() {
        List a = f44421b.m267a();
        if (a.size() != 0) {
            Util.m265a("The following loggers will not work because they were created");
            Util.m265a("during the default configuration phase of the underlying logging system.");
            Util.m265a("See also http://www.slf4j.org/codes.html#substituteLogger");
            for (int i = 0; i < a.size(); i++) {
                Util.m265a((String) a.get(i));
            }
        }
    }

    /* renamed from: c */
    public static void m277c(Set set) {
        if (m282a(set)) {
            Util.m265a("Class path contains multiple SLF4J bindings.");
            Iterator it = set.iterator();
            while (it.hasNext()) {
                Util.m265a("Found binding in [" + ((URL) it.next()) + "]");
            }
            Util.m265a("See http://www.slf4j.org/codes.html#multiple_bindings for an explanation.");
        }
    }

    /* renamed from: b */
    public static void m279b(Set set) {
        if (m282a(set)) {
            Util.m265a("Actual binding is of type [" + StaticLoggerBinder.getSingleton().getLoggerFactoryClassStr() + "]");
        }
    }

    /* renamed from: a */
    public static void m283a(Throwable th) {
        f44420a = 2;
        Util.m264a("Failed to instantiate SLF4J LoggerFactory", th);
    }

    /* renamed from: a */
    public static boolean m282a(Set set) {
        return set.size() > 1;
    }

    /* renamed from: a */
    public static Logger m284a(String str) {
        return m276d().mo266a(str);
    }

    /* renamed from: a */
    public static Logger m285a(Class cls) {
        return m284a(cls.getName());
    }
}
