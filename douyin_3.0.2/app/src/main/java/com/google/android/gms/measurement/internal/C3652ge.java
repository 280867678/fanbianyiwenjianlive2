package com.google.android.gms.measurement.internal;

import android.content.Context;
import com.google.android.gms.common.internal.C2793aa;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.zzv;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
@VisibleForTesting
/* renamed from: com.google.android.gms.measurement.internal.ge */
/* loaded from: classes.dex */
public final class C3652ge {

    /* renamed from: a */
    final Context f21045a;

    /* renamed from: b */
    String f21046b;

    /* renamed from: c */
    String f21047c;

    /* renamed from: d */
    String f21048d;

    /* renamed from: e */
    Boolean f21049e;

    /* renamed from: f */
    long f21050f;

    /* renamed from: g */
    zzv f21051g;

    /* renamed from: h */
    boolean f21052h;

    @VisibleForTesting
    public C3652ge(Context context, zzv zzvVar) {
        this.f21052h = true;
        C2793aa.m19050a(context);
        Context applicationContext = context.getApplicationContext();
        C2793aa.m19050a(applicationContext);
        this.f21045a = applicationContext;
        if (zzvVar != null) {
            this.f21051g = zzvVar;
            this.f21046b = zzvVar.f20603f;
            this.f21047c = zzvVar.f20602e;
            this.f21048d = zzvVar.f20601d;
            this.f21052h = zzvVar.f20600c;
            this.f21050f = zzvVar.f20599b;
            if (zzvVar.f20604g != null) {
                this.f21049e = Boolean.valueOf(zzvVar.f20604g.getBoolean("dataCollectionDefaultEnabled", true));
            }
        }
    }
}
