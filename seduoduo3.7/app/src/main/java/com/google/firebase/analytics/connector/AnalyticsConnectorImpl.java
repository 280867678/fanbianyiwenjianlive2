package com.google.firebase.analytics.connector;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.zzag;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.DataCollectionDefaultChange;
import com.google.firebase.FirebaseApp;
import com.google.firebase.analytics.connector.AnalyticsConnector;
import com.google.firebase.analytics.connector.internal.zza;
import com.google.firebase.analytics.connector.internal.zzc;
import com.google.firebase.analytics.connector.internal.zzd;
import com.google.firebase.analytics.connector.internal.zze;
import com.google.firebase.events.Event;
import com.google.firebase.events.Subscriber;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: com.google.android.gms:play-services-measurement-api@@17.5.0 */
/* loaded from: classes2.dex */
public class AnalyticsConnectorImpl implements AnalyticsConnector {

    /* renamed from: a */
    public static volatile AnalyticsConnector f26737a;
    @VisibleForTesting

    /* renamed from: b */
    public final AppMeasurementSdk f26738b;
    @VisibleForTesting

    /* renamed from: c */
    public final Map<String, zza> f26739c = new ConcurrentHashMap();

    public AnalyticsConnectorImpl(AppMeasurementSdk appMeasurementSdk) {
        Preconditions.m24858a(appMeasurementSdk);
        this.f26738b = appMeasurementSdk;
    }

    @KeepForSdk
    /* renamed from: a */
    public static AnalyticsConnector m16658a(FirebaseApp firebaseApp, Context context, Subscriber subscriber) {
        Preconditions.m24858a(firebaseApp);
        Preconditions.m24858a(context);
        Preconditions.m24858a(subscriber);
        Preconditions.m24858a(context.getApplicationContext());
        if (f26737a == null) {
            synchronized (AnalyticsConnectorImpl.class) {
                if (f26737a == null) {
                    Bundle bundle = new Bundle(1);
                    if (firebaseApp.m16678j()) {
                        subscriber.mo15612a(DataCollectionDefaultChange.class, zzb.f26759a, zza.f26758a);
                        bundle.putBoolean("dataCollectionDefaultEnabled", firebaseApp.m16679i());
                    }
                    f26737a = new AnalyticsConnectorImpl(zzag.m24620a(context, (String) null, (String) null, (String) null, bundle).m24625a());
                }
            }
        }
        return f26737a;
    }

    @Override // com.google.firebase.analytics.connector.AnalyticsConnector
    @KeepForSdk
    /* renamed from: a */
    public void mo16654a(@NonNull String str, @NonNull String str2, Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (zzd.m16652a(str) && zzd.m16651a(str2, bundle) && zzd.m16650a(str, str2, bundle)) {
            zzd.m16648b(str, str2, bundle);
            this.f26738b.m22857a(str, str2, bundle);
        }
    }

    @Override // com.google.firebase.analytics.connector.AnalyticsConnector
    @KeepForSdk
    @WorkerThread
    /* renamed from: a */
    public AnalyticsConnector.AnalyticsConnectorHandle mo16655a(@NonNull final String str, AnalyticsConnector.AnalyticsConnectorListener analyticsConnectorListener) {
        zza zzaVar;
        Preconditions.m24858a(analyticsConnectorListener);
        if (!zzd.m16652a(str) || m16656a(str)) {
            return null;
        }
        AppMeasurementSdk appMeasurementSdk = this.f26738b;
        if ("fiam".equals(str)) {
            zzaVar = new zzc(appMeasurementSdk, analyticsConnectorListener);
        } else {
            zzaVar = ("crash".equals(str) || "clx".equals(str)) ? new zze(appMeasurementSdk, analyticsConnectorListener) : null;
        }
        if (zzaVar == null) {
            return null;
        }
        this.f26739c.put(str, zzaVar);
        return new AnalyticsConnector.AnalyticsConnectorHandle() { // from class: com.google.firebase.analytics.connector.AnalyticsConnectorImpl.1
        };
    }

    /* renamed from: a */
    public final boolean m16656a(@NonNull String str) {
        return !str.isEmpty() && this.f26739c.containsKey(str) && this.f26739c.get(str) != null;
    }

    /* renamed from: a */
    public static final /* synthetic */ void m16657a(Event event) {
        boolean z = ((DataCollectionDefaultChange) event.m15615a()).f26706a;
        synchronized (AnalyticsConnectorImpl.class) {
            ((AnalyticsConnectorImpl) f26737a).f26738b.m22856a(z);
        }
    }
}
