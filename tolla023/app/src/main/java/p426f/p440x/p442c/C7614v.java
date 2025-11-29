package p426f.p440x.p442c;

import java.util.Collection;
import java.util.List;
import p426f.p440x.p442c.p443w.AbstractC7615a;

/* renamed from: f.x.c.v */
/* loaded from: classes2.dex */
public class C7614v {
    /* renamed from: a */
    public static Collection m1957a(Object obj) {
        if (obj instanceof AbstractC7615a) {
            m1951g(obj, "kotlin.collections.MutableCollection");
        }
        return m1955c(obj);
    }

    /* renamed from: b */
    public static List m1956b(Object obj) {
        if (obj instanceof AbstractC7615a) {
            m1951g(obj, "kotlin.collections.MutableList");
        }
        return m1954d(obj);
    }

    /* renamed from: c */
    public static Collection m1955c(Object obj) {
        try {
            return (Collection) obj;
        } catch (ClassCastException e) {
            throw m1952f(e);
        }
    }

    /* renamed from: d */
    public static List m1954d(Object obj) {
        try {
            return (List) obj;
        } catch (ClassCastException e) {
            throw m1952f(e);
        }
    }

    /* renamed from: e */
    private static <T extends Throwable> T m1953e(T t) {
        return (T) C7603l.m1975j(t, C7614v.class.getName());
    }

    /* renamed from: f */
    public static ClassCastException m1952f(ClassCastException classCastException) {
        throw ((ClassCastException) m1953e(classCastException));
    }

    /* renamed from: g */
    public static void m1951g(Object obj, String str) {
        String name = obj == null ? "null" : obj.getClass().getName();
        m1950h(name + " cannot be cast to " + str);
    }

    /* renamed from: h */
    public static void m1950h(String str) {
        throw m1952f(new ClassCastException(str));
    }
}
