package com.google.android.exoplayer2.util;

import java.util.Arrays;

/* renamed from: com.google.android.exoplayer2.util.tw */
/* loaded from: classes5.dex */
public class C1907tw {
    public static void OooO(int i, String str) {
        OooOOo0();
        throw null;
    }

    public static boolean OooO00o(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    public static void OooO0O0(Object obj, String str) {
        if (obj == null) {
            IllegalStateException illegalStateException = new IllegalStateException(str + " must not be null");
            OooOO0(illegalStateException);
            throw illegalStateException;
        }
    }

    public static void OooO0OO(Object obj) {
        if (obj == null) {
            OooOOO0();
            throw null;
        }
    }

    public static void OooO0Oo(Object obj, String str) {
        if (obj == null) {
            NullPointerException nullPointerException = new NullPointerException(str + " must not be null");
            OooOO0(nullPointerException);
            throw nullPointerException;
        }
    }

    public static void OooO0o(Object obj, String str) {
        if (obj == null) {
            OooOOOO(str);
            throw null;
        }
    }

    public static void OooO0o0(Object obj, String str) {
        if (obj == null) {
            OooOOOo(str);
            throw null;
        }
    }

    public static int OooO0oO(int i, int i2) {
        if (i < i2) {
            return -1;
        }
        return i == i2 ? 0 : 1;
    }

    public static String OooO0oo(String str) {
        StackTraceElement stackTraceElement = Thread.currentThread().getStackTrace()[4];
        String className = stackTraceElement.getClassName();
        String methodName = stackTraceElement.getMethodName();
        return "Parameter specified as non-null is null: method " + className + "." + methodName + ", parameter " + str;
    }

    public static <T extends Throwable> T OooOO0(T t) {
        OooOO0O(t, C1907tw.class.getName());
        return t;
    }

    public static <T extends Throwable> T OooOO0O(T t, String str) {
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

    public static String OooOO0o(String str, Object obj) {
        return str + obj;
    }

    public static void OooOOO() {
        C1580ks ksVar = new C1580ks();
        OooOO0(ksVar);
        throw ksVar;
    }

    public static void OooOOO0() {
        NullPointerException nullPointerException = new NullPointerException();
        OooOO0(nullPointerException);
        throw nullPointerException;
    }

    public static void OooOOOO(String str) {
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException(OooO0oo(str));
        OooOO0(illegalArgumentException);
        throw illegalArgumentException;
    }

    public static void OooOOOo(String str) {
        NullPointerException nullPointerException = new NullPointerException(OooO0oo(str));
        OooOO0(nullPointerException);
        throw nullPointerException;
    }

    public static void OooOOo(String str) {
        throw new UnsupportedOperationException(str);
    }

    public static void OooOOo0() {
        OooOOo("This function has a reified type parameter and thus can only be inlined at compilation time, not called directly.");
        throw null;
    }

    public static void OooOOoo(String str) {
        C2086ys ysVar = new C2086ys(str);
        OooOO0(ysVar);
        throw ysVar;
    }

    public static void OooOo00(String str) {
        OooOOoo("lateinit property " + str + " has not been initialized");
        throw null;
    }
}
