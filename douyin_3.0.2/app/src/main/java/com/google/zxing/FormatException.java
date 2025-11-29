package com.google.zxing;

/* loaded from: classes.dex */
public final class FormatException extends ReaderException {

    /* renamed from: c */
    private static final FormatException f23632c;

    static {
        FormatException formatException = new FormatException();
        f23632c = formatException;
        formatException.setStackTrace(f23635b);
    }

    private FormatException() {
    }

    private FormatException(Throwable th) {
        super(th);
    }

    public static FormatException getFormatInstance() {
        return f23634a ? new FormatException() : f23632c;
    }

    public static FormatException getFormatInstance(Throwable th) {
        return f23634a ? new FormatException(th) : f23632c;
    }
}
