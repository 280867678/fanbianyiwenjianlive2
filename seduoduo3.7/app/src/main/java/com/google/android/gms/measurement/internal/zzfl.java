package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.Preconditions;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzfl {

    /* renamed from: a */
    public final String f21459a;

    /* renamed from: b */
    public final boolean f21460b;

    /* renamed from: c */
    public boolean f21461c;

    /* renamed from: d */
    public boolean f21462d;

    /* renamed from: e */
    public final /* synthetic */ zzfj f21463e;

    public zzfl(zzfj zzfjVar, String str, boolean z) {
        this.f21463e = zzfjVar;
        Preconditions.m24851b(str);
        this.f21459a = str;
        this.f21460b = z;
    }

    @WorkerThread
    /* renamed from: a */
    public final boolean m22466a() {
        if (!this.f21461c) {
            this.f21461c = true;
            this.f21462d = this.f21463e.m22477s().getBoolean(this.f21459a, this.f21460b);
        }
        return this.f21462d;
    }

    @WorkerThread
    /* renamed from: a */
    public final void m22465a(boolean z) {
        SharedPreferences.Editor edit = this.f21463e.m22477s().edit();
        edit.putBoolean(this.f21459a, z);
        edit.apply();
        this.f21462d = z;
    }
}
