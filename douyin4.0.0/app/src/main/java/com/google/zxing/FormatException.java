package com.google.zxing;

/* loaded from: classes2.dex */
public final class FormatException extends ReaderException {

    /* renamed from: c */
    private static final FormatException f25658c;

    static {
        FormatException formatException = new FormatException();
        f25658c = formatException;
        formatException.setStackTrace(f25661b);
    }

    private FormatException() {
    }

    private FormatException(Throwable th) {
        super(th);
    }

    public static FormatException getFormatInstance() {
        return f25660a ? new FormatException() : f25658c;
    }

    public static FormatException getFormatInstance(Throwable th) {
        return f25660a ? new FormatException(th) : f25658c;
    }
}
