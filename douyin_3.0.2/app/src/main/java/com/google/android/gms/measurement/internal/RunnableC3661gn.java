package com.google.android.gms.measurement.internal;

import android.text.TextUtils;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.gn */
/* loaded from: classes.dex */
public final class RunnableC3661gn implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ long f21083a;

    /* renamed from: b */
    private final /* synthetic */ C3656gi f21084b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3661gn(C3656gi giVar, long j) {
        this.f21084b = giVar;
        this.f21083a = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C3656gi giVar = this.f21084b;
        long j = this.f21083a;
        giVar.mo15665j();
        giVar.mo15667h();
        giVar.m16486w();
        giVar.mo15690D_().m16432w().m16429a("Resetting analytics data (FE)");
        C3721it u = giVar.mo15662u();
        u.mo15665j();
        u.f21260b.m16042a();
        if (giVar.mo15692B_().m15813i(giVar.mo15674c().m16468B())) {
            giVar.mo15691C_().f20835h.m16397a(j);
        }
        if (!TextUtils.isEmpty(giVar.mo15691C_().f20850w.m16394a())) {
            giVar.mo15691C_().f20850w.m16393a(null);
        }
        boolean B = giVar.f21034x.m16348B();
        if (!giVar.mo15692B_().m15823d()) {
            giVar.mo15691C_().m16406d(!B);
        }
        giVar.mo15672d().m16114D();
        giVar.f21059b = !B;
        this.f21084b.mo15672d().m16090a(new AtomicReference<>());
    }
}
