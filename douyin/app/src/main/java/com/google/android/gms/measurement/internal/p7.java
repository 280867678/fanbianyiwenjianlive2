package com.google.android.gms.measurement.internal;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class p7 implements Runnable {
    private final /* synthetic */ boolean o0;
    private final /* synthetic */ n7 p0;
    private final /* synthetic */ n7 q0;
    private final /* synthetic */ m7 r0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public p7(m7 m7Var, boolean z, n7 n7Var, n7 n7Var2) {
        this.r0 = m7Var;
        this.o0 = z;
        this.p0 = n7Var;
        this.q0 = n7Var2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0061, code lost:
        if (com.google.android.gms.measurement.internal.s9.d(r10.p0.f6584a, r10.q0.f6584a) != false) goto L_0x0064;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() {
        /*
            r10 = this;
            com.google.android.gms.measurement.internal.m7 r0 = r10.r0
            com.google.android.gms.measurement.internal.ga r0 = r0.m()
            com.google.android.gms.measurement.internal.m7 r1 = r10.r0
            com.google.android.gms.measurement.internal.t3 r1 = r1.p()
            java.lang.String r1 = r1.B()
            boolean r0 = r0.p(r1)
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L_0x002f
            boolean r0 = r10.o0
            if (r0 == 0) goto L_0x0024
            com.google.android.gms.measurement.internal.m7 r0 = r10.r0
            com.google.android.gms.measurement.internal.n7 r0 = r0.f6570c
            if (r0 == 0) goto L_0x0024
            r0 = 1
            goto L_0x0025
        L_0x0024:
            r0 = 0
        L_0x0025:
            if (r0 == 0) goto L_0x003d
            com.google.android.gms.measurement.internal.m7 r3 = r10.r0
            com.google.android.gms.measurement.internal.n7 r4 = r3.f6570c
            com.google.android.gms.measurement.internal.m7.a(r3, r4, r2)
            goto L_0x003d
        L_0x002f:
            boolean r0 = r10.o0
            if (r0 == 0) goto L_0x003c
            com.google.android.gms.measurement.internal.m7 r0 = r10.r0
            com.google.android.gms.measurement.internal.n7 r3 = r0.f6570c
            if (r3 == 0) goto L_0x003c
            com.google.android.gms.measurement.internal.m7.a(r0, r3, r2)
        L_0x003c:
            r0 = 0
        L_0x003d:
            com.google.android.gms.measurement.internal.n7 r3 = r10.p0
            if (r3 == 0) goto L_0x0063
            long r4 = r3.f6586c
            com.google.android.gms.measurement.internal.n7 r6 = r10.q0
            long r7 = r6.f6586c
            int r9 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r9 != 0) goto L_0x0063
            java.lang.String r3 = r3.f6585b
            java.lang.String r4 = r6.f6585b
            boolean r3 = com.google.android.gms.measurement.internal.s9.d(r3, r4)
            if (r3 == 0) goto L_0x0063
            com.google.android.gms.measurement.internal.n7 r3 = r10.p0
            java.lang.String r3 = r3.f6584a
            com.google.android.gms.measurement.internal.n7 r4 = r10.q0
            java.lang.String r4 = r4.f6584a
            boolean r3 = com.google.android.gms.measurement.internal.s9.d(r3, r4)
            if (r3 != 0) goto L_0x0064
        L_0x0063:
            r1 = 1
        L_0x0064:
            if (r1 == 0) goto L_0x00cf
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            com.google.android.gms.measurement.internal.n7 r3 = r10.q0
            com.google.android.gms.measurement.internal.m7.a(r3, r1, r2)
            com.google.android.gms.measurement.internal.n7 r2 = r10.p0
            if (r2 == 0) goto L_0x008f
            java.lang.String r2 = r2.f6584a
            if (r2 == 0) goto L_0x007d
            java.lang.String r3 = "_pn"
            r1.putString(r3, r2)
        L_0x007d:
            com.google.android.gms.measurement.internal.n7 r2 = r10.p0
            java.lang.String r2 = r2.f6585b
            java.lang.String r3 = "_pc"
            r1.putString(r3, r2)
            com.google.android.gms.measurement.internal.n7 r2 = r10.p0
            long r2 = r2.f6586c
            java.lang.String r4 = "_pi"
            r1.putLong(r4, r2)
        L_0x008f:
            com.google.android.gms.measurement.internal.m7 r2 = r10.r0
            com.google.android.gms.measurement.internal.ga r2 = r2.m()
            com.google.android.gms.measurement.internal.m7 r3 = r10.r0
            com.google.android.gms.measurement.internal.t3 r3 = r3.p()
            java.lang.String r3 = r3.B()
            boolean r2 = r2.p(r3)
            if (r2 == 0) goto L_0x00c2
            if (r0 == 0) goto L_0x00c2
            com.google.android.gms.measurement.internal.m7 r0 = r10.r0
            com.google.android.gms.measurement.internal.t8 r0 = r0.u()
            com.google.android.gms.measurement.internal.z8 r0 = r0.e
            long r2 = r0.b()
            r4 = 0
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 <= 0) goto L_0x00c2
            com.google.android.gms.measurement.internal.m7 r0 = r10.r0
            com.google.android.gms.measurement.internal.s9 r0 = r0.j()
            r0.a(r1, r2)
        L_0x00c2:
            com.google.android.gms.measurement.internal.m7 r0 = r10.r0
            com.google.android.gms.measurement.internal.i6 r0 = r0.o()
            java.lang.String r2 = "auto"
            java.lang.String r3 = "_vs"
            r0.b(r2, r3, r1)
        L_0x00cf:
            com.google.android.gms.measurement.internal.m7 r0 = r10.r0
            com.google.android.gms.measurement.internal.n7 r1 = r10.q0
            r0.f6570c = r1
            com.google.android.gms.measurement.internal.r7 r0 = r0.r()
            com.google.android.gms.measurement.internal.n7 r1 = r10.q0
            r0.a(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.p7.run():void");
    }
}
