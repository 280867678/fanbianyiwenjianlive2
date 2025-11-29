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
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.model.event.BaseEvent;
import com.slzhibo.library.model.event.ListDataUpdateEvent;
import com.slzhibo.library.p018ui.adapter.HomeLiveAdapter;
import com.slzhibo.library.p018ui.fragment.HomeSortFragment;
import com.slzhibo.library.p018ui.view.divider.RVDividerLive;
import com.slzhibo.library.p018ui.view.emptyview.RecyclerEmptyView;
import com.slzhibo.library.p018ui.view.widget.StateView;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import java.util.Collection;
import java.util.List;
import p067e.p304t.p305a.p316h.p327e.HomeSortPresenter;
import p067e.p304t.p305a.p316h.p328f.p341g.IHomeSortView;
import p067e.p304t.p305a.p432i.p437k0.PlayManager;
import p481f.p482a.Observable;
import p481f.p482a.ObservableTransformer;
import p481f.p482a.Observer;
import p481f.p482a.p501f0.Schedulers;
import p481f.p482a.p504x.p506c.AndroidSchedulers;

/* renamed from: com.slzhibo.library.ui.fragment.HomeSortFragment */
/* loaded from: classes2.dex */
public class HomeSortFragment extends BaseFragment<HomeSortPresenter> implements IHomeSortView {

    /* renamed from: b */
    public SmartRefreshLayout f5772b;

    /* renamed from: c */
    public RecyclerView f5773c;

    /* renamed from: d */
    public HomeLiveAdapter f5774d;

    /* renamed from: e */
    public String f5775e;

    /* renamed from: f */
    public boolean f5776f = false;

    /* renamed from: g */
    public int f5777g;

    /* renamed from: h */
    public PlayManager f5778h;

    /* renamed from: com.slzhibo.library.ui.fragment.HomeSortFragment$a */
    /* loaded from: classes2.dex */
    public class C2264a implements OnRefreshListener {
        public C2264a() {
        }

        @Override // com.slzhibo.library.p018ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
        public void onRefresh(@NonNull RefreshLayout refreshLayout) {
            refreshLayout.resetNoMoreData();
            HomeSortFragment.this.pageNum = 1;
            HomeSortFragment.this.m16775a(false, true);
            refreshLayout.finishRefresh();
        }
    }

    /* renamed from: com.slzhibo.library.ui.fragment.HomeSortFragment$b */
    /* loaded from: classes2.dex */
    public class C2265b extends RecyclerView.OnScrollListener {
        public C2265b() {
        }

        /* renamed from: a */
        public /* synthetic */ void m16765a() {
            if (HomeSortFragment.this.f5778h != null) {
                HomeSortFragment.this.f5778h.m1285j();
                HomeSortFragment.this.f5778h.m1286i();
            }
        }

        @Override // android.support.p004v7.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int i) {
            if (i == 0) {
                recyclerView.postDelayed(new Runnable() { // from class: e.t.a.h.c.v
                    @Override // java.lang.Runnable
                    public final void run() {
                        HomeSortFragment.C2265b.this.m16765a();
                    }
                }, 300L);
            }
            if (HomeSortFragment.this.isAutoPreLoadingMore(recyclerView)) {
                HomeSortFragment.this.isLoadingMore = true;
                HomeSortFragment.m16781a(HomeSortFragment.this);
                HomeSortFragment.this.m16775a(false, false);
            }
        }

