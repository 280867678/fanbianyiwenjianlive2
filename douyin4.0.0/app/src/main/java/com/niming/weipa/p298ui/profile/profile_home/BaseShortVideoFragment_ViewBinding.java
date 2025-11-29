package com.niming.weipa.p298ui.profile.profile_home;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.niming.framework.widget.XRefreshLayout;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.profile.profile_home.BaseShortVideoFragment_ViewBinding */
/* loaded from: classes2.dex */
public class BaseShortVideoFragment_ViewBinding implements Unbinder {

    /* renamed from: b */
    private BaseShortVideoFragment f31429b;

    @UiThread
    public BaseShortVideoFragment_ViewBinding(BaseShortVideoFragment baseShortVideoFragment, View view) {
        this.f31429b = baseShortVideoFragment;
        baseShortVideoFragment.recyclerView = (RecyclerView) Utils.m34300b(view, R.id.recycler_view, "field 'recyclerView'", RecyclerView.class);
        baseShortVideoFragment.refreshLayout = (XRefreshLayout) Utils.m34300b(view, R.id.refresh_layout, "field 'refreshLayout'", XRefreshLayout.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        BaseShortVideoFragment baseShortVideoFragment = this.f31429b;
        if (baseShortVideoFragment != null) {
            this.f31429b = null;
            baseShortVideoFragment.recyclerView = null;
            baseShortVideoFragment.refreshLayout = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
