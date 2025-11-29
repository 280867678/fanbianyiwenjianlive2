package p426f.p440x.p442c;

import java.util.Arrays;
import p426f.C7471d;
import p426f.C7486q;

/* renamed from: f.x.c.l */
/* loaded from: classes2.dex */
public class C7603l {

    /* renamed from: f.x.c.l$a */
    /* loaded from: classes2.dex */
    public static class C7604a {
        private C7604a() {
        }
    }

    private C7603l() {
    }

    /* renamed from: a */
    public static boolean m1984a(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    /* renamed from: b */
    public static void m1983b(Object obj, String str) {
        if (obj != null) {
            return;
        }
        throw ((IllegalStateException) m1976i(new IllegalStateException(str + " must not be null")));
    }

    /* renamed from: c */
    public static void m1982c(Object obj) {
        if (obj == null) {
            m1973l();
        }
    }

    /* renamed from: d */
    public static void m1981d(Object obj, String str) {
        if (obj != null) {
            return;
        }
        throw ((NullPointerException) m1976i(new NullPointerException(str + " must not be null")));
    }

    /* renamed from: e */
    public static void m1980e(Object obj, String str) {
        if (obj == null) {
            m1970o(str);
        }
    }

    /* renamed from: f */
    public static void m1979f(Object obj, String str) {
        if (obj == null) {
            m1971n(str);
        }
    }

    /* renamed from: g */
    public static int m1978g(int i, int i2) {
        if (i < i2) {
            return -1;
        }
        return i == i2 ? 0 : 1;
    }

    /* renamed from: h */
    private static String m1977h(String str) {
        StackTraceElement stackTraceElement = Thread.currentThread().getStackTrace()[4];
        String className = stackTraceElement.getClassName();
        String methodName = stackTraceElement.getMethodName();
        return "Parameter specified as non-null is null: method " + className + "." + methodName + ", parameter " + str;
    }

    /* renamed from: i */
    private static <T extends Throwable> T m1976i(T t) {
        return (T) m1975j(t, C7603l.class.getName());
    }

    /* renamed from: j */
    public static <T extends Throwable> T m1975j(T t, String str) {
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

    /* renamed from: k */
    public static String m1974k(String str, Object obj) {
        return str + obj;
    }

    /* renamed from: l */
    public static void m1973l() {
        throw ((NullPointerException) m1976i(new NullPointerException()));
    }

    /* renamed from: m */
    public static void m1972m() {
        throw ((C7471d) m1976i(new C7471d()));
    }

    /* renamed from: n */
    private static void m1971n(String str) {
        throw ((IllegalArgumentException) m1976i(new IllegalArgumentException(m1977h(str))));
    }

    /* renamed from: o */
    private static void m1970o(String str) {
        throw ((NullPointerException) m1976i(new NullPointerException(m1977h(str))));
    }

    /* renamed from: p */
    public static void m1969p(String str) {
        throw ((C7486q) m1976i(new C7486q(str)));
    }

    /* renamed from: q */
    public static void m1968q(String str) {
        m1969p("lateinit property " + str + " has not been initialized");
    }
}
