package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.C3156aa;
import com.google.android.gms.common.util.AbstractC3319f;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.jd */
/* loaded from: classes.dex */
public final class C4095jd {

    /* renamed from: a */
    private final AbstractC3319f f23306a;

    /* renamed from: b */
    private long f23307b;

    public C4095jd(AbstractC3319f fVar) {
        C3156aa.m21635a(fVar);
        this.f23306a = fVar;
    }

    /* renamed from: a */
    public final void m18617a() {
        this.f23307b = this.f23306a.mo21030b();
    }

    /* renamed from: b */
    public final void m18615b() {
        this.f23307b = 0L;
    }

    /* renamed from: a */
    public final boolean m18616a(long j) {
        return this.f23307b == 0 || this.f23306a.mo21030b() - this.f23307b >= 3600000;
    }
}
