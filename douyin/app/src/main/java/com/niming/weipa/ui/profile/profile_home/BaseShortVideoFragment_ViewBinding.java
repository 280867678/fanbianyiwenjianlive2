package com.niming.weipa.ui.profile.profile_home;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.e;
import com.niming.framework.widget.XRefreshLayout;
import com.wechat.zeroone_twenty_five_0125.R;

/* loaded from: classes2.dex */
public class BaseShortVideoFragment_ViewBinding implements Unbinder {

    /* renamed from: b  reason: collision with root package name */
    private BaseShortVideoFragment f8998b;

    @UiThread
    public BaseShortVideoFragment_ViewBinding(BaseShortVideoFragment baseShortVideoFragment, View view) {
        this.f8998b = baseShortVideoFragment;
        baseShortVideoFragment.recyclerView = (RecyclerView) e.c(view, R.id.recycler_view, "field 'recyclerView'", RecyclerView.class);
        baseShortVideoFragment.refreshLayout = (XRefreshLayout) e.c(view, R.id.refresh_layout, "field 'refreshLayout'", XRefreshLayout.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        BaseShortVideoFragment baseShortVideoFragment = this.f8998b;
        if (baseShortVideoFragment != null) {
            this.f8998b = null;
            baseShortVideoFragment.recyclerView = null;
            baseShortVideoFragment.refreshLayout = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
