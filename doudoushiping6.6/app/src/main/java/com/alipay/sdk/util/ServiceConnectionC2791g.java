package com.alipay.sdk.util;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.alipay.android.app.IAlixPay;
import com.alipay.sdk.app.p079a.C2728a;
import com.alipay.sdk.app.p079a.C2734c;
import com.alipay.sdk.p086g.C2773a;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.alipay.sdk.util.g */
/* loaded from: classes2.dex */
public class ServiceConnectionC2791g implements ServiceConnection {

    /* renamed from: a */
    final /* synthetic */ C2789f f5759a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ServiceConnectionC2791g(C2789f fVar) {
        this.f5759a = fVar;
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        C2773a aVar;
        aVar = this.f5759a.f5755h;
        C2728a.m66837a(aVar, C2734c.f5493b, "srvDis");
        this.f5759a.f5751d = null;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        C2773a aVar;
        Object obj;
        Object obj2;
        aVar = this.f5759a.f5755h;
        C2728a.m66837a(aVar, C2734c.f5493b, "srvCon");
        obj = this.f5759a.f5752e;
        synchronized (obj) {
            this.f5759a.f5751d = IAlixPay.Stub.asInterface(iBinder);
            obj2 = this.f5759a.f5752e;
            obj2.notify();
        }
    }
}
