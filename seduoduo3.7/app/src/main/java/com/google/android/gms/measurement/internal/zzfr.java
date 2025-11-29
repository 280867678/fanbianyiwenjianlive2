package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import androidx.annotation.MainThread;
import com.google.android.gms.internal.measurement.zzd;
import com.google.android.gms.internal.measurement.zzg;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzfr implements ServiceConnection {

    /* renamed from: a */
    public final String f21483a;

    /* renamed from: b */
    public final /* synthetic */ zzfo f21484b;

    public zzfr(zzfo zzfoVar, String str) {
        this.f21484b = zzfoVar;
        this.f21483a = str;
    }

    @Override // android.content.ServiceConnection
    @MainThread
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (iBinder == null) {
            this.f21484b.f21474a.mo22086h().m22573v().m22567a("Install Referrer connection returned with null binder");
            return;
        }
        try {
            zzd a = zzg.m23814a(iBinder);
            if (a == null) {
                this.f21484b.f21474a.mo22086h().m22573v().m22567a("Install Referrer Service implementation was not found");
                return;
            }
            this.f21484b.f21474a.mo22086h().m22590A().m22567a("Install Referrer Service connected");
            this.f21484b.f21474a.mo22087g().m22446a(new zzfq(this, a, this));
        } catch (Exception e) {
            this.f21484b.f21474a.mo22086h().m22573v().m22566a("Exception occurred while calling Install Referrer API", e);
        }
    }

    @Override // android.content.ServiceConnection
    @MainThread
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f21484b.f21474a.mo22086h().m22590A().m22567a("Install Referrer Service disconnected");
    }
}
