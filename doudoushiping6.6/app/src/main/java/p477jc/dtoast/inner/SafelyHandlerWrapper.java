package p477jc.dtoast.inner;

import android.os.Handler;
import android.os.Message;

/* renamed from: jc.dtoast.inner.SafelyHandlerWrapper */
/* loaded from: classes3.dex */
class SafelyHandlerWrapper extends Handler {
    private Handler impl;

    public SafelyHandlerWrapper(Handler handler) {
        this.impl = handler;
    }

    @Override // android.os.Handler
    public void dispatchMessage(Message message) {
        try {
            this.impl.dispatchMessage(message);
        } catch (Exception unused) {
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        this.impl.handleMessage(message);
    }
}
