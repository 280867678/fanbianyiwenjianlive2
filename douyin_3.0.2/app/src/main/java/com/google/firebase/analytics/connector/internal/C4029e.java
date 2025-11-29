package com.google.firebase.analytics.connector.internal;

import com.google.android.gms.measurement.AppMeasurement;
import com.google.firebase.analytics.connector.AbstractC4016a;
import java.util.Set;

/* compiled from: com.google.android.gms:play-services-measurement-api@@17.2.0 */
/* renamed from: com.google.firebase.analytics.connector.internal.e */
/* loaded from: classes.dex */
public final class C4029e implements AbstractC4025a {

    /* renamed from: a */
    private AbstractC4016a.AbstractC4018b f22975a;

    /* renamed from: b */
    private AppMeasurement f22976b;

    /* renamed from: c */
    private C4031g f22977c = new C4031g(this);

    public C4029e(AppMeasurement appMeasurement, AbstractC4016a.AbstractC4018b bVar) {
        this.f22975a = bVar;
        this.f22976b = appMeasurement;
        this.f22976b.m16592a(this.f22977c);
    }

    @Override // com.google.firebase.analytics.connector.internal.AbstractC4025a
    /* renamed from: a */
    public final void mo14235a(Set<String> set) {
    }

    @Override // com.google.firebase.analytics.connector.internal.AbstractC4025a
    /* renamed from: b */
    public final void mo14234b() {
    }

    @Override // com.google.firebase.analytics.connector.internal.AbstractC4025a
    /* renamed from: a */
    public final AbstractC4016a.AbstractC4018b mo14237a() {
        return this.f22975a;
    }
}
