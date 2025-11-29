package com.lingrui.app.base;

import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.lingrui.app.utils.LogUtils;

/* compiled from: lambda */
/* renamed from: com.lingrui.app.base.-$$Lambda$BaseApplication$eFK9xurFalSpVyo9fHNDfCma9MY  reason: invalid class name */
/* loaded from: classes6.dex */
public final /* synthetic */ class $$Lambda$BaseApplication$eFK9xurFalSpVyo9fHNDfCma9MY implements Response.ErrorListener {
    public static final /* synthetic */ $$Lambda$BaseApplication$eFK9xurFalSpVyo9fHNDfCma9MY INSTANCE = new $$Lambda$BaseApplication$eFK9xurFalSpVyo9fHNDfCma9MY();

    private /* synthetic */ $$Lambda$BaseApplication$eFK9xurFalSpVyo9fHNDfCma9MY() {
    }

    @Override // com.android.volley.Response.ErrorListener
    public final void onErrorResponse(VolleyError volleyError) {
        LogUtils.e("error = " + volleyError);
    }
}
