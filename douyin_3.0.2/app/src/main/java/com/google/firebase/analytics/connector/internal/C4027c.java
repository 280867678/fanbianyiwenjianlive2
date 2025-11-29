package com.google.firebase.analytics.connector.internal;

import com.google.android.gms.measurement.AppMeasurement;
import com.google.firebase.analytics.connector.AbstractC4016a;
import java.util.HashSet;
import java.util.Set;

/* compiled from: com.google.android.gms:play-services-measurement-api@@17.2.0 */
/* renamed from: com.google.firebase.analytics.connector.internal.c */
/* loaded from: classes.dex */
public final class C4027c implements AbstractC4025a {

    /* renamed from: b */
    private AbstractC4016a.AbstractC4018b f22966b;

    /* renamed from: c */
    private AppMeasurement f22967c;

    /* renamed from: d */
    private C4030f f22968d = new C4030f(this);

    /* renamed from: a */
    Set<String> f22965a = new HashSet();

    public C4027c(AppMeasurement appMeasurement, AbstractC4016a.AbstractC4018b bVar) {
        this.f22966b = bVar;
        this.f22967c = appMeasurement;
        this.f22967c.m16592a(this.f22968d);
    }

    @Override // com.google.firebase.analytics.connector.internal.AbstractC4025a
    /* renamed from: a */
    public final AbstractC4016a.AbstractC4018b mo14237a() {
        return this.f22966b;
    }

    @Override // com.google.firebase.analytics.connector.internal.AbstractC4025a
    /* renamed from: a */
    public final void mo14235a(Set<String> set) {
        this.f22965a.clear();
        Set<String> set2 = this.f22965a;
        HashSet hashSet = new HashSet();
        for (String str : set) {
            if (hashSet.size() >= 50) {
                break;
            } else if (C4028d.m14240d(str) && C4028d.m14241c(str)) {
                hashSet.add(C4028d.m14238f(str));
            }
        }
        set2.addAll(hashSet);
    }

    @Override // com.google.firebase.analytics.connector.internal.AbstractC4025a
    /* renamed from: b */
    public final void mo14234b() {
        this.f22965a.clear();
    }
}
