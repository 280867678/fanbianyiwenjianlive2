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
public class BaseLongVideoFragment_ViewBinding implements Unbinder {

    /* renamed from: b  reason: collision with root package name */
    private BaseLongVideoFragment f8994b;

    @UiThread
    public BaseLongVideoFragment_ViewBinding(BaseLongVideoFragment baseLongVideoFragment, View view) {
        this.f8994b = baseLongVideoFragment;
        baseLongVideoFragment.recyclerView = (RecyclerView) e.c(view, R.id.recycler_view, "field 'recyclerView'", RecyclerView.class);
        baseLongVideoFragment.refreshLayout = (XRefreshLayout) e.c(view, R.id.refresh_layout, "field 'refreshLayout'", XRefreshLayout.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        BaseLongVideoFragment baseLongVideoFragment = this.f8994b;
        if (baseLongVideoFragment != null) {
            this.f8994b = null;
            baseLongVideoFragment.recyclerView = null;
            baseLongVideoFragment.refreshLayout = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
