package p421f.p431v;

import com.arialyy.aria.util.BufferedRandomAccessFile;
import p421f.p424c0.C7123q;
import p421f.p435x.p437c.C7261l;

/* renamed from: f.v.b */
/* loaded from: classes2.dex */
public final class C7212b {

    /* renamed from: a */
    public static final C7210a f29176a;

    static {
        C7210a c7210a;
        Object newInstance;
        Object newInstance2;
        int m1895a = m1895a();
        if (m1895a >= 65544) {
            try {
                newInstance = Class.forName("f.v.e.a").newInstance();
                C7261l.m1864d(newInstance, "Class.forName(\"kotlin.in…entations\").newInstance()");
                try {
                } catch (ClassCastException e) {
                    ClassLoader classLoader = newInstance.getClass().getClassLoader();
                    ClassLoader classLoader2 = C7210a.class.getClassLoader();
                    Throwable initCause = new ClassCastException("Instance classloader: " + classLoader + ", base type classloader: " + classLoader2).initCause(e);
                    C7261l.m1864d(initCause, "ClassCastException(\"Inst…baseTypeCL\").initCause(e)");
                    throw initCause;
                }
            } catch (ClassNotFoundException unused) {
                Object newInstance3 = Class.forName("kotlin.internal.JRE8PlatformImplementations").newInstance();
                C7261l.m1864d(newInstance3, "Class.forName(\"kotlin.in…entations\").newInstance()");
                try {
                    if (newInstance3 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.internal.PlatformImplementations");
                    }
                    c7210a = (C7210a) newInstance3;
                } catch (ClassCastException e2) {
                    ClassLoader classLoader3 = newInstance3.getClass().getClassLoader();
                    ClassLoader classLoader4 = C7210a.class.getClassLoader();
                    Throwable initCause2 = new ClassCastException("Instance classloader: " + classLoader3 + ", base type classloader: " + classLoader4).initCause(e2);
                    C7261l.m1864d(initCause2, "ClassCastException(\"Inst…baseTypeCL\").initCause(e)");
                    throw initCause2;
                }
            }
            if (newInstance == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.internal.PlatformImplementations");
            }
            c7210a = (C7210a) newInstance;
            f29176a = c7210a;
        }
        if (m1895a >= 65543) {
            try {
                try {
                    newInstance2 = Class.forName("f.v.d.a").newInstance();
                    C7261l.m1864d(newInstance2, "Class.forName(\"kotlin.in…entations\").newInstance()");
                } catch (ClassNotFoundException unused2) {
                    Object newInstance4 = Class.forName("kotlin.internal.JRE7PlatformImplementations").newInstance();
                    C7261l.m1864d(newInstance4, "Class.forName(\"kotlin.in…entations\").newInstance()");
                    try {
                        if (newInstance4 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.internal.PlatformImplementations");
                        }
                        c7210a = (C7210a) newInstance4;
                    } catch (ClassCastException e3) {
                        ClassLoader classLoader5 = newInstance4.getClass().getClassLoader();
                        ClassLoader classLoader6 = C7210a.class.getClassLoader();
                        Throwable initCause3 = new ClassCastException("Instance classloader: " + classLoader5 + ", base type classloader: " + classLoader6).initCause(e3);
                        C7261l.m1864d(initCause3, "ClassCastException(\"Inst…baseTypeCL\").initCause(e)");
                        throw initCause3;
                    }
                }
            } catch (ClassNotFoundException unused3) {
            }
            try {
                if (newInstance2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.internal.PlatformImplementations");
                }
                c7210a = (C7210a) newInstance2;
                f29176a = c7210a;
            } catch (ClassCastException e4) {
                ClassLoader classLoader7 = newInstance2.getClass().getClassLoader();
                ClassLoader classLoader8 = C7210a.class.getClassLoader();
                Throwable initCause4 = new ClassCastException("Instance classloader: " + classLoader7 + ", base type classloader: " + classLoader8).initCause(e4);
                C7261l.m1864d(initCause4, "ClassCastException(\"Inst…baseTypeCL\").initCause(e)");
                throw initCause4;
            }
        }
        c7210a = new C7210a();
        f29176a = c7210a;
    }

    /* renamed from: a */
    private static final int m1895a() {
        int m2117O;
        int m2117O2;
        String property = System.getProperty("java.specification.version");
        if (property != null) {
            m2117O = C7123q.m2117O(property, '.', 0, false, 6, null);
            if (m2117O < 0) {
                try {
                    return Integer.parseInt(property) * BufferedRandomAccessFile.BuffSz_;
                } catch (NumberFormatException unused) {
                    return 65542;
                }
            }
            int i = m2117O + 1;
            m2117O2 = C7123q.m2117O(property, '.', i, false, 4, null);
            if (m2117O2 < 0) {
                m2117O2 = property.length();
            }
            String substring = property.substring(0, m2117O);
            C7261l.m1864d(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            String substring2 = property.substring(i, m2117O2);
            C7261l.m1864d(substring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            try {
                return (Integer.parseInt(substring) * BufferedRandomAccessFile.BuffSz_) + Integer.parseInt(substring2);
            } catch (NumberFormatException unused2) {
                return 65542;
            }
        }
        return 65542;
    }
}
