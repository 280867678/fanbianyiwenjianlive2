package com.snail.antifake.jni;

import android.app.Service;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.util.Log;
import p063c.p250n.p251a.AbstractC3152a;

/* loaded from: classes.dex */
public class EmulatorCheckService extends Service {

    /* renamed from: a */
    Handler f23235a = new Handler();

    /* renamed from: com.snail.antifake.jni.EmulatorCheckService$a */
    /* loaded from: classes.dex */
    class BinderC6283a extends AbstractC3152a.AbstractBinderC3153a {

        /* renamed from: com.snail.antifake.jni.EmulatorCheckService$a$a */
        /* loaded from: classes.dex */
        class RunnableC6284a implements Runnable {
            RunnableC6284a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                System.exit(0);
            }
        }

        BinderC6283a() {
        }

        @Override // p063c.p250n.p251a.AbstractC3152a
        /* renamed from: e */
        public boolean mo10631e() {
            return EmulatorDetectUtil.m27162a(EmulatorCheckService.this);
        }

        @Override // p063c.p250n.p251a.AbstractC3152a
        /* renamed from: i */
        public void mo10632i() {
            EmulatorCheckService.this.stopSelf();
            EmulatorCheckService.this.f23235a.postDelayed(new RunnableC6284a(), 500L);
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return new BinderC6283a();
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        Log.v("lishang", "onCreate");
    }
}
