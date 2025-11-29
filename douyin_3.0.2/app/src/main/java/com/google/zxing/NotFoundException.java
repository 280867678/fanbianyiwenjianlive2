package com.google.zxing;

/* loaded from: classes.dex */
public final class NotFoundException extends ReaderException {

    /* renamed from: c */
    private static final NotFoundException f23633c;

    static {
        NotFoundException notFoundException = new NotFoundException();
        f23633c = notFoundException;
        notFoundException.setStackTrace(f23635b);
    }

    private NotFoundException() {
    }

    public static NotFoundException getNotFoundInstance() {
        return f23633c;
    }
}
