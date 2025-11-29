package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.C2793aa;
import com.google.android.gms.common.util.AbstractC2956f;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.jd */
/* loaded from: classes.dex */
public final class C3732jd {

    /* renamed from: a */
    private final AbstractC2956f f21280a;

    /* renamed from: b */
    private long f21281b;

    public C3732jd(AbstractC2956f fVar) {
        C2793aa.m19050a(fVar);
        this.f21280a = fVar;
    }

    /* renamed from: a */
    public final void m16032a() {
        this.f21281b = this.f21280a.mo18445b();
    }

    /* renamed from: b */
    public final void m16030b() {
        this.f21281b = 0L;
    }

    /* renamed from: a */
    public final boolean m16031a(long j) {
        return this.f21281b == 0 || this.f21280a.mo18445b() - this.f21281b >= 3600000;
    }
}
