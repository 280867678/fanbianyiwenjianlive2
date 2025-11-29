package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.C3418mi;
import com.google.android.gms.measurement.internal.AbstractC3654gg;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.x */
/* loaded from: classes.dex */
public final class C3435x extends C3418mi.AbstractRunnableC3419a {

    /* renamed from: c */
    private final /* synthetic */ AbstractC3654gg f20519c;

    /* renamed from: d */
    private final /* synthetic */ C3418mi f20520d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3435x(C3418mi miVar, AbstractC3654gg ggVar) {
        super(miVar);
        this.f20520d = miVar;
        this.f20519c = ggVar;
    }

    /* JADX WARN: Incorrect condition in loop: B:4:0x000b */
    @Override // com.google.android.gms.internal.measurement.C3418mi.AbstractRunnableC3419a
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final void mo17244a() throws android.os.RemoteException {
        /*
            r4 = this;
            r0 = 0
        L_0x0001:
            com.google.android.gms.internal.measurement.mi r1 = r4.f20520d
            java.util.List r1 = com.google.android.gms.internal.measurement.C3418mi.m17261d(r1)
            int r1 = r1.size()
            if (r0 >= r1) goto L_0x0032
            com.google.android.gms.measurement.internal.gg r1 = r4.f20519c
            com.google.android.gms.internal.measurement.mi r2 = r4.f20520d
            java.util.List r2 = com.google.android.gms.internal.measurement.C3418mi.m17261d(r2)
            java.lang.Object r2 = r2.get(r0)
            android.util.Pair r2 = (android.util.Pair) r2
            java.lang.Object r2 = r2.first
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x002f
            com.google.android.gms.internal.measurement.mi r0 = r4.f20520d
            java.lang.String r0 = com.google.android.gms.internal.measurement.C3418mi.m17274b(r0)
            java.lang.String r1 = "OnEventListener already registered."
            android.util.Log.w(r0, r1)
            return
        L_0x002f:
            int r0 = r0 + 1
            goto L_0x0001
        L_0x0032:
            com.google.android.gms.internal.measurement.mi$b r0 = new com.google.android.gms.internal.measurement.mi$b
            com.google.android.gms.measurement.internal.gg r1 = r4.f20519c
            r0.<init>(r1)
            com.google.android.gms.internal.measurement.mi r1 = r4.f20520d
            java.util.List r1 = com.google.android.gms.internal.measurement.C3418mi.m17261d(r1)
            android.util.Pair r2 = new android.util.Pair
            com.google.android.gms.measurement.internal.gg r3 = r4.f20519c
            r2.<init>(r3, r0)
            r1.add(r2)
            com.google.android.gms.internal.measurement.mi r1 = r4.f20520d
            com.google.android.gms.internal.measurement.kz r1 = com.google.android.gms.internal.measurement.C3418mi.m17266c(r1)
            r1.registerOnMeasurementEventListener(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.C3435x.mo17244a():void");
    }
}
