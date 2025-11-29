package com.slzhibo.library.ui.fragment;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.slzhibo.library.R;
import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.LabelEntity;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.model.LiveHelperAppConfigEntity;
import com.slzhibo.library.model.event.BaseEvent;
import com.slzhibo.library.model.event.ListDataUpdateEvent;
import com.slzhibo.library.ui.activity.home.AnchorAuthResultActivity;
import com.slzhibo.library.ui.activity.mylive.MyLiveActivity;
import com.slzhibo.library.ui.adapter.HomeLiveAllAdapter;
import com.slzhibo.library.ui.fragment.MLHomeHotFragment;
import com.slzhibo.library.ui.presenter.MLHomeHotPresenter;
import com.slzhibo.library.ui.view.dialog.alert.WarnDialog;
import com.slzhibo.library.ui.view.dialog.confirm.AnchorAuthDialog;
import com.slzhibo.library.ui.view.divider.RVDividerLiveAll;
import com.slzhibo.library.ui.view.emptyview.RecyclerEmptyView;
import com.slzhibo.library.ui.view.headview.MLHomeHotHeadView;
import com.slzhibo.library.ui.view.iview.IMLHomeHotView;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.ui.view.widget.rxbinding2.view.RxView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener;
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
import java.util.Collection;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class MLHomeHotFragment extends BaseFragment<MLHomeHotPresenter> implements IMLHomeHotView {
    private MLHomeHotHeadView headView;
    private RVDividerLiveAll itemDecoration;
    private ImageView ivStartLive;
    private HomeLiveAllAdapter mAdapter;
    private List<LiveEntity> mListData = new ArrayList();
    private RecyclerView mRecyclerView;
    private int mScrollThreshold;
    private SmartRefreshLayout mSmartRefreshLayout;
    private PlayManager playManager;

    @Override // com.slzhibo.library.base.BaseFragment
    public boolean isAutoRefreshDataEnable() {
        return true;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public boolean isEnablePageStayReport() {
        return true;
    }

    @Override // com.slzhibo.library.ui.view.iview.IMLHomeHotView
    public void onLiveHelperAppConfigFail() {
    }

    @Override // com.slzhibo.library.base.BaseView
    public void onResultError(int i) {
    }

    static /* synthetic */ int access$808(MLHomeHotFragment mLHomeHotFragment) {
        int i = mLHomeHotFragment.pageNum;
        mLHomeHotFragment.pageNum = i + 1;
        return i;
    }

    public static MLHomeHotFragment newInstance() {
        Bundle bundle = new Bundle();
        MLHomeHotFragment mLHomeHotFragment = new MLHomeHotFragment();
        mLHomeHotFragment.setArguments(bundle);
        return mLHomeHotFragment;
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseFragment
    public MLHomeHotPresenter createPresenter() {
        return new MLHomeHotPresenter(this.mContext, this);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public int getLayoutId() {
        return R.layout.fq_ml_fragment_home_hot;
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseFragment
    public View injectStateView(View view) {
        return view.findViewById(R.id.fl_content_view);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initView(View view, @Nullable Bundle bundle) {
        this.mSmartRefreshLayout = (SmartRefreshLayout) view.findViewById(R.id.refreshLayout);
        this.mRecyclerView = (RecyclerView) view.findViewById(R.id.recycler_view);
        this.ivStartLive = (ImageView) view.findViewById(R.id.fab);
        this.playManager = new PlayManager(this.mContext);
        ((MLHomeHotPresenter) this.mPresenter).getAllLiveList(bindToLifecycle());
        this.mScrollThreshold = getResources().getDimensionPixelOffset(R.dimen.fq_fab_scroll_threshold);
        initAdapter();
        ((MLHomeHotPresenter) this.mPresenter).sendTypeTagRequest();
        this.ivStartLive.setImageResource(R.drawable.fq_ic_add_live_new);
        if (isEnableHomeStartLive()) {
            this.ivStartLive.setVisibility(0);
            AnimUtils.playLiveScaleAnim(this.ivStartLive);
            return;
        }
        this.ivStartLive.setVisibility(4);
    }

    @Override // android.support.v4.app.Fragment, com.slzhibo.library.base.BaseFragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (z) {
            lambda$onDataListSuccess$5$MLHomeHotFragment();
        } else {
            pausePlay();
        }
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxFragment, android.support.v4.app.Fragment, com.slzhibo.library.base.BaseFragment
    public void onResume() {
        super.onResume();
        if (getUserVisibleHint()) {
            lambda$onDataListSuccess$5$MLHomeHotFragment();
        }
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxFragment, android.support.v4.app.Fragment, com.slzhibo.library.base.BaseFragment
    public void onPause() {
        super.onPause();
        pausePlay();
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxFragment, android.support.v4.app.Fragment, com.slzhibo.library.base.BaseFragment
    public void onDestroy() {
        super.onDestroy();
        onDestroyPlay();
    }

    private void initAdapter() {
        this.itemDecoration = new RVDividerLiveAll(this.mContext, true, R.color.fq_colorWhite);
        this.headView = new MLHomeHotHeadView(this.mContext);
        this.mAdapter = new HomeLiveAllAdapter(this.mListData);
        this.mRecyclerView.setHasFixedSize(true);
        this.mRecyclerView.setLayoutManager(new GridLayoutManager(this.mContext, 2));
        this.mRecyclerView.addItemDecoration(this.itemDecoration);
        this.mRecyclerView.setAdapter(this.mAdapter);
        this.mAdapter.bindToRecyclerView(this.mRecyclerView);
        this.mAdapter.addHeaderView(this.headView);
        this.mAdapter.setEmptyView(new RecyclerEmptyView(this.mContext));
        this.mAdapter.setHeaderAndEmpty(true);
        this.playManager.initRecyclerViewPlayManager(this.mRecyclerView);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    @SuppressLint({"ClickableViewAccessibility"})
    public void initListener(View view) {
        super.initListener(view);
        this.mStateView.setOnRetryClickListener(new StateView.OnRetryClickListener() {
            /* class com.slzhibo.library.ui.fragment.$$Lambda$MLHomeHotFragment$lSaudhlGbJPwQVrbuJHirJEgbUA */

            @Override // com.slzhibo.library.ui.view.widget.StateView.OnRetryClickListener
            public final void onRetryClick() {
                MLHomeHotFragment.this.lambda$initListener$0$MLHomeHotFragment();
            }
        });
        this.mSmartRefreshLayout.setOnRefreshListener(new OnRefreshListener() {
            /* class com.slzhibo.library.ui.fragment.$$Lambda$MLHomeHotFragment$NUbSmXdaTM4jnVmKshFgDXPyDA */

            @Override // com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
            public final void onRefresh(RefreshLayout refreshLayout) {
                MLHomeHotFragment.this.lambda$initListener$1$MLHomeHotFragment(refreshLayout);
            }
        });
        RxView.clicks(this.ivStartLive).throttleFirst(2, TimeUnit.SECONDS).subscribe(new SimpleRxObserver<Object>() {
            /* class com.slzhibo.library.ui.fragment.MLHomeHotFragment.AnonymousClass1 */

            @Override // com.slzhibo.library.utils.live.SimpleRxObserver
            public void accept(Object obj) {
                if (AppUtils.isLogin(MLHomeHotFragment.this.mContext)) {
                    MLHomeHotFragment.this.mContext.startActivity(new Intent(MLHomeHotFragment.this.mContext, MyLiveActivity.class));
                }
            }
        });
        this.mAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() {
            /* class com.slzhibo.library.ui.fragment.$$Lambda$MLHomeHotFragment$xJ21fw0aKdXTG9NT6BN6TG1FLpI */

            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                MLHomeHotFragment.this.lambda$initListener$2$MLHomeHotFragment(baseQuickAdapter, view, i);
            }
        });
        this.mAdapter.setOnItemLongClickListener(new BaseQuickAdapter.OnItemLongClickListener() {
            /* class com.slzhibo.library.ui.fragment.$$Lambda$MLHomeHotFragment$x5bosf9oegnUpgcEDbSI8bVNHqA */

            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemLongClickListener
            public final boolean onItemLongClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                return MLHomeHotFragment.this.lambda$initListener$3$MLHomeHotFragment(baseQuickAdapter, view, i);
            }
        });
        this.mRecyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() {
            /* class com.slzhibo.library.ui.fragment.MLHomeHotFragment.AnonymousClass2 */

            @Override // android.support.v7.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                if (MLHomeHotFragment.this.isEnableHomeStartLive()) {
                    if (Math.abs(i2) > MLHomeHotFragment.this.mScrollThreshold) {
                        if (i2 > 0) {
                            MLHomeHotFragment.this.ivStartLive.setVisibility(4);
                        } else {
                            MLHomeHotFragment.this.ivStartLive.setVisibility(0);
                        }
                    }
                }
                MLHomeHotFragment.this.headView.typeTagDialogDismiss();
                super.onScrolled(recyclerView, i, i2);
            }

            @Override // android.support.v7.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView, int i) {
                if (i == 0) {
                    recyclerView.postDelayed(new Runnable() {
                        /* class com.slzhibo.library.ui.fragment.$$Lambda$MLHomeHotFragment$2$FmkEzsbeJPAViGon1TLethXRS0w */

                        public final void run() {
                            MLHomeHotFragment.AnonymousClass2.this.lambda$onScrollStateChanged$0$MLHomeHotFragment$2();
                        }
                    }, 300);
                }
                if (MLHomeHotFragment.this.isAutoPreLoadingMore(recyclerView)) {
                    MLHomeHotFragment.this.isLoadingMore = true;
                    MLHomeHotFragment.access$808(MLHomeHotFragment.this);
                    ((MLHomeHotPresenter) MLHomeHotFragment.this.mPresenter).getLiveList(MLHomeHotFragment.this.mStateView, MLHomeHotFragment.this.pageNum, false, false, MLHomeHotFragment.this.bindToLifecycle());
                }
            }

            public /* synthetic */ void lambda$onScrollStateChanged$0$MLHomeHotFragment$2() {
                if (MLHomeHotFragment.this.playManager != null) {
                    MLHomeHotFragment.this.playManager.onScrolled();
                    MLHomeHotFragment.this.playManager.onScrollStateChanged();
                }
            }
        });
    }

    public /* synthetic */ void lambda$initListener$0$MLHomeHotFragment() {
        sendRequest(true);
    }

    public /* synthetic */ void lambda$initListener$1$MLHomeHotFragment(RefreshLayout refreshLayout) {
        refreshLayout.resetNoMoreData();
        ((MLHomeHotPresenter) this.mPresenter).getAllLiveList(bindToLifecycle());
        ((MLHomeHotPresenter) this.mPresenter).sendTypeTagRequest();
        sendRequest(false);
        refreshLayout.finishRefresh();
    }

    public /* synthetic */ void lambda$initListener$2$MLHomeHotFragment(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        AppUtils.startSLLiveActivityByHomeList(this.mContext, (LiveEntity) baseQuickAdapter.getItem(i), getString(R.string.fq_hot_list));
    }

    public /* synthetic */ boolean lambda$initListener$3$MLHomeHotFragment(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        PlayManager playManager2;
        LiveEntity liveEntity = (LiveEntity) baseQuickAdapter.getItem(i);
        if (!(liveEntity == null || !liveEntity.isCoverPreview() || (playManager2 = this.playManager) == null)) {
            playManager2.playVideoByPosition(i + baseQuickAdapter.getHeaderLayoutCount());
        }
        return true;
    }

    private void sendRequest(boolean z) {
        CacheUtils.updateCacheVersion();
        this.pageNum = 1;
        ((MLHomeHotPresenter) this.mPresenter).getLiveListFirst(this.mStateView, this.pageNum, z, true, bindToLifecycle());
    }

    @Override // com.slzhibo.library.ui.view.iview.IMLHomeHotView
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
                } else {
                    ((MLHomeHotPresenter) this.mPresenter).getLiveHelperAppConfig();
                }
            }
        }
    }

    @Override // com.slzhibo.library.ui.view.iview.IMLHomeHotView
    public void onDataListSuccess(List<LiveEntity> list, boolean z, boolean z2, boolean z3) {
        stopPlay();
        if (z3) {
            if (this.mRecyclerView.getItemDecorationCount() > 0) {
                this.mRecyclerView.removeItemDecoration(this.itemDecoration);
            }
            this.itemDecoration.setHasBanner(z);
            RVDividerLiveAll rVDividerLiveAll = this.itemDecoration;
            ((MLHomeHotPresenter) this.mPresenter).getClass();
            rVDividerLiveAll.setBannerSpanPosition(4);
            this.mRecyclerView.addItemDecoration(this.itemDecoration);
            this.mAdapter.setSpanSizeLookup(new BaseQuickAdapter.SpanSizeLookup(z) {
                /* class com.slzhibo.library.ui.fragment.$$Lambda$MLHomeHotFragment$0EepMmgvFmYJBZFfmNdRX5RWHc */
                private final /* synthetic */ boolean f$1;

                {
                    this.f$1 = r2;
                }

                @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.SpanSizeLookup
                public final int getSpanSize(GridLayoutManager gridLayoutManager, int i) {
                    return MLHomeHotFragment.this.lambda$onDataListSuccess$4$MLHomeHotFragment(this.f$1, gridLayoutManager, i);
                }
            });
            this.mAdapter.setNewData(list);
            this.mRecyclerView.postDelayed(new Runnable() {
                /* class com.slzhibo.library.ui.fragment.$$Lambda$MLHomeHotFragment$UyxtRnEmG2sNKcmXMjLshG3CZUg */

                public final void run() {
                    MLHomeHotFragment.this.lambda$onDataListSuccess$5$MLHomeHotFragment();
                }
            }, 800);
        } else {
            this.isLoadingMore = false;
            Observable.just(AppUtils.removeDuplicateList(this.mAdapter.getData(), list)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<List<LiveEntity>>(this.mContext, false) {
                /* class com.slzhibo.library.ui.fragment.MLHomeHotFragment.AnonymousClass3 */

                public void accept(List<LiveEntity> list) {
                    MLHomeHotFragment.this.mAdapter.addData((Collection) list);
                }
            });
        }
        this.isNoMoreData = z2;
        AppUtils.updateRefreshLayoutFinishStatus(this.mSmartRefreshLayout, z2, z3);
    }

    public /* synthetic */ int lambda$onDataListSuccess$4$MLHomeHotFragment(boolean z, GridLayoutManager gridLayoutManager, int i) {
        if (z) {
            ((MLHomeHotPresenter) this.mPresenter).getClass();
            if (i == 4) {
                return 2;
            }
        }
        return 1;
    }

    @Override // com.slzhibo.library.ui.view.iview.IMLHomeHotView
    public void onDataListFail(boolean z) {
        if (!z) {
            this.isLoadingMore = false;
            this.mSmartRefreshLayout.finishLoadMore();
        }
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void onAutoRefreshData() {
        super.onAutoRefreshData();
        sendRequest(false);
    }

    @Override // com.slzhibo.library.ui.view.iview.IMLHomeHotView
    public void onLiveHelperAppConfigSuccess(LiveHelperAppConfigEntity liveHelperAppConfigEntity) {
        if (liveHelperAppConfigEntity == null) {
            showToast(R.string.fq_start_live_helper_error_tips);
        } else if (TextUtils.isEmpty(liveHelperAppConfigEntity.androidPackageName)) {
            showToast(R.string.fq_start_live_helper_error_tips);
        } else {
            AppUtils.toLiveHelperApp(this.mContext, liveHelperAppConfigEntity.androidPackageName, liveHelperAppConfigEntity.startLiveAppDownloadUrl, getChildFragmentManager());
        }
    }

    @Override // com.slzhibo.library.ui.view.iview.IMLHomeHotView
    public void onTypeTagDataListSuccess(List<LabelEntity> list) {
        this.headView.initTypeTagDataList(list);
    }

    @Override // com.slzhibo.library.base.BaseFragment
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

    @Override // com.slzhibo.library.base.BaseFragment
    public String getPageStayTimerType() {
        return getString(R.string.fq_hot_list);
    }

    private void stopPlay() {
        PlayManager playManager2 = this.playManager;
        if (playManager2 != null) {
            playManager2.stopPlayByRecyclerMode();
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: resumePlay */
    public void lambda$onDataListSuccess$5$MLHomeHotFragment() {
        PlayManager playManager2 = this.playManager;
        if (playManager2 != null) {
            playManager2.onRecyclerViewResume();
        }
    }

    private void pausePlay() {
        PlayManager playManager2 = this.playManager;
        if (playManager2 != null) {
            playManager2.onRecyclerViewPause();
        }
    }

    private void onDestroyPlay() {
        PlayManager playManager2 = this.playManager;
        if (playManager2 != null) {
            playManager2.onDestroyPlay();
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private boolean isEnableHomeStartLive() {
        return SLLiveSDK.getSingleton().isEnableHomeStartLive();
    }
}
