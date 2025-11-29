package com.niming.weipa.p274ui.series;

import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.lili.dwalulu.R;
import com.niming.framework.widget.TitleView;
import com.niming.framework.widget.XRefreshLayout;

/* renamed from: com.niming.weipa.ui.series.SeriesListFragment_ViewBinding */
/* loaded from: classes2.dex */
public class SeriesListFragment_ViewBinding implements Unbinder {

    /* renamed from: b */
    private SeriesListFragment f28682b;

    @UiThread
    public SeriesListFragment_ViewBinding(SeriesListFragment seriesListFragment, View view) {
        this.f28682b = seriesListFragment;
        seriesListFragment.titleView = (TitleView) Utils.m30443b(view, R.id.title_view, "field 'titleView'", TitleView.class);
        seriesListFragment.recyclerView = (RecyclerView) Utils.m30443b(view, R.id.recycler_view, "field 'recyclerView'", RecyclerView.class);
        seriesListFragment.refreshLayout = (XRefreshLayout) Utils.m30443b(view, R.id.refresh_layout, "field 'refreshLayout'", XRefreshLayout.class);
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        SeriesListFragment seriesListFragment = this.f28682b;
        if (seriesListFragment != null) {
            this.f28682b = null;
            seriesListFragment.titleView = null;
            seriesListFragment.recyclerView = null;
            seriesListFragment.refreshLayout = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
