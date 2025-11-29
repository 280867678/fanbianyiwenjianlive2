package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.a0;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class m4 {

    /* renamed from: a  reason: collision with root package name */
    private final String f6566a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f6567b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f6568c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f6569d;
    private final /* synthetic */ k4 e;

    public m4(k4 k4Var, String str, boolean z) {
        this.e = k4Var;
        a0.b(str);
        this.f6566a = str;
        this.f6567b = z;
    }

    @WorkerThread
    public final boolean a() {
        SharedPreferences C;
        if (!this.f6568c) {
            this.f6568c = true;
            C = this.e.C();
            this.f6569d = C.getBoolean(this.f6566a, this.f6567b);
        }
        return this.f6569d;
    }

    @WorkerThread
    public final void a(boolean z) {
        SharedPreferences C;
        C = this.e.C();
        SharedPreferences.Editor edit = C.edit();
        edit.putBoolean(this.f6566a, z);
        edit.apply();
        this.f6569d = z;
    }
}
