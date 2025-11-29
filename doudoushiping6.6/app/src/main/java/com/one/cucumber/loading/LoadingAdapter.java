package com.one.cucumber.loading;

import android.view.View;
import com.one.cucumber.loading.Gloading;
import com.one.cucumber.loading.LoadingStatusView;

/* loaded from: classes4.dex */
public class LoadingAdapter implements Gloading.Adapter {
    @Override // com.one.cucumber.loading.Gloading.Adapter
    public View getView(Gloading.Holder holder, View view, int i, int i2, int i3, boolean z, int i4, LoadingStatusView.StyleMode styleMode) {
        LoadingStatusView loadingStatusView = (view == null || !(view instanceof LoadingStatusView)) ? null : (LoadingStatusView) view;
        if (loadingStatusView == null) {
            loadingStatusView = new LoadingStatusView(holder.getContext(), holder.getRetryTask(), styleMode);
        }
        loadingStatusView.setStatus(i, i2, i3, z, i4);
        return loadingStatusView;
    }
}
