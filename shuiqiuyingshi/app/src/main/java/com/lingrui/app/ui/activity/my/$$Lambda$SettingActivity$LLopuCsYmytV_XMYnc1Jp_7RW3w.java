package com.lingrui.app.ui.activity.my;

import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.lingrui.app.utils.LogUtils;

/* compiled from: lambda */
/* renamed from: com.lingrui.app.ui.activity.my.-$$Lambda$SettingActivity$LLopuCsYmytV_XMYnc1Jp_7RW3w  reason: invalid class name */
/* loaded from: classes6.dex */
public final /* synthetic */ class $$Lambda$SettingActivity$LLopuCsYmytV_XMYnc1Jp_7RW3w implements Response.ErrorListener {
    public static final /* synthetic */ $$Lambda$SettingActivity$LLopuCsYmytV_XMYnc1Jp_7RW3w INSTANCE = new $$Lambda$SettingActivity$LLopuCsYmytV_XMYnc1Jp_7RW3w();

    private /* synthetic */ $$Lambda$SettingActivity$LLopuCsYmytV_XMYnc1Jp_7RW3w() {
    }

    @Override // com.android.volley.Response.ErrorListener
    public final void onErrorResponse(VolleyError volleyError) {
        LogUtils.e(volleyError.getMessage());
    }
}
