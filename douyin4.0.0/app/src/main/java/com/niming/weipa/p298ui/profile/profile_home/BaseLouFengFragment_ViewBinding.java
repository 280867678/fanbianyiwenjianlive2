package com.niming.weipa.p298ui.profile.profile_home;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.niming.framework.widget.XRefreshLayout;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.profile.profile_home.BaseLouFengFragment_ViewBinding */
/* loaded from: classes2.dex */
public class BaseLouFengFragment_ViewBinding implements Unbinder {

    /* renamed from: b */
    private BaseLouFengFragment f31423b;

    @UiThread
    public BaseLouFengFragment_ViewBinding(BaseLouFengFragment baseLouFengFragment, View view) {
        this.f31423b = baseLouFengFragment;
        baseLouFengFragment.recyclerView = (RecyclerView) Utils.m34300b(view, R.id.recycler_view, "field 'recyclerView'", RecyclerView.class);
        baseLouFengFragment.refreshLayout = (XRefreshLayout) Utils.m34300b(view, R.id.refresh_layout, "field 'refreshLayout'", XRefreshLayout.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        BaseLouFengFragment baseLouFengFragment = this.f31423b;
        if (baseLouFengFragment != null) {
            this.f31423b = null;
            baseLouFengFragment.recyclerView = null;
            baseLouFengFragment.refreshLayout = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
