package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.C2793aa;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.en */
/* loaded from: classes.dex */
public final class C3607en {

    /* renamed from: a */
    private final String f20863a;

    /* renamed from: b */
    private final String f20864b = null;

    /* renamed from: c */
    private boolean f20865c;

    /* renamed from: d */
    private String f20866d;

    /* renamed from: e */
    private final /* synthetic */ C3604ek f20867e;

    public C3607en(C3604ek ekVar, String str, String str2) {
        this.f20867e = ekVar;
        C2793aa.m19048a(str);
        this.f20863a = str;
    }

    @WorkerThread
    /* renamed from: a */
    public final String m16394a() {
        SharedPreferences y;
        if (!this.f20865c) {
            this.f20865c = true;
            y = this.f20867e.m16399y();
            this.f20866d = y.getString(this.f20863a, null);
        }
        return this.f20866d;
    }

    @WorkerThread
    /* renamed from: a */
    public final void m16393a(String str) {
        SharedPreferences y;
        if (!C3748js.m15871d(str, this.f20866d)) {
            y = this.f20867e.m16399y();
            SharedPreferences.Editor edit = y.edit();
            edit.putString(this.f20863a, str);
            edit.apply();
            this.f20866d = str;
        }
    }
}
