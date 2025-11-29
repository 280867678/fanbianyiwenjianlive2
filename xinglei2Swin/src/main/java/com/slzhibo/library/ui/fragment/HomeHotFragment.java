package com.slzhibo.library.ui.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.OnScrollListener;
import com.blankj.utilcode.util.SPUtils;
import com.slzhibo.library.R;
import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.BannerEntity;
import com.slzhibo.library.model.IndexRankEntity;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.model.LiveHelperAppConfigEntity;
import com.slzhibo.library.model.event.BaseEvent;
import com.slzhibo.library.model.event.LabelMenuEvent;
import com.slzhibo.library.model.event.ListDataUpdateEvent;
import com.slzhibo.library.ui.activity.home.AnchorAuthResultActivity;
import com.slzhibo.library.ui.adapter.HomeLiveAllAdapter;
import com.slzhibo.library.ui.presenter.HomeHotPresenter;
import com.slzhibo.library.ui.view.dialog.alert.WarnDialog;
import com.slzhibo.library.ui.view.dialog.confirm.AnchorAuthDialog;
import com.slzhibo.library.ui.view.divider.RVDividerLive;
import com.slzhibo.library.ui.view.headview.HomeHotHeadView;
import com.slzhibo.library.ui.view.iview.IHomeHotView;
import com.slzhibo.library.ui.view.widget.rxbinding2.view.RxView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.utils.AnimUtils;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.CacheUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.live.PlayManager;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.greenrobot.eventbus.EventBus;

public class HomeHotFragment extends BaseFragment<HomeHotPresenter> implements IHomeHotView {
    private HomeHotHeadView headView;
    private boolean isRouterFlag = false;
    private ImageView ivStartLive;
    private HomeLiveAllAdapter mAdapter;
    private List<LiveEntity> mListData = new ArrayList();
    private RecyclerView mRecyclerView;
    private int mScrollThreshold;
    private SmartRefreshLayout mSmartRefreshLayout;
    private PlayManager playManager;

    private void onDestroyPlay() {
    }

    public boolean isAutoRefreshDataEnable() {
        return true;
    }

    public boolean isEnablePageStayReport() {
        return true;
    }

    public void onLiveHelperAppConfigFail() {
    }

    public void onResultError(int i) {
    }

    public static HomeHotFragment newInstance() {
        Bundle bundle = new Bundle();
        Fragment homeHotFragment = new HomeHotFragment();
        homeHotFragment.setArguments(bundle);
        return homeHotFragment;
    }

    public static HomeHotFragment newInstance(boolean z) {
        Bundle bundle = new Bundle();
        Fragment homeHotFragment = new HomeHotFragment();
        bundle.putBoolean(ConstantUtils.RESULT_FLAG, z);
        homeHotFragment.setArguments(bundle);
        return homeHotFragment;
    }

