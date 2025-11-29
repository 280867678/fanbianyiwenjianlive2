package com.alipay.sdk.util;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.alipay.android.app.IAlixPay;
import com.alipay.sdk.sys.a;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public class f implements ServiceConnection {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ e f403a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public f(e eVar) {
        this.f403a = eVar;
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        a aVar;
        aVar = this.f403a.h;
        com.alipay.sdk.app.statistic.a.a(aVar, "biz", "srvDis");
        this.f403a.d = null;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        a aVar;
        Object obj;
        Object obj2;
        aVar = this.f403a.h;
        com.alipay.sdk.app.statistic.a.a(aVar, "biz", "srvCon");
        obj = this.f403a.e;
        synchronized (obj) {
            this.f403a.d = IAlixPay.Stub.asInterface(iBinder);
            obj2 = this.f403a.e;
            obj2.notify();
        }
    }
}
