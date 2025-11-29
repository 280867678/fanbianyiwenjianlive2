package com.bumptech.glide.load.p245b;

/* renamed from: com.bumptech.glide.load.b.b */
/* loaded from: classes.dex */
final class CallbackException extends RuntimeException {
    /* JADX INFO: Access modifiers changed from: package-private */
    public CallbackException(Throwable th) {
        super("Unexpected exception thrown by non-Glide code", th);
    }
}
