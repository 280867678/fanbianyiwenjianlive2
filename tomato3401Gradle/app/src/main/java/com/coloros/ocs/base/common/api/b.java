package com.coloros.ocs.base.common.api;

import android.os.Looper;
import android.os.Message;
import com.coloros.ocs.base.common.ConnectionResult;
import com.coloros.ocs.base.common.a;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public class b extends a {

    /* renamed from: a  reason: collision with root package name */
    OnConnectionSucceedListener f480a;

    /* renamed from: b  reason: collision with root package name */
    OnConnectionFailedListener f481b;
    private final String c = b.class.getSimpleName();
    private a d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(Looper looper, a aVar) {
        super(looper);
        this.d = aVar;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        int i = message.what;
        com.coloros.ocs.base.a.b.b(this.c, "business handler what ".concat(String.valueOf(i)));
        if (i == 100) {
            OnConnectionSucceedListener onConnectionSucceedListener = this.f480a;
            if (onConnectionSucceedListener != null) {
                onConnectionSucceedListener.onConnectionSucceed();
            }
            Message obtain = Message.obtain();
            obtain.what = 5;
            this.d.sendMessage(obtain);
        } else if (i == 101) {
            int i2 = message.arg1;
            OnConnectionFailedListener onConnectionFailedListener = this.f481b;
            if (onConnectionFailedListener != null) {
                onConnectionFailedListener.onConnectionFailed(new ConnectionResult(i2));
                return;
            }
            Message obtain2 = Message.obtain();
            obtain2.what = 5;
            this.d.sendMessage(obtain2);
        }
    }
}
