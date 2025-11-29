package com.niming.weipa.p274ui.discovered;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.lili.dwalulu.R;
import com.niming.framework.widget.XRefreshLayout;

/* renamed from: com.niming.weipa.ui.discovered.DiscoveredDetailFragment_ViewBinding */
/* loaded from: classes2.dex */
public class DiscoveredDetailFragment_ViewBinding implements Unbinder {

    /* renamed from: b */
    private DiscoveredDetailFragment f27128b;

    @UiThread
    public DiscoveredDetailFragment_ViewBinding(DiscoveredDetailFragment discoveredDetailFragment, View view) {
        this.f27128b = discoveredDetailFragment;
        discoveredDetailFragment.recyclerView = (RecyclerView) Utils.m30443b(view, R.id.recycler_view, "field 'recyclerView'", RecyclerView.class);
        discoveredDetailFragment.refreshLayout = (XRefreshLayout) Utils.m30443b(view, R.id.refresh_layout, "field 'refreshLayout'", XRefreshLayout.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        DiscoveredDetailFragment discoveredDetailFragment = this.f27128b;
        if (discoveredDetailFragment != null) {
            this.f27128b = null;
            discoveredDetailFragment.recyclerView = null;
            discoveredDetailFragment.refreshLayout = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
