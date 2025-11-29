package com.google.firebase.iid;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import androidx.legacy.content.WakefulBroadcastReceiver;
import c.c.a.a.d.c.a;
import c.c.a.a.d.c.b;
import c.c.a.a.d.c.f;
import java.util.concurrent.ExecutorService;

/* loaded from: classes.dex */
public abstract class zzc extends Service {
    @VisibleForTesting
    final ExecutorService o0;
    private Binder p0;
    private final Object q0;
    private int r0;
    private int s0;

    public zzc() {
        b a2 = a.a();
        String valueOf = String.valueOf(zzc.class.getSimpleName());
        this.o0 = a2.a(new com.google.android.gms.common.util.d0.b(valueOf.length() != 0 ? "Firebase-".concat(valueOf) : new String("Firebase-")), f.f2715b);
        this.q0 = new Object();
        this.s0 = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d(Intent intent) {
        if (intent != null) {
            WakefulBroadcastReceiver.a(intent);
        }
        synchronized (this.q0) {
            this.s0--;
            if (this.s0 == 0) {
                stopSelfResult(this.r0);
            }
        }
    }

    protected Intent a(Intent intent) {
        return intent;
    }

    public boolean b(Intent intent) {
        return false;
    }

    public abstract void c(Intent intent);

    @Override // android.app.Service
    public final synchronized IBinder onBind(Intent intent) {
        if (Log.isLoggable("EnhancedIntentService", 3)) {
            Log.d("EnhancedIntentService", "Service received bind request");
        }
        if (this.p0 == null) {
            this.p0 = new j0(this);
        }
        return this.p0;
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        synchronized (this.q0) {
            this.r0 = i2;
            this.s0++;
        }
        Intent a2 = a(intent);
        if (a2 == null) {
            d(intent);
            return 2;
        } else if (b(a2)) {
            d(intent);
            return 2;
        } else {
            this.o0.execute(new e0(this, a2, intent));
            return 3;
        }
    }
}
