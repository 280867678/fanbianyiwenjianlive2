package com.umeng.analytics.pro;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import com.umeng.analytics.pro.AbstractC6427a;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* renamed from: com.umeng.analytics.pro.ab */
/* loaded from: classes.dex */
public class C6431ab implements AbstractC6576z {

    /* renamed from: a */
    private static final String f23918a = "Coolpad";

    /* renamed from: b */
    private static final String f23919b = "com.coolpad.deviceidsupport";

    /* renamed from: c */
    private static final String f23920c = "com.coolpad.deviceidsupport.DeviceIdService";

    /* renamed from: d */
    private static AbstractC6427a f23921d;

    /* renamed from: f */
    private CountDownLatch f23923f;

    /* renamed from: g */
    private Context f23924g;

    /* renamed from: e */
    private String f23922e = "";

    /* renamed from: h */
    private final ServiceConnection f23925h = new ServiceConnection() { // from class: com.umeng.analytics.pro.ab.1
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                AbstractC6427a unused = C6431ab.f23921d = AbstractC6427a.AbstractBinderC6428a.m28089a(iBinder);
                C6431ab.this.f23922e = C6431ab.f23921d.mo23504b(C6431ab.this.f23924g.getPackageName());
                Log.d(C6431ab.f23918a, "onServiceConnected: oaid = " + C6431ab.this.f23922e);
            } catch (RemoteException | NullPointerException e) {
                Log.e(C6431ab.f23918a, "onServiceConnected failed e=" + e.getMessage());
            }
            C6431ab.this.f23923f.countDown();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            Log.d(C6431ab.f23918a, "onServiceDisconnected");
            AbstractC6427a unused = C6431ab.f23921d = null;
        }
    };

    /* renamed from: b */
    private void m28105b(Context context) {
        try {
            Intent intent = new Intent();
            intent.setComponent(new ComponentName(f23919b, f23920c));
            if (context.bindService(intent, this.f23925h, 1)) {
                return;
            }
            Log.e(f23918a, "bindService return false");
        } catch (Throwable th) {
            Log.e(f23918a, "bindService failed. e=" + th.getMessage());
            this.f23923f.countDown();
        }
    }

    /* renamed from: c */
    private void m28107c(Context context) {
        try {
            Log.d(f23918a, "call unbindService.");
            context.unbindService(this.f23925h);
        } catch (Throwable th) {
            Log.e(f23918a, "unbindService failed. e=" + th.getMessage());
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6576z
    /* renamed from: a */
    public String mo23512a(Context context) {
        if (context == null) {
            return null;
        }
        this.f23924g = context.getApplicationContext();
        this.f23923f = new CountDownLatch(1);
        try {
            m28105b(context);
            if (!this.f23923f.await(500L, TimeUnit.MILLISECONDS)) {
                Log.e(f23918a, "getOAID time-out");
            }
            return this.f23922e;
        } catch (InterruptedException e) {
            Log.e(f23918a, "getOAID interrupted. e=" + e.getMessage());
            return null;
        } finally {
            m28107c(context);
        }
    }
}
