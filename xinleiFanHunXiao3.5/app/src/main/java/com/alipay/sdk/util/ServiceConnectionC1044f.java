package com.alipay.sdk.util;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.alipay.android.app.IAlixPay;
import com.alipay.sdk.app.statistic.C0994a;
import com.alipay.sdk.app.statistic.C1000c;
import com.alipay.sdk.sys.C1031a;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.alipay.sdk.util.f */
/* loaded from: classes.dex */
public class ServiceConnectionC1044f implements ServiceConnection {

    /* renamed from: a */
    final /* synthetic */ C1042e f644a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ServiceConnectionC1044f(C1042e eVar) {
        this.f644a = eVar;
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        C1031a aVar;
        aVar = this.f644a.f640h;
        C0994a.m2248a(aVar, C1000c.f373b, "srvDis");
        this.f644a.f636d = null;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        C1031a aVar;
        Object obj;
        Object obj2;
        aVar = this.f644a.f640h;
        C0994a.m2248a(aVar, C1000c.f373b, "srvCon");
        obj = this.f644a.f637e;
        synchronized (obj) {
            this.f644a.f636d = IAlixPay.Stub.asInterface(iBinder);
            obj2 = this.f644a.f637e;
            obj2.notify();
        }
    }
}
