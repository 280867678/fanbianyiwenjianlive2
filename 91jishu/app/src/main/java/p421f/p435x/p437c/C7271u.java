package p421f.p435x.p437c;

import java.util.Collection;
import java.util.List;
import p421f.p435x.p437c.p438v.AbstractC7272a;

/* renamed from: f.x.c.u */
/* loaded from: classes2.dex */
public class C7271u {
    /* renamed from: a */
    public static Collection m1840a(Object obj) {
        if (obj instanceof AbstractC7272a) {
            m1834g(obj, "kotlin.collections.MutableCollection");
        }
        return m1838c(obj);
    }

    /* renamed from: b */
    public static List m1839b(Object obj) {
        if (obj instanceof AbstractC7272a) {
            m1834g(obj, "kotlin.collections.MutableList");
        }
        return m1837d(obj);
    }

    /* renamed from: c */
    public static Collection m1838c(Object obj) {
        try {
            return (Collection) obj;
        } catch (ClassCastException e) {
            throw m1835f(e);
        }
    }

    /* renamed from: d */
    public static List m1837d(Object obj) {
        try {
            return (List) obj;
        } catch (ClassCastException e) {
            throw m1835f(e);
        }
    }

    /* renamed from: e */
    private static <T extends Throwable> T m1836e(T t) {
        return (T) C7261l.m1858j(t, C7271u.class.getName());
    }

    /* renamed from: f */
    public static ClassCastException m1835f(ClassCastException classCastException) {
        throw ((ClassCastException) m1836e(classCastException));
    }

    /* renamed from: g */
    public static void m1834g(Object obj, String str) {
        String name = obj == null ? "null" : obj.getClass().getName();
        m1833h(name + " cannot be cast to " + str);
    }

    /* renamed from: h */
    public static void m1833h(String str) {
        throw m1835f(new ClassCastException(str));
    }
}
