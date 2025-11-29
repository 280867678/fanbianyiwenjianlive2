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
public class BaseLouFengFragment_ViewBinding implements Unbinder {

    /* renamed from: b  reason: collision with root package name */
    private BaseLouFengFragment f8996b;

    @UiThread
    public BaseLouFengFragment_ViewBinding(BaseLouFengFragment baseLouFengFragment, View view) {
        this.f8996b = baseLouFengFragment;
        baseLouFengFragment.recyclerView = (RecyclerView) e.c(view, R.id.recycler_view, "field 'recyclerView'", RecyclerView.class);
        baseLouFengFragment.refreshLayout = (XRefreshLayout) e.c(view, R.id.refresh_layout, "field 'refreshLayout'", XRefreshLayout.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        BaseLouFengFragment baseLouFengFragment = this.f8996b;
        if (baseLouFengFragment != null) {
            this.f8996b = null;
            baseLouFengFragment.recyclerView = null;
            baseLouFengFragment.refreshLayout = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
