package com.google.zxing;

/* loaded from: classes.dex */
public final class FormatException extends ReaderException {
    private static final FormatException q0;

    static {
        FormatException formatException = new FormatException();
        q0 = formatException;
        formatException.setStackTrace(ReaderException.p0);
    }

    private FormatException() {
    }

    public static FormatException getFormatInstance() {
        return ReaderException.o0 ? new FormatException() : q0;
    }

    private FormatException(Throwable th) {
        super(th);
    }

    public static FormatException getFormatInstance(Throwable th) {
        return ReaderException.o0 ? new FormatException(th) : q0;
    }
}
