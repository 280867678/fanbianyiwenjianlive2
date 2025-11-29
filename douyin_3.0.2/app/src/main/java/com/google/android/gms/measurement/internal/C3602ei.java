package com.google.android.gms.measurement.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.annotation.MainThread;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.C2793aa;
import com.google.android.gms.common.util.VisibleForTesting;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.ei */
/* loaded from: classes.dex */
public class C3602ei extends BroadcastReceiver {
    @VisibleForTesting

    /* renamed from: a */
    private static final String f20822a = "com.google.android.gms.measurement.internal.ei";

    /* renamed from: b */
    private final C3740jl f20823b;

    /* renamed from: c */
    private boolean f20824c;

    /* renamed from: d */
    private boolean f20825d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3602ei(C3740jl jlVar) {
        C2793aa.m19050a(jlVar);
        this.f20823b = jlVar;
    }

    @Override // android.content.BroadcastReceiver
    @MainThread
    public void onReceive(Context context, Intent intent) {
        this.f20823b.m15971k();
        String action = intent.getAction();
        this.f20823b.mo15690D_().m16431x().m16428a("NetworkBroadcastReceiver received action", action);
        if ("android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
            boolean b = this.f20823b.m15979d().m16422b();
            if (this.f20825d != b) {
                this.f20825d = b;
                this.f20823b.mo15689E_().m16361a(new RunnableC3601eh(this, b));
                return;
            }
            return;
        }
        this.f20823b.mo15690D_().m16436e().m16428a("NetworkBroadcastReceiver received unknown action", action);
    }

    @WorkerThread
    /* renamed from: a */
    public final void m16420a() {
        this.f20823b.m15971k();
        this.f20823b.mo15689E_().mo15665j();
        if (!this.f20824c) {
            this.f20823b.mo15686H_().registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            this.f20825d = this.f20823b.m15979d().m16422b();
            this.f20823b.mo15690D_().m16431x().m16428a("Registering connectivity change receiver. Network connected", Boolean.valueOf(this.f20825d));
            this.f20824c = true;
        }
    }

    @WorkerThread
    /* renamed from: b */
    public final void m16418b() {
        this.f20823b.m15971k();
        this.f20823b.mo15689E_().mo15665j();
        this.f20823b.mo15689E_().mo15665j();
        if (this.f20824c) {
            this.f20823b.mo15690D_().m16431x().m16429a("Unregistering connectivity change receiver");
            this.f20824c = false;
            this.f20825d = false;
            try {
                this.f20823b.mo15686H_().unregisterReceiver(this);
            } catch (IllegalArgumentException e) {
                this.f20823b.mo15690D_().m16450J_().m16428a("Failed to unregister the network broadcast receiver", e);
            }
        }
    }
}
