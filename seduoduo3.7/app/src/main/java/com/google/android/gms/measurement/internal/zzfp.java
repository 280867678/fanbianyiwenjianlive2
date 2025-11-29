package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.Preconditions;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzfp {

    /* renamed from: a */
    public final String f21475a;

    /* renamed from: b */
    public final String f21476b = null;

    /* renamed from: c */
    public boolean f21477c;

    /* renamed from: d */
    public String f21478d;

    /* renamed from: e */
    public final /* synthetic */ zzfj f21479e;

    public zzfp(zzfj zzfjVar, String str, String str2) {
        this.f21479e = zzfjVar;
        Preconditions.m24851b(str);
        this.f21475a = str;
    }

    @WorkerThread
    /* renamed from: a */
    public final String m22455a() {
        if (!this.f21477c) {
            this.f21477c = true;
            this.f21478d = this.f21479e.m22477s().getString(this.f21475a, null);
        }
        return this.f21478d;
    }

    @WorkerThread
    /* renamed from: a */
    public final void m22454a(String str) {
        SharedPreferences.Editor edit = this.f21479e.m22477s().edit();
        edit.putString(this.f21475a, str);
        edit.apply();
        this.f21478d = str;
    }
}
