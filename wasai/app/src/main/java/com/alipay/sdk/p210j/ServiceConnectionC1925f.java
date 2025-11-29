package com.alipay.sdk.p210j;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.alipay.android.app.IAlixPay;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.alipay.sdk.j.f */
/* loaded from: classes.dex */
public final class ServiceConnectionC1925f implements ServiceConnection {

    /* renamed from: a */
    final /* synthetic */ C1923e f8329a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ServiceConnectionC1925f(C1923e eVar) {
        this.f8329a = eVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f8329a.f8323b = null;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        Object obj;
        Object obj2;
        obj = this.f8329a.f8324c;
        synchronized (obj) {
            this.f8329a.f8323b = IAlixPay.Stub.asInterface(iBinder);
            obj2 = this.f8329a.f8324c;
            obj2.notify();
        }
    }
}
