package com.slzhibo.library.p018ui.fragment;

import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.p004v7.widget.GridLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.view.View;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.model.event.BaseEvent;
import com.slzhibo.library.model.event.SearchEvent;
import com.slzhibo.library.p018ui.adapter.HomeLiveAdapter;
import com.slzhibo.library.p018ui.fragment.SearchLiveFragment;
import com.slzhibo.library.p018ui.view.divider.RVDividerLive;
import com.slzhibo.library.p018ui.view.emptyview.RecyclerEmptyView;
import com.slzhibo.library.p018ui.view.widget.StateView;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import java.util.Collection;
import java.util.List;
import p067e.p304t.p305a.p316h.p327e.SearchLivePresenter;
import p067e.p304t.p305a.p316h.p328f.p341g.ISearchLiveView;
import p067e.p304t.p305a.p432i.LogEventUtils;

/* renamed from: com.slzhibo.library.ui.fragment.SearchLiveFragment */
/* loaded from: classes2.dex */
public class SearchLiveFragment extends BaseFragment<SearchLivePresenter> implements ISearchLiveView {

    /* renamed from: b */
    public SmartRefreshLayout f5883b;

    /* renamed from: c */
    public RecyclerView f5884c;

    /* renamed from: d */
    public HomeLiveAdapter f5885d;

    /* renamed from: e */
    public String f5886e = "";

    /* renamed from: com.slzhibo.library.ui.fragment.SearchLiveFragment$a */
    /* loaded from: classes2.dex */
    public class C2282a implements OnRefreshLoadMoreListener {
        public C2282a() {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener
        public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
            SearchLiveFragment.m16656a(SearchLiveFragment.this);
            ((SearchLivePresenter) SearchLiveFragment.this.mPresenter).m3937a(SearchLiveFragment.this.mStateView, SearchLiveFragment.this.f5886e, SearchLiveFragment.this.pageNum, false, false);
        }

        @Override // com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
        public void onRefresh(@NonNull RefreshLayout refreshLayout) {
            refreshLayout.resetNoMoreData();
            SearchLiveFragment.this.pageNum = 1;
            ((SearchLivePresenter) SearchLiveFragment.this.mPresenter).m3937a(SearchLiveFragment.this.mStateView, SearchLiveFragment.this.f5886e, SearchLiveFragment.this.pageNum, false, true);
            refreshLayout.finishRefresh();
        }
    }

    /* renamed from: a */
    public static /* synthetic */ int m16656a(SearchLiveFragment searchLiveFragment) {
        int i = searchLiveFragment.pageNum;
        searchLiveFragment.pageNum = i + 1;
        return i;
    }

    public static SearchLiveFragment newInstance() {
        Bundle bundle = new Bundle();
        SearchLiveFragment searchLiveFragment = new SearchLiveFragment();
        searchLiveFragment.setArguments(bundle);
        return searchLiveFragment;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public int getLayoutId() {
        return R$layout.fq_fragment_home_sort;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initListener(View view) {
        super.initListener(view);
        this.mStateView.setOnRetryClickListener(new StateView.AbstractC2856e() { // from class: e.t.a.h.c.d1
            @Override // com.slzhibo.library.p018ui.view.widget.StateView.AbstractC2856e
            /* renamed from: a */
            public final void mo3390a() {
                SearchLiveFragment.this.m16645r();
            }
        });
        this.f5883b.setOnRefreshLoadMoreListener(new C2282a());
        this.f5885d.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: e.t.a.h.c.c1
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view2, int i) {
                SearchLiveFragment.this.m16654a(baseQuickAdapter, view2, i);
            }
        });
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initView(View view, @Nullable Bundle bundle) {
        this.f5883b = (SmartRefreshLayout) view.findViewById(R$id.refreshLayout);
        this.f5884c = (RecyclerView) view.findViewById(R$id.recycler_view);
        m16646q();
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public View injectStateView(View view) {
        return view.findViewById(R$id.fl_content_view);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void onEventMainThreadSticky(BaseEvent baseEvent) {
        super.onEventMainThreadSticky(baseEvent);
        if (baseEvent instanceof SearchEvent) {
            this.f5886e = ((SearchEvent) baseEvent).keyword;
            this.f5883b.resetNoMoreData();
            this.pageNum = 1;
            ((SearchLivePresenter) this.mPresenter).m3937a(this.mStateView, this.f5886e, this.pageNum, true, true);
        }
    }

    /* renamed from: q */
    public final void m16646q() {
        this.f5885d = new HomeLiveAdapter(this, R$layout.fq_item_list_live_view_new);
        this.f5884c.setLayoutManager(new GridLayoutManager(this.mContext, 2));
        this.f5884c.setHasFixedSize(true);
        this.f5884c.addItemDecoration(new RVDividerLive(this.mContext, R$color.fq_colorWhite));
        this.f5884c.setAdapter(this.f5885d);
        this.f5885d.bindToRecyclerView(this.f5884c);
        this.f5885d.setEmptyView(new RecyclerEmptyView(this.mContext, 31));
    }

    /* renamed from: r */
    public /* synthetic */ void m16645r() {
        this.pageNum = 1;
        ((SearchLivePresenter) this.mPresenter).m3937a(this.mStateView, this.f5886e, this.pageNum, true, true);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public SearchLivePresenter createPresenter() {
        return new SearchLivePresenter(this.mContext, this);
    }

    /* renamed from: a */
    public /* synthetic */ void m16654a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        LiveEntity liveEntity = (LiveEntity) baseQuickAdapter.getItem(i);
        if (liveEntity != null) {
            liveEntity.chargeType = "";
            LogEventUtils.m1172a(liveEntity.openId, liveEntity.appId, liveEntity.nickname, this.f5886e);
            AppUtils.startSLLiveActivity(this.mContext, liveEntity, "2", getString(R$string.fq_live_enter_source_search));
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.ISearchLiveView
    /* renamed from: a */
    public void mo2967a(List<LiveEntity> list, boolean z, boolean z2) {
        if (z2) {
            this.f5885d.setNewData(list);
        } else {
            this.f5885d.addData((Collection) list);
        }
        AppUtils.updateRefreshLayoutFinishStatus(this.f5883b, z, z2);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.ISearchLiveView
    /* renamed from: a */
    public void mo2966a(boolean z) {
        if (!z) {
            this.f5883b.finishLoadMore();
        }
    }
}
