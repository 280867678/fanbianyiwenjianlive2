package d.i;

import d.j.b.d;
import d.m.e;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public static final a f2903a;

    static {
        a aVar;
        Object newInstance;
        String property = System.getProperty("java.specification.version");
        int i = 65542;
        if (property != null) {
            int i2 = e.i(property, '.', 0, false, 6);
            try {
                if (i2 < 0) {
                    i = Integer.parseInt(property) * 65536;
                } else {
                    int i3 = i2 + 1;
                    int i4 = e.i(property, '.', i3, false, 4);
                    if (i4 < 0) {
                        i4 = property.length();
                    }
                    String substring = property.substring(0, i2);
                    d.c(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    String substring2 = property.substring(i3, i4);
                    d.c(substring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    i = (Integer.parseInt(substring) * 65536) + Integer.parseInt(substring2);
                }
            } catch (NumberFormatException unused) {
            }
        }
        if (i >= 65544) {
            try {
                try {
                    newInstance = Class.forName("kotlin.internal.jdk8.JDK8PlatformImplementations").newInstance();
                    d.c(newInstance, "Class.forName(\"kotlin.in…entations\").newInstance()");
                } catch (ClassNotFoundException unused2) {
                }
            } catch (ClassNotFoundException unused3) {
                Object newInstance2 = Class.forName("kotlin.internal.JRE8PlatformImplementations").newInstance();
                d.c(newInstance2, "Class.forName(\"kotlin.in…entations\").newInstance()");
                try {
                    aVar = (a) newInstance2;
                } catch (ClassCastException e2) {
                    ClassLoader classLoader = newInstance2.getClass().getClassLoader();
                    ClassLoader classLoader2 = a.class.getClassLoader();
                    Throwable initCause = new ClassCastException("Instance classloader: " + classLoader + ", base type classloader: " + classLoader2).initCause(e2);
                    d.c(initCause, "ClassCastException(\"Inst…baseTypeCL\").initCause(e)");
                    throw initCause;
                }
            }
            try {
                aVar = (a) newInstance;
                f2903a = aVar;
            } catch (ClassCastException e3) {
                ClassLoader classLoader3 = newInstance.getClass().getClassLoader();
                ClassLoader classLoader4 = a.class.getClassLoader();
                Throwable initCause2 = new ClassCastException("Instance classloader: " + classLoader3 + ", base type classloader: " + classLoader4).initCause(e3);
                d.c(initCause2, "ClassCastException(\"Inst…baseTypeCL\").initCause(e)");
                throw initCause2;
            }
        }
        if (i >= 65543) {
            try {
                Object newInstance3 = Class.forName("kotlin.internal.jdk7.JDK7PlatformImplementations").newInstance();
                d.c(newInstance3, "Class.forName(\"kotlin.in…entations\").newInstance()");
                try {
                    try {
                        aVar = (a) newInstance3;
                    } catch (ClassCastException e4) {
                        ClassLoader classLoader5 = newInstance3.getClass().getClassLoader();
                        ClassLoader classLoader6 = a.class.getClassLoader();
                        Throwable initCause3 = new ClassCastException("Instance classloader: " + classLoader5 + ", base type classloader: " + classLoader6).initCause(e4);
                        d.c(initCause3, "ClassCastException(\"Inst…baseTypeCL\").initCause(e)");
                        throw initCause3;
                    }
                } catch (ClassNotFoundException unused4) {
                }
            } catch (ClassNotFoundException unused5) {
                Object newInstance4 = Class.forName("kotlin.internal.JRE7PlatformImplementations").newInstance();
                d.c(newInstance4, "Class.forName(\"kotlin.in…entations\").newInstance()");
                try {
                    aVar = (a) newInstance4;
                } catch (ClassCastException e5) {
                    ClassLoader classLoader7 = newInstance4.getClass().getClassLoader();
                    ClassLoader classLoader8 = a.class.getClassLoader();
                    Throwable initCause4 = new ClassCastException("Instance classloader: " + classLoader7 + ", base type classloader: " + classLoader8).initCause(e5);
                    d.c(initCause4, "ClassCastException(\"Inst…baseTypeCL\").initCause(e)");
                    throw initCause4;
                }
            }
            f2903a = aVar;
        }
        aVar = new a();
        f2903a = aVar;
    }
}
