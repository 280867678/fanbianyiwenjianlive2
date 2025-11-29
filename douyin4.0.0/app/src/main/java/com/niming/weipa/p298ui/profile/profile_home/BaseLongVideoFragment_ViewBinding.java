package com.niming.weipa.p298ui.profile.profile_home;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.niming.framework.widget.XRefreshLayout;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.profile.profile_home.BaseLongVideoFragment_ViewBinding */
/* loaded from: classes2.dex */
public class BaseLongVideoFragment_ViewBinding implements Unbinder {

    /* renamed from: b */
    private BaseLongVideoFragment f31417b;

    @UiThread
    public BaseLongVideoFragment_ViewBinding(BaseLongVideoFragment baseLongVideoFragment, View view) {
        this.f31417b = baseLongVideoFragment;
        baseLongVideoFragment.recyclerView = (RecyclerView) Utils.m34300b(view, R.id.recycler_view, "field 'recyclerView'", RecyclerView.class);
        baseLongVideoFragment.refreshLayout = (XRefreshLayout) Utils.m34300b(view, R.id.refresh_layout, "field 'refreshLayout'", XRefreshLayout.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        BaseLongVideoFragment baseLongVideoFragment = this.f31417b;
        if (baseLongVideoFragment != null) {
            this.f31417b = null;
            baseLongVideoFragment.recyclerView = null;
            baseLongVideoFragment.refreshLayout = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
