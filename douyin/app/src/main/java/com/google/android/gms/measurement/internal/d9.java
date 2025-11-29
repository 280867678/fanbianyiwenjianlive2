package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.a0;
import com.google.android.gms.common.util.g;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class d9 {

    /* renamed from: a  reason: collision with root package name */
    private final g f6460a;

    /* renamed from: b  reason: collision with root package name */
    private long f6461b;

    public d9(g gVar) {
        a0.a(gVar);
        this.f6460a = gVar;
    }

    public final void a() {
        this.f6461b = this.f6460a.a();
    }

    public final void b() {
        this.f6461b = 0L;
    }

    public final boolean a(long j) {
        return this.f6461b == 0 || this.f6460a.a() - this.f6461b >= 3600000;
    }
}
