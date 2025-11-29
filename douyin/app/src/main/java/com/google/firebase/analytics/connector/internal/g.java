package com.google.firebase.analytics.connector.internal;

import android.os.Bundle;
import com.google.android.gms.measurement.AppMeasurement;
import com.google.firebase.analytics.a.a;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-api@@17.2.0 */
/* loaded from: classes.dex */
public final class g implements AppMeasurement.c {

    /* renamed from: a  reason: collision with root package name */
    private final /* synthetic */ e f7020a;

    public g(e eVar) {
        this.f7020a = eVar;
    }

    @Override // com.google.android.gms.measurement.AppMeasurement.c, com.google.android.gms.measurement.internal.g6
    public final void a(String str, String str2, Bundle bundle, long j) {
        a.b bVar;
        if (str != null && !str.equals("crash") && d.b(str2)) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("name", str2);
            bundle2.putLong("timestampInMillis", j);
            bundle2.putBundle("params", bundle);
            bVar = this.f7020a.f7016a;
            bVar.a(3, bundle2);
        }
    }
}
