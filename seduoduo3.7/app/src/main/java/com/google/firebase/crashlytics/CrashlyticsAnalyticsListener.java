package com.google.firebase.crashlytics;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.analytics.connector.AnalyticsConnector;
import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.analytics.AnalyticsEventReceiver;
import com.lody.virtual.server.p371pm.VUserManagerService;

/* loaded from: classes2.dex */
public class CrashlyticsAnalyticsListener implements AnalyticsConnector.AnalyticsConnectorListener {

    /* renamed from: a */
    public AnalyticsEventReceiver f26814a;

    /* renamed from: b */
    public AnalyticsEventReceiver f26815b;

    /* renamed from: a */
    public void m16559a(@Nullable AnalyticsEventReceiver analyticsEventReceiver) {
        this.f26815b = analyticsEventReceiver;
    }

    /* renamed from: b */
    public void m16556b(@Nullable AnalyticsEventReceiver analyticsEventReceiver) {
        this.f26814a = analyticsEventReceiver;
    }

    @Override // com.google.firebase.analytics.connector.AnalyticsConnector.AnalyticsConnectorListener
    /* renamed from: a */
    public void mo16560a(int i, @Nullable Bundle bundle) {
        String string;
        Logger a = Logger.m16548a();
        a.m16546a("Received Analytics message: " + i + " " + bundle);
        if (bundle != null && (string = bundle.getString(VUserManagerService.TAG_NAME)) != null) {
            Bundle bundle2 = bundle.getBundle("params");
            if (bundle2 == null) {
                bundle2 = new Bundle();
            }
            m16557a(string, bundle2);
        }
    }

    /* renamed from: a */
    public final void m16557a(@NonNull String str, @NonNull Bundle bundle) {
        AnalyticsEventReceiver analyticsEventReceiver;
        if ("clx".equals(bundle.getString("_o"))) {
            analyticsEventReceiver = this.f26814a;
        } else {
            analyticsEventReceiver = this.f26815b;
        }
        m16558a(analyticsEventReceiver, str, bundle);
    }

    /* renamed from: a */
    public static void m16558a(@Nullable AnalyticsEventReceiver analyticsEventReceiver, @NonNull String str, @NonNull Bundle bundle) {
        if (analyticsEventReceiver != null) {
            analyticsEventReceiver.onEvent(str, bundle);
        }
    }
}
