package com.slzhibo.library.p018ui.fragment;

import android.content.Context;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.p004v7.widget.DefaultItemAnimator;
import android.support.p004v7.widget.GridLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.model.event.BaseEvent;
import com.slzhibo.library.model.event.SearchEvent;
import com.slzhibo.library.p018ui.adapter.HomeLiveAdapter;
import com.slzhibo.library.p018ui.fragment.SearchAllFragment;
import com.slzhibo.library.p018ui.view.divider.RVDividerLive;
import com.slzhibo.library.p018ui.view.emptyview.RecyclerEmptyView;
import com.slzhibo.library.p018ui.view.headview.SearchAllHeadView;
import com.slzhibo.library.p018ui.view.widget.StateView;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import java.util.Collection;
import java.util.List;
import p067e.p304t.p305a.p316h.p327e.SearchAllPresenter;
import p067e.p304t.p305a.p316h.p328f.p341g.ISearchAllView;
import p067e.p304t.p305a.p432i.LogEventUtils;

/* renamed from: com.slzhibo.library.ui.fragment.SearchAllFragment */
/* loaded from: classes2.dex */
public class SearchAllFragment extends BaseFragment<SearchAllPresenter> implements ISearchAllView {

    /* renamed from: b */
    public SmartRefreshLayout f5869b;

    /* renamed from: c */
    public RecyclerView f5870c;

    /* renamed from: d */
    public RecyclerEmptyView f5871d;

    /* renamed from: e */
    public HomeLiveAdapter f5872e;

    /* renamed from: f */
    public SearchAllHeadView f5873f;

    /* renamed from: g */
    public String f5874g = "";

    /* renamed from: h */
    public AbstractC2280a f5875h;

    /* renamed from: i */
    public boolean f5876i;

    /* renamed from: j */
    public SearchEvent f5877j;

    /* renamed from: com.slzhibo.library.ui.fragment.SearchAllFragment$a */
    /* loaded from: classes2.dex */
    public interface AbstractC2280a {
        /* renamed from: e */
        void mo16671e(int i);
    }

