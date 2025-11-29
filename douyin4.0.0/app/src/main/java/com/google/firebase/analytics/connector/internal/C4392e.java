package com.google.firebase.analytics.connector.internal;

import com.google.android.gms.measurement.AppMeasurement;
import com.google.firebase.analytics.connector.AbstractC4379a;
import java.util.Set;

/* compiled from: com.google.android.gms:play-services-measurement-api@@17.2.0 */
/* renamed from: com.google.firebase.analytics.connector.internal.e */
/* loaded from: classes2.dex */
public final class C4392e implements AbstractC4388a {

    /* renamed from: a */
    private AbstractC4379a.AbstractC4381b f25001a;

    /* renamed from: b */
    private AppMeasurement f25002b;

    /* renamed from: c */
    private C4394g f25003c = new C4394g(this);

    public C4392e(AppMeasurement appMeasurement, AbstractC4379a.AbstractC4381b bVar) {
        this.f25001a = bVar;
        this.f25002b = appMeasurement;
        this.f25002b.m19177a(this.f25003c);
    }

    @Override // com.google.firebase.analytics.connector.internal.AbstractC4388a
    /* renamed from: a */
    public final void mo16820a(Set<String> set) {
    }

    @Override // com.google.firebase.analytics.connector.internal.AbstractC4388a
    /* renamed from: b */
    public final void mo16819b() {
    }

    @Override // com.google.firebase.analytics.connector.internal.AbstractC4388a
    /* renamed from: a */
    public final AbstractC4379a.AbstractC4381b mo16822a() {
        return this.f25001a;
    }
}
