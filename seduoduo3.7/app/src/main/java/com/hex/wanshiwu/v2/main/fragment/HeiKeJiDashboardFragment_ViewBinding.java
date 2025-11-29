package com.hex.wanshiwu.v2.main.fragment;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.aiyouni.sdd67.R;
import com.jude.rollviewpager.RollPagerView;

/* renamed from: com.hex.wanshiwu.v2.main.fragment.HeiKeJiDashboardFragment_ViewBinding */
/* loaded from: classes2.dex */
public class HeiKeJiDashboardFragment_ViewBinding implements Unbinder {

    /* renamed from: a */
    public HeiKeJiDashboardFragment f29251a;

    @UiThread
    public HeiKeJiDashboardFragment_ViewBinding(HeiKeJiDashboardFragment heiKeJiDashboardFragment, View view) {
        this.f29251a = heiKeJiDashboardFragment;
        heiKeJiDashboardFragment.heikejiContainer = (RecyclerView) Utils.m36106b(view, R.id.niDongDeContainer, "field 'heikejiContainer'", RecyclerView.class);
        heiKeJiDashboardFragment.adView = (RollPagerView) Utils.m36106b(view, R.id.adContainer, "field 'adView'", RollPagerView.class);
        heiKeJiDashboardFragment.refreshContainer = (SwipeRefreshLayout) Utils.m36106b(view, R.id.refreshContainer, "field 'refreshContainer'", SwipeRefreshLayout.class);
        heiKeJiDashboardFragment.tips = (TextView) Utils.m36106b(view, R.id.tips, "field 'tips'", TextView.class);
        heiKeJiDashboardFragment.error_view = Utils.m36108a(view, R.id.error_view, "field 'error_view'");
    }

    @Override // butterknife.Unbinder
    @CallSuper
    /* renamed from: a */
    public void mo8934a() {
        HeiKeJiDashboardFragment heiKeJiDashboardFragment = this.f29251a;
        if (heiKeJiDashboardFragment != null) {
            this.f29251a = null;
            heiKeJiDashboardFragment.heikejiContainer = null;
            heiKeJiDashboardFragment.adView = null;
            heiKeJiDashboardFragment.refreshContainer = null;
            heiKeJiDashboardFragment.tips = null;
            heiKeJiDashboardFragment.error_view = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