    public static SearchAllFragment newInstance() {
        Bundle bundle = new Bundle();
        SearchAllFragment searchAllFragment = new SearchAllFragment();
        searchAllFragment.setArguments(bundle);
        return searchAllFragment;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.ISearchAllView
    /* renamed from: R */
    public void mo2981R() {
        this.pageNum = 1;
        ((SearchAllPresenter) this.mPresenter).m3977a(this.mStateView, this.f5874g, this.pageNum, true, true);
    }

    /* renamed from: a */
    public /* synthetic */ void m16679a(View view) {
        AbstractC2280a aVar = this.f5875h;
        if (aVar != null) {
            aVar.mo16671e(1);
        }
    }

    /* renamed from: b */
    public /* synthetic */ void m16675b(View view) {
        AbstractC2280a aVar = this.f5875h;
        if (aVar != null) {
            aVar.mo16671e(2);
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.ISearchAllView
    /* renamed from: d */
    public void mo2980d(List<LiveEntity> list, boolean z, boolean z2) {
        boolean z3 = true;
        if (z2) {
            this.f5872e.setNewData(list);
            this.f5873f.setHideLiveBg(list.size() == 0);
        } else {
            this.f5872e.addData((Collection) list);
        }
        AppUtils.updateRefreshLayoutFinishStatus(this.f5869b, z, z2);
        int i = 4;
        this.f5871d.setVisibility((this.f5873f.m14472c() || !(list == null || list.size() == 0)) ? 4 : 0);
        RecyclerView recyclerView = this.f5870c;
        if (this.f5873f.m14472c() || (list != null && list.size() > 0)) {
            i = 0;
        }
        recyclerView.setVisibility(i);
        if (!this.f5876i && list.size() <= 0) {
            z3 = false;
        }
        SearchEvent searchEvent = this.f5877j;
        LogEventUtils.m1167a(z3, searchEvent.isHistory, searchEvent.isRecommend, this.f5874g);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public int getLayoutId() {
        return R$layout.fq_fragment_search_all;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initListener(View view) {
        super.initListener(view);
        this.mStateView.setOnRetryClickListener(new StateView.AbstractC2856e() { // from class: e.t.a.h.c.x0
            @Override // com.slzhibo.library.p018ui.view.widget.StateView.AbstractC2856e
            /* renamed from: a */
            public final void mo3390a() {
                SearchAllFragment.this.m16672r();
            }
        });
        this.f5869b.setOnRefreshListener(new OnRefreshListener() { // from class: e.t.a.h.c.w0
            @Override // com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
            public final void onRefresh(RefreshLayout refreshLayout) {
                SearchAllFragment.this.m16677a(refreshLayout);
            }
        }).setOnLoadMoreListener(new OnLoadMoreListener() { // from class: e.t.a.h.c.t0
            @Override // com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener
            public final void onLoadMore(RefreshLayout refreshLayout) {
                SearchAllFragment.this.m16674b(refreshLayout);
            }
        });
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initView(View view, @Nullable Bundle bundle) {
        this.f5869b = (SmartRefreshLayout) view.findViewById(R$id.refreshLayout);
        this.f5870c = (RecyclerView) view.findViewById(R$id.recycler_view);
        this.f5871d = (RecyclerEmptyView) view.findViewById(R$id.empty_view);
        this.f5869b.setEnableRefresh(false);
        this.f5869b.setEnableLoadMore(false);
        m16673q();
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public View injectStateView(View view) {
        return view.findViewById(R$id.fl_content_view);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.ISearchAllView
    /* renamed from: k */
    public void mo2979k(List<AnchorEntity> list) {
        if (list != null) {
            this.f5873f.m14474a(list, this.f5874g);
            boolean z = false;
            this.f5873f.setHideAnchorBg(list.size() == 0);
            if (list.size() > 0) {
                z = true;
            }
            this.f5876i = z;
            this.pageNum = 1;
            ((SearchAllPresenter) this.mPresenter).m3977a(this.mStateView, this.f5874g, this.pageNum, true, true);
        }
    }

    @Override // com.slzhibo.library.base.BaseFragment, android.support.p001v4.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        if (context instanceof AbstractC2280a) {
            this.f5875h = (AbstractC2280a) context;
        }
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void onEventMainThreadSticky(BaseEvent baseEvent) {
        super.onEventMainThreadSticky(baseEvent);
        if (baseEvent instanceof SearchEvent) {
            this.f5877j = (SearchEvent) baseEvent;
            this.f5874g = this.f5877j.keyword;
            StateView stateView = this.mStateView;
            if (stateView != null) {
                stateView.m14289c();
            }
            ((SearchAllPresenter) this.mPresenter).m3975a(this.f5874g);
        }
    }

    @Override // p067e.p304t.p305a.p311e.BaseView
    public void onResultError(int i) {
    }

    /* renamed from: q */
    public final void m16673q() {
        ((DefaultItemAnimator) this.f5870c.getItemAnimator()).setSupportsChangeAnimations(false);
        this.f5873f = new SearchAllHeadView(this.mContext);
        this.f5872e = new HomeLiveAdapter(this, R$layout.fq_item_list_live_view_new);
        this.f5870c.setLayoutManager(new GridLayoutManager(this.mContext, 2));
        this.f5870c.setHasFixedSize(true);
        this.f5870c.addItemDecoration(new RVDividerLive(this.mContext, R$color.fq_colorWhite, true, true));
        this.f5870c.setAdapter(this.f5872e);
        this.f5872e.bindToRecyclerView(this.f5870c);
        this.f5872e.addHeaderView(this.f5873f);
        this.f5872e.setHeaderAndEmpty(true);
        this.f5873f.findViewById(R$id.tv_anchor_all).setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.c.u0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SearchAllFragment.this.m16679a(view);
            }
        });
        this.f5873f.findViewById(R$id.tv_live_all).setOnClickListener(new View.OnClickListener() { // from class: e.t.a.h.c.s0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SearchAllFragment.this.m16675b(view);
            }
        });
        this.f5872e.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: e.t.a.h.c.y0
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                SearchAllFragment.this.m16676a(baseQuickAdapter, view, i);
            }
        });
        this.f5873f.setAnchorItemClickListener(new SearchAllHeadView.AbstractC2820b() { // from class: e.t.a.h.c.v0
            @Override // com.slzhibo.library.p018ui.view.headview.SearchAllHeadView.AbstractC2820b
            /* renamed from: a */
            public final void mo4289a(AnchorEntity anchorEntity, int i) {
                SearchAllFragment.this.m16678a(anchorEntity, i);
            }
        });
    }

    /* renamed from: r */
    public /* synthetic */ void m16672r() {
        if (!TextUtils.isEmpty(this.f5874g)) {
            ((SearchAllPresenter) this.mPresenter).m3975a(this.f5874g);
        }
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public SearchAllPresenter createPresenter() {
        return new SearchAllPresenter(this.mContext, this);
    }

    /* renamed from: a */
    public /* synthetic */ void m16676a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        LiveEntity liveEntity = (LiveEntity) baseQuickAdapter.getItem(i);
        if (liveEntity != null) {
            liveEntity.chargeType = "";
            LogEventUtils.m1172a(liveEntity.openId, liveEntity.appId, liveEntity.nickname, this.f5874g);
            AppUtils.startSLLiveActivity(this.mContext, liveEntity, "2", getString(R$string.fq_live_enter_source_search));
        }
    }

    /* renamed from: b */
    public /* synthetic */ void m16674b(RefreshLayout refreshLayout) {
        this.pageNum++;
        ((SearchAllPresenter) this.mPresenter).m3977a(this.mStateView, this.f5874g, this.pageNum, false, false);
        this.f5869b.finishLoadMore();
    }

    /* renamed from: a */
    public /* synthetic */ void m16678a(AnchorEntity anchorEntity, int i) {
        if (anchorEntity != null) {
            LogEventUtils.m1172a(anchorEntity.openId, anchorEntity.appId, anchorEntity.nickname, this.f5874g);
            AppUtils.startSLLiveActivity(this.mContext, AppUtils.formatLiveEntity(anchorEntity), "2", getString(R$string.fq_live_enter_source_search));
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m16677a(RefreshLayout refreshLayout) {
        this.f5869b.finishRefresh();
    }
}
