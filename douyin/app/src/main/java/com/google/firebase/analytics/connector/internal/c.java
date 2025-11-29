package com.google.firebase.analytics.connector.internal;

import com.google.android.gms.measurement.AppMeasurement;
import com.google.firebase.analytics.a.a;
import java.util.HashSet;
import java.util.Set;

/* compiled from: com.google.android.gms:play-services-measurement-api@@17.2.0 */
/* loaded from: classes.dex */
public final class c implements a {

    /* renamed from: b  reason: collision with root package name */
    private a.b f7009b;

    /* renamed from: c  reason: collision with root package name */
    private AppMeasurement f7010c;

    /* renamed from: d  reason: collision with root package name */
    private f f7011d = new f(this);

    /* renamed from: a  reason: collision with root package name */
    Set<String> f7008a = new HashSet();

    public c(AppMeasurement appMeasurement, a.b bVar) {
        this.f7009b = bVar;
        this.f7010c = appMeasurement;
        this.f7010c.a(this.f7011d);
    }

    @Override // com.google.firebase.analytics.connector.internal.a
    public final void a(Set<String> set) {
        this.f7008a.clear();
        Set<String> set2 = this.f7008a;
        HashSet hashSet = new HashSet();
        for (String str : set) {
            if (hashSet.size() >= 50) {
                break;
            } else if (d.d(str) && d.c(str)) {
                hashSet.add(d.f(str));
            }
        }
        set2.addAll(hashSet);
    }

    @Override // com.google.firebase.analytics.connector.internal.a
    public final a.b zza() {
        return this.f7009b;
    }

    @Override // com.google.firebase.analytics.connector.internal.a
    public final void zzb() {
        this.f7008a.clear();
    }
}
