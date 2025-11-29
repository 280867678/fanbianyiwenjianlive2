package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.C2793aa;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.el */
/* loaded from: classes.dex */
public final class C3605el {

    /* renamed from: a */
    private final String f20853a;

    /* renamed from: b */
    private final long f20854b;

    /* renamed from: c */
    private boolean f20855c;

    /* renamed from: d */
    private long f20856d;

    /* renamed from: e */
    private final /* synthetic */ C3604ek f20857e;

    public C3605el(C3604ek ekVar, String str, long j) {
        this.f20857e = ekVar;
        C2793aa.m19048a(str);
        this.f20853a = str;
        this.f20854b = j;
    }

    @WorkerThread
    /* renamed from: a */
    public final long m16398a() {
        SharedPreferences y;
        if (!this.f20855c) {
            this.f20855c = true;
            y = this.f20857e.m16399y();
            this.f20856d = y.getLong(this.f20853a, this.f20854b);
        }
        return this.f20856d;
    }

    @WorkerThread
    /* renamed from: a */
    public final void m16397a(long j) {
        SharedPreferences y;
        y = this.f20857e.m16399y();
        SharedPreferences.Editor edit = y.edit();
        edit.putLong(this.f20853a, j);
        edit.apply();
        this.f20856d = j;
    }
}
