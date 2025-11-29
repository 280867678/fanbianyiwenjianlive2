package com.lingrui.app.ui.activity;

import com.android.volley.Response;
import com.android.volley.VolleyError;

/* compiled from: lambda */
/* renamed from: com.lingrui.app.ui.activity.-$$Lambda$MainActivity$CMepj861sp_JzUGCUn6yr5A1DIc  reason: invalid class name */
/* loaded from: classes6.dex */
public final /* synthetic */ class $$Lambda$MainActivity$CMepj861sp_JzUGCUn6yr5A1DIc implements Response.ErrorListener {
    public static final /* synthetic */ $$Lambda$MainActivity$CMepj861sp_JzUGCUn6yr5A1DIc INSTANCE = new $$Lambda$MainActivity$CMepj861sp_JzUGCUn6yr5A1DIc();

    private /* synthetic */ $$Lambda$MainActivity$CMepj861sp_JzUGCUn6yr5A1DIc() {
    }

    @Override // com.android.volley.Response.ErrorListener
    public final void onErrorResponse(VolleyError volleyError) {
        MainActivity.lambda$getNetExtraNetIpAddress$1(volleyError);
    }
}
