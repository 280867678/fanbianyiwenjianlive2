package com.google.firebase.analytics.connector.internal;

import android.os.Bundle;
import com.google.android.gms.measurement.AppMeasurement;
import com.google.firebase.analytics.connector.AbstractC4016a;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-api@@17.2.0 */
/* renamed from: com.google.firebase.analytics.connector.internal.f */
/* loaded from: classes.dex */
public final class C4030f implements AppMeasurement.AbstractC3472c {

    /* renamed from: a */
    private final /* synthetic */ C4027c f22978a;

    public C4030f(C4027c cVar) {
        this.f22978a = cVar;
    }

    @Override // com.google.android.gms.measurement.AppMeasurement.AbstractC3472c, com.google.android.gms.measurement.internal.AbstractC3654gg
    /* renamed from: a */
    public final void mo14233a(String str, String str2, Bundle bundle, long j) {
        AbstractC4016a.AbstractC4018b bVar;
        if (this.f22978a.f22965a.contains(str2)) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("events", C4028d.m14239e(str2));
            bVar = this.f22978a.f22966b;
            bVar.m14268a(2, bundle2);
        }
    }
}
