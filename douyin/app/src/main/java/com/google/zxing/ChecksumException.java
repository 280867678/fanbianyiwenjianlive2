package com.google.zxing;

/* loaded from: classes.dex */
public final class ChecksumException extends ReaderException {
    private static final ChecksumException q0;

    static {
        ChecksumException checksumException = new ChecksumException();
        q0 = checksumException;
        checksumException.setStackTrace(ReaderException.p0);
    }

    private ChecksumException() {
    }

    public static ChecksumException getChecksumInstance() {
        return ReaderException.o0 ? new ChecksumException() : q0;
    }

    private ChecksumException(Throwable th) {
        super(th);
    }

    public static ChecksumException getChecksumInstance(Throwable th) {
        return ReaderException.o0 ? new ChecksumException(th) : q0;
    }
}
