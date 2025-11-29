package com.lingrui.app.ui.fragment;

import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.lingrui.app.utils.LogUtils;

/* compiled from: lambda */
/* renamed from: com.lingrui.app.ui.fragment.-$$Lambda$HomeFragment$YLvLBZMFuL6ogzoiI7GNz5GzHuQ  reason: invalid class name */
/* loaded from: classes6.dex */
public final /* synthetic */ class $$Lambda$HomeFragment$YLvLBZMFuL6ogzoiI7GNz5GzHuQ implements Response.ErrorListener {
    public static final /* synthetic */ $$Lambda$HomeFragment$YLvLBZMFuL6ogzoiI7GNz5GzHuQ INSTANCE = new $$Lambda$HomeFragment$YLvLBZMFuL6ogzoiI7GNz5GzHuQ();

    private /* synthetic */ $$Lambda$HomeFragment$YLvLBZMFuL6ogzoiI7GNz5GzHuQ() {
    }

    @Override // com.android.volley.Response.ErrorListener
    public final void onErrorResponse(VolleyError volleyError) {
        LogUtils.e(volleyError.getMessage());
    }
}
