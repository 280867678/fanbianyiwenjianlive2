package com.tomatolive.library.p400ui.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.AbstractC0209ag;
import android.support.p022v7.widget.DefaultItemAnimator;
import android.support.p022v7.widget.GridLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.view.View;
import android.widget.ImageView;
import com.blankj.utilcode.util.C3639ar;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jakewharton.rxbinding2.p260a.C7794o;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.p316a.AbstractC11536j;
import com.scwang.smartrefresh.layout.p317b.AbstractC11541d;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.base.BaseFragment;
import com.tomatolive.library.model.AnchorEntity;
import com.tomatolive.library.model.BannerEntity;
import com.tomatolive.library.model.IndexRankEntity;
import com.tomatolive.library.model.LiveEntity;
import com.tomatolive.library.model.LiveHelperAppConfigEntity;
import com.tomatolive.library.model.event.BaseEvent;
import com.tomatolive.library.model.event.LabelMenuEvent;
import com.tomatolive.library.model.event.ListDataUpdateEvent;
import com.tomatolive.library.p400ui.activity.home.AnchorAuthResultActivity;
import com.tomatolive.library.p400ui.activity.live.PrepareLiveActivity;
import com.tomatolive.library.p400ui.adapter.HomeLiveAdapter;
import com.tomatolive.library.p400ui.presenter.HomeHotPresenter;
import com.tomatolive.library.p400ui.view.dialog.alert.WarnDialog;
import com.tomatolive.library.p400ui.view.dialog.confirm.AnchorAuthDialog;
import com.tomatolive.library.p400ui.view.divider.RVDividerLive;
import com.tomatolive.library.p400ui.view.headview.HomeHotHeadView;
import com.tomatolive.library.p400ui.view.iview.IHomeHotView;
import com.tomatolive.library.p400ui.view.widget.StateView;
import com.tomatolive.library.utils.AnimUtils;
import com.tomatolive.library.utils.AppUtils;
import com.tomatolive.library.utils.CacheUtils;
import com.tomatolive.library.utils.ConstantUtils;
import com.tomatolive.library.utils.live.PlayManager;
import com.tomatolive.library.utils.live.SimpleRxObserver;
import io.reactivex.AbstractC17741af;
import io.reactivex.AbstractC18590z;
import io.reactivex.p464a.p466b.C17730a;
import io.reactivex.p471f.C17800b;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.greenrobot.eventbus.C21094c;

/* renamed from: com.tomatolive.library.ui.fragment.HomeHotFragment */
/* loaded from: classes5.dex */
public class HomeHotFragment extends BaseFragment<HomeHotPresenter> implements IHomeHotView {
    private HomeHotHeadView headView;
    private boolean isRouterFlag = false;
    private ImageView ivStartLive;
    private HomeLiveAdapter mAdapter;
    private RecyclerView mRecyclerView;
    private int mScrollThreshold;
    private SmartRefreshLayout mSmartRefreshLayout;
    private PlayManager playManager;

    @Override // com.tomatolive.library.base.BaseFragment
    public boolean isAutoRefreshDataEnable() {
        return true;
    }

    @Override // com.tomatolive.library.base.BaseFragment
    public boolean isEnablePageStayReport() {
        return true;
    }

    @Override // com.tomatolive.library.p400ui.view.iview.IHomeHotView
    public void onLiveHelperAppConfigFail() {
    }

    @Override // com.tomatolive.library.base.BaseView
    public void onResultError(int i) {
    }

    static /* synthetic */ int access$708(HomeHotFragment homeHotFragment) {
        int i = homeHotFragment.pageNum;
        homeHotFragment.pageNum = i + 1;
        return i;
    }

    public static HomeHotFragment newInstance() {
        Bundle bundle = new Bundle();
        HomeHotFragment homeHotFragment = new HomeHotFragment();
        homeHotFragment.setArguments(bundle);
        return homeHotFragment;
    }

    public static HomeHotFragment newInstance(boolean z) {
        Bundle bundle = new Bundle();
        HomeHotFragment homeHotFragment = new HomeHotFragment();
        bundle.putBoolean(ConstantUtils.RESULT_FLAG, z);
        homeHotFragment.setArguments(bundle);
        return homeHotFragment;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tomatolive.library.base.BaseFragment
    public HomeHotPresenter createPresenter() {
        return new HomeHotPresenter(this.mContext, this);
    }

    @Override // com.tomatolive.library.base.BaseFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.isRouterFlag = bundle.getBoolean(ConstantUtils.RESULT_FLAG, false);
    }

    @Override // com.tomatolive.library.base.BaseFragment
    public int getLayoutId() {
        return C14375R.C14379layout.fq_fragment_home_hot;
    }

