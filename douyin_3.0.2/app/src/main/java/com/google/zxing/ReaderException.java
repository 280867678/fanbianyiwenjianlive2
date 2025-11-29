package com.google.zxing;

/* loaded from: classes.dex */
public abstract class ReaderException extends Exception {

    /* renamed from: a */
    protected static final boolean f23634a;

    /* renamed from: b */
    protected static final StackTraceElement[] f23635b;

    static {
        f23634a = System.getProperty("surefire.test.class.path") != null;
        f23635b = new StackTraceElement[0];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ReaderException() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ReaderException(Throwable th) {
        super(th);
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable fillInStackTrace() {
        return null;
    }
}
