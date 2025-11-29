package com.google.android.gms.measurement.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.annotation.MainThread;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.C3156aa;
import com.google.android.gms.common.util.VisibleForTesting;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.ei */
/* loaded from: classes.dex */
public class C3965ei extends BroadcastReceiver {
    @VisibleForTesting

    /* renamed from: a */
    private static final String f22848a = "com.google.android.gms.measurement.internal.ei";

    /* renamed from: b */
    private final C4103jl f22849b;

    /* renamed from: c */
    private boolean f22850c;

    /* renamed from: d */
    private boolean f22851d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3965ei(C4103jl jlVar) {
        C3156aa.m21635a(jlVar);
        this.f22849b = jlVar;
    }

    @Override // android.content.BroadcastReceiver
    @MainThread
    public void onReceive(Context context, Intent intent) {
        this.f22849b.m18556k();
        String action = intent.getAction();
        this.f22849b.mo18276C_().m19016x().m19013a("NetworkBroadcastReceiver received action", action);
        if ("android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
            boolean b = this.f22849b.m18564d().m19007b();
            if (this.f22851d != b) {
                this.f22851d = b;
                this.f22849b.mo18275D_().m18946a(new RunnableC3964eh(this, b));
                return;
            }
            return;
        }
        this.f22849b.mo18276C_().m19021e().m19013a("NetworkBroadcastReceiver received unknown action", action);
    }

    @WorkerThread
    /* renamed from: a */
    public final void m19005a() {
        this.f22849b.m18556k();
        this.f22849b.mo18275D_().mo18251j();
        if (!this.f22850c) {
            this.f22849b.mo18272G_().registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            this.f22851d = this.f22849b.m18564d().m19007b();
            this.f22849b.mo18276C_().m19016x().m19013a("Registering connectivity change receiver. Network connected", Boolean.valueOf(this.f22851d));
            this.f22850c = true;
        }
    }

    @WorkerThread
    /* renamed from: b */
    public final void m19003b() {
        this.f22849b.m18556k();
        this.f22849b.mo18275D_().mo18251j();
        this.f22849b.mo18275D_().mo18251j();
        if (this.f22850c) {
            this.f22849b.mo18276C_().m19016x().m19014a("Unregistering connectivity change receiver");
            this.f22850c = false;
            this.f22851d = false;
            try {
                this.f22849b.mo18272G_().unregisterReceiver(this);
            } catch (IllegalArgumentException e) {
                this.f22849b.mo18276C_().m19035I_().m19013a("Failed to unregister the network broadcast receiver", e);
            }
        }
    }
}
