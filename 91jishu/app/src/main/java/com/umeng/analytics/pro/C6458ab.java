package com.umeng.analytics.pro;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import com.umeng.analytics.pro.AbstractC6454a;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* renamed from: com.umeng.analytics.pro.ab */
/* loaded from: classes.dex */
public class C6458ab implements AbstractC6603z {

    /* renamed from: a */
    private static final String f26079a = "Coolpad";

    /* renamed from: b */
    private static final String f26080b = "com.coolpad.deviceidsupport";

    /* renamed from: c */
    private static final String f26081c = "com.coolpad.deviceidsupport.DeviceIdService";

    /* renamed from: d */
    private static AbstractC6454a f26082d;

    /* renamed from: f */
    private CountDownLatch f26084f;

    /* renamed from: g */
    private Context f26085g;

    /* renamed from: e */
    private String f26083e = "";

    /* renamed from: h */
    private final ServiceConnection f26086h = new ServiceConnection() { // from class: com.umeng.analytics.pro.ab.1
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                AbstractC6454a unused = C6458ab.f26082d = AbstractC6454a.AbstractBinderC6455a.m4024a(iBinder);
                C6458ab.this.f26083e = C6458ab.f26082d.mo4020b(C6458ab.this.f26085g.getPackageName());
                Log.d(C6458ab.f26079a, "onServiceConnected: oaid = " + C6458ab.this.f26083e);
            } catch (RemoteException | NullPointerException e) {
                Log.e(C6458ab.f26079a, "onServiceConnected failed e=" + e.getMessage());
            }
            C6458ab.this.f26084f.countDown();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            Log.d(C6458ab.f26079a, "onServiceDisconnected");
            AbstractC6454a unused = C6458ab.f26082d = null;
        }
    };

    /* renamed from: b */
    private void m4009b(Context context) {
        try {
            Intent intent = new Intent();
            intent.setComponent(new ComponentName(f26080b, f26081c));
            if (context.bindService(intent, this.f26086h, 1)) {
                return;
            }
            Log.e(f26079a, "bindService return false");
        } catch (Throwable th) {
            Log.e(f26079a, "bindService failed. e=" + th.getMessage());
            this.f26084f.countDown();
        }
    }

    /* renamed from: c */
    private void m4007c(Context context) {
        try {
            Log.d(f26079a, "call unbindService.");
            context.unbindService(this.f26086h);
        } catch (Throwable th) {
            Log.e(f26079a, "unbindService failed. e=" + th.getMessage());
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6603z
    /* renamed from: a */
    public String mo3467a(Context context) {
        if (context == null) {
            return null;
        }
        this.f26085g = context.getApplicationContext();
        this.f26084f = new CountDownLatch(1);
        try {
            m4009b(context);
            if (!this.f26084f.await(500L, TimeUnit.MILLISECONDS)) {
                Log.e(f26079a, "getOAID time-out");
            }
            return this.f26083e;
        } catch (InterruptedException e) {
            Log.e(f26079a, "getOAID interrupted. e=" + e.getMessage());
            return null;
        } finally {
            m4007c(context);
        }
    }
}
