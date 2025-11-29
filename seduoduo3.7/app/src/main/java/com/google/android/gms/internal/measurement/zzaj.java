package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.zzag;

/* compiled from: com.google.android.gms:play-services-measurement-sdk-api@@17.5.0 */
/* loaded from: classes.dex */
public final class zzaj extends zzag.zzb {

    /* renamed from: e */
    public final /* synthetic */ String f20198e;

    /* renamed from: f */
    public final /* synthetic */ String f20199f;

    /* renamed from: g */
    public final /* synthetic */ Context f20200g;

    /* renamed from: h */
    public final /* synthetic */ Bundle f20201h;

    /* renamed from: i */
    public final /* synthetic */ zzag f20202i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzaj(zzag zzagVar, String str, String str2, Context context, Bundle bundle) {
        super(zzagVar);
        this.f20202i = zzagVar;
        this.f20198e = str;
        this.f20199f = str2;
        this.f20200g = context;
        this.f20201h = bundle;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0072, code lost:
        if (r4 < r3) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0054 A[Catch: Exception -> 0x009e, TryCatch #0 {Exception -> 0x009e, blocks: (B:3:0x0002, B:5:0x0019, B:7:0x002a, B:13:0x003f, B:15:0x0054, B:17:0x0060, B:19:0x006e, B:29:0x0081), top: B:34:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0060 A[Catch: Exception -> 0x009e, TryCatch #0 {Exception -> 0x009e, blocks: (B:3:0x0002, B:5:0x0019, B:7:0x002a, B:13:0x003f, B:15:0x0054, B:17:0x0060, B:19:0x006e, B:29:0x0081), top: B:34:0x0002 }] */
    @Override // com.google.android.gms.internal.measurement.zzag.zzb
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void mo24570a() {
        /*
            r14 = this;
            r0 = 0
            r1 = 1
            com.google.android.gms.internal.measurement.zzag r2 = r14.f20202i     // Catch: java.lang.Exception -> L9e
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: java.lang.Exception -> L9e
            r3.<init>()     // Catch: java.lang.Exception -> L9e
            com.google.android.gms.internal.measurement.zzag.m24611a(r2, r3)     // Catch: java.lang.Exception -> L9e
            com.google.android.gms.internal.measurement.zzag r2 = r14.f20202i     // Catch: java.lang.Exception -> L9e
            java.lang.String r3 = r14.f20198e     // Catch: java.lang.Exception -> L9e
            java.lang.String r4 = r14.f20199f     // Catch: java.lang.Exception -> L9e
            boolean r2 = com.google.android.gms.internal.measurement.zzag.m24612a(r2, r3, r4)     // Catch: java.lang.Exception -> L9e
            r3 = 0
            if (r2 == 0) goto L27
            java.lang.String r3 = r14.f20199f     // Catch: java.lang.Exception -> L9e
            java.lang.String r2 = r14.f20198e     // Catch: java.lang.Exception -> L9e
            com.google.android.gms.internal.measurement.zzag r4 = r14.f20202i     // Catch: java.lang.Exception -> L9e
            java.lang.String r4 = com.google.android.gms.internal.measurement.zzag.m24599b(r4)     // Catch: java.lang.Exception -> L9e
            r10 = r2
            r11 = r3
            r9 = r4
            goto L2a
        L27:
            r9 = r3
            r10 = r9
            r11 = r10
        L2a:
            android.content.Context r2 = r14.f20200g     // Catch: java.lang.Exception -> L9e
            com.google.android.gms.internal.measurement.zzag.m24600b(r2)     // Catch: java.lang.Exception -> L9e
            java.lang.Boolean r2 = com.google.android.gms.internal.measurement.zzag.m24582h()     // Catch: java.lang.Exception -> L9e
            boolean r2 = r2.booleanValue()     // Catch: java.lang.Exception -> L9e
            if (r2 != 0) goto L3e
            if (r10 == 0) goto L3c
            goto L3e
        L3c:
            r2 = 0
            goto L3f
        L3e:
            r2 = 1
        L3f:
            com.google.android.gms.internal.measurement.zzag r3 = r14.f20202i     // Catch: java.lang.Exception -> L9e
            com.google.android.gms.internal.measurement.zzag r4 = r14.f20202i     // Catch: java.lang.Exception -> L9e
            android.content.Context r5 = r14.f20200g     // Catch: java.lang.Exception -> L9e
            com.google.android.gms.internal.measurement.zzv r4 = r4.m24619a(r5, r2)     // Catch: java.lang.Exception -> L9e
            com.google.android.gms.internal.measurement.zzag.m24614a(r3, r4)     // Catch: java.lang.Exception -> L9e
            com.google.android.gms.internal.measurement.zzag r3 = r14.f20202i     // Catch: java.lang.Exception -> L9e
            com.google.android.gms.internal.measurement.zzv r3 = com.google.android.gms.internal.measurement.zzag.m24593c(r3)     // Catch: java.lang.Exception -> L9e
            if (r3 != 0) goto L60
            com.google.android.gms.internal.measurement.zzag r2 = r14.f20202i     // Catch: java.lang.Exception -> L9e
            java.lang.String r2 = com.google.android.gms.internal.measurement.zzag.m24599b(r2)     // Catch: java.lang.Exception -> L9e
            java.lang.String r3 = "Failed to connect to measurement client."
            android.util.Log.w(r2, r3)     // Catch: java.lang.Exception -> L9e
            return
        L60:
            android.content.Context r3 = r14.f20200g     // Catch: java.lang.Exception -> L9e
            int r3 = com.google.android.gms.internal.measurement.zzag.m24594c(r3)     // Catch: java.lang.Exception -> L9e
            android.content.Context r4 = r14.f20200g     // Catch: java.lang.Exception -> L9e
            int r4 = com.google.android.gms.internal.measurement.zzag.m24590d(r4)     // Catch: java.lang.Exception -> L9e
            if (r2 == 0) goto L79
            int r2 = java.lang.Math.max(r3, r4)     // Catch: java.lang.Exception -> L9e
            if (r4 >= r3) goto L76
        L74:
            r3 = 1
            goto L77
        L76:
            r3 = 0
        L77:
            r8 = r3
            goto L81
        L79:
            if (r3 <= 0) goto L7d
            r2 = r3
            goto L7e
        L7d:
            r2 = r4
        L7e:
            if (r3 <= 0) goto L76
            goto L74
        L81:
            com.google.android.gms.internal.measurement.zzae r13 = new com.google.android.gms.internal.measurement.zzae     // Catch: java.lang.Exception -> L9e
            r4 = 31049(0x7949, double:1.534E-319)
            long r6 = (long) r2     // Catch: java.lang.Exception -> L9e
            android.os.Bundle r12 = r14.f20201h     // Catch: java.lang.Exception -> L9e
            r3 = r13
            r3.<init>(r4, r6, r8, r9, r10, r11, r12)     // Catch: java.lang.Exception -> L9e
            com.google.android.gms.internal.measurement.zzag r2 = r14.f20202i     // Catch: java.lang.Exception -> L9e
            com.google.android.gms.internal.measurement.zzv r2 = com.google.android.gms.internal.measurement.zzag.m24593c(r2)     // Catch: java.lang.Exception -> L9e
            android.content.Context r3 = r14.f20200g     // Catch: java.lang.Exception -> L9e
            com.google.android.gms.dynamic.IObjectWrapper r3 = com.google.android.gms.dynamic.ObjectWrapper.m24693a(r3)     // Catch: java.lang.Exception -> L9e
            long r4 = r14.f20190a     // Catch: java.lang.Exception -> L9e
            r2.initialize(r3, r13, r4)     // Catch: java.lang.Exception -> L9e
            return
        L9e:
            r2 = move-exception
            com.google.android.gms.internal.measurement.zzag r3 = r14.f20202i
            com.google.android.gms.internal.measurement.zzag.m24613a(r3, r2, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzaj.mo24570a():void");
    }
}
