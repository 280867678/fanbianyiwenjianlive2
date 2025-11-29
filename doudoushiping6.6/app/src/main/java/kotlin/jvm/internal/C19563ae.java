package kotlin.jvm.internal;

import com.fasterxml.jackson.core.C4781d;
import java.util.Arrays;
import kotlin.AbstractC19148ah;
import kotlin.KotlinNullPointerException;
import kotlin.UninitializedPropertyAccessException;

/* renamed from: kotlin.jvm.internal.ae */
/* loaded from: classes.dex */
public class C19563ae {
    /* renamed from: a */
    public static int m10767a(int i, int i2) {
        if (i < i2) {
            return -1;
        }
        return i == i2 ? 0 : 1;
    }

    /* renamed from: a */
    public static int m10764a(long j, long j2) {
        if (j < j2) {
            return -1;
        }
        return j == j2 ? 0 : 1;
    }

    private C19563ae() {
    }

    /* renamed from: a */
    public static String m10754a(String str, Object obj) {
        return str + obj;
    }

    /* renamed from: a */
    public static void m10759a(Object obj) {
        if (obj == null) {
            m10770a();
        }
    }

    /* renamed from: a */
    public static void m10757a(Object obj, String str) {
        if (obj == null) {
            m10755a(str);
        }
    }

    /* renamed from: a */
    public static void m10770a() {
        throw ((KotlinNullPointerException) m10752a(new KotlinNullPointerException()));
    }

    /* renamed from: a */
    public static void m10755a(String str) {
        throw ((KotlinNullPointerException) m10752a(new KotlinNullPointerException(str)));
    }

    /* renamed from: b */
    public static void m10747b(String str) {
        throw ((UninitializedPropertyAccessException) m10752a(new UninitializedPropertyAccessException(str)));
    }

    /* renamed from: c */
    public static void m10744c(String str) {
        m10747b("lateinit property " + str + " has not been initialized");
    }

    /* renamed from: b */
    public static void m10750b() {
        throw ((AssertionError) m10752a(new AssertionError()));
    }

    /* renamed from: d */
    public static void m10741d(String str) {
        throw ((AssertionError) m10752a(new AssertionError(str)));
    }

    /* renamed from: c */
    public static void m10746c() {
        throw ((IllegalArgumentException) m10752a(new IllegalArgumentException()));
    }

    /* renamed from: e */
    public static void m10738e(String str) {
        throw ((IllegalArgumentException) m10752a(new IllegalArgumentException(str)));
    }

    /* renamed from: d */
    public static void m10743d() {
        throw ((IllegalStateException) m10752a(new IllegalStateException()));
    }

    /* renamed from: f */
    public static void m10735f(String str) {
        throw ((IllegalStateException) m10752a(new IllegalStateException(str)));
    }

    /* renamed from: b */
    public static void m10749b(Object obj, String str) {
        if (obj == null) {
            throw ((IllegalStateException) m10752a(new IllegalStateException(str + " must not be null")));
        }
    }

    /* renamed from: c */
    public static void m10745c(Object obj, String str) {
        if (obj == null) {
            throw ((IllegalStateException) m10752a(new IllegalStateException(str)));
        }
    }

    /* renamed from: a */
    public static void m10756a(Object obj, String str, String str2) {
        if (obj == null) {
            throw ((IllegalStateException) m10752a(new IllegalStateException("Method specified as non-null returned null: " + str + "." + str2)));
        }
    }

    /* renamed from: d */
    public static void m10742d(Object obj, String str) {
        if (obj == null) {
            throw ((IllegalStateException) m10752a(new IllegalStateException(str)));
        }
    }

    /* renamed from: b */
    public static void m10748b(Object obj, String str, String str2) {
        if (obj == null) {
            throw ((IllegalStateException) m10752a(new IllegalStateException("Field specified as non-null is null: " + str + "." + str2)));
        }
    }

    /* renamed from: e */
    public static void m10739e(Object obj, String str) {
        if (obj == null) {
            throw ((IllegalStateException) m10752a(new IllegalStateException(str)));
        }
    }

