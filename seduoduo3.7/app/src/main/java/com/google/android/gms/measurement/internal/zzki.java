package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzki {

    /* renamed from: a */
    public final Clock f21894a;

    /* renamed from: b */
    public long f21895b;

    public zzki(Clock clock) {
        Preconditions.m24858a(clock);
        this.f21894a = clock;
    }

    /* renamed from: a */
    public final void m22156a() {
        this.f21895b = this.f21894a.mo24757a();
    }

    /* renamed from: b */
    public final void m22154b() {
        this.f21895b = 0L;
    }

    /* renamed from: a */
    public final boolean m22155a(long j) {
        return this.f21895b == 0 || this.f21894a.mo24757a() - this.f21895b >= 3600000;
    }
}
