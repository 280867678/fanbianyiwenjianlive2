package com.coloros.ocs.base.common.api;

import android.os.Looper;
import android.os.Message;
import com.coloros.ocs.base.common.ConnectionResult;
import com.coloros.ocs.base.common.HandlerC1611a;
import com.coloros.ocs.base.p026a.C1603b;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.coloros.ocs.base.common.api.b */
/* loaded from: classes7.dex */
public class HandlerC1617b extends HandlerC1611a {

    /* renamed from: a */
    OnConnectionSucceedListener f981a;

    /* renamed from: b */
    OnConnectionFailedListener f982b;

    /* renamed from: c */
    private final String f983c = HandlerC1617b.class.getSimpleName();

    /* renamed from: d */
    private HandlerC1616a f984d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public HandlerC1617b(Looper looper, HandlerC1616a aVar) {
        super(looper);
        this.f984d = aVar;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        int i = message.what;
        C1603b.m1743b(this.f983c, "business handler what ".concat(String.valueOf(i)));
        if (i == 100) {
            OnConnectionSucceedListener onConnectionSucceedListener = this.f981a;
            if (onConnectionSucceedListener != null) {
                onConnectionSucceedListener.onConnectionSucceed();
            }
            Message obtain = Message.obtain();
            obtain.what = 5;
            this.f984d.sendMessage(obtain);
        } else if (i == 101) {
            int i2 = message.arg1;
            OnConnectionFailedListener onConnectionFailedListener = this.f982b;
            if (onConnectionFailedListener != null) {
                onConnectionFailedListener.onConnectionFailed(new ConnectionResult(i2));
                return;
            }
            Message obtain2 = Message.obtain();
            obtain2.what = 5;
            this.f984d.sendMessage(obtain2);
        }
    }
}
