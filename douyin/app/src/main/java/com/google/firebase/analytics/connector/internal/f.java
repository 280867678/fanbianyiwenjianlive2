package com.google.firebase.analytics.connector.internal;

import android.os.Bundle;
import com.google.android.gms.measurement.AppMeasurement;
import com.google.firebase.analytics.a.a;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-api@@17.2.0 */
/* loaded from: classes.dex */
public final class f implements AppMeasurement.c {

    /* renamed from: a  reason: collision with root package name */
    private final /* synthetic */ c f7019a;

    public f(c cVar) {
        this.f7019a = cVar;
    }

    @Override // com.google.android.gms.measurement.AppMeasurement.c, com.google.android.gms.measurement.internal.g6
    public final void a(String str, String str2, Bundle bundle, long j) {
        a.b bVar;
        if (this.f7019a.f7008a.contains(str2)) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("events", d.e(str2));
            bVar = this.f7019a.f7009b;
            bVar.a(2, bundle2);
        }
    }
}
