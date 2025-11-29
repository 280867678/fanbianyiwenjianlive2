package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.C3781mi;
import com.google.android.gms.measurement.internal.AbstractC4017gg;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.x */
/* loaded from: classes.dex */
public final class C3798x extends C3781mi.AbstractRunnableC3782a {

    /* renamed from: c */
    private final /* synthetic */ AbstractC4017gg f22545c;

    /* renamed from: d */
    private final /* synthetic */ C3781mi f22546d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3798x(C3781mi miVar, AbstractC4017gg ggVar) {
        super(miVar);
        this.f22546d = miVar;
        this.f22545c = ggVar;
    }

    /* JADX WARN: Incorrect condition in loop: B:4:0x000b */
    @Override // com.google.android.gms.internal.measurement.C3781mi.AbstractRunnableC3782a
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final void mo19829a() throws android.os.RemoteException {
        /*
            r4 = this;
            r0 = 0
        L_0x0001:
            com.google.android.gms.internal.measurement.mi r1 = r4.f22546d
            java.util.List r1 = com.google.android.gms.internal.measurement.C3781mi.m19846d(r1)
            int r1 = r1.size()
            if (r0 >= r1) goto L_0x0032
            com.google.android.gms.measurement.internal.gg r1 = r4.f22545c
            com.google.android.gms.internal.measurement.mi r2 = r4.f22546d
            java.util.List r2 = com.google.android.gms.internal.measurement.C3781mi.m19846d(r2)
            java.lang.Object r2 = r2.get(r0)
            android.util.Pair r2 = (android.util.Pair) r2
            java.lang.Object r2 = r2.first
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x002f
            com.google.android.gms.internal.measurement.mi r0 = r4.f22546d
            java.lang.String r0 = com.google.android.gms.internal.measurement.C3781mi.m19859b(r0)
            java.lang.String r1 = "OnEventListener already registered."
            android.util.Log.w(r0, r1)
            return
        L_0x002f:
            int r0 = r0 + 1
            goto L_0x0001
        L_0x0032:
            com.google.android.gms.internal.measurement.mi$b r0 = new com.google.android.gms.internal.measurement.mi$b
            com.google.android.gms.measurement.internal.gg r1 = r4.f22545c
            r0.<init>(r1)
            com.google.android.gms.internal.measurement.mi r1 = r4.f22546d
            java.util.List r1 = com.google.android.gms.internal.measurement.C3781mi.m19846d(r1)
            android.util.Pair r2 = new android.util.Pair
            com.google.android.gms.measurement.internal.gg r3 = r4.f22545c
            r2.<init>(r3, r0)
            r1.add(r2)
            com.google.android.gms.internal.measurement.mi r1 = r4.f22546d
            com.google.android.gms.internal.measurement.kz r1 = com.google.android.gms.internal.measurement.C3781mi.m19851c(r1)
            r1.registerOnMeasurementEventListener(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.C3798x.mo19829a():void");
    }
}
