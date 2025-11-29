package com.google.firebase.iid;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.stats.C3296a;
import com.google.android.gms.common.util.p213a.ThreadFactoryC3305b;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;

/* renamed from: com.google.firebase.iid.ak */
/* loaded from: classes2.dex */
public final class ServiceConnectionC4464ak implements ServiceConnection {

    /* renamed from: a */
    private final Context f25184a;

    /* renamed from: b */
    private final Intent f25185b;

    /* renamed from: c */
    private final ScheduledExecutorService f25186c;

    /* renamed from: d */
    private final Queue<C4460ag> f25187d;

    /* renamed from: e */
    private BinderC4462ai f25188e;
    @GuardedBy("this")

    /* renamed from: f */
    private boolean f25189f;

    public ServiceConnectionC4464ak(Context context, String str) {
        this(context, str, new ScheduledThreadPoolExecutor(0, new ThreadFactoryC3305b("Firebase-FirebaseInstanceIdServiceConnection")));
    }

    @VisibleForTesting
    private ServiceConnectionC4464ak(Context context, String str, ScheduledExecutorService scheduledExecutorService) {
        this.f25187d = new ArrayDeque();
        this.f25189f = false;
        this.f25184a = context.getApplicationContext();
        this.f25185b = new Intent(str).setPackage(this.f25184a.getPackageName());
        this.f25186c = scheduledExecutorService;
    }

    /* renamed from: a */
    public final synchronized void m16585a(Intent intent, BroadcastReceiver.PendingResult pendingResult) {
        if (Log.isLoggable("EnhancedIntentService", 3)) {
            Log.d("EnhancedIntentService", "new intent queued in the bind-strategy delivery");
        }
        this.f25187d.add(new C4460ag(intent, pendingResult, this.f25186c));
        m16586a();
    }

    /* renamed from: a */
    private final synchronized void m16586a() {
        if (Log.isLoggable("EnhancedIntentService", 3)) {
            Log.d("EnhancedIntentService", "flush queue called");
        }
        while (!this.f25187d.isEmpty()) {
            if (Log.isLoggable("EnhancedIntentService", 3)) {
                Log.d("EnhancedIntentService", "found intent to be delivered");
            }
            if (this.f25188e == null || !this.f25188e.isBinderAlive()) {
                if (Log.isLoggable("EnhancedIntentService", 3)) {
                    boolean z = !this.f25189f;
                    StringBuilder sb = new StringBuilder(39);
                    sb.append("binder is dead. start connection? ");
                    sb.append(z);
                    Log.d("EnhancedIntentService", sb.toString());
                }
                if (!this.f25189f) {
                    this.f25189f = true;
                    try {
                    } catch (SecurityException e) {
                        Log.e("EnhancedIntentService", "Exception while binding the service", e);
                    }
                    if (!C3296a.m21121a().m21120a(this.f25184a, this.f25185b, this, 65)) {
                        Log.e("EnhancedIntentService", "binding to the service failed");
                        this.f25189f = false;
                        m16584b();
                    } else {
                        return;
                    }
                }
                return;
            }
            if (Log.isLoggable("EnhancedIntentService", 3)) {
                Log.d("EnhancedIntentService", "binder is alive, sending the intent.");
            }
            this.f25188e.m16592a(this.f25187d.poll());
        }
    }

    @GuardedBy("this")
    /* renamed from: b */
    private final void m16584b() {
        while (!this.f25187d.isEmpty()) {
            this.f25187d.poll().m16593a();
        }
    }

    @Override // android.content.ServiceConnection
    public final synchronized void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (Log.isLoggable("EnhancedIntentService", 3)) {
            String valueOf = String.valueOf(componentName);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 20);
            sb.append("onServiceConnected: ");
            sb.append(valueOf);
            Log.d("EnhancedIntentService", sb.toString());
        }
        this.f25189f = false;
        if (!(iBinder instanceof BinderC4462ai)) {
            String valueOf2 = String.valueOf(iBinder);
            StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 28);
            sb2.append("Invalid service connection: ");
            sb2.append(valueOf2);
            Log.e("EnhancedIntentService", sb2.toString());
            m16584b();
            return;
        }
        this.f25188e = (BinderC4462ai) iBinder;
        m16586a();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("EnhancedIntentService", 3)) {
            String valueOf = String.valueOf(componentName);
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 23);
            sb.append("onServiceDisconnected: ");
            sb.append(valueOf);
            Log.d("EnhancedIntentService", sb.toString());
        }
        m16586a();
    }
}
