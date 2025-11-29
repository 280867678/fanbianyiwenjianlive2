package com.umeng.analytics.pro;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import com.umeng.analytics.pro.AbstractC6796a;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* renamed from: com.umeng.analytics.pro.ab */
/* loaded from: classes2.dex */
public class C6800ab implements AbstractC6945z {

    /* renamed from: a */
    private static final String f26837a = "Coolpad";

    /* renamed from: b */
    private static final String f26838b = "com.coolpad.deviceidsupport";

    /* renamed from: c */
    private static final String f26839c = "com.coolpad.deviceidsupport.DeviceIdService";

    /* renamed from: d */
    private static AbstractC6796a f26840d;

    /* renamed from: f */
    private CountDownLatch f26842f;

    /* renamed from: g */
    private Context f26843g;

    /* renamed from: e */
    private String f26841e = "";

    /* renamed from: h */
    private final ServiceConnection f26844h = new ServiceConnection() { // from class: com.umeng.analytics.pro.ab.1
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                AbstractC6796a unused = C6800ab.f26840d = AbstractC6796a.AbstractBinderC6797a.m4153a(iBinder);
                C6800ab.this.f26841e = C6800ab.f26840d.mo4149b(C6800ab.this.f26843g.getPackageName());
                Log.d(C6800ab.f26837a, "onServiceConnected: oaid = " + C6800ab.this.f26841e);
            } catch (RemoteException | NullPointerException e) {
                Log.e(C6800ab.f26837a, "onServiceConnected failed e=" + e.getMessage());
            }
            C6800ab.this.f26842f.countDown();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            Log.d(C6800ab.f26837a, "onServiceDisconnected");
            AbstractC6796a unused = C6800ab.f26840d = null;
        }
    };

    /* renamed from: b */
    private void m4138b(Context context) {
        try {
            Intent intent = new Intent();
            intent.setComponent(new ComponentName(f26838b, f26839c));
            if (context.bindService(intent, this.f26844h, 1)) {
                return;
            }
            Log.e(f26837a, "bindService return false");
        } catch (Throwable th) {
            Log.e(f26837a, "bindService failed. e=" + th.getMessage());
            this.f26842f.countDown();
        }
    }

    /* renamed from: c */
    private void m4136c(Context context) {
        try {
            Log.d(f26837a, "call unbindService.");
            context.unbindService(this.f26844h);
        } catch (Throwable th) {
            Log.e(f26837a, "unbindService failed. e=" + th.getMessage());
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6945z
    /* renamed from: a */
    public String mo3596a(Context context) {
        if (context == null) {
            return null;
        }
        this.f26843g = context.getApplicationContext();
        this.f26842f = new CountDownLatch(1);
        try {
            m4138b(context);
            if (!this.f26842f.await(500L, TimeUnit.MILLISECONDS)) {
                Log.e(f26837a, "getOAID time-out");
            }
            return this.f26841e;
        } catch (InterruptedException e) {
            Log.e(f26837a, "getOAID interrupted. e=" + e.getMessage());
            return null;
        } finally {
            m4136c(context);
        }
    }
}
