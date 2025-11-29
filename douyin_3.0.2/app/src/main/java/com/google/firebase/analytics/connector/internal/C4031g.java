package com.google.firebase.analytics.connector.internal;

import android.os.Bundle;
import com.google.android.gms.measurement.AppMeasurement;
import com.google.firebase.analytics.connector.AbstractC4016a;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-api@@17.2.0 */
/* renamed from: com.google.firebase.analytics.connector.internal.g */
/* loaded from: classes.dex */
public final class C4031g implements AppMeasurement.AbstractC3472c {

    /* renamed from: a */
    private final /* synthetic */ C4029e f22979a;

    public C4031g(C4029e eVar) {
        this.f22979a = eVar;
    }

    @Override // com.google.android.gms.measurement.AppMeasurement.AbstractC3472c, com.google.android.gms.measurement.internal.AbstractC3654gg
    /* renamed from: a */
    public final void mo14233a(String str, String str2, Bundle bundle, long j) {
        AbstractC4016a.AbstractC4018b bVar;
        if (str != null && !str.equals("crash") && C4028d.m14242b(str2)) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("name", str2);
            bundle2.putLong("timestampInMillis", j);
            bundle2.putBundle("params", bundle);
            bVar = this.f22979a.f22975a;
            bVar.m14268a(3, bundle2);
        }
    }
}
