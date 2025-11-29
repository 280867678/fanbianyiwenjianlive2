package com.google.zxing;

/* loaded from: classes4.dex */
public final class NotFoundException extends ReaderException {

    /* renamed from: a */
    private static final NotFoundException f23005a;

    static {
        NotFoundException notFoundException = new NotFoundException();
        f23005a = notFoundException;
        notFoundException.setStackTrace(NO_TRACE);
    }

    private NotFoundException() {
    }

    public static NotFoundException getNotFoundInstance() {
        return f23005a;
    }
}
