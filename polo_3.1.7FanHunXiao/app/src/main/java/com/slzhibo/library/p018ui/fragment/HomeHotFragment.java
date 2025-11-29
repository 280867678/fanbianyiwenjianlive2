package com.slzhibo.library.p018ui.fragment;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.p004v7.widget.DefaultItemAnimator;
import android.support.p004v7.widget.GridLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$dimen;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.BannerEntity;
import com.slzhibo.library.model.IndexRankEntity;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.model.LiveHelperAppConfigEntity;
import com.slzhibo.library.model.event.BaseEvent;
import com.slzhibo.library.model.event.LabelMenuEvent;
import com.slzhibo.library.model.event.ListDataUpdateEvent;
import com.slzhibo.library.p018ui.activity.home.AnchorAuthResultActivity;
import com.slzhibo.library.p018ui.adapter.HomeLiveAllAdapter;
import com.slzhibo.library.p018ui.fragment.HomeHotFragment;
import com.slzhibo.library.p018ui.view.dialog.alert.WarnDialog;
import com.slzhibo.library.p018ui.view.dialog.confirm.AnchorAuthDialog;
import com.slzhibo.library.p018ui.view.divider.RVDividerLive;
import com.slzhibo.library.p018ui.view.headview.HomeHotHeadView;
import com.slzhibo.library.p018ui.view.widget.StateView;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.CacheUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.TimeUnit;
import p067e.p099b.p100a.p102b.SPUtils;
import p067e.p304t.p305a.p316h.p327e.HomeHotPresenter;
import p067e.p304t.p305a.p316h.p328f.p341g.IHomeHotView;
import p067e.p304t.p305a.p316h.p328f.p352k.p353a0.p355c.RxView;
import p067e.p304t.p305a.p432i.AnimUtils;
import p067e.p304t.p305a.p432i.p437k0.PlayManager;
import p481f.p482a.Observable;
import p481f.p482a.ObservableTransformer;
import p481f.p482a.Observer;
import p481f.p482a.p501f0.Schedulers;
import p481f.p482a.p504x.p506c.AndroidSchedulers;
import p522h.p523a.p524a.EventBus;

/* renamed from: com.slzhibo.library.ui.fragment.HomeHotFragment */
/* loaded from: classes2.dex */
public class HomeHotFragment extends BaseFragment<HomeHotPresenter> implements IHomeHotView {

    /* renamed from: b */
    public SmartRefreshLayout f5760b;

    /* renamed from: c */
    public RecyclerView f5761c;

    /* renamed from: d */
    public ImageView f5762d;

    /* renamed from: e */
    public HomeHotHeadView f5763e;

    /* renamed from: f */
    public HomeLiveAllAdapter f5764f;

    /* renamed from: h */
    public PlayManager f5766h;

    /* renamed from: i */
    public int f5767i;

    /* renamed from: g */
    public List<LiveEntity> f5765g = new ArrayList();

    /* renamed from: j */
    public boolean f5768j = false;

    /* renamed from: com.slzhibo.library.ui.fragment.HomeHotFragment$a */
    /* loaded from: classes2.dex */
    public class C2261a extends SimpleRxObserver<Object> {
        public C2261a() {
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver
        public void accept(Object obj) {
            if (AppUtils.isLogin(HomeHotFragment.this.mContext)) {
                ((HomeHotPresenter) HomeHotFragment.this.mPresenter).m4154k();
            }
        }
    }

    /* renamed from: com.slzhibo.library.ui.fragment.HomeHotFragment$b */
    /* loaded from: classes2.dex */
    public class C2262b extends RecyclerView.OnScrollListener {
        public C2262b() {
        }

        /* renamed from: a */
        public /* synthetic */ void m16784a() {
            if (HomeHotFragment.this.f5766h != null) {
                HomeHotFragment.this.f5766h.m1285j();
                HomeHotFragment.this.f5766h.m1286i();
            }
        }

        @Override // android.support.p004v7.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int i) {
            if (i == 0) {
                recyclerView.postDelayed(new Runnable() { // from class: e.t.a.h.c.p
                    @Override // java.lang.Runnable
                    public final void run() {
                        HomeHotFragment.C2262b.this.m16784a();
                    }
                }, 500L);
            }
            if (HomeHotFragment.this.isAutoPreLoadingMore(recyclerView)) {
                HomeHotFragment.this.isLoadingMore = true;
                HomeHotFragment.m16794h(HomeHotFragment.this);
                ((HomeHotPresenter) HomeHotFragment.this.mPresenter).m4171a(HomeHotFragment.this.mStateView, HomeHotFragment.this.pageNum, false, false, HomeHotFragment.this.bindToLifecycle());
            }
            super.onScrollStateChanged(recyclerView, i);
        }

