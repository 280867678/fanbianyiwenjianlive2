package com.google.firebase.iid;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import androidx.legacy.content.WakefulBroadcastReceiver;
import com.google.android.gms.common.util.p213a.ThreadFactoryC3305b;
import com.google.android.gms.internal.p218c.AbstractC3417b;
import com.google.android.gms.internal.p218c.C3416a;
import com.google.android.gms.internal.p218c.C3421f;
import java.util.concurrent.ExecutorService;

/* loaded from: classes2.dex */
public abstract class zzc extends Service {
    @VisibleForTesting

    /* renamed from: a */
    final ExecutorService f25270a;

    /* renamed from: b */
    private Binder f25271b;

    /* renamed from: c */
    private final Object f25272c;

    /* renamed from: d */
    private int f25273d;

    /* renamed from: e */
    private int f25274e;

    public zzc() {
        AbstractC3417b a = C3416a.m20821a();
        String valueOf = String.valueOf(getClass().getSimpleName());
        this.f25270a = a.mo20819a(new ThreadFactoryC3305b(valueOf.length() != 0 ? "Firebase-".concat(valueOf) : new String("Firebase-")), C3421f.f21926a);
        this.f25272c = new Object();
        this.f25274e = 0;
    }

    /* renamed from: a */
    protected Intent m16479a(Intent intent) {
        return intent;
    }

    /* renamed from: b */
    public boolean m16477b(Intent intent) {
        return false;
    }

    /* renamed from: c */
    public abstract void m16476c(Intent intent);

    @Override // android.app.Service
    public final synchronized IBinder onBind(Intent intent) {
        if (Log.isLoggable("EnhancedIntentService", 3)) {
            Log.d("EnhancedIntentService", "Service received bind request");
        }
        if (this.f25271b == null) {
            this.f25271b = new BinderC4462ai(this);
        }
        return this.f25271b;
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        synchronized (this.f25272c) {
            this.f25273d = i2;
            this.f25274e++;
        }
        Intent a = m16479a(intent);
        if (a == null) {
            m16475d(intent);
            return 2;
        } else if (m16477b(a)) {
            m16475d(intent);
            return 2;
        } else {
            this.f25270a.execute(new RunnableC4457ad(this, a, intent));
            return 3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public final void m16475d(Intent intent) {
        if (intent != null) {
            WakefulBroadcastReceiver.m37202a(intent);
        }
        synchronized (this.f25272c) {
            this.f25274e--;
            if (this.f25274e == 0) {
                stopSelfResult(this.f25273d);
            }
        }
    }
}
