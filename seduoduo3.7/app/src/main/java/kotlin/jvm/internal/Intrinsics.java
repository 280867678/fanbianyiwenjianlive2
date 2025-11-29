package kotlin.jvm.internal;

import java.util.Arrays;
import kotlin.KotlinNullPointerException;
import kotlin.UninitializedPropertyAccessException;

/* loaded from: classes.dex */
public class Intrinsics {

    /* loaded from: classes.dex */
    public static class Kotlin {
    }

    /* renamed from: a */
    public static int m3936a(int i, int i2) {
        if (i < i2) {
            return -1;
        }
        return i == i2 ? 0 : 1;
    }

    /* renamed from: a */
    public static String m3930a(String str, Object obj) {
        return str + obj;
    }

    /* renamed from: b */
    public static void m3927b() {
        KotlinNullPointerException kotlinNullPointerException = new KotlinNullPointerException();
        m3929a(kotlinNullPointerException);
        throw kotlinNullPointerException;
    }

    /* renamed from: c */
    public static void m3923c(Object obj, String str) {
        if (obj == null) {
            m3922c(str);
            throw null;
        }
    }

    /* renamed from: d */
    public static void m3921d(Object obj, String str) {
        if (obj == null) {
            m3925b(str);
            throw null;
        }
    }

    /* renamed from: e */
    public static void m3919e(String str) {
        UninitializedPropertyAccessException uninitializedPropertyAccessException = new UninitializedPropertyAccessException(str);
        m3929a(uninitializedPropertyAccessException);
        throw uninitializedPropertyAccessException;
    }

    /* renamed from: f */
    public static void m3918f(String str) {
        m3919e("lateinit property " + str + " has not been initialized");
        throw null;
    }

    /* renamed from: a */
    public static void m3934a(Object obj) {
        if (obj == null) {
            m3937a();
            throw null;
        }
    }

    /* renamed from: b */
    public static void m3926b(Object obj, String str) {
        if (obj == null) {
            NullPointerException nullPointerException = new NullPointerException(str + " must not be null");
            m3929a(nullPointerException);
            throw nullPointerException;
        }
    }

    /* renamed from: c */
    public static void m3922c(String str) {
        NullPointerException nullPointerException = new NullPointerException(m3931a(str));
        m3929a(nullPointerException);
        throw nullPointerException;
    }

    /* renamed from: d */
    public static void m3920d(String str) {
        throw new UnsupportedOperationException(str);
    }

    /* renamed from: a */
    public static void m3937a() {
        NullPointerException nullPointerException = new NullPointerException();
        m3929a(nullPointerException);
        throw nullPointerException;
    }

    /* renamed from: b */
    public static void m3925b(String str) {
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException(m3931a(str));
        m3929a(illegalArgumentException);
        throw illegalArgumentException;
    }

    /* renamed from: c */
    public static void m3924c() {
        m3920d("This function has a reified type parameter and thus can only be inlined at compilation time, not called directly.");
        throw null;
    }

    /* renamed from: a */
    public static void m3932a(Object obj, String str) {
        if (obj == null) {
            IllegalStateException illegalStateException = new IllegalStateException(str + " must not be null");
            m3929a(illegalStateException);
            throw illegalStateException;
        }
    }

    /* renamed from: a */
    public static String m3931a(String str) {
        StackTraceElement stackTraceElement = Thread.currentThread().getStackTrace()[4];
        String className = stackTraceElement.getClassName();
        String methodName = stackTraceElement.getMethodName();
        return "Parameter specified as non-null is null: method " + className + "." + methodName + ", parameter " + str;
    }

    /* renamed from: a */
    public static boolean m3933a(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    /* renamed from: a */
    public static void m3935a(int i, String str) {
        m3924c();
        throw null;
    }

    /* renamed from: a */
    public static <T extends Throwable> T m3929a(T t) {
        m3928a((Throwable) t, Intrinsics.class.getName());
        return t;
    }

    /* renamed from: a */
    public static <T extends Throwable> T m3928a(T t, String str) {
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
