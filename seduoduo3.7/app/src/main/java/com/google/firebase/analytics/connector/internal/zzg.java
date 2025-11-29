package com.google.firebase.analytics.connector.internal;

import android.os.Bundle;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.analytics.connector.AnalyticsConnector;
import com.lody.virtual.server.p371pm.VUserManagerService;

/* compiled from: com.google.android.gms:play-services-measurement-api@@17.5.0 */
/* loaded from: classes2.dex */
public final class zzg implements AppMeasurementSdk.OnEventListener {

    /* renamed from: a */
    public final /* synthetic */ zze f26757a;

    public zzg(zze zzeVar) {
        this.f26757a = zzeVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzhc
    /* renamed from: a */
    public final void mo16645a(String str, String str2, Bundle bundle, long j) {
        AnalyticsConnector.AnalyticsConnectorListener analyticsConnectorListener;
        if (str != null && !str.equals("crash") && zzd.m16649b(str2)) {
            Bundle bundle2 = new Bundle();
            bundle2.putString(VUserManagerService.TAG_NAME, str2);
            bundle2.putLong("timestampInMillis", j);
            bundle2.putBundle("params", bundle);
            analyticsConnectorListener = this.f26757a.f26753a;
            analyticsConnectorListener.mo16560a(3, bundle2);
        }
    }
}
