package p054c.p055a.p060e;

import java.io.IOException;

/* renamed from: c.a.e.o */
/* loaded from: classes.dex */
public final class StreamResetException extends IOException {

    /* renamed from: a */
    public final ErrorCode f4757a;

    public StreamResetException(ErrorCode bVar) {
        super("stream was reset: " + bVar);
        this.f4757a = bVar;
    }
}
