package com.google.android.gms.measurement.internal;

import android.text.TextUtils;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.gn */
/* loaded from: classes.dex */
public final class RunnableC4024gn implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ long f23109a;

    /* renamed from: b */
    private final /* synthetic */ C4019gi f23110b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4024gn(C4019gi giVar, long j) {
        this.f23110b = giVar;
        this.f23109a = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C4019gi giVar = this.f23110b;
        long j = this.f23109a;
        giVar.mo18251j();
        giVar.mo18253h();
        giVar.m19071w();
        giVar.mo18276C_().m19017w().m19014a("Resetting analytics data (FE)");
        C4084it u = giVar.mo18248u();
        u.mo18251j();
        u.f23286b.m18627a();
        if (giVar.mo18278A_().m18398i(giVar.mo18260c().m19053B())) {
            giVar.mo18277B_().f22861h.m18982a(j);
        }
        if (!TextUtils.isEmpty(giVar.mo18277B_().f22876w.m18979a())) {
            giVar.mo18277B_().f22876w.m18978a(null);
        }
        boolean B = giVar.f23060x.m18933B();
        if (!giVar.mo18278A_().m18408d()) {
            giVar.mo18277B_().m18991d(!B);
        }
        giVar.mo18258d().m18699D();
        giVar.f23085b = !B;
        this.f23110b.mo18258d().m18675a(new AtomicReference<>());
    }
}
