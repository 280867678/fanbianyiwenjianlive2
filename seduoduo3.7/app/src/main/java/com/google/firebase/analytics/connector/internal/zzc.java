package com.google.firebase.analytics.connector.internal;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.analytics.connector.AnalyticsConnector;
import java.util.HashSet;
import java.util.Set;

/* compiled from: com.google.android.gms:play-services-measurement-api@@17.5.0 */
/* loaded from: classes2.dex */
public final class zzc implements zza {

    /* renamed from: b */
    public AnalyticsConnector.AnalyticsConnectorListener f26744b;

    /* renamed from: c */
    public AppMeasurementSdk f26745c;

    /* renamed from: d */
    public zzf f26746d = new zzf(this);

    /* renamed from: a */
    public Set<String> f26743a = new HashSet();

    public zzc(AppMeasurementSdk appMeasurementSdk, AnalyticsConnector.AnalyticsConnectorListener analyticsConnectorListener) {
        this.f26744b = analyticsConnectorListener;
        this.f26745c = appMeasurementSdk;
        this.f26745c.m22858a(this.f26746d);
    }
}
