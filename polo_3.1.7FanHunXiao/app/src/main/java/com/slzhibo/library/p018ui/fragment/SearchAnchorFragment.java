package com.slzhibo.library.p018ui.fragment;

import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.p004v7.widget.DefaultItemAnimator;
import android.support.p004v7.widget.LinearLayoutManager;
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
import com.slzhibo.library.model.event.AttentionEvent;
import com.slzhibo.library.model.event.BaseEvent;
import com.slzhibo.library.model.event.SearchEvent;
import com.slzhibo.library.p018ui.adapter.SearchAnchorAdapter;
import com.slzhibo.library.p018ui.fragment.SearchAnchorFragment;
import com.slzhibo.library.p018ui.view.divider.RVDividerLinear;
import com.slzhibo.library.p018ui.view.emptyview.RecyclerEmptyView;
import com.slzhibo.library.p018ui.view.widget.StateView;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import java.util.Collection;
import java.util.List;
import p067e.p304t.p305a.p316h.p327e.SearchAnchorPresenter;
import p067e.p304t.p305a.p316h.p328f.p341g.ISearchAnchorView;
import p067e.p304t.p305a.p432i.DBUtils;
import p067e.p304t.p305a.p432i.LogEventUtils;
import p522h.p523a.p524a.EventBus;

/* renamed from: com.slzhibo.library.ui.fragment.SearchAnchorFragment */
/* loaded from: classes2.dex */
public class SearchAnchorFragment extends BaseFragment<SearchAnchorPresenter> implements ISearchAnchorView {

    /* renamed from: b */
    public SmartRefreshLayout f5878b;

    /* renamed from: c */
    public RecyclerView f5879c;

    /* renamed from: d */
    public SearchAnchorAdapter f5880d;

    /* renamed from: e */
    public String f5881e = "";

    /* renamed from: com.slzhibo.library.ui.fragment.SearchAnchorFragment$a */
    /* loaded from: classes2.dex */
    public class C2281a implements OnRefreshLoadMoreListener {
        public C2281a() {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener
        public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
            SearchAnchorFragment.m16669a(SearchAnchorFragment.this);
            ((SearchAnchorPresenter) SearchAnchorFragment.this.mPresenter).m3951a(SearchAnchorFragment.this.mStateView, SearchAnchorFragment.this.f5881e, SearchAnchorFragment.this.pageNum, false, false);
        }

        @Override // com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
        public void onRefresh(@NonNull RefreshLayout refreshLayout) {
            refreshLayout.resetNoMoreData();
            SearchAnchorFragment.this.pageNum = 1;
            ((SearchAnchorPresenter) SearchAnchorFragment.this.mPresenter).m3951a(SearchAnchorFragment.this.mStateView, SearchAnchorFragment.this.f5881e, SearchAnchorFragment.this.pageNum, false, true);
            refreshLayout.finishRefresh();
        }
    }

    /* renamed from: a */
    public static /* synthetic */ int m16669a(SearchAnchorFragment searchAnchorFragment) {
        int i = searchAnchorFragment.pageNum;
        searchAnchorFragment.pageNum = i + 1;
        return i;
    }

