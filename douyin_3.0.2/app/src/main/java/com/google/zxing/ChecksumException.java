package com.google.zxing;

/* loaded from: classes.dex */
public final class ChecksumException extends ReaderException {

    /* renamed from: c */
    private static final ChecksumException f23629c;

    static {
        ChecksumException checksumException = new ChecksumException();
        f23629c = checksumException;
        checksumException.setStackTrace(f23635b);
    }

    private ChecksumException() {
    }

    private ChecksumException(Throwable th) {
        super(th);
    }

    public static ChecksumException getChecksumInstance() {
        return f23634a ? new ChecksumException() : f23629c;
    }

    public static ChecksumException getChecksumInstance(Throwable th) {
        return f23634a ? new ChecksumException(th) : f23629c;
    }
}
