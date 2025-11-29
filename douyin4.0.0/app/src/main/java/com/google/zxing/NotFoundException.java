package com.google.zxing;

/* loaded from: classes2.dex */
public final class NotFoundException extends ReaderException {

    /* renamed from: c */
    private static final NotFoundException f25659c;

    static {
        NotFoundException notFoundException = new NotFoundException();
        f25659c = notFoundException;
        notFoundException.setStackTrace(f25661b);
    }

    private NotFoundException() {
    }

    public static NotFoundException getNotFoundInstance() {
        return f25659c;
    }
}