        @Override // android.support.p004v7.widget.RecyclerView.OnScrollListener
        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
            if (!HomeHotFragment.this.f5768j) {
                if (Math.abs(i2) > HomeHotFragment.this.f5767i) {
                    if (i2 > 0) {
                        HomeHotFragment.this.f5762d.setVisibility(4);
                    } else {
                        HomeHotFragment.this.f5762d.setVisibility(0);
                    }
                }
            }
            super.onScrolled(recyclerView, i, i2);
        }
    }

    /* renamed from: com.slzhibo.library.ui.fragment.HomeHotFragment$c */
    /* loaded from: classes2.dex */
    public class C2263c extends SimpleRxObserver<List<LiveEntity>> {
        public C2263c(Context context, boolean z) {
            super(context, z);
        }

        public void accept(List<LiveEntity> list) {
            HomeHotFragment.this.f5764f.addData((Collection) list);
        }
    }

    /* renamed from: h */
    public static /* synthetic */ int m16794h(HomeHotFragment homeHotFragment) {
        int i = homeHotFragment.pageNum;
        homeHotFragment.pageNum = i + 1;
        return i;
    }

    public static HomeHotFragment newInstance(boolean z) {
        Bundle bundle = new Bundle();
        HomeHotFragment homeHotFragment = new HomeHotFragment();
        bundle.putBoolean(ConstantUtils.RESULT_FLAG, z);
        homeHotFragment.setArguments(bundle);
        return homeHotFragment;
    }

    /* renamed from: A */
    public final void m16807A() {
        PlayManager lVar = this.f5766h;
        if (lVar != null) {
            lVar.m1278q();
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IHomeHotView
    /* renamed from: e */
    public void mo2974e() {
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.f5768j = bundle.getBoolean(ConstantUtils.RESULT_FLAG, false);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public int getLayoutId() {
        return R$layout.fq_fragment_home_hot;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public String getPageStayTimerType() {
        return getString(R$string.fq_hot_list);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initListener(View view) {
        super.initListener(view);
        this.mStateView.setOnRetryClickListener(new StateView.AbstractC2856e() { // from class: e.t.a.h.c.s
            @Override // com.slzhibo.library.p018ui.view.widget.StateView.AbstractC2856e
            /* renamed from: a */
            public final void mo3390a() {
                HomeHotFragment.this.m16789r();
            }
        });
        this.f5760b.setOnRefreshListener(new OnRefreshListener() { // from class: e.t.a.h.c.r
            @Override // com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
            public final void onRefresh(RefreshLayout refreshLayout) {
                HomeHotFragment.this.m16804a(refreshLayout);
            }
        });
        RxView.m2838a(this.f5762d).m486c(2L, TimeUnit.SECONDS).mo118a((Observer<? super Object>) new C2261a());
        this.f5764f.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: e.t.a.h.c.q
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view2, int i) {
                HomeHotFragment.this.m16803a(baseQuickAdapter, view2, i);
            }
        });
        this.f5764f.setOnItemLongClickListener(new BaseQuickAdapter.OnItemLongClickListener() { // from class: e.t.a.h.c.t
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemLongClickListener
            public final boolean onItemLongClick(BaseQuickAdapter baseQuickAdapter, View view2, int i) {
                return HomeHotFragment.this.m16801b(baseQuickAdapter, view2, i);
            }
        });
        this.f5761c.addOnScrollListener(new C2262b());
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initView(View view, @Nullable Bundle bundle) {
        this.f5760b = (SmartRefreshLayout) view.findViewById(R$id.refreshLayout);
        this.f5761c = (RecyclerView) view.findViewById(R$id.recycler_view);
        this.f5762d = (ImageView) view.findViewById(R$id.fab);
        this.f5766h = new PlayManager(this.mContext);
        ((HomeHotPresenter) this.mPresenter).m4170a(bindToLifecycle());
        this.f5767i = getResources().getDimensionPixelOffset(R$dimen.fq_fab_scroll_threshold);
        m16790q();
        if (this.f5768j) {
            m16799c(true);
            this.f5762d.setVisibility(4);
        }
        this.f5762d.setImageResource(R$drawable.fq_ic_add_live_new);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public View injectStateView(View view) {
        return view.findViewById(R$id.fl_content_view);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public boolean isAutoRefreshDataEnable() {
        return true;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public boolean isEnablePageStayReport() {
        return true;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IHomeHotView
    /* renamed from: o */
    public void mo2973o(List<BannerEntity> list) {
        HomeHotHeadView homeHotHeadView = this.f5763e;
        if (homeHotHeadView != null) {
            homeHotHeadView.m14542b(list);
        }
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void onAutoRefreshData() {
        super.onAutoRefreshData();
        this.pageNum = 1;
        ((HomeHotPresenter) this.mPresenter).m4171a(this.mStateView, this.pageNum, false, true, bindToLifecycle());
    }

    @Override // com.slzhibo.library.base.BaseFragment, com.slzhibo.library.utils.rxlifecycle2.components.support.RxFragment, android.support.p001v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        m16787v();
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void onEventMainThreadSticky(BaseEvent baseEvent) {
        super.onEventMainThreadSticky(baseEvent);
        if (!(baseEvent instanceof ListDataUpdateEvent)) {
            return;
        }
        if (!((ListDataUpdateEvent) baseEvent).isAutoRefresh) {
            m16799c(true);
        } else if (getUserVisibleHint()) {
            onAutoRefreshData();
        }
    }

    @Override // com.slzhibo.library.base.BaseFragment, com.slzhibo.library.utils.rxlifecycle2.components.support.RxFragment, android.support.p001v4.app.Fragment
    public void onPause() {
        super.onPause();
        m16786w();
    }

    @Override // com.slzhibo.library.base.BaseFragment, com.slzhibo.library.utils.rxlifecycle2.components.support.RxFragment, android.support.p001v4.app.Fragment
    public void onResume() {
        super.onResume();
        if (getUserVisibleHint()) {
            m16788t();
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IHomeHotView
    /* renamed from: p */
    public void mo2972p(List<IndexRankEntity> list) {
        HomeHotHeadView homeHotHeadView = this.f5763e;
        if (homeHotHeadView != null) {
            homeHotHeadView.m14540c(list);
        }
    }

    /* renamed from: q */
    public final void m16790q() {
        ((DefaultItemAnimator) this.f5761c.getItemAnimator()).setSupportsChangeAnimations(false);
        this.f5763e = new HomeHotHeadView(this.mContext);
        this.f5764f = new HomeLiveAllAdapter(this.f5765g);
        this.f5761c.setLayoutManager(new GridLayoutManager(this.mContext, 2));
        this.f5761c.setHasFixedSize(true);
        this.f5761c.addItemDecoration(new RVDividerLive(this.mContext, R$color.fq_colorWhite, true, true));
        this.f5761c.setAdapter(this.f5764f);
        this.f5764f.bindToRecyclerView(this.f5761c);
        this.f5764f.addHeaderView(this.f5763e);
        this.f5764f.setEmptyView(R$layout.fq_layout_empty_view_warp, this.f5761c);
        this.f5764f.setHeaderAndEmpty(true);
        AnimUtils.m1590b(this.f5762d);
        this.f5766h.m1308a(this.f5761c);
    }

    /* renamed from: r */
    public /* synthetic */ void m16789r() {
        if (!SPUtils.m10252a().m10244a(ConstantUtils.LIVE_LABEL_MENU, true)) {
            EventBus.m309d().m320a(new LabelMenuEvent());
        } else {
            m16799c(true);
        }
    }

    @Override // com.slzhibo.library.base.BaseFragment, android.support.p001v4.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (z) {
            m16788t();
        } else {
            m16786w();
        }
    }

    /* renamed from: v */
    public final void m16787v() {
    }

    /* renamed from: w */
    public final void m16786w() {
        PlayManager lVar = this.f5766h;
        if (lVar != null) {
            lVar.m1291f();
        }
    }

    /* renamed from: x */
    public final void m16788t() {
        PlayManager lVar = this.f5766h;
        if (lVar != null) {
            lVar.m1289g();
        }
    }

    /* renamed from: b */
    public /* synthetic */ boolean m16801b(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        PlayManager lVar;
        LiveEntity liveEntity = (LiveEntity) baseQuickAdapter.getItem(i);
        if (!(liveEntity == null || !liveEntity.isCoverPreview() || (lVar = this.f5766h) == null)) {
            lVar.m1309a(i + baseQuickAdapter.getHeaderLayoutCount());
        }
        return true;
    }

    /* renamed from: c */
    public final void m16799c(boolean z) {
        this.pageNum = 1;
        ((HomeHotPresenter) this.mPresenter).m4171a(this.mStateView, this.pageNum, z, true, bindToLifecycle());
        ((HomeHotPresenter) this.mPresenter).m4167a("1");
        ((HomeHotPresenter) this.mPresenter).m4156j();
        CacheUtils.updateCacheVersion();
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public HomeHotPresenter createPresenter() {
        return new HomeHotPresenter(this.mContext, this);
    }

    /* renamed from: a */
    public /* synthetic */ void m16804a(RefreshLayout refreshLayout) {
        if (!this.f5768j) {
            this.f5762d.setVisibility(0);
        }
        if (!SPUtils.m10252a().m10244a(ConstantUtils.LIVE_LABEL_MENU, true)) {
            EventBus.m309d().m320a(new LabelMenuEvent());
            refreshLayout.finishRefresh();
            return;
        }
        refreshLayout.resetNoMoreData();
        ((HomeHotPresenter) this.mPresenter).m4170a(bindToLifecycle());
        m16799c(false);
        refreshLayout.finishRefresh();
    }

    /* renamed from: a */
    public /* synthetic */ void m16803a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        LiveEntity liveEntity = (LiveEntity) baseQuickAdapter.getItem(i);
        if (liveEntity != null) {
            if (liveEntity.isAd) {
                AppUtils.onLiveListClickAdEvent(this.mContext, liveEntity);
            } else if (liveEntity.isToLiveRoomByItemType()) {
                AppUtils.startSLLiveActivity(this.mContext, liveEntity, "1", getString(R$string.fq_hot_list));
            }
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IHomeHotView
    /* renamed from: a */
    public void mo2978a(AnchorEntity anchorEntity) {
        if (anchorEntity != null) {
            int i = anchorEntity.isChecked;
            if (i == -2) {
                AnchorAuthDialog.newInstance().show(getChildFragmentManager());
            } else if (i == -1 || i == 0) {
                Intent intent = new Intent(this.mContext, AnchorAuthResultActivity.class);
                intent.putExtra(ConstantUtils.AUTH_TYPE, anchorEntity.isChecked);
                startActivity(intent);
            } else if (i == 1) {
                if (anchorEntity.isFrozenFlag()) {
                    WarnDialog.m14685a("FROZEN_TIP").show(getChildFragmentManager());
                } else {
                    ((HomeHotPresenter) this.mPresenter).m4158i();
                }
            }
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IHomeHotView
    /* renamed from: a */
    public void mo2976a(List<LiveEntity> list, boolean z, boolean z2) {
        m16807A();
        if (z2) {
            this.f5761c.postDelayed(new Runnable() { // from class: e.t.a.h.c.u
                @Override // java.lang.Runnable
                public final void run() {
                    HomeHotFragment.this.m16788t();
                }
            }, 800L);
            this.f5764f.setNewData(list);
        } else {
            this.isLoadingMore = false;
            Observable.m503a(AppUtils.removeDuplicateList(this.f5764f.getData(), list)).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) bindToLifecycle()).mo118a((Observer) new C2263c(this.mContext, false));
        }
        this.isNoMoreData = z;
        AppUtils.updateRefreshLayoutFinishStatus(this.f5760b, z, z2);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IHomeHotView
    /* renamed from: a */
    public void mo2975a(boolean z) {
        if (!z) {
            this.isLoadingMore = false;
            this.f5760b.finishLoadMore();
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IHomeHotView
    /* renamed from: a */
    public void mo2977a(LiveHelperAppConfigEntity liveHelperAppConfigEntity) {
        if (liveHelperAppConfigEntity == null) {
            showToast(R$string.fq_start_live_helper_error_tips);
        } else if (TextUtils.isEmpty(liveHelperAppConfigEntity.androidPackageName)) {
            showToast(R$string.fq_start_live_helper_error_tips);
        } else {
            AppUtils.toLiveHelperApp(this.mContext, liveHelperAppConfigEntity.androidPackageName, liveHelperAppConfigEntity.startLiveAppDownloadUrl, getChildFragmentManager());
        }
    }
}
