package com.p262mh.webappStart.android_plugin_impl.plugins.plugin_impl.view;

import android.content.Context;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.gen.p172mh.webapp_extensions.C5201R;
import com.p262mh.webappStart.android_plugin_impl.beans.ShowLoadingParamsBean;

/* renamed from: com.mh.webappStart.android_plugin_impl.plugins.plugin_impl.view.LoadingView */
/* loaded from: classes4.dex */
public class LoadingView extends FrameLayout {
    private ShowLoadingParamsBean params;

    private void initData() {
    }

    public LoadingView(@AbstractC0208af Context context) {
        this(context, null);
    }

    public LoadingView(@AbstractC0208af Context context, @AbstractC0209ag AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public LoadingView(@AbstractC0208af Context context, @AbstractC0209ag AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public void init(ShowLoadingParamsBean showLoadingParamsBean) {
        this.params = showLoadingParamsBean;
        initView();
        initData();
    }

    private void initView() {
        View inflate = LayoutInflater.from(getContext()).inflate(C5201R.C5205layout.web_sdk_wx_loading, (ViewGroup) this, true);
        ((TextView) inflate.findViewById(C5201R.C5204id.tv_title)).setText(this.params.getTitle());
        inflate.findViewById(C5201R.C5204id.mask).setVisibility(this.params.isMask() ? 0 : 8);
        inflate.setClickable(this.params.isMask());
    }
}
