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
import com.google.android.gms.common.stats.C2933a;
import com.google.android.gms.common.util.p193a.ThreadFactoryC2942b;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;

/* renamed from: com.google.firebase.iid.ak */
/* loaded from: classes.dex */
public final class ServiceConnectionC4101ak implements ServiceConnection {

    /* renamed from: a */
    private final Context f23158a;

    /* renamed from: b */
    private final Intent f23159b;

    /* renamed from: c */
    private final ScheduledExecutorService f23160c;

    /* renamed from: d */
    private final Queue<C4097ag> f23161d;

    /* renamed from: e */
    private BinderC4099ai f23162e;
    @GuardedBy("this")

    /* renamed from: f */
    private boolean f23163f;

    public ServiceConnectionC4101ak(Context context, String str) {
        this(context, str, new ScheduledThreadPoolExecutor(0, new ThreadFactoryC2942b("Firebase-FirebaseInstanceIdServiceConnection")));
    }

    @VisibleForTesting
    private ServiceConnectionC4101ak(Context context, String str, ScheduledExecutorService scheduledExecutorService) {
        this.f23161d = new ArrayDeque();
        this.f23163f = false;
        this.f23158a = context.getApplicationContext();
        this.f23159b = new Intent(str).setPackage(this.f23158a.getPackageName());
        this.f23160c = scheduledExecutorService;
    }

    /* renamed from: a */
    public final synchronized void m14000a(Intent intent, BroadcastReceiver.PendingResult pendingResult) {
        if (Log.isLoggable("EnhancedIntentService", 3)) {
            Log.d("EnhancedIntentService", "new intent queued in the bind-strategy delivery");
        }
        this.f23161d.add(new C4097ag(intent, pendingResult, this.f23160c));
        m14001a();
    }

    /* renamed from: a */
    private final synchronized void m14001a() {
        if (Log.isLoggable("EnhancedIntentService", 3)) {
            Log.d("EnhancedIntentService", "flush queue called");
        }
        while (!this.f23161d.isEmpty()) {
            if (Log.isLoggable("EnhancedIntentService", 3)) {
                Log.d("EnhancedIntentService", "found intent to be delivered");
            }
            if (this.f23162e == null || !this.f23162e.isBinderAlive()) {
                if (Log.isLoggable("EnhancedIntentService", 3)) {
                    boolean z = !this.f23163f;
                    StringBuilder sb = new StringBuilder(39);
                    sb.append("binder is dead. start connection? ");
                    sb.append(z);
                    Log.d("EnhancedIntentService", sb.toString());
                }
                if (!this.f23163f) {
                    this.f23163f = true;
                    try {
                    } catch (SecurityException e) {
                        Log.e("EnhancedIntentService", "Exception while binding the service", e);
                    }
                    if (!C2933a.m18536a().m18535a(this.f23158a, this.f23159b, this, 65)) {
                        Log.e("EnhancedIntentService", "binding to the service failed");
                        this.f23163f = false;
                        m13999b();
                    } else {
                        return;
                    }
                }
                return;
            }
            if (Log.isLoggable("EnhancedIntentService", 3)) {
                Log.d("EnhancedIntentService", "binder is alive, sending the intent.");
            }
            this.f23162e.m14007a(this.f23161d.poll());
        }
    }

    @GuardedBy("this")
    /* renamed from: b */
    private final void m13999b() {
        while (!this.f23161d.isEmpty()) {
            this.f23161d.poll().m14008a();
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
        this.f23163f = false;
        if (!(iBinder instanceof BinderC4099ai)) {
            String valueOf2 = String.valueOf(iBinder);
            StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 28);
            sb2.append("Invalid service connection: ");
            sb2.append(valueOf2);
            Log.e("EnhancedIntentService", sb2.toString());
            m13999b();
            return;
        }
        this.f23162e = (BinderC4099ai) iBinder;
        m14001a();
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
        m14001a();
    }
}
