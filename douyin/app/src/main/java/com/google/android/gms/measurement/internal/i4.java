package com.google.android.gms.measurement.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.annotation.MainThread;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.a0;
import com.google.android.gms.common.util.VisibleForTesting;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* loaded from: classes.dex */
public class i4 extends BroadcastReceiver {
    @VisibleForTesting

    /* renamed from: d  reason: collision with root package name */
    private static final String f6510d = i4.class.getName();

    /* renamed from: a  reason: collision with root package name */
    private final l9 f6511a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f6512b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f6513c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public i4(l9 l9Var) {
        a0.a(l9Var);
        this.f6511a = l9Var;
    }

    @WorkerThread
    public final void a() {
        this.f6511a.o();
        this.f6511a.a().g();
        if (!this.f6512b) {
            this.f6511a.f().registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            this.f6513c = this.f6511a.g().w();
            this.f6511a.b().C().a("Registering connectivity change receiver. Network connected", Boolean.valueOf(this.f6513c));
            this.f6512b = true;
        }
    }

    @WorkerThread
    public final void b() {
        this.f6511a.o();
        this.f6511a.a().g();
        this.f6511a.a().g();
        if (this.f6512b) {
            this.f6511a.b().C().a("Unregistering connectivity change receiver");
            this.f6512b = false;
            this.f6513c = false;
            try {
                this.f6511a.f().unregisterReceiver(this);
            } catch (IllegalArgumentException e) {
                this.f6511a.b().u().a("Failed to unregister the network broadcast receiver", e);
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    @MainThread
    public void onReceive(Context context, Intent intent) {
        this.f6511a.o();
        String action = intent.getAction();
        this.f6511a.b().C().a("NetworkBroadcastReceiver received action", action);
        if ("android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
            boolean w = this.f6511a.g().w();
            if (this.f6513c != w) {
                this.f6513c = w;
                this.f6511a.a().a(new h4(this, w));
                return;
            }
            return;
        }
        this.f6511a.b().x().a("NetworkBroadcastReceiver received unknown action", action);
    }
}
