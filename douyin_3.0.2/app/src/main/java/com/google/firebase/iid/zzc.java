package com.google.firebase.iid;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import androidx.legacy.content.WakefulBroadcastReceiver;
import com.google.android.gms.common.util.p193a.ThreadFactoryC2942b;
import com.google.android.gms.internal.p198c.AbstractC3054b;
import com.google.android.gms.internal.p198c.C3053a;
import com.google.android.gms.internal.p198c.C3058f;
import java.util.concurrent.ExecutorService;

/* loaded from: classes.dex */
public abstract class zzc extends Service {
    @VisibleForTesting

    /* renamed from: a */
    final ExecutorService f23244a;

    /* renamed from: b */
    private Binder f23245b;

    /* renamed from: c */
    private final Object f23246c;

    /* renamed from: d */
    private int f23247d;

    /* renamed from: e */
    private int f23248e;

    public zzc() {
        AbstractC3054b a = C3053a.m18236a();
        String valueOf = String.valueOf(getClass().getSimpleName());
        this.f23244a = a.mo18234a(new ThreadFactoryC2942b(valueOf.length() != 0 ? "Firebase-".concat(valueOf) : new String("Firebase-")), C3058f.f19900a);
        this.f23246c = new Object();
        this.f23248e = 0;
    }

    /* renamed from: a */
    protected Intent m13894a(Intent intent) {
        return intent;
    }

    /* renamed from: b */
    public boolean m13892b(Intent intent) {
        return false;
    }

    /* renamed from: c */
    public abstract void m13891c(Intent intent);

    @Override // android.app.Service
    public final synchronized IBinder onBind(Intent intent) {
        if (Log.isLoggable("EnhancedIntentService", 3)) {
            Log.d("EnhancedIntentService", "Service received bind request");
        }
        if (this.f23245b == null) {
            this.f23245b = new BinderC4099ai(this);
        }
        return this.f23245b;
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        synchronized (this.f23246c) {
            this.f23247d = i2;
            this.f23248e++;
        }
        Intent a = m13894a(intent);
        if (a == null) {
            m13890d(intent);
            return 2;
        } else if (m13892b(a)) {
            m13890d(intent);
            return 2;
        } else {
            this.f23244a.execute(new RunnableC4094ad(this, a, intent));
            return 3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public final void m13890d(Intent intent) {
        if (intent != null) {
            WakefulBroadcastReceiver.m33521a(intent);
        }
        synchronized (this.f23246c) {
            this.f23248e--;
            if (this.f23248e == 0) {
                stopSelfResult(this.f23247d);
            }
        }
    }
}
