package com.umeng.analytics.pro;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.umeng.analytics.pro.AbstractC6497b;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* renamed from: com.umeng.analytics.pro.ai */
/* loaded from: classes.dex */
public class C6469ai implements AbstractC6603z {

    /* renamed from: com.umeng.analytics.pro.ai$a */
    /* loaded from: classes.dex */
    private static final class ServiceConnectionC6471a implements ServiceConnection {

        /* renamed from: a */
        boolean f26102a;

        /* renamed from: b */
        private final LinkedBlockingQueue<IBinder> f26103b;

        private ServiceConnectionC6471a() {
            this.f26102a = false;
            this.f26103b = new LinkedBlockingQueue<>();
        }

        /* renamed from: a */
        public IBinder m3999a() {
            if (!this.f26102a) {
                this.f26102a = true;
                return this.f26103b.poll(5L, TimeUnit.SECONDS);
            }
            throw new IllegalStateException();
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                this.f26103b.put(iBinder);
            } catch (InterruptedException unused) {
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6603z
    /* renamed from: a */
    public String mo3467a(Context context) {
        ServiceConnectionC6471a serviceConnectionC6471a = new ServiceConnectionC6471a();
        Intent intent = new Intent();
        intent.setClassName("com.samsung.android.deviceidservice", "com.samsung.android.deviceidservice.DeviceIdService");
        if (context.bindService(intent, serviceConnectionC6471a, 1)) {
            try {
                return AbstractC6497b.AbstractBinderC6498a.m3839a(serviceConnectionC6471a.m3999a()).mo3838a();
            } catch (Exception unused) {
            } finally {
                context.unbindService(serviceConnectionC6471a);
            }
        }
        return null;
    }
}
