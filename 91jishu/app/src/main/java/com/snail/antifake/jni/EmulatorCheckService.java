package com.snail.antifake.jni;

import android.app.Service;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.util.Log;
import p063c.p250n.p251a.AbstractC3170a;

/* loaded from: classes.dex */
public class EmulatorCheckService extends Service {

    /* renamed from: a */
    Handler f25392a = new Handler();

    /* renamed from: com.snail.antifake.jni.EmulatorCheckService$a */
    /* loaded from: classes.dex */
    class BinderC6310a extends AbstractC3170a.AbstractBinderC3171a {

        /* renamed from: com.snail.antifake.jni.EmulatorCheckService$a$a */
        /* loaded from: classes.dex */
        class RunnableC6311a implements Runnable {
            RunnableC6311a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                System.exit(0);
            }
        }

        BinderC6310a() {
        }

        @Override // p063c.p250n.p251a.AbstractC3170a
        /* renamed from: e */
        public boolean mo4883e() {
            return EmulatorDetectUtil.m4881a(EmulatorCheckService.this);
        }

        @Override // p063c.p250n.p251a.AbstractC3170a
        /* renamed from: i */
        public void mo4882i() {
            EmulatorCheckService.this.stopSelf();
            EmulatorCheckService.this.f25392a.postDelayed(new RunnableC6311a(), 500L);
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return new BinderC6310a();
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        Log.v("lishang", "onCreate");
    }
}
