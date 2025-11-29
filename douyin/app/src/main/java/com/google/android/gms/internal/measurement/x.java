package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.ic;
import com.google.android.gms.measurement.internal.g6;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
/* loaded from: classes.dex */
public final class x extends ic.a {
    private final /* synthetic */ g6 s0;
    private final /* synthetic */ ic t0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(ic icVar, g6 g6Var) {
        super(icVar);
        this.t0 = icVar;
        this.s0 = g6Var;
    }

    /* JADX WARN: Incorrect condition in loop: B:4:0x000b */
    @Override // com.google.android.gms.internal.measurement.ic.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final void a() throws android.os.RemoteException {
        /*
            r4 = this;
            r0 = 0
        L_0x0001:
            com.google.android.gms.internal.measurement.ic r1 = r4.t0
            java.util.List r1 = com.google.android.gms.internal.measurement.ic.d(r1)
            int r1 = r1.size()
            if (r0 >= r1) goto L_0x0032
            com.google.android.gms.measurement.internal.g6 r1 = r4.s0
            com.google.android.gms.internal.measurement.ic r2 = r4.t0
            java.util.List r2 = com.google.android.gms.internal.measurement.ic.d(r2)
            java.lang.Object r2 = r2.get(r0)
            android.util.Pair r2 = (android.util.Pair) r2
            java.lang.Object r2 = r2.first
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L_0x002f
            com.google.android.gms.internal.measurement.ic r0 = r4.t0
            java.lang.String r0 = com.google.android.gms.internal.measurement.ic.b(r0)
            java.lang.String r1 = "OnEventListener already registered."
            android.util.Log.w(r0, r1)
            return
        L_0x002f:
            int r0 = r0 + 1
            goto L_0x0001
        L_0x0032:
            com.google.android.gms.internal.measurement.ic$b r0 = new com.google.android.gms.internal.measurement.ic$b
            com.google.android.gms.measurement.internal.g6 r1 = r4.s0
            r0.<init>(r1)
            com.google.android.gms.internal.measurement.ic r1 = r4.t0
            java.util.List r1 = com.google.android.gms.internal.measurement.ic.d(r1)
            android.util.Pair r2 = new android.util.Pair
            com.google.android.gms.measurement.internal.g6 r3 = r4.s0
            r2.<init>(r3, r0)
            r1.add(r2)
            com.google.android.gms.internal.measurement.ic r1 = r4.t0
            com.google.android.gms.internal.measurement.za r1 = com.google.android.gms.internal.measurement.ic.c(r1)
            r1.registerOnMeasurementEventListener(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.x.a():void");
    }
}
