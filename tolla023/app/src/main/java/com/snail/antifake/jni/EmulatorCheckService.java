package com.snail.antifake.jni;

import android.app.Service;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.util.Log;
import p063c.p254o.p255a.AbstractC3199a;

/* loaded from: classes.dex */
public class EmulatorCheckService extends Service {

    /* renamed from: a */
    Handler f26150a = new Handler();

    /* renamed from: com.snail.antifake.jni.EmulatorCheckService$a */
    /* loaded from: classes.dex */
    class BinderC6652a extends AbstractC3199a.AbstractBinderC3200a {

        /* renamed from: com.snail.antifake.jni.EmulatorCheckService$a$a */
        /* loaded from: classes.dex */
        class RunnableC6653a implements Runnable {
            RunnableC6653a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                System.exit(0);
            }
        }

        BinderC6652a() {
        }

        @Override // p063c.p254o.p255a.AbstractC3199a
        /* renamed from: e */
        public boolean mo5010e() {
            return EmulatorDetectUtil.m5008a(EmulatorCheckService.this);
        }

        @Override // p063c.p254o.p255a.AbstractC3199a
        /* renamed from: i */
        public void mo5009i() {
            EmulatorCheckService.this.stopSelf();
            EmulatorCheckService.this.f26150a.postDelayed(new RunnableC6653a(), 500L);
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return new BinderC6652a();
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        Log.v("lishang", "onCreate");
    }
}
