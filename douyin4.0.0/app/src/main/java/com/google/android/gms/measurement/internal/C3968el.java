package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.C3156aa;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.el */
/* loaded from: classes.dex */
public final class C3968el {

    /* renamed from: a */
    private final String f22879a;

    /* renamed from: b */
    private final long f22880b;

    /* renamed from: c */
    private boolean f22881c;

    /* renamed from: d */
    private long f22882d;

    /* renamed from: e */
    private final /* synthetic */ C3967ek f22883e;

    public C3968el(C3967ek ekVar, String str, long j) {
        this.f22883e = ekVar;
        C3156aa.m21633a(str);
        this.f22879a = str;
        this.f22880b = j;
    }

    @WorkerThread
    /* renamed from: a */
    public final long m18983a() {
        SharedPreferences y;
        if (!this.f22881c) {
            this.f22881c = true;
            y = this.f22883e.m18984y();
            this.f22882d = y.getLong(this.f22879a, this.f22880b);
        }
        return this.f22882d;
    }

    @WorkerThread
    /* renamed from: a */
    public final void m18982a(long j) {
        SharedPreferences y;
        y = this.f22883e.m18984y();
        SharedPreferences.Editor edit = y.edit();
        edit.putLong(this.f22879a, j);
        edit.apply();
        this.f22882d = j;
    }
}
