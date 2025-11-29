package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.ic;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
/* loaded from: classes.dex */
public final class b extends ic.a {
    private final /* synthetic */ String s0;
    private final /* synthetic */ String t0;
    private final /* synthetic */ Context u0;
    private final /* synthetic */ Bundle v0;
    private final /* synthetic */ ic w0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(ic icVar, String str, String str2, Context context, Bundle bundle) {
        super(icVar);
        this.w0 = icVar;
        this.s0 = str;
        this.t0 = str2;
        this.u0 = context;
        this.v0 = bundle;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0072, code lost:
        if (r4 < r3) goto L_0x0074;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0054 A[Catch: RemoteException -> 0x009e, TryCatch #0 {RemoteException -> 0x009e, blocks: (B:3:0x0002, B:5:0x0019, B:7:0x002a, B:13:0x003f, B:15:0x0054, B:17:0x0060, B:19:0x006e, B:29:0x0081), top: B:34:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0060 A[Catch: RemoteException -> 0x009e, TryCatch #0 {RemoteException -> 0x009e, blocks: (B:3:0x0002, B:5:0x0019, B:7:0x002a, B:13:0x003f, B:15:0x0054, B:17:0x0060, B:19:0x006e, B:29:0x0081), top: B:34:0x0002 }] */
    @Override // com.google.android.gms.internal.measurement.ic.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a() {
        /*
            r14 = this;
            r0 = 0
            r1 = 1
            com.google.android.gms.internal.measurement.ic r2 = r14.w0     // Catch: RemoteException -> 0x009e
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: RemoteException -> 0x009e
            r3.<init>()     // Catch: RemoteException -> 0x009e
            com.google.android.gms.internal.measurement.ic.a(r2, r3)     // Catch: RemoteException -> 0x009e
            com.google.android.gms.internal.measurement.ic r2 = r14.w0     // Catch: RemoteException -> 0x009e
            java.lang.String r3 = r14.s0     // Catch: RemoteException -> 0x009e
            java.lang.String r4 = r14.t0     // Catch: RemoteException -> 0x009e
            boolean r2 = com.google.android.gms.internal.measurement.ic.a(r2, r3, r4)     // Catch: RemoteException -> 0x009e
            r3 = 0
            if (r2 == 0) goto L_0x0027
            java.lang.String r3 = r14.t0     // Catch: RemoteException -> 0x009e
            java.lang.String r2 = r14.s0     // Catch: RemoteException -> 0x009e
            com.google.android.gms.internal.measurement.ic r4 = r14.w0     // Catch: RemoteException -> 0x009e
            java.lang.String r4 = com.google.android.gms.internal.measurement.ic.b(r4)     // Catch: RemoteException -> 0x009e
            r10 = r2
            r11 = r3
            r9 = r4
            goto L_0x002a
        L_0x0027:
            r9 = r3
            r10 = r9
            r11 = r10
        L_0x002a:
            android.content.Context r2 = r14.u0     // Catch: RemoteException -> 0x009e
            com.google.android.gms.internal.measurement.ic.c(r2)     // Catch: RemoteException -> 0x009e
            java.lang.Boolean r2 = com.google.android.gms.internal.measurement.ic.j()     // Catch: RemoteException -> 0x009e
            boolean r2 = r2.booleanValue()     // Catch: RemoteException -> 0x009e
            if (r2 != 0) goto L_0x003e
            if (r10 == 0) goto L_0x003c
            goto L_0x003e
        L_0x003c:
            r2 = 0
            goto L_0x003f
        L_0x003e:
            r2 = 1
        L_0x003f:
            com.google.android.gms.internal.measurement.ic r3 = r14.w0     // Catch: RemoteException -> 0x009e
            com.google.android.gms.internal.measurement.ic r4 = r14.w0     // Catch: RemoteException -> 0x009e
            android.content.Context r5 = r14.u0     // Catch: RemoteException -> 0x009e
            com.google.android.gms.internal.measurement.za r4 = r4.a(r5, r2)     // Catch: RemoteException -> 0x009e
            com.google.android.gms.internal.measurement.ic.a(r3, r4)     // Catch: RemoteException -> 0x009e
            com.google.android.gms.internal.measurement.ic r3 = r14.w0     // Catch: RemoteException -> 0x009e
            com.google.android.gms.internal.measurement.za r3 = com.google.android.gms.internal.measurement.ic.c(r3)     // Catch: RemoteException -> 0x009e
            if (r3 != 0) goto L_0x0060
            com.google.android.gms.internal.measurement.ic r2 = r14.w0     // Catch: RemoteException -> 0x009e
            java.lang.String r2 = com.google.android.gms.internal.measurement.ic.b(r2)     // Catch: RemoteException -> 0x009e
            java.lang.String r3 = "Failed to connect to measurement client."
            android.util.Log.w(r2, r3)     // Catch: RemoteException -> 0x009e
            return
        L_0x0060:
            android.content.Context r3 = r14.u0     // Catch: RemoteException -> 0x009e
            int r3 = com.google.android.gms.internal.measurement.ic.d(r3)     // Catch: RemoteException -> 0x009e
            android.content.Context r4 = r14.u0     // Catch: RemoteException -> 0x009e
            int r4 = com.google.android.gms.internal.measurement.ic.e(r4)     // Catch: RemoteException -> 0x009e
            if (r2 == 0) goto L_0x0079
            int r2 = java.lang.Math.max(r3, r4)     // Catch: RemoteException -> 0x009e
            if (r4 >= r3) goto L_0x0076
        L_0x0074:
            r3 = 1
            goto L_0x0077
        L_0x0076:
            r3 = 0
        L_0x0077:
            r8 = r3
            goto L_0x0081
        L_0x0079:
            if (r3 <= 0) goto L_0x007d
            r2 = r3
            goto L_0x007e
        L_0x007d:
            r2 = r4
        L_0x007e:
            if (r3 <= 0) goto L_0x0076
            goto L_0x0074
        L_0x0081:
            com.google.android.gms.internal.measurement.zzv r13 = new com.google.android.gms.internal.measurement.zzv     // Catch: RemoteException -> 0x009e
            r4 = 18202(0x471a, double:8.993E-320)
            long r6 = (long) r2     // Catch: RemoteException -> 0x009e
            android.os.Bundle r12 = r14.v0     // Catch: RemoteException -> 0x009e
            r3 = r13
            r3.<init>(r4, r6, r8, r9, r10, r11, r12)     // Catch: RemoteException -> 0x009e
            com.google.android.gms.internal.measurement.ic r2 = r14.w0     // Catch: RemoteException -> 0x009e
            com.google.android.gms.internal.measurement.za r2 = com.google.android.gms.internal.measurement.ic.c(r2)     // Catch: RemoteException -> 0x009e
            android.content.Context r3 = r14.u0     // Catch: RemoteException -> 0x009e
            com.google.android.gms.dynamic.d r3 = com.google.android.gms.dynamic.f.a(r3)     // Catch: RemoteException -> 0x009e
            long r4 = r14.o0     // Catch: RemoteException -> 0x009e
            r2.initialize(r3, r13, r4)     // Catch: RemoteException -> 0x009e
            return
        L_0x009e:
            r2 = move-exception
            com.google.android.gms.internal.measurement.ic r3 = r14.w0
            com.google.android.gms.internal.measurement.ic.a(r3, r2, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.b.a():void");
    }
}