        @Override // android.support.p004v7.widget.RecyclerView.OnScrollListener
        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
            super.onScrolled(recyclerView, i, i2);
        }
    }

    /* renamed from: com.slzhibo.library.ui.fragment.HomeSortFragment$c */
    /* loaded from: classes2.dex */
    public class C2266c extends SimpleRxObserver<List<LiveEntity>> {
        public C2266c(Context context, boolean z) {
            super(context, z);
        }

        public void accept(List<LiveEntity> list) {
            HomeSortFragment.this.f5774d.addData((Collection) list);
        }
    }

    /* renamed from: A */
    public final void m16783A() {
        PlayManager lVar;
        if (!this.f5776f && (lVar = this.f5778h) != null) {
            lVar.m1278q();
        }
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.f5775e = bundle.getString(ConstantUtils.TAB_TAG_ID);
        boolean z = true;
        this.f5777g = bundle.getInt(ConstantUtils.RESULT_FLAG, 1);
        if (this.f5777g != 2) {
            z = false;
        }
        this.f5776f = z;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public int getLayoutId() {
        return R$layout.fq_fragment_home_sort;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public String getPageStayTimerType() {
        return this.f5775e;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initListener(View view) {
        super.initListener(view);
        this.mStateView.setOnRetryClickListener(new StateView.AbstractC2856e() { // from class: e.t.a.h.c.y
            @Override // com.slzhibo.library.p018ui.view.widget.StateView.AbstractC2856e
            /* renamed from: a */
            public final void mo3390a() {
                HomeSortFragment.this.m16770r();
            }
        });
        this.f5772b.setOnRefreshListener(new C2264a());
        this.f5774d.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: e.t.a.h.c.x
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view2, int i) {
                HomeSortFragment.this.m16777a(baseQuickAdapter, view2, i);
            }
        });
        this.f5774d.setOnItemLongClickListener(new BaseQuickAdapter.OnItemLongClickListener() { // from class: e.t.a.h.c.z
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemLongClickListener
            public final boolean onItemLongClick(BaseQuickAdapter baseQuickAdapter, View view2, int i) {
                return HomeSortFragment.this.m16773b(baseQuickAdapter, view2, i);
            }
        });
        this.f5773c.addOnScrollListener(new C2265b());
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initView(View view, @Nullable Bundle bundle) {
        this.f5772b = (SmartRefreshLayout) view.findViewById(R$id.refreshLayout);
        this.f5773c = (RecyclerView) view.findViewById(R$id.recycler_view);
        this.f5778h = new PlayManager(this.mContext);
        m16771q();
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
        m16775a(false, true);
    }

    @Override // com.slzhibo.library.base.BaseFragment, com.slzhibo.library.utils.rxlifecycle2.components.support.RxFragment, android.support.p001v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        m16768v();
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
            m16769t();
        } else {
            m16767w();
        }
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void onLazyLoad() {
        m16775a(true, true);
    }

    @Override // com.slzhibo.library.base.BaseFragment, com.slzhibo.library.utils.rxlifecycle2.components.support.RxFragment, android.support.p001v4.app.Fragment
    public void onPause() {
        super.onPause();
        m16767w();
    }

    @Override // com.slzhibo.library.base.BaseFragment, com.slzhibo.library.utils.rxlifecycle2.components.support.RxFragment, android.support.p001v4.app.Fragment
    public void onResume() {
        super.onResume();
        if (getUserVisibleHint()) {
            m16769t();
        }
    }

    /* renamed from: q */
    public final void m16771q() {
        this.f5774d = new HomeLiveAdapter(this, R$layout.fq_item_list_live_view_new);
        this.f5773c.setLayoutManager(new GridLayoutManager(this.mContext, 2));
        this.f5773c.setHasFixedSize(true);
        this.f5773c.addItemDecoration(new RVDividerLive(this.mContext, R$color.fq_colorWhite));
        this.f5773c.setAdapter(this.f5774d);
        this.f5774d.bindToRecyclerView(this.f5773c);
        this.f5774d.setEmptyView(new RecyclerEmptyView(this.mContext));
        this.f5778h.m1308a(this.f5773c);
    }

    /* renamed from: r */
    public /* synthetic */ void m16770r() {
        this.pageNum = 1;
        m16775a(true, true);
    }

    /* renamed from: v */
    public final void m16768v() {
        if (this.f5776f) {
        }
    }

    /* renamed from: w */
    public final void m16767w() {
        PlayManager lVar;
        if (!this.f5776f && (lVar = this.f5778h) != null) {
            lVar.m1291f();
        }
    }

    /* renamed from: x */
    public final void m16769t() {
        PlayManager lVar;
        if (!this.f5776f && (lVar = this.f5778h) != null) {
            lVar.m1289g();
        }
    }

    /* renamed from: b */
    public /* synthetic */ boolean m16773b(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        PlayManager lVar;
        LiveEntity liveEntity = (LiveEntity) baseQuickAdapter.getItem(i);
        if (!(liveEntity == null || !liveEntity.isCoverPreview() || (lVar = this.f5778h) == null)) {
            lVar.m1309a(i + baseQuickAdapter.getHeaderLayoutCount());
        }
        return true;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public HomeSortPresenter createPresenter() {
        return new HomeSortPresenter(this.mContext, this);
    }

    /* renamed from: a */
    public static /* synthetic */ int m16781a(HomeSortFragment homeSortFragment) {
        int i = homeSortFragment.pageNum;
        homeSortFragment.pageNum = i + 1;
        return i;
    }

    /* renamed from: a */
    public static HomeSortFragment m16776a(String str) {
        Bundle bundle = new Bundle();
        HomeSortFragment homeSortFragment = new HomeSortFragment();
        bundle.putString(ConstantUtils.TAB_TAG_ID, str);
        bundle.putInt(ConstantUtils.RESULT_FLAG, 1);
        homeSortFragment.setArguments(bundle);
        return homeSortFragment;
    }

    /* renamed from: a */
    public static HomeSortFragment m16782a(int i) {
        Bundle bundle = new Bundle();
        HomeSortFragment homeSortFragment = new HomeSortFragment();
        bundle.putInt(ConstantUtils.RESULT_FLAG, i);
        homeSortFragment.setArguments(bundle);
        return homeSortFragment;
    }

    /* renamed from: a */
    public /* synthetic */ void m16777a(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        LiveEntity liveEntity = (LiveEntity) baseQuickAdapter.getItem(i);
        if (liveEntity != null) {
            AppUtils.startSLLiveActivity(this.mContext, liveEntity, "1", getString(R$string.fq_other_list));
        }
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IHomeSortView
    /* renamed from: a */
    public void mo2969a(List<LiveEntity> list, boolean z, boolean z2) {
        m16783A();
        if (z2) {
            this.f5773c.postDelayed(new Runnable() { // from class: e.t.a.h.c.w
                @Override // java.lang.Runnable
                public final void run() {
                    HomeSortFragment.this.m16769t();
                }
            }, 800L);
            this.f5774d.setNewData(list);
        } else {
            this.isLoadingMore = false;
            Observable.m503a(AppUtils.removeDuplicateList(this.f5774d.getData(), list)).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) bindToLifecycle()).mo118a((Observer) new C2266c(this.mContext, false));
        }
        this.isNoMoreData = z;
        AppUtils.updateRefreshLayoutFinishStatus(this.f5772b, z, z2);
    }

    @Override // p067e.p304t.p305a.p316h.p328f.p341g.IHomeSortView
    /* renamed from: a */
    public void mo2968a(boolean z) {
        if (!z) {
            this.isLoadingMore = false;
        }
    }

    /* renamed from: a */
    public final void m16775a(boolean z, boolean z2) {
        int i = this.f5777g;
        if (i == 1) {
            ((HomeSortPresenter) this.mPresenter).m3968a(this.mStateView, this.f5775e, this.pageNum, z, z2);
        } else if (i == 2) {
            ((HomeSortPresenter) this.mPresenter).m3966b(this.mStateView, this.pageNum, z, z2);
        } else if (i == 3) {
            ((HomeSortPresenter) this.mPresenter).m3969a(this.mStateView, this.pageNum, z, z2);
        }
    }
}
