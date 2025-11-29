package com.google.zxing;

/* loaded from: classes.dex */
public abstract class ReaderException extends Exception {
    protected static final boolean o0;
    protected static final StackTraceElement[] p0;

    static {
        o0 = System.getProperty("surefire.test.class.path") != null;
        p0 = new StackTraceElement[0];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ReaderException() {
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable fillInStackTrace() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ReaderException(Throwable th) {
        super(th);
    }
}
