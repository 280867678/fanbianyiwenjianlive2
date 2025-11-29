package com.slzhibo.library.p018ui.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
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
import com.slzhibo.library.model.BannerEntity;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.model.event.AttentionEvent;
import com.slzhibo.library.model.event.BaseEvent;
import com.slzhibo.library.model.event.ListDataUpdateEvent;
import com.slzhibo.library.model.event.LoginEvent;
import com.slzhibo.library.model.event.LogoutEvent;
import com.slzhibo.library.p018ui.activity.shelf.HJProductBuyDetailActivity;
import com.slzhibo.library.p018ui.activity.shelf.HJProductDynamicActivity;
import com.slzhibo.library.p018ui.adapter.HomeLiveAllAdapter;
import com.slzhibo.library.p018ui.adapter.RecommendAdapter;
import com.slzhibo.library.p018ui.fragment.HomeAttentionFragment;
import com.slzhibo.library.p018ui.view.divider.RVDividerLiveAll;
import com.slzhibo.library.p018ui.view.divider.RVDividerRecommendGrid;
import com.slzhibo.library.p018ui.view.emptyview.AttentionEmptyView;
import com.slzhibo.library.p018ui.view.emptyview.RecyclerEmptyView;
import com.slzhibo.library.p018ui.view.headview.RecommendHeadView;
import com.slzhibo.library.p018ui.view.widget.StateView;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import p067e.p304t.p305a.p316h.p327e.HomeAttentionPresenter;
import p067e.p304t.p305a.p316h.p328f.p341g.IHomeAttentionView;
import p067e.p304t.p305a.p432i.DBUtils;
import p067e.p304t.p305a.p432i.LogEventUtils;

/* renamed from: com.slzhibo.library.ui.fragment.HomeAttentionFragment */
/* loaded from: classes2.dex */
public class HomeAttentionFragment extends BaseFragment<HomeAttentionPresenter> implements IHomeAttentionView {

    /* renamed from: b */
    public SmartRefreshLayout f5749b;

    /* renamed from: c */
    public RecyclerView f5750c;

    /* renamed from: d */
    public RecyclerView f5751d;

    /* renamed from: e */
    public HomeLiveAllAdapter f5752e;

    /* renamed from: g */
    public RecommendAdapter f5754g;

    /* renamed from: h */
    public AttentionEmptyView f5755h;

    /* renamed from: j */
    public RVDividerLiveAll f5757j;

    /* renamed from: f */
    public List<LiveEntity> f5753f = new ArrayList();

    /* renamed from: i */
    public boolean f5756i = false;

    /* renamed from: com.slzhibo.library.ui.fragment.HomeAttentionFragment$a */
    /* loaded from: classes2.dex */
    public class C2259a implements OnRefreshLoadMoreListener {
        public C2259a() {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener
        public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
            HomeAttentionFragment.m16820a(HomeAttentionFragment.this);
            HomeAttentionFragment.this.m16813a(false, false);
        }

        @Override // com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
        public void onRefresh(@NonNull RefreshLayout refreshLayout) {
            refreshLayout.resetNoMoreData();
            HomeAttentionFragment.this.pageNum = 1;
            HomeAttentionFragment.this.m16813a(false, true);
            refreshLayout.finishRefresh();
        }
    }

    /* renamed from: com.slzhibo.library.ui.fragment.HomeAttentionFragment$b */
    /* loaded from: classes2.dex */
    public class C2260b implements BaseQuickAdapter.OnItemChildClickListener {
        public C2260b() {
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemChildClickListener
        public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
            LiveEntity liveEntity = (LiveEntity) baseQuickAdapter.getItem(i);
            if (liveEntity != null) {
                List<BannerEntity> list = liveEntity.bannerList;
                int id = view.getId();
                if (id == R$id.tv_dynamic_more) {
                    HomeAttentionFragment.this.startActivity(HJProductDynamicActivity.class);
                } else if (id == R$id.tv_dynamic_content) {
                    HomeAttentionFragment.this.m16815a(list, 0);
                } else if (id == R$id.tv_dynamic_content_2) {
                    HomeAttentionFragment.this.m16815a(list, 1);
                }
            }
        }
    }

    /* renamed from: a */
    public static /* synthetic */ int m16820a(HomeAttentionFragment homeAttentionFragment) {
        int i = homeAttentionFragment.pageNum;
        homeAttentionFragment.pageNum = i + 1;
        return i;
    }

    /* renamed from: a */
    public static /* synthetic */ int m16814a(boolean z, int i, GridLayoutManager gridLayoutManager, int i2) {
        return (!z || i2 != i) ? 1 : 2;
    }

