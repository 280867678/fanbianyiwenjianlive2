package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.C3156aa;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.en */
/* loaded from: classes.dex */
public final class C3970en {

    /* renamed from: a */
    private final String f22889a;

    /* renamed from: b */
    private final String f22890b = null;

    /* renamed from: c */
    private boolean f22891c;

    /* renamed from: d */
    private String f22892d;

    /* renamed from: e */
    private final /* synthetic */ C3967ek f22893e;

    public C3970en(C3967ek ekVar, String str, String str2) {
        this.f22893e = ekVar;
        C3156aa.m21633a(str);
        this.f22889a = str;
    }

    @WorkerThread
    /* renamed from: a */
    public final String m18979a() {
        SharedPreferences y;
        if (!this.f22891c) {
            this.f22891c = true;
            y = this.f22893e.m18984y();
            this.f22892d = y.getString(this.f22889a, null);
        }
        return this.f22892d;
    }

    @WorkerThread
    /* renamed from: a */
    public final void m18978a(String str) {
        SharedPreferences y;
        if (!C4111js.m18456d(str, this.f22892d)) {
            y = this.f22893e.m18984y();
            SharedPreferences.Editor edit = y.edit();
            edit.putString(this.f22889a, str);
            edit.apply();
            this.f22892d = str;
        }
    }
}
