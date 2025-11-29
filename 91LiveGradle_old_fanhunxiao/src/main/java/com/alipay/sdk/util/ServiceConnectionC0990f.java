package com.alipay.sdk.util;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.alipay.android.app.IAlixPay;
import com.alipay.sdk.app.statistic.C0944a;

/* access modifiers changed from: package-private */
/* renamed from: com.alipay.sdk.util.f */
public class ServiceConnectionC0990f implements ServiceConnection {

    /* renamed from: a */
    final /* synthetic */ C0988e f1076a;

    ServiceConnectionC0990f(C0988e eVar) {
        this.f1076a = eVar;
    }

    public void onServiceDisconnected(ComponentName componentName) {
        C0944a.m1106a(this.f1076a.f1072h, "biz", "srvDis");
        this.f1076a.f1068d = null;
    }

    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        C0944a.m1106a(this.f1076a.f1072h, "biz", "srvCon");
        synchronized (this.f1076a.f1069e) {
            this.f1076a.f1068d = IAlixPay.Stub.asInterface(iBinder);
            this.f1076a.f1069e.notify();
        }
    }
}
