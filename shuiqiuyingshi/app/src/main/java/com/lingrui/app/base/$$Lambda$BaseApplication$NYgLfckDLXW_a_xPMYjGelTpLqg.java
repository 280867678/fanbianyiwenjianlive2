package com.lingrui.app.base;

import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.lingrui.app.utils.LogUtils;

/* compiled from: lambda */
/* renamed from: com.lingrui.app.base.-$$Lambda$BaseApplication$NYgLfckDLXW_a_xPMYjGelTpLqg  reason: invalid class name */
/* loaded from: classes6.dex */
public final /* synthetic */ class $$Lambda$BaseApplication$NYgLfckDLXW_a_xPMYjGelTpLqg implements Response.ErrorListener {
    public static final /* synthetic */ $$Lambda$BaseApplication$NYgLfckDLXW_a_xPMYjGelTpLqg INSTANCE = new $$Lambda$BaseApplication$NYgLfckDLXW_a_xPMYjGelTpLqg();

    private /* synthetic */ $$Lambda$BaseApplication$NYgLfckDLXW_a_xPMYjGelTpLqg() {
    }

    @Override // com.android.volley.Response.ErrorListener
    public final void onErrorResponse(VolleyError volleyError) {
        LogUtils.e(volleyError.getMessage());
    }
}