    /* renamed from: f */
    public static void m10736f(Object obj, String str) {
        if (obj == null) {
            m10730j(str);
        }
    }

    /* renamed from: g */
    public static void m10734g(Object obj, String str) {
        if (obj == null) {
            throw ((IllegalArgumentException) m10752a(new IllegalArgumentException(str)));
        }
    }

    /* renamed from: j */
    private static void m10730j(String str) {
        StackTraceElement stackTraceElement = Thread.currentThread().getStackTrace()[3];
        String className = stackTraceElement.getClassName();
        String methodName = stackTraceElement.getMethodName();
        throw ((IllegalArgumentException) m10752a(new IllegalArgumentException("Parameter specified as non-null is null: method " + className + "." + methodName + ", parameter " + str)));
    }

    /* renamed from: a */
    public static boolean m10758a(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    @AbstractC19148ah(m14484a = "1.1")
    /* renamed from: a */
    public static boolean m10762a(Double d, Double d2) {
        if (d == null) {
            if (d2 == null) {
                return true;
            }
        } else if (d2 != null && d.doubleValue() == d2.doubleValue()) {
            return true;
        }
        return false;
    }

    @AbstractC19148ah(m14484a = "1.1")
    /* renamed from: a */
    public static boolean m10763a(Double d, double d2) {
        return d != null && d.doubleValue() == d2;
    }

    @AbstractC19148ah(m14484a = "1.1")
    /* renamed from: a */
    public static boolean m10769a(double d, Double d2) {
        return d2 != null && d == d2.doubleValue();
    }

    @AbstractC19148ah(m14484a = "1.1")
    /* renamed from: a */
    public static boolean m10760a(Float f, Float f2) {
        if (f == null) {
            if (f2 == null) {
                return true;
            }
        } else if (f2 != null && f.floatValue() == f2.floatValue()) {
            return true;
        }
        return false;
    }

    @AbstractC19148ah(m14484a = "1.1")
    /* renamed from: a */
    public static boolean m10761a(Float f, float f2) {
        return f != null && f.floatValue() == f2;
    }

    @AbstractC19148ah(m14484a = "1.1")
    /* renamed from: a */
    public static boolean m10768a(float f, Float f2) {
        return f2 != null && f == f2.floatValue();
    }

    /* renamed from: e */
    public static void m10740e() {
        m10733g("This function has a reified type parameter and thus can only be inlined at compilation time, not called directly.");
    }

    /* renamed from: g */
    public static void m10733g(String str) {
        throw new UnsupportedOperationException(str);
    }

    /* renamed from: a */
    public static void m10766a(int i, String str) {
        m10740e();
    }

    /* renamed from: a */
    public static void m10765a(int i, String str, String str2) {
        m10733g(str2);
    }

    /* renamed from: f */
    public static void m10737f() {
        m10740e();
    }

    /* renamed from: h */
    public static void m10732h(String str) {
        m10733g(str);
    }

    /* renamed from: i */
    public static void m10731i(String str) throws ClassNotFoundException {
        String replace = str.replace(C4781d.f14060a, '.');
        try {
            Class.forName(replace);
        } catch (ClassNotFoundException e) {
            throw ((ClassNotFoundException) m10752a(new ClassNotFoundException("Class " + replace + " is not found. Please update the Kotlin runtime to the latest version", e)));
        }
    }

    /* renamed from: a */
    public static void m10753a(String str, String str2) throws ClassNotFoundException {
        String replace = str.replace(C4781d.f14060a, '.');
        try {
            Class.forName(replace);
        } catch (ClassNotFoundException e) {
            throw ((ClassNotFoundException) m10752a(new ClassNotFoundException("Class " + replace + " is not found: this code requires the Kotlin runtime of version at least " + str2, e)));
        }
    }

    /* renamed from: a */
    private static <T extends Throwable> T m10752a(T t) {
        return (T) m10751a((Throwable) t, C19563ae.class.getName());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static <T extends Throwable> T m10751a(T t, String str) {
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
}
