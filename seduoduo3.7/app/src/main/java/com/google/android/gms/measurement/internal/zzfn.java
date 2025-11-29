package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.Preconditions;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzfn {

    /* renamed from: a */
    public final String f21469a;

    /* renamed from: b */
    public final long f21470b;

    /* renamed from: c */
    public boolean f21471c;

    /* renamed from: d */
    public long f21472d;

    /* renamed from: e */
    public final /* synthetic */ zzfj f21473e;

    public zzfn(zzfj zzfjVar, String str, long j) {
        this.f21473e = zzfjVar;
        Preconditions.m24851b(str);
        this.f21469a = str;
        this.f21470b = j;
    }

    @WorkerThread
    /* renamed from: a */
    public final long m22460a() {
        if (!this.f21471c) {
            this.f21471c = true;
            this.f21472d = this.f21473e.m22477s().getLong(this.f21469a, this.f21470b);
        }
        return this.f21472d;
    }

    @WorkerThread
    /* renamed from: a */
    public final void m22459a(long j) {
        SharedPreferences.Editor edit = this.f21473e.m22477s().edit();
        edit.putLong(this.f21469a, j);
        edit.apply();
        this.f21472d = j;
    }
}
