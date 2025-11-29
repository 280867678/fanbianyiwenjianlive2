package p423f.p437x.p439c;

import java.util.Collection;
import java.util.List;
import p423f.p437x.p439c.p440v.AbstractC7245a;

/* renamed from: f.x.c.u */
/* loaded from: classes2.dex */
public class C7244u {
    /* renamed from: a */
    public static Collection m30640a(Object obj) {
        if (obj instanceof AbstractC7245a) {
            m30646g(obj, "kotlin.collections.MutableCollection");
        }
        return m30642c(obj);
    }

    /* renamed from: b */
    public static List m30641b(Object obj) {
        if (obj instanceof AbstractC7245a) {
            m30646g(obj, "kotlin.collections.MutableList");
        }
        return m30643d(obj);
    }

    /* renamed from: c */
    public static Collection m30642c(Object obj) {
        try {
            return (Collection) obj;
        } catch (ClassCastException e) {
            throw m30645f(e);
        }
    }

    /* renamed from: d */
    public static List m30643d(Object obj) {
        try {
            return (List) obj;
        } catch (ClassCastException e) {
            throw m30645f(e);
        }
    }

    /* renamed from: e */
    private static <T extends Throwable> T m30644e(T t) {
        return (T) C7234l.m30622j(t, C7244u.class.getName());
    }

    /* renamed from: f */
    public static ClassCastException m30645f(ClassCastException classCastException) {
        throw ((ClassCastException) m30644e(classCastException));
    }

    /* renamed from: g */
    public static void m30646g(Object obj, String str) {
        String name = obj == null ? "null" : obj.getClass().getName();
        m30647h(name + " cannot be cast to " + str);
    }

    /* renamed from: h */
    public static void m30647h(String str) {
        throw m30645f(new ClassCastException(str));
    }
}