    public static SearchAnchorFragment newInstance() {
        Bundle bundle = new Bundle();
        SearchAnchorFragment searchAnchorFragment = new SearchAnchorFragment();
        searchAnchorFragment.setArguments(bundle);
        return searchAnchorFragment;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public int getLayoutId() {
        return R$layout.fq_fragment_home_sort;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initListener(View view) {
        super.initListener(view);
        this.mStateView.setOnRetryClickListener(new StateView.AbstractC2856e() { // from class: e.t.a.h.c.a1
            @Override // com.slzhibo.library.p018ui.view.widget.StateView.AbstractC2856e
            /* renamed from: a */
            public final void mo3390a() {
                SearchAnchorFragment.this.m16657r();
            }
        });
        this.f5878b.setOnRefreshLoadMoreListener(new C2281a());
        this.f5880d.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: e.t.a.h.c.z0
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view2, int i) {
                SearchAnchorFragment.this.m16667a(baseQuickAdapter, view2, i);
            }
        });
        this.f5880d.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: e.t.a.h.c.b1
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view2, int i) {
                SearchAnchorFragment.this.m16665b(baseQuickAdapter, view2, i);
            }
        });
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initView(View view, @Nullable Bundle bundle) {
        this.f5878b = (SmartRefreshLayout) view.findViewById(R$id.refreshLayout);
        this.f5879c = (RecyclerView) view.findViewById(R$id.recycler_view);
        m16658q();
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public View injectStateView(View view) {
        return view.findViewById(R$id.fl_content_view);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void onEventMainThreadSticky(BaseEvent baseEvent) {
        super.onEventMainThreadSticky(baseEvent);
        if (baseEvent instanceof SearchEvent) {
            this.f5881e = ((SearchEvent) baseEvent).keyword;
            if (!TextUtils.isEmpty(this.f5881e)) {
                this.f5880d.m16897a(this.f5881e);
                this.f5878b.resetNoMoreData();
                this.pageNum = 1;
                ((SearchAnchorPresenter) this.mPresenter).m3951a(this.mStateView, this.f5881e, this.pageNum, true, true);
            }
        }
    }

    @Override // p067e.p304t.p305a.p311e.BaseView
    public void onResultError(int i) {
    }

    /* renamed from: q */
    public final void m16658q() {
        ((DefaultItemAnimator) this.f5879c.getItemAnimator()).setSupportsChangeAnimations(false);
        this.f5879c.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.f5879c.addItemDecoration(new RVDividerLinear(this.mContext, R$color.fq_view_divider_color));
        this.f5880d = new SearchAnchorAdapter(this, R$layout.fq_item_list_search_attention);
        this.f5879c.setAdapter(this.f5880d);
        this.f5880d.bindToRecyclerView(this.f5879c);
        this.f5880d.setEmptyView(new RecyclerEmptyView(this.mContext, 30));
    }

    /* renamed from: r */
    public /* synthetic */ void m16657r() {
        this.pageNum = 1;
        ((SearchAnchorPresenter) this.mPresenter).m3951a(this.mStateView, this.f5881e, this.pageNum, true, true);
    }

    /* renamed from: b */
    public /* synthetic */ void m16665b(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        AnchorEntity anchorEntity;
        if (view.getId() == R$id.tv_attention && (anchorEntity = (AnchorEntity) baseQuickAdapter.getItem(i)) != null && AppUtils.isAttentionUser(this.mContext, anchorEntity.userId)) {
            m16670a(anchorEntity, view);
        }
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public SearchAnchorPresenter createPresenter() {
        return new SearchAnchorPresenter(this.mContext, this);
    }

    /* renamed from: a */
    public /* synthetic */ void m16667a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        AnchorEntity anchorEntity = (AnchorEntity) baseQuickAdapter.getItem(i);
        LiveEntity formatLiveEntity = AppUtils.formatLiveEntity(anchorEntity);
        if (anchorEntity != null) {
            LogEventUtils.m1172a(anchorEntity.openId, anchorEntity.appId, anchorEntity.nickname, this.f5881e);
            AppUtils.startSLLiveActivity(this.mContext, formatLiveEntity, "2", getString(R$string.fq_live_enter_source_search));
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.ISearchAnchorView
    /* renamed from: a */
    public void mo2970a(List<AnchorEntity> list, boolean z, boolean z2) {
        if (z2) {
            this.f5880d.setNewData(list);
        } else {
            this.f5880d.addData((Collection) list);
        }
        AppUtils.updateRefreshLayoutFinishStatus(this.f5878b, z, z2);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.ISearchAnchorView
    /* renamed from: a */
    public void mo2971a() {
        EventBus.m309d().m312b(new AttentionEvent());
    }

    /* renamed from: a */
    public final void m16670a(AnchorEntity anchorEntity, View view) {
        boolean z = !AppUtils.isAttentionAnchor(anchorEntity.userId) ? 1 : 0;
        showToast(z ? R$string.fq_text_attention_success : R$string.fq_text_attention_cancel_success);
        view.setSelected(z);
        DBUtils.m1551a(anchorEntity.userId, z);
        ((SearchAnchorPresenter) this.mPresenter).m3949a(anchorEntity.userId, z ? 1 : 0);
        LogEventUtils.m1169a(anchorEntity.openId, anchorEntity.appId, getString(R$string.fq_home_hot), anchorEntity.expGrade, anchorEntity.nickname, getString(R$string.fq_live_enter_source_search), z, anchorEntity.liveId);
    }
}
