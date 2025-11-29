package com.google.firebase.analytics.connector.internal;

import com.google.android.gms.measurement.AppMeasurement;
import com.google.firebase.analytics.a.a;
import java.util.Set;

/* compiled from: com.google.android.gms:play-services-measurement-api@@17.2.0 */
/* loaded from: classes.dex */
public final class e implements a {

    /* renamed from: a  reason: collision with root package name */
    private a.b f7016a;

    /* renamed from: b  reason: collision with root package name */
    private AppMeasurement f7017b;

    /* renamed from: c  reason: collision with root package name */
    private g f7018c = new g(this);

    public e(AppMeasurement appMeasurement, a.b bVar) {
        this.f7016a = bVar;
        this.f7017b = appMeasurement;
        this.f7017b.a(this.f7018c);
    }

    @Override // com.google.firebase.analytics.connector.internal.a
    public final void a(Set<String> set) {
    }

    @Override // com.google.firebase.analytics.connector.internal.a
    public final a.b zza() {
        return this.f7016a;
    }

    @Override // com.google.firebase.analytics.connector.internal.a
    public final void zzb() {
    }
}
