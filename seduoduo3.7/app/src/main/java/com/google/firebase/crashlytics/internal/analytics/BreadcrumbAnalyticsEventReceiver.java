package com.google.firebase.crashlytics.internal.analytics;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.breadcrumbs.BreadcrumbHandler;
import com.google.firebase.crashlytics.internal.breadcrumbs.BreadcrumbSource;
import com.lody.virtual.server.p371pm.VUserManagerService;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class BreadcrumbAnalyticsEventReceiver implements AnalyticsEventReceiver, BreadcrumbSource {
    @Nullable

    /* renamed from: a */
    public BreadcrumbHandler f26850a;

    @Override // com.google.firebase.crashlytics.internal.breadcrumbs.BreadcrumbSource
    /* renamed from: a */
    public void mo16507a(@Nullable BreadcrumbHandler breadcrumbHandler) {
        this.f26850a = breadcrumbHandler;
        Logger.m16548a().m16546a("Registered Firebase Analytics event receiver for breadcrumbs");
    }

    @Override // com.google.firebase.crashlytics.internal.analytics.AnalyticsEventReceiver
    public void onEvent(@NonNull String str, @NonNull Bundle bundle) {
        BreadcrumbHandler breadcrumbHandler = this.f26850a;
        if (breadcrumbHandler != null) {
            try {
                breadcrumbHandler.mo16327a("$A$:" + m16509a(str, bundle));
            } catch (JSONException unused) {
                Logger.m16548a().m16540d("Unable to serialize Firebase Analytics event to breadcrumb.");
            }
        }
    }

    @NonNull
    /* renamed from: a */
    public static String m16509a(@NonNull String str, @NonNull Bundle bundle) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        for (String str2 : bundle.keySet()) {
            jSONObject2.put(str2, bundle.get(str2));
        }
        jSONObject.put(VUserManagerService.TAG_NAME, str);
        jSONObject.put("parameters", jSONObject2);
        return jSONObject.toString();
    }
}
