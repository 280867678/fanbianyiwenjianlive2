package com.google.firebase.analytics.connector.internal;

import android.os.Bundle;
import com.google.android.gms.measurement.AppMeasurement;
import com.google.firebase.analytics.connector.AbstractC4379a;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-api@@17.2.0 */
/* renamed from: com.google.firebase.analytics.connector.internal.g */
/* loaded from: classes2.dex */
public final class C4394g implements AppMeasurement.AbstractC3835c {

    /* renamed from: a */
    private final /* synthetic */ C4392e f25005a;

    public C4394g(C4392e eVar) {
        this.f25005a = eVar;
    }

    @Override // com.google.android.gms.measurement.AppMeasurement.AbstractC3835c, com.google.android.gms.measurement.internal.AbstractC4017gg
    /* renamed from: a */
    public final void mo16818a(String str, String str2, Bundle bundle, long j) {
        AbstractC4379a.AbstractC4381b bVar;
        if (str != null && !str.equals("crash") && C4391d.m16827b(str2)) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("name", str2);
            bundle2.putLong("timestampInMillis", j);
            bundle2.putBundle("params", bundle);
            bVar = this.f25005a.f25001a;
            bVar.m16853a(3, bundle2);
        }
    }
}
