package com.google.zxing;

/* loaded from: classes2.dex */
public final class ChecksumException extends ReaderException {

    /* renamed from: c */
    private static final ChecksumException f25655c;

    static {
        ChecksumException checksumException = new ChecksumException();
        f25655c = checksumException;
        checksumException.setStackTrace(f25661b);
    }

    private ChecksumException() {
    }

    private ChecksumException(Throwable th) {
        super(th);
    }

    public static ChecksumException getChecksumInstance() {
        return f25660a ? new ChecksumException() : f25655c;
    }

    public static ChecksumException getChecksumInstance(Throwable th) {
        return f25660a ? new ChecksumException(th) : f25655c;
    }
}
