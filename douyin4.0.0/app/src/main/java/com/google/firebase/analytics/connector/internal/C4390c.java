package com.google.firebase.analytics.connector.internal;

import com.google.android.gms.measurement.AppMeasurement;
import com.google.firebase.analytics.connector.AbstractC4379a;
import java.util.HashSet;
import java.util.Set;

/* compiled from: com.google.android.gms:play-services-measurement-api@@17.2.0 */
/* renamed from: com.google.firebase.analytics.connector.internal.c */
/* loaded from: classes2.dex */
public final class C4390c implements AbstractC4388a {

    /* renamed from: b */
    private AbstractC4379a.AbstractC4381b f24992b;

    /* renamed from: c */
    private AppMeasurement f24993c;

    /* renamed from: d */
    private C4393f f24994d = new C4393f(this);

    /* renamed from: a */
    Set<String> f24991a = new HashSet();

    public C4390c(AppMeasurement appMeasurement, AbstractC4379a.AbstractC4381b bVar) {
        this.f24992b = bVar;
        this.f24993c = appMeasurement;
        this.f24993c.m19177a(this.f24994d);
    }

    @Override // com.google.firebase.analytics.connector.internal.AbstractC4388a
    /* renamed from: a */
    public final AbstractC4379a.AbstractC4381b mo16822a() {
        return this.f24992b;
    }

    @Override // com.google.firebase.analytics.connector.internal.AbstractC4388a
    /* renamed from: a */
    public final void mo16820a(Set<String> set) {
        this.f24991a.clear();
        Set<String> set2 = this.f24991a;
        HashSet hashSet = new HashSet();
        for (String str : set) {
            if (hashSet.size() >= 50) {
                break;
            } else if (C4391d.m16825d(str) && C4391d.m16826c(str)) {
                hashSet.add(C4391d.m16823f(str));
            }
        }
        set2.addAll(hashSet);
    }

    @Override // com.google.firebase.analytics.connector.internal.AbstractC4388a
    /* renamed from: b */
    public final void mo16819b() {
        this.f24991a.clear();
    }
}
