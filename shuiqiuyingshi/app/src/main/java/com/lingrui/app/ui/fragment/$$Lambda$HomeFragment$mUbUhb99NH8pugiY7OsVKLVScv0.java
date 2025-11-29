package com.lingrui.app.ui.fragment;

import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.lingrui.app.utils.LogUtils;

/* compiled from: lambda */
/* renamed from: com.lingrui.app.ui.fragment.-$$Lambda$HomeFragment$mUbUhb99NH8pugiY7OsVKLVScv0  reason: invalid class name */
/* loaded from: classes6.dex */
public final /* synthetic */ class $$Lambda$HomeFragment$mUbUhb99NH8pugiY7OsVKLVScv0 implements Response.ErrorListener {
    public static final /* synthetic */ $$Lambda$HomeFragment$mUbUhb99NH8pugiY7OsVKLVScv0 INSTANCE = new $$Lambda$HomeFragment$mUbUhb99NH8pugiY7OsVKLVScv0();

    private /* synthetic */ $$Lambda$HomeFragment$mUbUhb99NH8pugiY7OsVKLVScv0() {
    }

    @Override // com.android.volley.Response.ErrorListener
    public final void onErrorResponse(VolleyError volleyError) {
        LogUtils.e(volleyError.getMessage());
    }
}
