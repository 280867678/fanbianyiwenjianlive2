package com.umeng.analytics.pro;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.umeng.analytics.pro.AbstractC6839b;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* renamed from: com.umeng.analytics.pro.ai */
/* loaded from: classes2.dex */
public class C6811ai implements AbstractC6945z {

    /* renamed from: com.umeng.analytics.pro.ai$a */
    /* loaded from: classes2.dex */
    private static final class ServiceConnectionC6813a implements ServiceConnection {

        /* renamed from: a */
        boolean f26860a;

        /* renamed from: b */
        private final LinkedBlockingQueue<IBinder> f26861b;

        private ServiceConnectionC6813a() {
            this.f26860a = false;
            this.f26861b = new LinkedBlockingQueue<>();
        }

        /* renamed from: a */
        public IBinder m4128a() {
            if (!this.f26860a) {
                this.f26860a = true;
                return this.f26861b.poll(5L, TimeUnit.SECONDS);
            }
            throw new IllegalStateException();
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                this.f26861b.put(iBinder);
            } catch (InterruptedException unused) {
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6945z
    /* renamed from: a */
    public String mo3596a(Context context) {
        ServiceConnectionC6813a serviceConnectionC6813a = new ServiceConnectionC6813a();
        Intent intent = new Intent();
        intent.setClassName("com.samsung.android.deviceidservice", "com.samsung.android.deviceidservice.DeviceIdService");
        if (context.bindService(intent, serviceConnectionC6813a, 1)) {
            try {
                return AbstractC6839b.AbstractBinderC6840a.m3968a(serviceConnectionC6813a.m4128a()).mo3967a();
            } catch (Exception unused) {
            } finally {
                context.unbindService(serviceConnectionC6813a);
            }
        }
        return null;
    }
}
