package com.umeng.analytics.pro;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.umeng.analytics.pro.AbstractC6470b;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* renamed from: com.umeng.analytics.pro.ai */
/* loaded from: classes.dex */
public class C6442ai implements AbstractC6576z {

    /* renamed from: com.umeng.analytics.pro.ai$a */
    /* loaded from: classes.dex */
    private static final class ServiceConnectionC6444a implements ServiceConnection {

        /* renamed from: a */
        boolean f23941a;

        /* renamed from: b */
        private final LinkedBlockingQueue<IBinder> f23942b;

        private ServiceConnectionC6444a() {
            this.f23941a = false;
            this.f23942b = new LinkedBlockingQueue<>();
        }

        /* renamed from: a */
        public IBinder mo23521a() {
            if (!this.f23941a) {
                this.f23941a = true;
                return this.f23942b.poll(5L, TimeUnit.SECONDS);
            }
            throw new IllegalStateException();
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                this.f23942b.put(iBinder);
            } catch (InterruptedException unused) {
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6576z
    /* renamed from: a */
    public String mo23512a(Context context) {
        ServiceConnectionC6444a serviceConnectionC6444a = new ServiceConnectionC6444a();
        Intent intent = new Intent();
        intent.setClassName("com.samsung.android.deviceidservice", "com.samsung.android.deviceidservice.DeviceIdService");
        if (context.bindService(intent, serviceConnectionC6444a, 1)) {
            try {
                return AbstractC6470b.AbstractBinderC6471a.m28304a(serviceConnectionC6444a.mo23521a()).mo23640a();
            } catch (Exception unused) {
            } finally {
                context.unbindService(serviceConnectionC6444a);
            }
        }
        return null;
    }
}
