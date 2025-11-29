package com.slzhibo.library.p018ui.fragment;

import android.content.Context;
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
import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.model.event.BaseEvent;
import com.slzhibo.library.model.event.ListDataUpdateEvent;
import com.slzhibo.library.p018ui.adapter.HomeLiveAllAdapter;
import com.slzhibo.library.p018ui.fragment.HomeAllFragment;
import com.slzhibo.library.p018ui.view.divider.RVDividerLiveAll;
import com.slzhibo.library.p018ui.view.emptyview.RecyclerEmptyView;
import com.slzhibo.library.p018ui.view.widget.StateView;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import p067e.p304t.p305a.p316h.p327e.HomeAllPresenter;
import p067e.p304t.p305a.p316h.p328f.p341g.IHomeAllView;
import p067e.p304t.p305a.p432i.p437k0.PlayManager;
import p481f.p482a.Observable;
import p481f.p482a.ObservableTransformer;
import p481f.p482a.Observer;
import p481f.p482a.p501f0.Schedulers;
import p481f.p482a.p504x.p506c.AndroidSchedulers;

/* renamed from: com.slzhibo.library.ui.fragment.HomeAllFragment */
/* loaded from: classes2.dex */
public class HomeAllFragment extends BaseFragment<HomeAllPresenter> implements IHomeAllView {

    /* renamed from: b */
    public SmartRefreshLayout f5739b;

    /* renamed from: c */
    public RecyclerView f5740c;

    /* renamed from: d */
    public HomeLiveAllAdapter f5741d;

    /* renamed from: e */
    public List<LiveEntity> f5742e = new ArrayList();

    /* renamed from: f */
    public int f5743f = 6;

    /* renamed from: g */
    public RVDividerLiveAll f5744g;

    /* renamed from: h */
    public PlayManager f5745h;

    /* renamed from: com.slzhibo.library.ui.fragment.HomeAllFragment$a */
    /* loaded from: classes2.dex */
    public class C2256a implements OnRefreshListener {
        public C2256a() {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
        public void onRefresh(@NonNull RefreshLayout refreshLayout) {
            refreshLayout.resetNoMoreData();
            HomeAllFragment.this.pageNum = 1;
            HomeAllFragment.this.m16834a(false, true);
            refreshLayout.finishRefresh();
        }
    }

    /* renamed from: com.slzhibo.library.ui.fragment.HomeAllFragment$b */
    /* loaded from: classes2.dex */
    public class C2257b extends RecyclerView.OnScrollListener {
        public C2257b() {
        }

        /* renamed from: a */
        public /* synthetic */ void m16821a() {
            if (HomeAllFragment.this.f5745h != null) {
                HomeAllFragment.this.f5745h.m1285j();
                HomeAllFragment.this.f5745h.m1286i();
            }
        }

        @Override // android.support.p004v7.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int i) {
            if (i == 0) {
                recyclerView.postDelayed(new Runnable() { // from class: e.t.a.h.c.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        HomeAllFragment.C2257b.this.m16821a();
                    }
                }, 300L);
            }
            if (HomeAllFragment.this.isAutoPreLoadingMore(recyclerView)) {
                HomeAllFragment.this.isLoadingMore = true;
                HomeAllFragment.m16840a(HomeAllFragment.this);
                ((HomeAllPresenter) HomeAllFragment.this.mPresenter).m4218a(HomeAllFragment.this.mStateView, HomeAllFragment.this.pageNum, false, false, HomeAllFragment.this.bindToLifecycle());
            }
        }

