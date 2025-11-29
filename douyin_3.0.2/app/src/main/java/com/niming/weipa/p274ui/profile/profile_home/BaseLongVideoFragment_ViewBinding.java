package com.niming.weipa.p274ui.profile.profile_home;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.lili.dwalulu.R;
import com.niming.framework.widget.XRefreshLayout;

/* renamed from: com.niming.weipa.ui.profile.profile_home.BaseLongVideoFragment_ViewBinding */
/* loaded from: classes2.dex */
public class BaseLongVideoFragment_ViewBinding implements Unbinder {

    /* renamed from: b */
    private BaseLongVideoFragment f28303b;

    @UiThread
    public BaseLongVideoFragment_ViewBinding(BaseLongVideoFragment baseLongVideoFragment, View view) {
        this.f28303b = baseLongVideoFragment;
        baseLongVideoFragment.recyclerView = (RecyclerView) Utils.m30443b(view, R.id.recycler_view, "field 'recyclerView'", RecyclerView.class);
        baseLongVideoFragment.refreshLayout = (XRefreshLayout) Utils.m30443b(view, R.id.refresh_layout, "field 'refreshLayout'", XRefreshLayout.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        BaseLongVideoFragment baseLongVideoFragment = this.f28303b;
        if (baseLongVideoFragment != null) {
            this.f28303b = null;
            baseLongVideoFragment.recyclerView = null;
            baseLongVideoFragment.refreshLayout = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
