package com.google.android.gms.internal.base;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* renamed from: com.google.android.gms.internal.base.o */
/* loaded from: classes.dex */
public class HandlerC3051o extends Handler {

    /* renamed from: a */
    private static volatile AbstractC3052p f19896a;

    public HandlerC3051o() {
    }

    public HandlerC3051o(Looper looper) {
        super(looper);
    }

    public HandlerC3051o(Looper looper, Handler.Callback callback) {
        super(looper, callback);
    }

    @Override // android.os.Handler
    public final void dispatchMessage(Message message) {
        super.dispatchMessage(message);
    }
}
