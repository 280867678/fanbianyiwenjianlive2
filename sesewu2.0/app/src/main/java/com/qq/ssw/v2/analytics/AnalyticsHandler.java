package com.qq.ssw.v2.analytics;

import android.os.Bundle;

import tencent.p461o3.AbstractApplicationC3661k;
import tencent.p703vs.C5964j;

/* compiled from: AnalyticsHandler.kt */
/* renamed from: com.qq.ssw.v2.analytics.AnalyticsHandler */
/* loaded from: classes.dex */
public final class AnalyticsHandler {
    public static final AnalyticsHandler INSTANCE = new AnalyticsHandler();

    private AnalyticsHandler() {
    }

    public final void logOpenNiDongDeFailed(int i) {
        Bundle bundle = new Bundle();
        bundle.putInt("item_id", i);
        AbstractApplicationC3661k.f15442a.m11633a(QclAnalytics.Event.QCL_NI_DONG_DE_OPEN_FAILED, bundle);
    }

    public final void logOpenNiDongDeSuccess(int i, String str) {
        C5964j.m2153e(str, "platformName");
        Bundle bundle = new Bundle();
        bundle.putInt("item_id", i);
        bundle.putString("origin", str);
        AbstractApplicationC3661k.f15442a.m11633a(QclAnalytics.Event.QCL_NI_DONG_DE_OPEN_SUCCESS, bundle);
    }

    public final void logPayFromEvent(String str) {
        C5964j.m2153e(str, "payFromName");
        Bundle bundle = new Bundle();
        bundle.putString("origin", str);
        AbstractApplicationC3661k.f15442a.m11633a(QclAnalytics.Event.QCL_PAY_FROM, bundle);
    }

    public final void logScreen(String str) {
        C5964j.m2153e(str, "screenName");
        Bundle bundle = new Bundle();
        bundle.putString("screen_name", str);
        AbstractApplicationC3661k.f15442a.m11633a(str, bundle);
    }
}
