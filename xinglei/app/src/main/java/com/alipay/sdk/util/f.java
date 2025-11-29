package com.alipay.sdk.util;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.alipay.android.app.IAlixPay;
import com.alipay.sdk.app.statistic.c;
import com.alipay.sdk.sys.a;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class f implements ServiceConnection {
    final /* synthetic */ e a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public f(e eVar) {
        this.a = eVar;
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        a aVar;
        aVar = this.a.h;
        com.alipay.sdk.app.statistic.a.a(aVar, c.b, "srvDis");
        this.a.d = null;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        a aVar;
        Object obj;
        Object obj2;
        aVar = this.a.h;
        com.alipay.sdk.app.statistic.a.a(aVar, c.b, "srvCon");
        obj = this.a.e;
        synchronized (obj) {
            this.a.d = IAlixPay.Stub.asInterface(iBinder);
            obj2 = this.a.e;
            obj2.notify();
        }
    }
}
