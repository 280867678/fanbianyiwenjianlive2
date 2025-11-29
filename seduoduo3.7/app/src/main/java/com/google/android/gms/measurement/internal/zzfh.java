package com.google.android.gms.measurement.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.annotation.MainThread;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.Preconditions;

/* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
/* loaded from: classes.dex */
public class zzfh extends BroadcastReceiver {

    /* renamed from: a */
    public final zzkp f21423a;

    /* renamed from: b */
    public boolean f21424b;

    /* renamed from: c */
    public boolean f21425c;

    public zzfh(zzkp zzkpVar) {
        Preconditions.m24858a(zzkpVar);
        this.f21423a = zzkpVar;
    }

    @WorkerThread
    /* renamed from: a */
    public final void m22492a() {
        this.f21423a.m22073u();
        this.f21423a.mo22087g().mo22342c();
        if (!this.f21424b) {
            this.f21423a.mo22088f().registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            this.f21425c = this.f21423a.m22081m().m22495v();
            this.f21423a.mo22086h().m22590A().m22566a("Registering connectivity change receiver. Network connected", Boolean.valueOf(this.f21425c));
            this.f21424b = true;
        }
    }

    @WorkerThread
    /* renamed from: b */
    public final void m22490b() {
        this.f21423a.m22073u();
        this.f21423a.mo22087g().mo22342c();
        this.f21423a.mo22087g().mo22342c();
        if (this.f21424b) {
            this.f21423a.mo22086h().m22590A().m22567a("Unregistering connectivity change receiver");
            this.f21424b = false;
            this.f21425c = false;
            try {
                this.f21423a.mo22088f().unregisterReceiver(this);
            } catch (IllegalArgumentException e) {
                this.f21423a.mo22086h().m22576s().m22566a("Failed to unregister the network broadcast receiver", e);
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    @MainThread
    public void onReceive(Context context, Intent intent) {
        this.f21423a.m22073u();
        String action = intent.getAction();
        this.f21423a.mo22086h().m22590A().m22566a("NetworkBroadcastReceiver received action", action);
        if ("android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
            boolean v = this.f21423a.m22081m().m22495v();
            if (this.f21425c != v) {
                this.f21425c = v;
                this.f21423a.mo22087g().m22446a(new zzfg(this, v));
                return;
            }
            return;
        }
        this.f21423a.mo22086h().m22573v().m22566a("NetworkBroadcastReceiver received unknown action", action);
    }
}