    @Override // com.tomatolive.library.base.BaseFragment
    protected View injectStateView(View view) {
        return view.findViewById(C14375R.C14378id.fl_content_view);
    }

    @Override // com.tomatolive.library.base.BaseFragment
    public void initView(View view, @AbstractC0209ag Bundle bundle) {
        this.mSmartRefreshLayout = (SmartRefreshLayout) view.findViewById(C14375R.C14378id.refreshLayout);
        this.mRecyclerView = (RecyclerView) view.findViewById(C14375R.C14378id.recycler_view);
        this.ivStartLive = (ImageView) view.findViewById(C14375R.C14378id.fab);
        this.playManager = new PlayManager(this.mContext);
        ((HomeHotPresenter) this.mPresenter).getAllLiveList(bindToLifecycle());
        this.mScrollThreshold = getResources().getDimensionPixelOffset(C14375R.dimen.fq_fab_scroll_threshold);
        initAdapter();
        if (this.isRouterFlag) {
            sendRequest(true);
            this.ivStartLive.setVisibility(4);
        }
        this.ivStartLive.setImageResource(AppUtils.isEnableNewYearSkin() ? C14375R.C14377drawable.fq_ic_year_skin_home_live : C14375R.C14377drawable.fq_ic_add_live_new);
    }

