package com.alipay.sdk.util;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.alipay.android.app.IAlixPay.Stub;
import com.alipay.sdk.app.statistic.a;
import com.alipay.sdk.app.statistic.c;

class f implements ServiceConnection {
    final /* synthetic */ e a;

    f(e eVar) {
        this.a = eVar;
    }

    public void onServiceDisconnected(ComponentName componentName) {
        a.a(this.a.h, c.b, "srvDis");
        this.a.d = null;
    }

    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        a.a(this.a.h, c.b, "srvCon");
        synchronized (this.a.e) {
            this.a.d = Stub.asInterface(iBinder);
            this.a.e.notify();
        }
    }
}
