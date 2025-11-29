package com.niming.weipa.p274ui.series;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.google.android.material.appbar.AppBarLayout;
import com.lili.dwalulu.R;
import com.niming.framework.widget.XRefreshLayout;

/* renamed from: com.niming.weipa.ui.series.SeriesDetailFragment_ViewBinding */
/* loaded from: classes2.dex */
public class SeriesDetailFragment_ViewBinding implements Unbinder {

    /* renamed from: b */
    private SeriesDetailFragment f28670b;

    /* renamed from: c */
    private View f28671c;

    @UiThread
    public SeriesDetailFragment_ViewBinding(final SeriesDetailFragment seriesDetailFragment, View view) {
        this.f28670b = seriesDetailFragment;
        seriesDetailFragment.recyclerView = (RecyclerView) Utils.m30443b(view, R.id.recycler_view, "field 'recyclerView'", RecyclerView.class);
        seriesDetailFragment.refreshLayout = (XRefreshLayout) Utils.m30443b(view, R.id.refresh_layout, "field 'refreshLayout'", XRefreshLayout.class);
        seriesDetailFragment.ivCover = (ImageView) Utils.m30443b(view, R.id.iv_cover, "field 'ivCover'", ImageView.class);
        seriesDetailFragment.toolbar = (Toolbar) Utils.m30443b(view, R.id.toolbar, "field 'toolbar'", Toolbar.class);
        seriesDetailFragment.tvName = (TextView) Utils.m30443b(view, R.id.tv_name, "field 'tvName'", TextView.class);
        seriesDetailFragment.tvDesc = (TextView) Utils.m30443b(view, R.id.tv_desc, "field 'tvDesc'", TextView.class);
        seriesDetailFragment.tvTitle = (TextView) Utils.m30443b(view, R.id.tv_title, "field 'tvTitle'", TextView.class);
        seriesDetailFragment.appBar = (AppBarLayout) Utils.m30443b(view, R.id.app_bar, "field 'appBar'", AppBarLayout.class);
        View a = Utils.m30447a(view, (int) R.id.iv_return, "method 'onViewClicked'");
        this.f28671c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.niming.weipa.ui.series.SeriesDetailFragment_ViewBinding.1
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                seriesDetailFragment.onViewClicked();
            }
        });
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        SeriesDetailFragment seriesDetailFragment = this.f28670b;
        if (seriesDetailFragment != null) {
            this.f28670b = null;
            seriesDetailFragment.recyclerView = null;
            seriesDetailFragment.refreshLayout = null;
            seriesDetailFragment.ivCover = null;
            seriesDetailFragment.toolbar = null;
            seriesDetailFragment.tvName = null;
            seriesDetailFragment.tvDesc = null;
            seriesDetailFragment.tvTitle = null;
            seriesDetailFragment.appBar = null;
            this.f28671c.setOnClickListener(null);
            this.f28671c = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
