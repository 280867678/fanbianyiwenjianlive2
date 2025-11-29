package com.google.android.gms.measurement.internal;

import android.os.Handler;
import androidx.annotation.WorkerThread;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzkc {

    /* renamed from: a */
    public zzkf f21881a;

    /* renamed from: b */
    public final /* synthetic */ zzkb f21882b;

    public zzkc(zzkb zzkbVar) {
        this.f21882b = zzkbVar;
    }

    @WorkerThread
    /* renamed from: a */
    public final void m22166a() {
        Handler handler;
        this.f21882b.mo22342c();
        if (this.f21882b.m22337l().m21929a(zzat.f21192ma) && this.f21881a != null) {
            handler = this.f21882b.f21877c;
            handler.removeCallbacks(this.f21881a);
        }
        if (this.f21882b.m22337l().m21929a(zzat.f21216ya)) {
            this.f21882b.m22338k().f21451x.m22465a(false);
        }
    }

    @WorkerThread
    /* renamed from: a */
    public final void m22165a(long j) {
        Handler handler;
        if (this.f21882b.m22337l().m21929a(zzat.f21192ma)) {
            this.f21881a = new zzkf(this, this.f21882b.mo22132a().mo24756b(), j);
            handler = this.f21882b.f21877c;
            handler.postDelayed(this.f21881a, 2000L);
        }
    }
}
