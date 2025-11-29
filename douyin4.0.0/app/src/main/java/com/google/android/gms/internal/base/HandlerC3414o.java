package com.google.android.gms.internal.base;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* renamed from: com.google.android.gms.internal.base.o */
/* loaded from: classes.dex */
public class HandlerC3414o extends Handler {

    /* renamed from: a */
    private static volatile AbstractC3415p f21922a;

    public HandlerC3414o() {
    }

    public HandlerC3414o(Looper looper) {
        super(looper);
    }

    public HandlerC3414o(Looper looper, Handler.Callback callback) {
        super(looper, callback);
    }

    @Override // android.os.Handler
    public final void dispatchMessage(Message message) {
        super.dispatchMessage(message);
    }
}
