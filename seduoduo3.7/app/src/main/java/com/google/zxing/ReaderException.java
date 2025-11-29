package com.google.zxing;

/* loaded from: classes2.dex */
public abstract class ReaderException extends Exception {

    /* renamed from: a */
    public static final boolean f28014a;

    /* renamed from: b */
    public static final StackTraceElement[] f28015b;

    static {
        f28014a = System.getProperty("surefire.test.class.path") != null;
        f28015b = new StackTraceElement[0];
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        return null;
    }
}
