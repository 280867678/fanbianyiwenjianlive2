package com.google.android.gms.internal.base;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* loaded from: classes.dex */
public class o extends Handler {

    /* renamed from: a  reason: collision with root package name */
    private static volatile p f6164a;

    public o() {
    }

    @Override // android.os.Handler
    public final void dispatchMessage(Message message) {
        super.dispatchMessage(message);
    }

    public o(Looper looper) {
        super(looper);
    }

    public o(Looper looper, Handler.Callback callback) {
        super(looper, callback);
    }
}
