package p423f.p437x.p439c;

import java.util.Arrays;
import p423f.C7102d;
import p423f.C7117q;

/* renamed from: f.x.c.l */
/* loaded from: classes2.dex */
public class C7234l {

    /* renamed from: f.x.c.l$a */
    /* loaded from: classes2.dex */
    public static class C7235a {
        private C7235a() {
        }
    }

    private C7234l() {
    }

    /* renamed from: a */
    public static boolean m30613a(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    /* renamed from: b */
    public static void m30614b(Object obj, String str) {
        if (obj != null) {
            return;
        }
        throw ((IllegalStateException) m30621i(new IllegalStateException(str + " must not be null")));
    }

    /* renamed from: c */
    public static void m30615c(Object obj) {
        if (obj == null) {
            m30624l();
        }
    }

    /* renamed from: d */
    public static void m30616d(Object obj, String str) {
        if (obj != null) {
            return;
        }
        throw ((NullPointerException) m30621i(new NullPointerException(str + " must not be null")));
    }

    /* renamed from: e */
    public static void m30617e(Object obj, String str) {
        if (obj == null) {
            m30627o(str);
        }
    }

    /* renamed from: f */
    public static void m30618f(Object obj, String str) {
        if (obj == null) {
            m30626n(str);
        }
    }

    /* renamed from: g */
    public static int m30619g(int i, int i2) {
        if (i < i2) {
            return -1;
        }
        return i == i2 ? 0 : 1;
    }

    /* renamed from: h */
    private static String m30620h(String str) {
        StackTraceElement stackTraceElement = Thread.currentThread().getStackTrace()[4];
        String className = stackTraceElement.getClassName();
        String methodName = stackTraceElement.getMethodName();
        return "Parameter specified as non-null is null: method " + className + "." + methodName + ", parameter " + str;
    }

    /* renamed from: i */
    private static <T extends Throwable> T m30621i(T t) {
        return (T) m30622j(t, C7234l.class.getName());
    }

    /* renamed from: j */
    public static <T extends Throwable> T m30622j(T t, String str) {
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
    public static String m30623k(String str, Object obj) {
        return str + obj;
    }

    /* renamed from: l */
    public static void m30624l() {
        throw ((NullPointerException) m30621i(new NullPointerException()));
    }

    /* renamed from: m */
    public static void m30625m() {
        throw ((C7102d) m30621i(new C7102d()));
    }

    /* renamed from: n */
    private static void m30626n(String str) {
        throw ((IllegalArgumentException) m30621i(new IllegalArgumentException(m30620h(str))));
    }

    /* renamed from: o */
    private static void m30627o(String str) {
        throw ((NullPointerException) m30621i(new NullPointerException(m30620h(str))));
    }

    /* renamed from: p */
    public static void m30628p(String str) {
        throw ((C7117q) m30621i(new C7117q(str)));
    }

    /* renamed from: q */
    public static void m30629q(String str) {
        m30628p("lateinit property " + str + " has not been initialized");
    }
}
