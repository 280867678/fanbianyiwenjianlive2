package tencent.p305j2;

/* renamed from: tencent.j2.c */
/* loaded from: classes.dex */
public final class CallbackException extends RuntimeException {
    private static final long serialVersionUID = -7530898992688511851L;

    public CallbackException(Throwable th) {
        super("Unexpected exception thrown by non-Glide code", th);
    }
}
