package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.C3156aa;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.em */
/* loaded from: classes.dex */
public final class C3969em {

    /* renamed from: a */
    private final String f22884a;

    /* renamed from: b */
    private final boolean f22885b;

    /* renamed from: c */
    private boolean f22886c;

    /* renamed from: d */
    private boolean f22887d;

    /* renamed from: e */
    private final /* synthetic */ C3967ek f22888e;

    public C3969em(C3967ek ekVar, String str, boolean z) {
        this.f22888e = ekVar;
        C3156aa.m21633a(str);
        this.f22884a = str;
        this.f22885b = z;
    }

    @WorkerThread
    /* renamed from: a */
    public final boolean m18981a() {
        SharedPreferences y;
        if (!this.f22886c) {
            this.f22886c = true;
            y = this.f22888e.m18984y();
            this.f22887d = y.getBoolean(this.f22884a, this.f22885b);
        }
        return this.f22887d;
    }

    @WorkerThread
    /* renamed from: a */
    public final void m18980a(boolean z) {
        SharedPreferences y;
        y = this.f22888e.m18984y();
        SharedPreferences.Editor edit = y.edit();
        edit.putBoolean(this.f22884a, z);
        edit.apply();
        this.f22887d = z;
    }
}
