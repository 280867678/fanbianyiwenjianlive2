package p421f.p435x.p437c;

import java.util.Arrays;
import p421f.C7129d;
import p421f.C7144q;

/* renamed from: f.x.c.l */
/* loaded from: classes2.dex */
public class C7261l {

    /* renamed from: f.x.c.l$a */
    /* loaded from: classes2.dex */
    public static class C7262a {
        private C7262a() {
        }
    }

    private C7261l() {
    }

    /* renamed from: a */
    public static boolean m1867a(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    /* renamed from: b */
    public static void m1866b(Object obj, String str) {
        if (obj != null) {
            return;
        }
        throw ((IllegalStateException) m1859i(new IllegalStateException(str + " must not be null")));
    }

    /* renamed from: c */
    public static void m1865c(Object obj) {
        if (obj == null) {
            m1856l();
        }
    }

    /* renamed from: d */
    public static void m1864d(Object obj, String str) {
        if (obj != null) {
            return;
        }
        throw ((NullPointerException) m1859i(new NullPointerException(str + " must not be null")));
    }

    /* renamed from: e */
    public static void m1863e(Object obj, String str) {
        if (obj == null) {
            m1853o(str);
        }
    }

    /* renamed from: f */
    public static void m1862f(Object obj, String str) {
        if (obj == null) {
            m1854n(str);
        }
    }

    /* renamed from: g */
    public static int m1861g(int i, int i2) {
        if (i < i2) {
            return -1;
        }
        return i == i2 ? 0 : 1;
    }

    /* renamed from: h */
    private static String m1860h(String str) {
        StackTraceElement stackTraceElement = Thread.currentThread().getStackTrace()[4];
        String className = stackTraceElement.getClassName();
        String methodName = stackTraceElement.getMethodName();
        return "Parameter specified as non-null is null: method " + className + "." + methodName + ", parameter " + str;
    }

    /* renamed from: i */
    private static <T extends Throwable> T m1859i(T t) {
        return (T) m1858j(t, C7261l.class.getName());
    }

    /* renamed from: j */
    public static <T extends Throwable> T m1858j(T t, String str) {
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
    public static String m1857k(String str, Object obj) {
        return str + obj;
    }

    /* renamed from: l */
    public static void m1856l() {
        throw ((NullPointerException) m1859i(new NullPointerException()));
    }

    /* renamed from: m */
    public static void m1855m() {
        throw ((C7129d) m1859i(new C7129d()));
    }

    /* renamed from: n */
    private static void m1854n(String str) {
        throw ((IllegalArgumentException) m1859i(new IllegalArgumentException(m1860h(str))));
    }

    /* renamed from: o */
    private static void m1853o(String str) {
        throw ((NullPointerException) m1859i(new NullPointerException(m1860h(str))));
    }

    /* renamed from: p */
    public static void m1852p(String str) {
        throw ((C7144q) m1859i(new C7144q(str)));
    }

    /* renamed from: q */
    public static void m1851q(String str) {
        m1852p("lateinit property " + str + " has not been initialized");
    }
}