    public static HomeAttentionFragment newInstance() {
        Bundle bundle = new Bundle();
        HomeAttentionFragment homeAttentionFragment = new HomeAttentionFragment();
        homeAttentionFragment.setArguments(bundle);
        return homeAttentionFragment;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IHomeAttentionView
    /* renamed from: C */
    public void mo2986C() {
        this.f5750c.setVisibility(4);
        this.f5751d.setVisibility(0);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IHomeAttentionView
    /* renamed from: a */
    public void mo2985a() {
    }

    /* renamed from: b */
    public /* synthetic */ void m16812b(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        AnchorEntity anchorEntity;
        if (view.getId() == R$id.tv_attention && (anchorEntity = (AnchorEntity) baseQuickAdapter.getItem(i)) != null && AppUtils.isAttentionUser(this.mContext, anchorEntity.anchor_id)) {
            boolean z = !view.isSelected() ? 1 : 0;
            view.setSelected(z);
            showToast(z ? R$string.fq_text_attention_success : R$string.fq_text_attention_cancel_success);
            ((HomeAttentionPresenter) this.mPresenter).m4189a(anchorEntity.anchor_id, z ? 1 : 0);
            LogEventUtils.m1169a(anchorEntity.openId, anchorEntity.appId, getString(R$string.fq_home_attention), anchorEntity.expGrade, anchorEntity.nickname, getString(R$string.fq_attention_list), z, anchorEntity.liveId);
            DBUtils.m1551a(anchorEntity.anchor_id, z);
        }
    }

    /* renamed from: c */
    public /* synthetic */ void m16811c(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        AnchorEntity anchorEntity = (AnchorEntity) baseQuickAdapter.getItem(i);
        if (anchorEntity != null) {
            AppUtils.startSLLiveActivity(this.mContext, AppUtils.formatLiveEntity(anchorEntity), "2", getString(R$string.fq_live_enter_source_attention_hot));
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IHomeAttentionView
    /* renamed from: f */
    public void mo2982f(boolean z) {
        if (!z) {
            this.f5749b.finishLoadMore();
        }
        ((HomeAttentionPresenter) this.mPresenter).m4192a(this.mStateView, false);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.f5756i = bundle.getBoolean(ConstantUtils.RESULT_FLAG, false);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public int getLayoutId() {
        return R$layout.fq_fragment_home_attention;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public String getPageStayTimerType() {
        return getString(R$string.fq_attention_list);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initListener(View view) {
        super.initListener(view);
        this.mStateView.setOnRetryClickListener(new StateView.AbstractC2856e() { // from class: e.t.a.h.c.n
            @Override // com.slzhibo.library.p018ui.view.widget.StateView.AbstractC2856e
            /* renamed from: a */
            public final void mo3390a() {
                HomeAttentionFragment.this.m16808t();
            }
        });
        this.f5749b.setOnRefreshLoadMoreListener(new C2259a());
        this.f5752e.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: e.t.a.h.c.k
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view2, int i) {
                HomeAttentionFragment.this.m16816a(baseQuickAdapter, view2, i);
            }
        });
        this.f5752e.setOnItemChildClickListener(new C2260b());
        this.f5754g.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: e.t.a.h.c.o
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view2, int i) {
                HomeAttentionFragment.this.m16812b(baseQuickAdapter, view2, i);
            }
        });
        this.f5754g.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: e.t.a.h.c.m
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view2, int i) {
                HomeAttentionFragment.this.m16811c(baseQuickAdapter, view2, i);
            }
        });
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initView(View view, @Nullable Bundle bundle) {
        this.f5749b = (SmartRefreshLayout) view.findViewById(R$id.refreshLayout);
        this.f5750c = (RecyclerView) view.findViewById(R$id.recycler_view);
        this.f5751d = (RecyclerView) view.findViewById(R$id.recycler_view_recommend);
        m16810q();
        m16809r();
        if (this.f5756i) {
            m16813a(true, true);
        }
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public View injectStateView(View view) {
        return view.findViewById(R$id.fl_content_view);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public boolean isEnablePageStayReport() {
        return true;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void onEventMainThread(BaseEvent baseEvent) {
        if (baseEvent instanceof ListDataUpdateEvent) {
            if (!((ListDataUpdateEvent) baseEvent).isAutoRefresh) {
                m16813a(true, true);
            } else if (getUserVisibleHint()) {
                m16813a(true, true);
            }
        } else if (baseEvent instanceof AttentionEvent) {
            this.pageNum = 1;
            ((HomeAttentionPresenter) this.mPresenter).m4193a(this.mStateView, this.pageNum, true, true, bindToLifecycle());
        } else if (baseEvent instanceof LoginEvent) {
            this.pageNum = 1;
            ((HomeAttentionPresenter) this.mPresenter).m4193a(this.mStateView, this.pageNum, true, true, bindToLifecycle());
        } else if (baseEvent instanceof LogoutEvent) {
            this.f5750c.setVisibility(4);
            this.f5751d.setVisibility(0);
            this.f5749b.setEnableLoadMore(false);
            this.pageNum = 1;
            ((HomeAttentionPresenter) this.mPresenter).m4192a(this.mStateView, true);
        }
    }

    /* renamed from: q */
    public final void m16810q() {
        this.f5752e = new HomeLiveAllAdapter(this.f5753f);
        this.f5750c.setHasFixedSize(true);
        this.f5750c.setAdapter(this.f5752e);
        this.f5750c.setLayoutManager(new GridLayoutManager(this.mContext, 2));
        this.f5752e.bindToRecyclerView(this.f5750c);
        this.f5752e.setEmptyView(new RecyclerEmptyView(this.mContext));
    }

    /* renamed from: r */
    public final void m16809r() {
        this.f5755h = new AttentionEmptyView(this.mContext);
        this.f5751d.setLayoutManager(new GridLayoutManager(this.mContext, 3));
        this.f5751d.addItemDecoration(new RVDividerRecommendGrid(this.mContext, R$color.fq_colorWhite));
        this.f5754g = new RecommendAdapter(R$layout.fq_item_list_recommend);
        this.f5751d.setAdapter(this.f5754g);
        this.f5754g.bindToRecyclerView(this.f5751d);
        this.f5754g.setEmptyView(this.f5755h);
        this.f5754g.addHeaderView(new RecommendHeadView(this.mContext));
    }

    /* renamed from: t */
    public /* synthetic */ void m16808t() {
        this.pageNum = 1;
        m16813a(true, true);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public HomeAttentionPresenter createPresenter() {
        return new HomeAttentionPresenter(this.mContext, this);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IHomeAttentionView
    /* renamed from: c */
    public void mo2983c(List<AnchorEntity> list) {
        this.f5750c.setVisibility(4);
        boolean z = false;
        this.f5751d.setVisibility(0);
        this.f5749b.setEnableLoadMore(false);
        if (list != null) {
            if (list.size() > 0) {
                z = true;
            }
            this.f5755h.m14621a(!z);
            this.f5754g.setNewData(list);
        }
    }

    public static HomeAttentionFragment newInstance(boolean z) {
        Bundle bundle = new Bundle();
        HomeAttentionFragment homeAttentionFragment = new HomeAttentionFragment();
        bundle.putBoolean(ConstantUtils.RESULT_FLAG, z);
        homeAttentionFragment.setArguments(bundle);
        return homeAttentionFragment;
    }

    /* renamed from: a */
    public final void m16813a(boolean z, boolean z2) {
        if (AppUtils.isConsumptionPermissionUser()) {
            ((HomeAttentionPresenter) this.mPresenter).m4193a(this.mStateView, this.pageNum, z, z2, bindToLifecycle());
        } else {
            ((HomeAttentionPresenter) this.mPresenter).m4192a(this.mStateView, z);
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m16816a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        LiveEntity liveEntity = (LiveEntity) baseQuickAdapter.getItem(i);
        if (liveEntity != null && liveEntity.isToLiveRoomByItemType()) {
            AppUtils.startSLLiveActivity(this.mContext, liveEntity, "2", getString(R$string.fq_attention_list));
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IHomeAttentionView
    /* renamed from: a */
    public void mo2984a(List<LiveEntity> list, final boolean z, boolean z2, boolean z3, final int i) {
        if (list == null || list.size() == 0) {
            this.f5750c.setVisibility(4);
            this.f5751d.setVisibility(0);
            ((HomeAttentionPresenter) this.mPresenter).m4192a(this.mStateView, false);
            return;
        }
        this.f5750c.setVisibility(0);
        this.f5751d.setVisibility(4);
        this.f5749b.setEnableLoadMore(true);
        if (z3) {
            if (this.f5757j == null) {
                this.f5757j = new RVDividerLiveAll(this.mContext, R$color.fq_colorWhite);
            }
            this.f5757j.m14638a(z);
            this.f5757j.m14639a(i);
            if (this.f5750c.getItemDecorationCount() > 0) {
                this.f5750c.removeItemDecoration(this.f5757j);
            }
            this.f5750c.addItemDecoration(this.f5757j);
            this.f5752e.setSpanSizeLookup(new BaseQuickAdapter.SpanSizeLookup() { // from class: e.t.a.h.c.l
                @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.SpanSizeLookup
                public final int getSpanSize(GridLayoutManager gridLayoutManager, int i2) {
                    return HomeAttentionFragment.m16814a(z, i, gridLayoutManager, i2);
                }
            });
            this.f5752e.setNewData(list);
        } else {
            this.f5752e.addData((Collection) list);
        }
        AppUtils.updateRefreshLayoutFinishStatus(this.f5749b, z2, z3);
    }

    /* renamed from: a */
    public final void m16815a(List<BannerEntity> list, int i) {
        String str;
        if (list != null && !list.isEmpty()) {
            if (i == 0) {
                str = list.get(0).f4626id;
            } else {
                str = (i != 1 || list.size() < 2) ? "" : list.get(1).f4626id;
            }
            if (!TextUtils.isEmpty(str)) {
                Intent intent = new Intent(this.mContext, HJProductBuyDetailActivity.class);
                intent.putExtra(ConstantUtils.RESULT_ID, str);
                startActivity(intent);
            }
        }
    }
}
