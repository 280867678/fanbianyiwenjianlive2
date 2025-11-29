package com.google.firebase.analytics.connector.internal;

import android.os.Bundle;
import com.google.android.gms.measurement.AppMeasurement;
import com.google.firebase.analytics.connector.AbstractC4379a;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement-api@@17.2.0 */
/* renamed from: com.google.firebase.analytics.connector.internal.f */
/* loaded from: classes2.dex */
public final class C4393f implements AppMeasurement.AbstractC3835c {

    /* renamed from: a */
    private final /* synthetic */ C4390c f25004a;

    public C4393f(C4390c cVar) {
        this.f25004a = cVar;
    }

    @Override // com.google.android.gms.measurement.AppMeasurement.AbstractC3835c, com.google.android.gms.measurement.internal.AbstractC4017gg
    /* renamed from: a */
    public final void mo16818a(String str, String str2, Bundle bundle, long j) {
        AbstractC4379a.AbstractC4381b bVar;
        if (this.f25004a.f24991a.contains(str2)) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("events", C4391d.m16824e(str2));
            bVar = this.f25004a.f24992b;
            bVar.m16853a(2, bundle2);
        }
    }
}
