package com.google.firebase.analytics.connector.internal;

import android.os.Bundle;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.analytics.connector.AnalyticsConnector;

/* compiled from: com.google.android.gms:play-services-measurement-api@@17.5.0 */
/* loaded from: classes2.dex */
public final class zzf implements AppMeasurementSdk.OnEventListener {

    /* renamed from: a */
    public final /* synthetic */ zzc f26756a;

    public zzf(zzc zzcVar) {
        this.f26756a = zzcVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzhc
    /* renamed from: a */
    public final void mo16645a(String str, String str2, Bundle bundle, long j) {
        AnalyticsConnector.AnalyticsConnectorListener analyticsConnectorListener;
        if (this.f26756a.f26743a.contains(str2)) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("events", zzd.m16647c(str2));
            analyticsConnectorListener = this.f26756a.f26744b;
            analyticsConnectorListener.mo16560a(2, bundle2);
        }
    }
}