    @Override // com.tomatolive.library.base.BaseFragment, android.support.p019v4.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (z) {
            lambda$onDataListSuccess$4$HomeHotFragment();
        } else {
            pausePlay();
        }
    }

    @Override // com.tomatolive.library.base.BaseFragment, com.trello.rxlifecycle2.components.support.RxFragment, android.support.p019v4.app.Fragment
    public void onResume() {
        super.onResume();
        if (getUserVisibleHint()) {
            lambda$onDataListSuccess$4$HomeHotFragment();
        }
    }

    @Override // com.tomatolive.library.base.BaseFragment, com.trello.rxlifecycle2.components.support.RxFragment, android.support.p019v4.app.Fragment
    public void onPause() {
        super.onPause();
        pausePlay();
    }

    @Override // com.tomatolive.library.base.BaseFragment, com.trello.rxlifecycle2.components.support.RxFragment, android.support.p019v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        onDestroyPlay();
    }

    private void initAdapter() {
        ((DefaultItemAnimator) this.mRecyclerView.getItemAnimator()).setSupportsChangeAnimations(false);
        this.headView = new HomeHotHeadView(this.mContext);
        this.mAdapter = new HomeLiveAdapter(this, C14375R.C14379layout.fq_item_list_live_view_new);
        this.mRecyclerView.setLayoutManager(new GridLayoutManager(this.mContext, 2));
        this.mRecyclerView.setHasFixedSize(true);
        this.mRecyclerView.addItemDecoration(new RVDividerLive(this.mContext, C14375R.color.fq_colorWhite, true, true));
        this.mRecyclerView.setAdapter(this.mAdapter);
        this.mAdapter.bindToRecyclerView(this.mRecyclerView);
        this.mAdapter.addHeaderView(this.headView);
        this.mAdapter.setEmptyView(C14375R.C14379layout.fq_layout_empty_view_warp, this.mRecyclerView);
        this.mAdapter.setHeaderAndEmpty(true);
        AnimUtils.playLiveScaleAnim(this.ivStartLive);
        this.playManager.initRecyclerViewPlayManager(this.mRecyclerView);
    }

    @Override // com.tomatolive.library.base.BaseFragment
    public void initListener(View view) {
        super.initListener(view);
        this.mStateView.setOnRetryClickListener(new StateView.OnRetryClickListener() { // from class: com.tomatolive.library.ui.fragment.-$$Lambda$HomeHotFragment$PL7oyOTnVmToU_uHnYIWcqC6qoE
            @Override // com.tomatolive.library.p400ui.view.widget.StateView.OnRetryClickListener
            public final void onRetryClick() {
                HomeHotFragment.this.lambda$initListener$0$HomeHotFragment();
            }
        });
        this.mSmartRefreshLayout.mo33374a(new AbstractC11541d() { // from class: com.tomatolive.library.ui.fragment.-$$Lambda$HomeHotFragment$A891MCrK3gLvnhgXoNQLb1lnAgs
            @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11541d
            public final void onRefresh(AbstractC11536j jVar) {
                HomeHotFragment.this.lambda$initListener$1$HomeHotFragment(jVar);
            }
        });
        C7794o.m43912d(this.ivStartLive).m15110m(2L, TimeUnit.SECONDS).subscribe(new SimpleRxObserver<Object>() { // from class: com.tomatolive.library.ui.fragment.HomeHotFragment.1
            @Override // com.tomatolive.library.utils.live.SimpleRxObserver
            public void accept(Object obj) {
                if (AppUtils.isLogin(HomeHotFragment.this.mContext)) {
                    ((HomeHotPresenter) HomeHotFragment.this.mPresenter).onAnchorAuth();
                }
            }
        });
        this.mAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.tomatolive.library.ui.fragment.-$$Lambda$HomeHotFragment$utSlLuYmJ2uLn61VWpuF1hqv4RQ
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view2, int i) {
                HomeHotFragment.this.lambda$initListener$2$HomeHotFragment(baseQuickAdapter, view2, i);
            }
        });
        this.mAdapter.setOnItemLongClickListener(new BaseQuickAdapter.OnItemLongClickListener() { // from class: com.tomatolive.library.ui.fragment.-$$Lambda$HomeHotFragment$wX_-f5rh77f_La470n8QF1CSMpg
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemLongClickListener
            public final boolean onItemLongClick(BaseQuickAdapter baseQuickAdapter, View view2, int i) {
                return HomeHotFragment.this.lambda$initListener$3$HomeHotFragment(baseQuickAdapter, view2, i);
            }
        });
        this.mRecyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.tomatolive.library.ui.fragment.HomeHotFragment.2
            @Override // android.support.p022v7.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                if (!HomeHotFragment.this.isRouterFlag) {
                    if (Math.abs(i2) > HomeHotFragment.this.mScrollThreshold) {
                        if (i2 > 0) {
                            HomeHotFragment.this.ivStartLive.setVisibility(4);
                        } else {
                            HomeHotFragment.this.ivStartLive.setVisibility(0);
                        }
                    }
                }
                super.onScrolled(recyclerView, i, i2);
            }

            @Override // android.support.p022v7.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView, int i) {
                if (i == 0 && HomeHotFragment.this.playManager != null) {
                    HomeHotFragment.this.playManager.onScrolled();
                    HomeHotFragment.this.playManager.onScrollStateChanged();
                }
                if (HomeHotFragment.this.isAutoPreLoadingMore(recyclerView)) {
                    HomeHotFragment.this.isLoadingMore = true;
                    HomeHotFragment.access$708(HomeHotFragment.this);
                    ((HomeHotPresenter) HomeHotFragment.this.mPresenter).getLiveList(HomeHotFragment.this.mStateView, HomeHotFragment.this.pageNum, false, false, HomeHotFragment.this.bindToLifecycle());
                }
            }
        });
    }

    public /* synthetic */ void lambda$initListener$0$HomeHotFragment() {
        if (!C3639ar.m59096a().m59073b(ConstantUtils.LIVE_LABEL_MENU, true)) {
            C21094c.m2907a().m2886d(new LabelMenuEvent());
        } else {
            sendRequest(true);
        }
    }

    public /* synthetic */ void lambda$initListener$1$HomeHotFragment(AbstractC11536j jVar) {
        if (!this.isRouterFlag) {
            this.ivStartLive.setVisibility(0);
        }
        if (!C3639ar.m59096a().m59073b(ConstantUtils.LIVE_LABEL_MENU, true)) {
            C21094c.m2907a().m2886d(new LabelMenuEvent());
            jVar.mo33366c();
            return;
        }
        jVar.mo33371b();
        ((HomeHotPresenter) this.mPresenter).getAllLiveList(bindToLifecycle());
        sendRequest(false);
        jVar.mo33366c();
    }

    public /* synthetic */ void lambda$initListener$2$HomeHotFragment(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        LiveEntity liveEntity = (LiveEntity) baseQuickAdapter.getItem(i);
        if (liveEntity != null) {
            if (liveEntity.isAd) {
                AppUtils.onLiveListClickAdEvent(this.mContext, liveEntity);
            } else {
                AppUtils.startTomatoLiveActivity(this.mContext, liveEntity, "1", getString(C14375R.string.fq_hot_list));
            }
        }
    }

    public /* synthetic */ boolean lambda$initListener$3$HomeHotFragment(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        PlayManager playManager;
        LiveEntity liveEntity = (LiveEntity) baseQuickAdapter.getItem(i);
        if (!(liveEntity == null || liveEntity.isAd || (playManager = this.playManager) == null)) {
            playManager.playVideoByPosition(i + baseQuickAdapter.getHeaderLayoutCount());
        }
        return true;
    }

    private void sendRequest(boolean z) {
        this.pageNum = 1;
        ((HomeHotPresenter) this.mPresenter).getLiveList(this.mStateView, this.pageNum, z, true, bindToLifecycle());
        ((HomeHotPresenter) this.mPresenter).getBannerList("1");
        ((HomeHotPresenter) this.mPresenter).getTopList();
        CacheUtils.updateCacheVersion();
    }

    @Override // com.tomatolive.library.p400ui.view.iview.IHomeHotView
    public void onAnchorAuthSuccess(AnchorEntity anchorEntity) {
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
                    WarnDialog.newInstance(WarnDialog.FROZEN_TIP).show(getChildFragmentManager());
                } else if (AppUtils.isEnableLiveHelperJump()) {
                    ((HomeHotPresenter) this.mPresenter).getLiveHelperAppConfig();
                } else {
                    startActivity(PrepareLiveActivity.class);
                }
            }
        }
    }

    @Override // com.tomatolive.library.p400ui.view.iview.IHomeHotView
    public void onDataListSuccess(List<LiveEntity> list, boolean z, boolean z2) {
        stopPlay();
        if (z2) {
            this.mRecyclerView.postDelayed(new Runnable() { // from class: com.tomatolive.library.ui.fragment.-$$Lambda$HomeHotFragment$3Nk6CG1W-a6aRWdNy70J728tZPg
                @Override // java.lang.Runnable
                public final void run() {
                    HomeHotFragment.this.lambda$onDataListSuccess$4$HomeHotFragment();
                }
            }, 800L);
            this.mAdapter.setNewData(list);
        } else {
            this.isLoadingMore = false;
            AbstractC18590z.m15369a(AppUtils.removeDuplicateList(this.mAdapter.getData(), list)).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).m15426a((AbstractC17741af) bindToLifecycle()).subscribe(new SimpleRxObserver<List<LiveEntity>>(false) { // from class: com.tomatolive.library.ui.fragment.HomeHotFragment.3
                public void accept(List<LiveEntity> list2) {
                    HomeHotFragment.this.mAdapter.addData((Collection) list2);
                }
            });
        }
        this.isNoMoreData = z;
        AppUtils.updateRefreshLayoutFinishStatus(this.mSmartRefreshLayout, z, z2);
    }

    @Override // com.tomatolive.library.p400ui.view.iview.IHomeHotView
    public void onDataListFail(boolean z) {
        if (!z) {
            this.isLoadingMore = false;
            this.mSmartRefreshLayout.mo33363d();
        }
    }

    @Override // com.tomatolive.library.base.BaseFragment
    public void onAutoRefreshData() {
        super.onAutoRefreshData();
        this.pageNum = 1;
        ((HomeHotPresenter) this.mPresenter).getLiveList(this.mStateView, this.pageNum, false, true, bindToLifecycle());
    }

    @Override // com.tomatolive.library.p400ui.view.iview.IHomeHotView
    public void onBannerListSuccess(List<BannerEntity> list) {
        HomeHotHeadView homeHotHeadView = this.headView;
        if (homeHotHeadView != null) {
            homeHotHeadView.initBannerImages(list);
        }
    }

    @Override // com.tomatolive.library.p400ui.view.iview.IHomeHotView
    public void onTopListSuccess(List<IndexRankEntity> list) {
        HomeHotHeadView homeHotHeadView = this.headView;
        if (homeHotHeadView != null) {
            homeHotHeadView.initTopList(list);
        }
    }

    @Override // com.tomatolive.library.p400ui.view.iview.IHomeHotView
    public void onLiveHelperAppConfigSuccess(LiveHelperAppConfigEntity liveHelperAppConfigEntity) {
        if (liveHelperAppConfigEntity != null) {
            AppUtils.toLiveHelperApp(this.mContext, liveHelperAppConfigEntity.androidPackageName, liveHelperAppConfigEntity.startLiveAppDownloadUrl, getChildFragmentManager());
        }
    }

    @Override // com.tomatolive.library.base.BaseFragment
    public void onEventMainThreadSticky(BaseEvent baseEvent) {
        super.onEventMainThreadSticky(baseEvent);
        if (!(baseEvent instanceof ListDataUpdateEvent)) {
            return;
        }
        if (!((ListDataUpdateEvent) baseEvent).isAutoRefresh) {
            sendRequest(true);
        } else if (getUserVisibleHint()) {
            onAutoRefreshData();
        }
    }

    @Override // com.tomatolive.library.base.BaseFragment
    public String getPageStayTimerType() {
        return getString(C14375R.string.fq_hot_list);
    }

    private void stopPlay() {
        PlayManager playManager = this.playManager;
        if (playManager != null) {
            playManager.stopPlay();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: resumePlay */
    public void lambda$onDataListSuccess$4$HomeHotFragment() {
        PlayManager playManager = this.playManager;
        if (playManager != null) {
            playManager.onRecyclerViewResume();
        }
    }

    private void pausePlay() {
        PlayManager playManager = this.playManager;
        if (playManager != null) {
            playManager.onRecyclerViewPause();
        }
    }

    private void onDestroyPlay() {
        PlayManager playManager = this.playManager;
        if (playManager != null) {
            playManager.onDestroyPlay();
        }
    }
}
