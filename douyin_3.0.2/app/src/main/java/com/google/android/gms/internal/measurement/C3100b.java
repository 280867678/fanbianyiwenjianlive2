package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.C3418mi;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.b */
/* loaded from: classes.dex */
public final class C3100b extends C3418mi.AbstractRunnableC3419a {

    /* renamed from: c */
    private final /* synthetic */ String f19974c;

    /* renamed from: d */
    private final /* synthetic */ String f19975d;

    /* renamed from: e */
    private final /* synthetic */ Context f19976e;

    /* renamed from: f */
    private final /* synthetic */ Bundle f19977f;

    /* renamed from: g */
    private final /* synthetic */ C3418mi f19978g;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3100b(C3418mi miVar, String str, String str2, Context context, Bundle bundle) {
        super(miVar);
        this.f19978g = miVar;
        this.f19974c = str;
        this.f19975d = str2;
        this.f19976e = context;
        this.f19977f = bundle;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0054 A[Catch: RemoteException -> 0x00a1, TryCatch #0 {RemoteException -> 0x00a1, blocks: (B:3:0x0002, B:5:0x0019, B:7:0x002a, B:13:0x003f, B:15:0x0054, B:17:0x0060, B:19:0x006e, B:31:0x0084), top: B:36:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0060 A[Catch: RemoteException -> 0x00a1, TryCatch #0 {RemoteException -> 0x00a1, blocks: (B:3:0x0002, B:5:0x0019, B:7:0x002a, B:13:0x003f, B:15:0x0054, B:17:0x0060, B:19:0x006e, B:31:0x0084), top: B:36:0x0002 }] */
    @Override // com.google.android.gms.internal.measurement.C3418mi.AbstractRunnableC3419a
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void mo17244a() {
        /*
            r14 = this;
            r0 = 0
            r1 = 1
            com.google.android.gms.internal.measurement.mi r2 = r14.f19978g     // Catch: RemoteException -> 0x00a1
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: RemoteException -> 0x00a1
            r3.<init>()     // Catch: RemoteException -> 0x00a1
            com.google.android.gms.internal.measurement.C3418mi.m17291a(r2, r3)     // Catch: RemoteException -> 0x00a1
            com.google.android.gms.internal.measurement.mi r2 = r14.f19978g     // Catch: RemoteException -> 0x00a1
            java.lang.String r3 = r14.f19974c     // Catch: RemoteException -> 0x00a1
            java.lang.String r4 = r14.f19975d     // Catch: RemoteException -> 0x00a1
            boolean r2 = com.google.android.gms.internal.measurement.C3418mi.m17292a(r2, r3, r4)     // Catch: RemoteException -> 0x00a1
            r3 = 0
            if (r2 == 0) goto L_0x0027
            java.lang.String r3 = r14.f19975d     // Catch: RemoteException -> 0x00a1
            java.lang.String r2 = r14.f19974c     // Catch: RemoteException -> 0x00a1
            com.google.android.gms.internal.measurement.mi r4 = r14.f19978g     // Catch: RemoteException -> 0x00a1
            java.lang.String r4 = com.google.android.gms.internal.measurement.C3418mi.m17274b(r4)     // Catch: RemoteException -> 0x00a1
            r10 = r2
            r11 = r3
            r9 = r4
            goto L_0x002a
        L_0x0027:
            r9 = r3
            r10 = r9
            r11 = r10
        L_0x002a:
            android.content.Context r2 = r14.f19976e     // Catch: RemoteException -> 0x00a1
            com.google.android.gms.internal.measurement.C3418mi.m17267c(r2)     // Catch: RemoteException -> 0x00a1
            java.lang.Boolean r2 = com.google.android.gms.internal.measurement.C3418mi.m17249j()     // Catch: RemoteException -> 0x00a1
            boolean r2 = r2.booleanValue()     // Catch: RemoteException -> 0x00a1
            if (r2 != 0) goto L_0x003e
            if (r10 == 0) goto L_0x003c
            goto L_0x003e
        L_0x003c:
            r2 = 0
            goto L_0x003f
        L_0x003e:
            r2 = 1
        L_0x003f:
            com.google.android.gms.internal.measurement.mi r3 = r14.f19978g     // Catch: RemoteException -> 0x00a1
            com.google.android.gms.internal.measurement.mi r4 = r14.f19978g     // Catch: RemoteException -> 0x00a1
            android.content.Context r5 = r14.f19976e     // Catch: RemoteException -> 0x00a1
            com.google.android.gms.internal.measurement.kz r4 = r4.m17300a(r5, r2)     // Catch: RemoteException -> 0x00a1
            com.google.android.gms.internal.measurement.C3418mi.m17295a(r3, r4)     // Catch: RemoteException -> 0x00a1
            com.google.android.gms.internal.measurement.mi r3 = r14.f19978g     // Catch: RemoteException -> 0x00a1
            com.google.android.gms.internal.measurement.kz r3 = com.google.android.gms.internal.measurement.C3418mi.m17266c(r3)     // Catch: RemoteException -> 0x00a1
            if (r3 != 0) goto L_0x0060
            com.google.android.gms.internal.measurement.mi r2 = r14.f19978g     // Catch: RemoteException -> 0x00a1
            java.lang.String r2 = com.google.android.gms.internal.measurement.C3418mi.m17274b(r2)     // Catch: RemoteException -> 0x00a1
            java.lang.String r3 = "Failed to connect to measurement client."
            android.util.Log.w(r2, r3)     // Catch: RemoteException -> 0x00a1
            return
        L_0x0060:
            android.content.Context r3 = r14.f19976e     // Catch: RemoteException -> 0x00a1
            int r3 = com.google.android.gms.internal.measurement.C3418mi.m17262d(r3)     // Catch: RemoteException -> 0x00a1
            android.content.Context r4 = r14.f19976e     // Catch: RemoteException -> 0x00a1
            int r4 = com.google.android.gms.internal.measurement.C3418mi.m17258e(r4)     // Catch: RemoteException -> 0x00a1
            if (r2 == 0) goto L_0x0079
            int r2 = java.lang.Math.max(r3, r4)     // Catch: RemoteException -> 0x00a1
            if (r4 >= r3) goto L_0x0076
            r3 = 1
            goto L_0x0077
        L_0x0076:
            r3 = 0
        L_0x0077:
            r8 = r3
            goto L_0x0084
        L_0x0079:
            if (r3 <= 0) goto L_0x007d
            r2 = r3
            goto L_0x007e
        L_0x007d:
            r2 = r4
        L_0x007e:
            if (r3 <= 0) goto L_0x0082
            r3 = 1
            goto L_0x0083
        L_0x0082:
            r3 = 0
        L_0x0083:
            r8 = r3
        L_0x0084:
            com.google.android.gms.internal.measurement.zzv r13 = new com.google.android.gms.internal.measurement.zzv     // Catch: RemoteException -> 0x00a1
            r4 = 18202(0x471a, double:8.993E-320)
            long r6 = (long) r2     // Catch: RemoteException -> 0x00a1
            android.os.Bundle r12 = r14.f19977f     // Catch: RemoteException -> 0x00a1
            r3 = r13
            r3.<init>(r4, r6, r8, r9, r10, r11, r12)     // Catch: RemoteException -> 0x00a1
            com.google.android.gms.internal.measurement.mi r2 = r14.f19978g     // Catch: RemoteException -> 0x00a1
            com.google.android.gms.internal.measurement.kz r2 = com.google.android.gms.internal.measurement.C3418mi.m17266c(r2)     // Catch: RemoteException -> 0x00a1
            android.content.Context r3 = r14.f19976e     // Catch: RemoteException -> 0x00a1
            com.google.android.gms.dynamic.d r3 = com.google.android.gms.dynamic.BinderC2993f.m18337a(r3)     // Catch: RemoteException -> 0x00a1
            long r4 = r14.f20478a     // Catch: RemoteException -> 0x00a1
            r2.initialize(r3, r13, r4)     // Catch: RemoteException -> 0x00a1
            return
        L_0x00a1:
            r2 = move-exception
            com.google.android.gms.internal.measurement.mi r3 = r14.f19978g
            com.google.android.gms.internal.measurement.C3418mi.m17293a(r3, r2, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.C3100b.mo17244a():void");
    }
}
