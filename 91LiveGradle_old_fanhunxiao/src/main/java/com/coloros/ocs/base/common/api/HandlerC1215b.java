package com.coloros.ocs.base.common.api;

import android.os.Looper;
import android.os.Message;
import com.coloros.ocs.base.common.ConnectionResult;
import com.coloros.ocs.base.common.HandlerC1210a;
import com.coloros.ocs.base.p055a.C1203b;

/* access modifiers changed from: package-private */
/* renamed from: com.coloros.ocs.base.common.api.b */
public class HandlerC1215b extends HandlerC1210a {

    /* renamed from: a */
    OnConnectionSucceedListener f1295a;

    /* renamed from: b */
    OnConnectionFailedListener f1296b;

    /* renamed from: c */
    private final String f1297c = HandlerC1215b.class.getSimpleName();

    /* renamed from: d */
    private HandlerC1214a f1298d;

    HandlerC1215b(Looper looper, HandlerC1214a aVar) {
        super(looper);
        this.f1298d = aVar;
    }

    public void handleMessage(Message message) {
        int i = message.what;
        C1203b.m1594b(this.f1297c, "business handler what ".concat(String.valueOf(i)));
        if (i == 100) {
            OnConnectionSucceedListener onConnectionSucceedListener = this.f1295a;
            if (onConnectionSucceedListener != null) {
                onConnectionSucceedListener.onConnectionSucceed();
            }
            Message obtain = Message.obtain();
            obtain.what = 5;
            this.f1298d.sendMessage(obtain);
        } else if (i == 101) {
            int i2 = message.arg1;
            OnConnectionFailedListener onConnectionFailedListener = this.f1296b;
            if (onConnectionFailedListener != null) {
                onConnectionFailedListener.onConnectionFailed(new ConnectionResult(i2));
                return;
            }
            Message obtain2 = Message.obtain();
            obtain2.what = 5;
            this.f1298d.sendMessage(obtain2);
        }
    }
}
