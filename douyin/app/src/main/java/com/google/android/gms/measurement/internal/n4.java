package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.a0;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class n4 {

    /* renamed from: a  reason: collision with root package name */
    private final String f6576a;

    /* renamed from: b  reason: collision with root package name */
    private final String f6577b = null;

    /* renamed from: c  reason: collision with root package name */
    private boolean f6578c;

    /* renamed from: d  reason: collision with root package name */
    private String f6579d;
    private final /* synthetic */ k4 e;

    public n4(k4 k4Var, String str, String str2) {
        this.e = k4Var;
        a0.b(str);
        this.f6576a = str;
    }

    @WorkerThread
    public final String a() {
        SharedPreferences C;
        if (!this.f6578c) {
            this.f6578c = true;
            C = this.e.C();
            this.f6579d = C.getString(this.f6576a, null);
        }
        return this.f6579d;
    }

    @WorkerThread
    public final void a(String str) {
        SharedPreferences C;
        if (!s9.d(str, this.f6579d)) {
            C = this.e.C();
            SharedPreferences.Editor edit = C.edit();
            edit.putString(this.f6576a, str);
            edit.apply();
            this.f6579d = str;
        }
    }
}
