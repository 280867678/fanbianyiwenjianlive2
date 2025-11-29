package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.common.internal.a0;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.zzv;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
@VisibleForTesting
/* loaded from: classes.dex */
public final class e6 {

    /* renamed from: a  reason: collision with root package name */
    final Context f6471a;

    /* renamed from: b  reason: collision with root package name */
    String f6472b;

    /* renamed from: c  reason: collision with root package name */
    String f6473c;

    /* renamed from: d  reason: collision with root package name */
    String f6474d;
    Boolean e;
    long f;
    zzv g;
    boolean h;

    @VisibleForTesting
    public e6(Context context, zzv zzvVar) {
        this.h = true;
        a0.a(context);
        Context applicationContext = context.getApplicationContext();
        a0.a(applicationContext);
        this.f6471a = applicationContext;
        if (zzvVar != null) {
            this.g = zzvVar;
            this.f6472b = zzvVar.t0;
            this.f6473c = zzvVar.s0;
            this.f6474d = zzvVar.r0;
            this.h = zzvVar.q0;
            this.f = zzvVar.p0;
            Bundle bundle = zzvVar.u0;
            if (bundle != null) {
                this.e = Boolean.valueOf(bundle.getBoolean("dataCollectionDefaultEnabled", true));
            }
        }
    }
}
