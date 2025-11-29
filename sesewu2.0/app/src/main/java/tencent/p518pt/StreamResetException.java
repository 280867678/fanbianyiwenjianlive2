package tencent.p518pt;

import java.io.IOException;

/* renamed from: tencent.pt.v */
/* loaded from: classes.dex */
public final class StreamResetException extends IOException {
    public final ErrorCode errorCode;

    public StreamResetException(ErrorCode bVar) {
        super("stream was reset: " + bVar);
        this.errorCode = bVar;
    }
}