        @Override // android.support.p004v7.widget.RecyclerView.OnScrollListener
        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
            super.onScrolled(recyclerView, i, i2);
        }
    }

    /* renamed from: com.slzhibo.library.ui.fragment.HomeAllFragment$c */
    /* loaded from: classes2.dex */
    public class C2258c extends SimpleRxObserver<List<LiveEntity>> {
        public C2258c(Context context, boolean z) {
            super(context, z);
        }

        public void accept(List<LiveEntity> list) {
            HomeAllFragment.this.f5741d.addData((Collection) list);
        }
    }

    public static HomeAllFragment newInstance() {
        Bundle bundle = new Bundle();
        HomeAllFragment homeAllFragment = new HomeAllFragment();
        homeAllFragment.setArguments(bundle);
        return homeAllFragment;
    }

    /* renamed from: A */
    public final void m16841A() {
        PlayManager lVar = this.f5745h;
        if (lVar != null) {
            lVar.m1278q();
        }
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public int getLayoutId() {
        return R$layout.fq_fragment_home_sort;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public String getPageStayTimerType() {
        return getString(R$string.fq_all_list);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initListener(View view) {
        super.initListener(view);
        this.mStateView.setOnRetryClickListener(new StateView.AbstractC2856e() { // from class: e.t.a.h.c.g
            @Override // com.slzhibo.library.p018ui.view.widget.StateView.AbstractC2856e
            /* renamed from: a */
            public final void mo3390a() {
                HomeAllFragment.this.m16826r();
            }
        });
        this.f5739b.setOnRefreshListener(new C2256a());
        this.f5741d.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: e.t.a.h.c.i
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view2, int i) {
                HomeAllFragment.this.m16836a(baseQuickAdapter, view2, i);
            }
        });
        this.f5741d.setOnItemLongClickListener(new BaseQuickAdapter.OnItemLongClickListener() { // from class: e.t.a.h.c.h
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemLongClickListener
            public final boolean onItemLongClick(BaseQuickAdapter baseQuickAdapter, View view2, int i) {
                return HomeAllFragment.this.m16832b(baseQuickAdapter, view2, i);
            }
        });
        this.f5740c.addOnScrollListener(new C2257b());
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initView(View view, @Nullable Bundle bundle) {
        this.f5739b = (SmartRefreshLayout) view.findViewById(R$id.refreshLayout);
        this.f5740c = (RecyclerView) view.findViewById(R$id.recycler_view);
        this.f5745h = new PlayManager(this.mContext);
        m16827q();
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

    @Override // com.slzhibo.library.base.BaseFragment
    public boolean isLazyLoad() {
        return true;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void onAutoRefreshData() {
        super.onAutoRefreshData();
        this.pageNum = 1;
        m16834a(false, true);
    }

    @Override // com.slzhibo.library.base.BaseFragment, com.slzhibo.library.utils.rxlifecycle2.components.support.RxFragment, android.support.p001v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        m16824v();
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void onEventMainThread(BaseEvent baseEvent) {
        super.onEventMainThread(baseEvent);
        if ((baseEvent instanceof ListDataUpdateEvent) && ((ListDataUpdateEvent) baseEvent).isAutoRefresh && getUserVisibleHint()) {
            onAutoRefreshData();
        }
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void onFragmentVisible(boolean z) {
        super.onFragmentVisible(z);
        if (z) {
            m16825t();
        } else {
            m16823w();
        }
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void onLazyLoad() {
        m16834a(true, true);
    }

    @Override // com.slzhibo.library.base.BaseFragment, com.slzhibo.library.utils.rxlifecycle2.components.support.RxFragment, android.support.p001v4.app.Fragment
    public void onPause() {
        super.onPause();
        m16823w();
    }

    @Override // com.slzhibo.library.base.BaseFragment, com.slzhibo.library.utils.rxlifecycle2.components.support.RxFragment, android.support.p001v4.app.Fragment
    public void onResume() {
        super.onResume();
        if (getUserVisibleHint()) {
            m16825t();
        }
    }

    /* renamed from: q */
    public final void m16827q() {
        this.f5741d = new HomeLiveAllAdapter(this.f5742e);
        this.f5740c.setHasFixedSize(true);
        this.f5740c.setAdapter(this.f5741d);
        this.f5740c.setLayoutManager(new GridLayoutManager(this.mContext, 2));
        this.f5741d.bindToRecyclerView(this.f5740c);
        this.f5741d.setEmptyView(new RecyclerEmptyView(this.mContext));
        this.f5745h.m1308a(this.f5740c);
    }

    /* renamed from: r */
    public /* synthetic */ void m16826r() {
        this.pageNum = 1;
        m16834a(true, true);
    }

    /* renamed from: v */
    public final void m16824v() {
    }

    /* renamed from: w */
    public final void m16823w() {
        PlayManager lVar = this.f5745h;
        if (lVar != null) {
            lVar.m1291f();
        }
    }

    /* renamed from: x */
    public final void m16825t() {
        PlayManager lVar = this.f5745h;
        if (lVar != null) {
            lVar.m1289g();
        }
    }

    /* renamed from: b */
    public /* synthetic */ boolean m16832b(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        PlayManager lVar;
        LiveEntity liveEntity = (LiveEntity) baseQuickAdapter.getItem(i);
        if (!(liveEntity == null || !liveEntity.isCoverPreview() || (lVar = this.f5745h) == null)) {
            lVar.m1309a(i + baseQuickAdapter.getHeaderLayoutCount());
        }
        return true;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public HomeAllPresenter createPresenter() {
        return new HomeAllPresenter(this.mContext, this);
    }

    /* renamed from: a */
    public static /* synthetic */ int m16840a(HomeAllFragment homeAllFragment) {
        int i = homeAllFragment.pageNum;
        homeAllFragment.pageNum = i + 1;
        return i;
    }

    /* renamed from: a */
    public /* synthetic */ void m16836a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        LiveEntity liveEntity = (LiveEntity) baseQuickAdapter.getItem(i);
        if (liveEntity != null) {
            if (liveEntity.isAd) {
                AppUtils.onLiveListClickAdEvent(this.mContext, liveEntity);
            } else if (liveEntity.isToLiveRoomByItemType()) {
                AppUtils.startSLLiveActivity(this.mContext, liveEntity, "1", getString(R$string.fq_all_list));
            }
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IHomeAllView
    /* renamed from: a */
    public void mo3027a(List<LiveEntity> list, final boolean z, boolean z2, boolean z3) {
        m16841A();
        if (z3) {
            this.f5740c.postDelayed(new Runnable() { // from class: e.t.a.h.c.f
                @Override // java.lang.Runnable
                public final void run() {
                    HomeAllFragment.this.m16825t();
                }
            }, 800L);
            if (this.f5744g == null) {
                this.f5744g = new RVDividerLiveAll(this.mContext, R$color.fq_colorWhite);
            }
            this.f5744g.m14638a(z);
            this.f5744g.m14639a(this.f5743f);
            if (this.f5740c.getItemDecorationCount() > 0) {
                this.f5740c.removeItemDecoration(this.f5744g);
            }
            this.f5740c.addItemDecoration(this.f5744g);
            this.f5741d.setSpanSizeLookup(new BaseQuickAdapter.SpanSizeLookup() { // from class: e.t.a.h.c.j
                @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.SpanSizeLookup
                public final int getSpanSize(GridLayoutManager gridLayoutManager, int i) {
                    return HomeAllFragment.this.m16835a(z, gridLayoutManager, i);
                }
            });
            this.f5741d.setNewData(list);
        } else {
            this.isLoadingMore = false;
            Observable.m503a(AppUtils.removeDuplicateList(this.f5741d.getData(), list)).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) bindToLifecycle()).mo118a((Observer) new C2258c(this.mContext, false));
        }
        this.isNoMoreData = z2;
        AppUtils.updateRefreshLayoutFinishStatus(this.f5739b, z2, z3);
    }

    /* renamed from: a */
    public /* synthetic */ int m16835a(boolean z, GridLayoutManager gridLayoutManager, int i) {
        return (!z || i != this.f5743f) ? 1 : 2;
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IHomeAllView
    /* renamed from: a */
    public void mo3026a(boolean z) {
        if (!z) {
            this.isLoadingMore = false;
            this.f5739b.finishLoadMore();
        }
    }

    /* renamed from: a */
    public final void m16834a(boolean z, boolean z2) {
        if (z2) {
            SLLiveSDK.getSingleton().onAllLiveListUpdate(bindToLifecycle());
            ((HomeAllPresenter) this.mPresenter).m4212b(this.mStateView, this.pageNum, z, true, bindToLifecycle());
            return;
        }
        ((HomeAllPresenter) this.mPresenter).m4218a(this.mStateView, this.pageNum, z, false, bindToLifecycle());
    }
}
