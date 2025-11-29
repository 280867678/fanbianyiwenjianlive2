package p423f.p433v;

import com.arialyy.aria.util.BufferedRandomAccessFile;
import p423f.p426c0.C7096q;
import p423f.p437x.p439c.C7234l;

/* renamed from: f.v.b */
/* loaded from: classes2.dex */
public final class C7185b {

    /* renamed from: a */
    public static final C7183a f26327a;

    static {
        C7183a c7183a;
        Object newInstance;
        Object newInstance2;
        int m30580a = m30580a();
        if (m30580a >= 65544) {
            try {
                newInstance = Class.forName("f.v.e.a").newInstance();
                C7234l.m30616d(newInstance, "Class.forName(\"kotlin.in…entations\").newInstance()");
                try {
                } catch (ClassCastException e) {
                    ClassLoader classLoader = newInstance.getClass().getClassLoader();
                    ClassLoader classLoader2 = C7183a.class.getClassLoader();
                    Throwable initCause = new ClassCastException("Instance classloader: " + classLoader + ", base type classloader: " + classLoader2).initCause(e);
                    C7234l.m30616d(initCause, "ClassCastException(\"Inst…baseTypeCL\").initCause(e)");
                    throw initCause;
                }
            } catch (ClassNotFoundException unused) {
                Object newInstance3 = Class.forName("kotlin.internal.JRE8PlatformImplementations").newInstance();
                C7234l.m30616d(newInstance3, "Class.forName(\"kotlin.in…entations\").newInstance()");
                try {
                    if (newInstance3 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.internal.PlatformImplementations");
                    }
                    c7183a = (C7183a) newInstance3;
                } catch (ClassCastException e2) {
                    ClassLoader classLoader3 = newInstance3.getClass().getClassLoader();
                    ClassLoader classLoader4 = C7183a.class.getClassLoader();
                    Throwable initCause2 = new ClassCastException("Instance classloader: " + classLoader3 + ", base type classloader: " + classLoader4).initCause(e2);
                    C7234l.m30616d(initCause2, "ClassCastException(\"Inst…baseTypeCL\").initCause(e)");
                    throw initCause2;
                }
            }
            if (newInstance == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.internal.PlatformImplementations");
            }
            c7183a = (C7183a) newInstance;
            f26327a = c7183a;
        }
        if (m30580a >= 65543) {
            try {
                try {
                    newInstance2 = Class.forName("f.v.d.a").newInstance();
                    C7234l.m30616d(newInstance2, "Class.forName(\"kotlin.in…entations\").newInstance()");
                } catch (ClassNotFoundException unused2) {
                    Object newInstance4 = Class.forName("kotlin.internal.JRE7PlatformImplementations").newInstance();
                    C7234l.m30616d(newInstance4, "Class.forName(\"kotlin.in…entations\").newInstance()");
                    try {
                        if (newInstance4 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.internal.PlatformImplementations");
                        }
                        c7183a = (C7183a) newInstance4;
                    } catch (ClassCastException e3) {
                        ClassLoader classLoader5 = newInstance4.getClass().getClassLoader();
                        ClassLoader classLoader6 = C7183a.class.getClassLoader();
                        Throwable initCause3 = new ClassCastException("Instance classloader: " + classLoader5 + ", base type classloader: " + classLoader6).initCause(e3);
                        C7234l.m30616d(initCause3, "ClassCastException(\"Inst…baseTypeCL\").initCause(e)");
                        throw initCause3;
                    }
                }
            } catch (ClassNotFoundException unused3) {
            }
            try {
                if (newInstance2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.internal.PlatformImplementations");
                }
                c7183a = (C7183a) newInstance2;
                f26327a = c7183a;
            } catch (ClassCastException e4) {
                ClassLoader classLoader7 = newInstance2.getClass().getClassLoader();
                ClassLoader classLoader8 = C7183a.class.getClassLoader();
                Throwable initCause4 = new ClassCastException("Instance classloader: " + classLoader7 + ", base type classloader: " + classLoader8).initCause(e4);
                C7234l.m30616d(initCause4, "ClassCastException(\"Inst…baseTypeCL\").initCause(e)");
                throw initCause4;
            }
        }
        c7183a = new C7183a();
        f26327a = c7183a;
    }

    /* renamed from: a */
    private static final int m30580a() {
        int m30343O;
        int m30343O2;
        String property = System.getProperty("java.specification.version");
        if (property != null) {
            m30343O = C7096q.m30343O(property, '.', 0, false, 6, null);
            if (m30343O < 0) {
                try {
                    return Integer.parseInt(property) * BufferedRandomAccessFile.BuffSz_;
                } catch (NumberFormatException unused) {
                    return 65542;
                }
            }
            int i = m30343O + 1;
            m30343O2 = C7096q.m30343O(property, '.', i, false, 4, null);
            if (m30343O2 < 0) {
                m30343O2 = property.length();
            }
            String substring = property.substring(0, m30343O);
            C7234l.m30616d(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            String substring2 = property.substring(i, m30343O2);
            C7234l.m30616d(substring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            try {
                return (Integer.parseInt(substring) * BufferedRandomAccessFile.BuffSz_) + Integer.parseInt(substring2);
            } catch (NumberFormatException unused2) {
                return 65542;
            }
        }
        return 65542;
    }
}
