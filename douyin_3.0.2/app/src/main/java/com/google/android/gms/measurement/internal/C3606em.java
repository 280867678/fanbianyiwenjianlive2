package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.C2793aa;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.em */
/* loaded from: classes.dex */
public final class C3606em {

    /* renamed from: a */
    private final String f20858a;

    /* renamed from: b */
    private final boolean f20859b;

    /* renamed from: c */
    private boolean f20860c;

    /* renamed from: d */
    private boolean f20861d;

    /* renamed from: e */
    private final /* synthetic */ C3604ek f20862e;

    public C3606em(C3604ek ekVar, String str, boolean z) {
        this.f20862e = ekVar;
        C2793aa.m19048a(str);
        this.f20858a = str;
        this.f20859b = z;
    }

    @WorkerThread
    /* renamed from: a */
    public final boolean m16396a() {
        SharedPreferences y;
        if (!this.f20860c) {
            this.f20860c = true;
            y = this.f20862e.m16399y();
            this.f20861d = y.getBoolean(this.f20858a, this.f20859b);
        }
        return this.f20861d;
    }

    @WorkerThread
    /* renamed from: a */
    public final void m16395a(boolean z) {
        SharedPreferences y;
        y = this.f20862e.m16399y();
        SharedPreferences.Editor edit = y.edit();
        edit.putBoolean(this.f20858a, z);
        edit.apply();
        this.f20861d = z;
    }
}
