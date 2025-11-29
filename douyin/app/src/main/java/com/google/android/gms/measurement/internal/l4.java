package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.a0;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class l4 {

    /* renamed from: a  reason: collision with root package name */
    private final String f6547a;

    /* renamed from: b  reason: collision with root package name */
    private final long f6548b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f6549c;

    /* renamed from: d  reason: collision with root package name */
    private long f6550d;
    private final /* synthetic */ k4 e;

    public l4(k4 k4Var, String str, long j) {
        this.e = k4Var;
        a0.b(str);
        this.f6547a = str;
        this.f6548b = j;
    }

    @WorkerThread
    public final long a() {
        SharedPreferences C;
        if (!this.f6549c) {
            this.f6549c = true;
            C = this.e.C();
            this.f6550d = C.getLong(this.f6547a, this.f6548b);
        }
        return this.f6550d;
    }

    @WorkerThread
    public final void a(long j) {
        SharedPreferences C;
        C = this.e.C();
        SharedPreferences.Editor edit = C.edit();
        edit.putLong(this.f6547a, j);
        edit.apply();
        this.f6550d = j;
    }
}
