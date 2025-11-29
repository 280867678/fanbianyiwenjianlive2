package okhttp3.internal.http2;

import java.io.IOException;

/* loaded from: classes3.dex */
public final class StreamResetException extends IOException {

    /* renamed from: a */
    public final ErrorCode f42063a;

    public StreamResetException(ErrorCode errorCode) {
        super("stream was reset: " + errorCode);
        this.f42063a = errorCode;
    }
}
