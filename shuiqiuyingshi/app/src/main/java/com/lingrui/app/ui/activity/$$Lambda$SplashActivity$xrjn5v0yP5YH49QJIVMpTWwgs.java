package com.lingrui.app.ui.activity;

import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.lingrui.app.utils.LogUtils;

/* compiled from: lambda */
/* renamed from: com.lingrui.app.ui.activity.-$$Lambda$SplashActivity$xr-jn5v0yP5YH-49QJIVMpTWwgs  reason: invalid class name */
/* loaded from: classes6.dex */
public final /* synthetic */ class $$Lambda$SplashActivity$xrjn5v0yP5YH49QJIVMpTWwgs implements Response.ErrorListener {
    public static final /* synthetic */ $$Lambda$SplashActivity$xrjn5v0yP5YH49QJIVMpTWwgs INSTANCE = new $$Lambda$SplashActivity$xrjn5v0yP5YH49QJIVMpTWwgs();

    private /* synthetic */ $$Lambda$SplashActivity$xrjn5v0yP5YH49QJIVMpTWwgs() {
    }

    @Override // com.android.volley.Response.ErrorListener
    public final void onErrorResponse(VolleyError volleyError) {
        LogUtils.e(volleyError.getMessage());
    }
}