    protected HomeHotPresenter createPresenter() {
        return new HomeHotPresenter(this.mContext, this);
    }

    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.isRouterFlag = bundle.getBoolean(ConstantUtils.RESULT_FLAG, false);
    }

    public int getLayoutId() {
        return R.layout.fq_fragment_home_hot;
    }

    protected View injectStateView(View view) {
        return view.findViewById(R.id.fl_content_view);
    }

    public void initView(View view, @Nullable Bundle bundle) {
        this.mSmartRefreshLayout = (SmartRefreshLayout) view.findViewById(R.id.refreshLayout);
        this.mRecyclerView = (RecyclerView) view.findViewById(R.id.recycler_view);
        this.ivStartLive = (ImageView) view.findViewById(R.id.fab);
        this.playManager = new PlayManager(this.mContext);
        ((HomeHotPresenter) this.mPresenter).getAllLiveList(bindToLifecycle());
        this.mScrollThreshold = getResources().getDimensionPixelOffset(R.dimen.fq_fab_scroll_threshold);
        initAdapter();
        if (this.isRouterFlag != null) {
            sendRequest(true);
        }
        this.ivStartLive.setImageResource(R.drawable.fq_ic_add_live_new);
        if (isEnableHomeStartLive() != null) {
            this.ivStartLive.setVisibility(null);
            AnimUtils.playLiveScaleAnim(this.ivStartLive);
            return;
        }
        this.ivStartLive.setVisibility(4);
    }

    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (z) {
            resumePlay();
        } else {
            pausePlay();
        }
    }

    public void onResume() {
        super.onResume();
        if (getUserVisibleHint()) {
            resumePlay();
        }
    }

    public void onPause() {
        super.onPause();
        pausePlay();
    }

    public void onDestroy() {
        super.onDestroy();
        onDestroyPlay();
    }

    private void initAdapter() {
        ((DefaultItemAnimator) this.mRecyclerView.getItemAnimator()).setSupportsChangeAnimations(false);
        this.headView = new HomeHotHeadView(this.mContext);
        this.mAdapter = new HomeLiveAllAdapter(this.mListData);
        this.mRecyclerView.setLayoutManager(new GridLayoutManager(this.mContext, 2));
        this.mRecyclerView.setHasFixedSize(true);
        this.mRecyclerView.addItemDecoration(new RVDividerLive(this.mContext, R.color.fq_colorWhite, true, true));
        this.mRecyclerView.setAdapter(this.mAdapter);
        this.mAdapter.bindToRecyclerView(this.mRecyclerView);
        this.mAdapter.addHeaderView(this.headView);
        this.mAdapter.setEmptyView(R.layout.fq_layout_empty_view_warp, this.mRecyclerView);
        this.mAdapter.setHeaderAndEmpty(true);
        this.playManager.initRecyclerViewPlayManager(this.mRecyclerView);
    }

    public void initListener(View view) {
        super.initListener(view);
        this.mStateView.setOnRetryClickListener(new -$$Lambda$HomeHotFragment$orYdTyTBVli0U3MpulIjVB4PRhY());
        this.mSmartRefreshLayout.setOnRefreshListener(new -$$Lambda$HomeHotFragment$jKvJup8c-fnfMHpqoBMRmfD1mXo());
        RxView.clicks(this.ivStartLive).throttleFirst(2, TimeUnit.SECONDS).subscribe(new SimpleRxObserver<Object>() {
            public void accept(Object obj) {
                if (AppUtils.isLogin(HomeHotFragment.this.mContext) != null) {
                    ((HomeHotPresenter) HomeHotFragment.this.mPresenter).onAnchorAuth();
                }
            }
        });
        this.mAdapter.setOnItemClickListener(new -$$Lambda$HomeHotFragment$Xpbn1airQwFDE0WQo76GEvnXrIA());
        this.mAdapter.setOnItemLongClickListener(new -$$Lambda$HomeHotFragment$vAC9IqRgZBIjfHsoOLPJIiDHWH4());
        this.mRecyclerView.addOnScrollListener(new OnScrollListener() {
            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                if (HomeHotFragment.this.isEnableHomeStartLive()) {
                    if ((Math.abs(i2) > HomeHotFragment.this.mScrollThreshold ? 1 : null) != null) {
                        if (i2 > 0) {
                            HomeHotFragment.this.ivStartLive.setVisibility(4);
                        } else {
                            HomeHotFragment.this.ivStartLive.setVisibility(0);
                        }
                    }
                }
                super.onScrolled(recyclerView, i, i2);
            }

            public void onScrollStateChanged(RecyclerView recyclerView, int i) {
                if (i == 0) {
                    recyclerView.postDelayed(new -$$Lambda$HomeHotFragment$2$a8sWZ0BwAtv3PtiRmLMw-jjeQ7s(), 500);
                }
                if (HomeHotFragment.this.isAutoPreLoadingMore(recyclerView)) {
                    HomeHotFragment.this.isLoadingMore = true;
                    HomeHotFragment.this.pageNum = HomeHotFragment.this.pageNum + 1;
                    ((HomeHotPresenter) HomeHotFragment.this.mPresenter).getLiveList(HomeHotFragment.this.mStateView, HomeHotFragment.this.pageNum, false, false, HomeHotFragment.this.bindToLifecycle());
                }
                super.onScrollStateChanged(recyclerView, i);
            }

            public /* synthetic */ void lambda$onScrollStateChanged$0$HomeHotFragment$2() {
                if (HomeHotFragment.this.playManager != null) {
                    HomeHotFragment.this.playManager.onScrolled();
                    HomeHotFragment.this.playManager.onScrollStateChanged();
                }
            }
        });
    }

    public /* synthetic */ void lambda$initListener$0$HomeHotFragment() {
        if (SPUtils.getInstance().getBoolean(ConstantUtils.LIVE_LABEL_MENU, true)) {
            sendRequest(true);
        } else {
            EventBus.getDefault().post(new LabelMenuEvent());
        }
    }

    public /* synthetic */ void lambda$initListener$1$HomeHotFragment(RefreshLayout refreshLayout) {
        if (SPUtils.getInstance().getBoolean(ConstantUtils.LIVE_LABEL_MENU, true)) {
            refreshLayout.resetNoMoreData();
            ((HomeHotPresenter) this.mPresenter).getAllLiveList(bindToLifecycle());
            sendRequest(false);
            refreshLayout.finishRefresh();
            return;
        }
        EventBus.getDefault().post(new LabelMenuEvent());
        refreshLayout.finishRefresh();
    }

    public /* synthetic */ void lambda$initListener$2$HomeHotFragment(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        AppUtils.startSLLiveActivityByHomeList(this.mContext, (LiveEntity) baseQuickAdapter.getItem(i), getString(R.string.fq_hot_list));
    }

    public /* synthetic */ boolean lambda$initListener$3$HomeHotFragment(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        LiveEntity liveEntity = (LiveEntity) baseQuickAdapter.getItem(i);
        if (!(liveEntity == null || liveEntity.isCoverPreview() == null)) {
            view = this.playManager;
            if (view != null) {
                view.playVideoByPosition(i + baseQuickAdapter.getHeaderLayoutCount());
            }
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
                if (anchorEntity.isFrozenFlag() != null) {
                    WarnDialog.newInstance(WarnDialog.FROZEN_TIP).show(getChildFragmentManager());
                } else {
                    ((HomeHotPresenter) this.mPresenter).getLiveHelperAppConfig();
                }
            }
        }
    }

    public void onDataListSuccess(List<LiveEntity> list, boolean z, boolean z2, boolean z3) {
        stopPlay();
        if (z3) {
            this.mRecyclerView.postDelayed(new -$$Lambda$HomeHotFragment$vn1xgAXTz6bX0-C8-MEIX6l8yyc(), 800);
            this.mAdapter.setNewData(list);
        } else {
            this.isLoadingMore = false;
            Observable.just(AppUtils.removeDuplicateList(this.mAdapter.getData(), list)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<List<LiveEntity>>(this.mContext, false) {
                public void accept(List<LiveEntity> list) {
                    HomeHotFragment.this.mAdapter.addData(list);
                }
            });
        }
        this.isNoMoreData = z2;
        AppUtils.updateRefreshLayoutFinishStatus(this.mSmartRefreshLayout, z2, z3);
    }

    public /* synthetic */ void lambda$onDataListSuccess$4$HomeHotFragment() {
        resumePlay();
    }

    public void onDataListFail(boolean z) {
        if (!z) {
            this.isLoadingMore = false;
            this.mSmartRefreshLayout.finishLoadMore();
        }
    }

    public void onAutoRefreshData() {
        super.onAutoRefreshData();
        this.pageNum = 1;
        ((HomeHotPresenter) this.mPresenter).getLiveList(this.mStateView, this.pageNum, false, true, bindToLifecycle());
    }

    public void onBannerListSuccess(List<BannerEntity> list) {
        HomeHotHeadView homeHotHeadView = this.headView;
        if (homeHotHeadView != null) {
            homeHotHeadView.initBannerImages(list);
        }
    }

    public void onTopListSuccess(List<IndexRankEntity> list) {
        HomeHotHeadView homeHotHeadView = this.headView;
        if (homeHotHeadView != null) {
            homeHotHeadView.initTopList(list);
        }
    }

    public void onLiveHelperAppConfigSuccess(LiveHelperAppConfigEntity liveHelperAppConfigEntity) {
        if (liveHelperAppConfigEntity == null) {
            showToast(R.string.fq_start_live_helper_error_tips);
        } else if (TextUtils.isEmpty(liveHelperAppConfigEntity.androidPackageName)) {
            showToast(R.string.fq_start_live_helper_error_tips);
        } else {
            AppUtils.toLiveHelperApp(this.mContext, liveHelperAppConfigEntity.androidPackageName, liveHelperAppConfigEntity.startLiveAppDownloadUrl, getChildFragmentManager());
        }
    }

    public void onEventMainThreadSticky(BaseEvent baseEvent) {
        super.onEventMainThreadSticky(baseEvent);
        if (baseEvent instanceof ListDataUpdateEvent) {
            if (((ListDataUpdateEvent) baseEvent).isAutoRefresh != null) {
                if (getUserVisibleHint() != null) {
                    onAutoRefreshData();
                }
                return;
            }
            sendRequest(true);
        }
    }

    public String getPageStayTimerType() {
        return getString(R.string.fq_hot_list);
    }

    private void stopPlay() {
        PlayManager playManager = this.playManager;
        if (playManager != null) {
            playManager.stopPlayByRecyclerMode();
        }
    }

    private void resumePlay() {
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

    private boolean isEnableHomeStartLive() {
        return SLLiveSDK.getSingleton().isEnableHomeStartLive();
    }
}
