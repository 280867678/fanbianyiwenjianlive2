package tencent.p703vs;

import java.util.Arrays;
import tencent.p455ns.KotlinNullPointerException;
import tencent.p455ns.UninitializedPropertyAccessException;
import tencent.p583s1.outline;

/* compiled from: Intrinsics.java */
/* renamed from: tencent.vs.j */
/* loaded from: classes.dex */
public class C5964j {
    /* renamed from: a */
    public static boolean m2157a(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    /* renamed from: b */
    public static void m2156b(Object obj, String str) {
        if (obj == null) {
            IllegalStateException illegalStateException = new IllegalStateException(outline.m3662D(str, " must not be null"));
            m2150h(illegalStateException, C5964j.class.getName());
            throw illegalStateException;
        }
    }

    /* renamed from: c */
    public static void m2155c(Object obj) {
        if (obj == null) {
            NullPointerException nullPointerException = new NullPointerException();
            m2150h(nullPointerException, C5964j.class.getName());
            throw nullPointerException;
        }
    }

    /* renamed from: d */
    public static void m2154d(Object obj, String str) {
        if (obj == null) {
            NullPointerException nullPointerException = new NullPointerException(outline.m3662D(str, " must not be null"));
            m2150h(nullPointerException, C5964j.class.getName());
            throw nullPointerException;
        }
    }

    /* renamed from: e */
    public static void m2153e(Object obj, String str) {
        if (obj == null) {
            NullPointerException nullPointerException = new NullPointerException(m2151g(str));
            m2150h(nullPointerException, C5964j.class.getName());
            throw nullPointerException;
        }
    }

    /* renamed from: f */
    public static void m2152f(Object obj, String str) {
        if (obj == null) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(m2151g(str));
            m2150h(illegalArgumentException, C5964j.class.getName());
            throw illegalArgumentException;
        }
    }

    /* renamed from: g */
    public static String m2151g(String str) {
        StackTraceElement stackTraceElement = Thread.currentThread().getStackTrace()[4];
        StringBuilder X = outline.m3642X("Parameter specified as non-null is null: method ", stackTraceElement.getClassName(), ".", stackTraceElement.getMethodName(), ", parameter ");
        X.append(str);
        return X.toString();
    }

    /* renamed from: h */
    public static <T extends Throwable> T m2150h(T t, String str) {
        StackTraceElement[] stackTrace = t.getStackTrace();
        int length = stackTrace.length;
        int i = -1;
        for (int i2 = 0; i2 < length; i2++) {
            if (str.equals(stackTrace[i2].getClassName())) {
                i = i2;
            }
        }
        t.setStackTrace((StackTraceElement[]) Arrays.copyOfRange(stackTrace, i + 1, length));
        return t;
    }

    /* renamed from: i */
    public static String m2149i(String str, Object obj) {
        return str + obj;
    }

    /* renamed from: j */
    public static void m2148j() {
        KotlinNullPointerException cVar = new KotlinNullPointerException();
        m2150h(cVar, C5964j.class.getName());
        throw cVar;
    }

    /* renamed from: k */
    public static void m2147k(String str) {
        UninitializedPropertyAccessException lVar = new UninitializedPropertyAccessException(outline.m3661E("lateinit property ", str, " has not been initialized"));
        m2150h(lVar, C5964j.class.getName());
        throw lVar;
    }
}
