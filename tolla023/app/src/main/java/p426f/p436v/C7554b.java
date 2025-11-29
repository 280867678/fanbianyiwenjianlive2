package p426f.p436v;

import com.arialyy.aria.util.BufferedRandomAccessFile;
import p426f.p429c0.C7465q;
import p426f.p440x.p442c.C7603l;

/* renamed from: f.v.b */
/* loaded from: classes2.dex */
public final class C7554b {

    /* renamed from: a */
    public static final C7552a f29934a;

    static {
        C7552a c7552a;
        Object newInstance;
        Object newInstance2;
        int m2012a = m2012a();
        if (m2012a >= 65544) {
            try {
                newInstance = Class.forName("f.v.e.a").newInstance();
                C7603l.m1981d(newInstance, "Class.forName(\"kotlin.in…entations\").newInstance()");
                try {
                } catch (ClassCastException e) {
                    ClassLoader classLoader = newInstance.getClass().getClassLoader();
                    ClassLoader classLoader2 = C7552a.class.getClassLoader();
                    Throwable initCause = new ClassCastException("Instance classloader: " + classLoader + ", base type classloader: " + classLoader2).initCause(e);
                    C7603l.m1981d(initCause, "ClassCastException(\"Inst…baseTypeCL\").initCause(e)");
                    throw initCause;
                }
            } catch (ClassNotFoundException unused) {
                Object newInstance3 = Class.forName("kotlin.internal.JRE8PlatformImplementations").newInstance();
                C7603l.m1981d(newInstance3, "Class.forName(\"kotlin.in…entations\").newInstance()");
                try {
                    if (newInstance3 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.internal.PlatformImplementations");
                    }
                    c7552a = (C7552a) newInstance3;
                } catch (ClassCastException e2) {
                    ClassLoader classLoader3 = newInstance3.getClass().getClassLoader();
                    ClassLoader classLoader4 = C7552a.class.getClassLoader();
                    Throwable initCause2 = new ClassCastException("Instance classloader: " + classLoader3 + ", base type classloader: " + classLoader4).initCause(e2);
                    C7603l.m1981d(initCause2, "ClassCastException(\"Inst…baseTypeCL\").initCause(e)");
                    throw initCause2;
                }
            }
            if (newInstance == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.internal.PlatformImplementations");
            }
            c7552a = (C7552a) newInstance;
            f29934a = c7552a;
        }
        if (m2012a >= 65543) {
            try {
                try {
                    newInstance2 = Class.forName("f.v.d.a").newInstance();
                    C7603l.m1981d(newInstance2, "Class.forName(\"kotlin.in…entations\").newInstance()");
                } catch (ClassNotFoundException unused2) {
                    Object newInstance4 = Class.forName("kotlin.internal.JRE7PlatformImplementations").newInstance();
                    C7603l.m1981d(newInstance4, "Class.forName(\"kotlin.in…entations\").newInstance()");
                    try {
                        if (newInstance4 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.internal.PlatformImplementations");
                        }
                        c7552a = (C7552a) newInstance4;
                    } catch (ClassCastException e3) {
                        ClassLoader classLoader5 = newInstance4.getClass().getClassLoader();
                        ClassLoader classLoader6 = C7552a.class.getClassLoader();
                        Throwable initCause3 = new ClassCastException("Instance classloader: " + classLoader5 + ", base type classloader: " + classLoader6).initCause(e3);
                        C7603l.m1981d(initCause3, "ClassCastException(\"Inst…baseTypeCL\").initCause(e)");
                        throw initCause3;
                    }
                }
            } catch (ClassNotFoundException unused3) {
            }
            try {
                if (newInstance2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.internal.PlatformImplementations");
                }
                c7552a = (C7552a) newInstance2;
                f29934a = c7552a;
            } catch (ClassCastException e4) {
                ClassLoader classLoader7 = newInstance2.getClass().getClassLoader();
                ClassLoader classLoader8 = C7552a.class.getClassLoader();
                Throwable initCause4 = new ClassCastException("Instance classloader: " + classLoader7 + ", base type classloader: " + classLoader8).initCause(e4);
                C7603l.m1981d(initCause4, "ClassCastException(\"Inst…baseTypeCL\").initCause(e)");
                throw initCause4;
            }
        }
        c7552a = new C7552a();
        f29934a = c7552a;
    }

    /* renamed from: a */
    private static final int m2012a() {
        int m2243P;
        int m2243P2;
        String property = System.getProperty("java.specification.version");
        if (property != null) {
            m2243P = C7465q.m2243P(property, '.', 0, false, 6, null);
            if (m2243P < 0) {
                try {
                    return Integer.parseInt(property) * BufferedRandomAccessFile.BuffSz_;
                } catch (NumberFormatException unused) {
                    return 65542;
                }
            }
            int i = m2243P + 1;
            m2243P2 = C7465q.m2243P(property, '.', i, false, 4, null);
            if (m2243P2 < 0) {
                m2243P2 = property.length();
            }
            String substring = property.substring(0, m2243P);
            C7603l.m1981d(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            String substring2 = property.substring(i, m2243P2);
            C7603l.m1981d(substring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            try {
                return (Integer.parseInt(substring) * BufferedRandomAccessFile.BuffSz_) + Integer.parseInt(substring2);
            } catch (NumberFormatException unused2) {
                return 65542;
            }
        }
        return 65542;
    }
}
