package com.google.firebase.analytics.connector.internal;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.analytics.connector.AnalyticsConnector;

/* compiled from: com.google.android.gms:play-services-measurement-api@@17.5.0 */
/* loaded from: classes2.dex */
public final class zze implements zza {

    /* renamed from: a */
    public AnalyticsConnector.AnalyticsConnectorListener f26753a;

    /* renamed from: b */
    public AppMeasurementSdk f26754b;

    /* renamed from: c */
    public zzg f26755c = new zzg(this);

    public zze(AppMeasurementSdk appMeasurementSdk, AnalyticsConnector.AnalyticsConnectorListener analyticsConnectorListener) {
        this.f26753a = analyticsConnectorListener;
        this.f26754b = appMeasurementSdk;
        this.f26754b.m22858a(this.f26755c);
    }
}
