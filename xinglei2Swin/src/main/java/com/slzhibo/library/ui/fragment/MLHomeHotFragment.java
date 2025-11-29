package com.slzhibo.library.ui.fragment;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.OnScrollListener;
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
import com.slzhibo.library.ui.adapter.HomeLiveAllAdapter;
import com.slzhibo.library.ui.presenter.MLHomeHotPresenter;
import com.slzhibo.library.ui.view.dialog.alert.WarnDialog;
import com.slzhibo.library.ui.view.dialog.confirm.AnchorAuthDialog;
import com.slzhibo.library.ui.view.divider.RVDividerLiveAll;
import com.slzhibo.library.ui.view.emptyview.RecyclerEmptyView;
import com.slzhibo.library.ui.view.headview.MLHomeHotHeadView;
import com.slzhibo.library.ui.view.iview.IMLHomeHotView;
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

    public static MLHomeHotFragment newInstance() {
        Bundle bundle = new Bundle();
        Fragment mLHomeHotFragment = new MLHomeHotFragment();
        mLHomeHotFragment.setArguments(bundle);
        return mLHomeHotFragment;
    }

    protected MLHomeHotPresenter createPresenter() {
        return new MLHomeHotPresenter(this.mContext, this);
    }

    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
    }

    public int getLayoutId() {
        return R.layout.fq_ml_fragment_home_hot;
    }

    protected View injectStateView(View view) {
        return view.findViewById(R.id.fl_content_view);
    }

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

    @SuppressLint({"ClickableViewAccessibility"})
    public void initListener(View view) {
        super.initListener(view);
        this.mStateView.setOnRetryClickListener(new -$$Lambda$MLHomeHotFragment$lSaudhlGbJPwQVrbuJHirJEgbUA());
        this.mSmartRefreshLayout.setOnRefreshListener(new -$$Lambda$MLHomeHotFragment$NUbSmXdaTM4j-nVmKshFgDXPyDA());
        RxView.clicks(this.ivStartLive).throttleFirst(2, TimeUnit.SECONDS).subscribe(new SimpleRxObserver<Object>() {
            public void accept(Object obj) {
                if (AppUtils.isLogin(MLHomeHotFragment.this.mContext) != null) {
                    ((MLHomeHotPresenter) MLHomeHotFragment.this.mPresenter).onAnchorAuth();
                }
            }
        });
        this.mAdapter.setOnItemClickListener(new -$$Lambda$MLHomeHotFragment$xJ21fw0aKdXTG9NT6BN6TG1FLpI());
        this.mAdapter.setOnItemLongClickListener(new -$$Lambda$MLHomeHotFragment$x5bosf9oegnUpgcEDbSI8bVNHqA());
        this.mRecyclerView.addOnScrollListener(new OnScrollListener() {
            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                if (MLHomeHotFragment.this.isEnableHomeStartLive()) {
                    if ((Math.abs(i2) > MLHomeHotFragment.this.mScrollThreshold ? 1 : null) != null) {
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

            public void onScrollStateChanged(RecyclerView recyclerView, int i) {
                if (i == 0) {
                    recyclerView.postDelayed(new -$$Lambda$MLHomeHotFragment$2$FmkEzsbeJPAViGon1TLethXRS0w(), 300);
                }
                if (MLHomeHotFragment.this.isAutoPreLoadingMore(recyclerView) != null) {
                    MLHomeHotFragment.this.isLoadingMore = 1;
                    MLHomeHotFragment.this.pageNum = MLHomeHotFragment.this.pageNum + 1;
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
        CacheUtils.updateCacheVersion();
        this.pageNum = 1;
        ((MLHomeHotPresenter) this.mPresenter).getLiveListFirst(this.mStateView, this.pageNum, z, true, bindToLifecycle());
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
                    ((MLHomeHotPresenter) this.mPresenter).getLiveHelperAppConfig();
                }
            }
        }
    }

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
            this.mAdapter.setSpanSizeLookup(new -$$Lambda$MLHomeHotFragment$lMwY9EZlrF7u8P1pl4qwovv_WFo(this, z));
            this.mAdapter.setNewData(list);
            this.mRecyclerView.postDelayed(new -$$Lambda$MLHomeHotFragment$UyxtRnEmG2sNKcmXMjLshG3CZUg(), 800);
        } else {
            this.isLoadingMore = false;
            Observable.just(AppUtils.removeDuplicateList(this.mAdapter.getData(), list)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<List<LiveEntity>>(this.mContext, false) {
                public void accept(List<LiveEntity> list) {
                    MLHomeHotFragment.this.mAdapter.addData(list);
                }
            });
        }
        this.isNoMoreData = z2;
        AppUtils.updateRefreshLayoutFinishStatus(this.mSmartRefreshLayout, z2, z3);
    }

    public /* synthetic */ int lambda$onDataListSuccess$4$MLHomeHotFragment(boolean z, GridLayoutManager gridLayoutManager, int i) {
        if (z) {
            ((MLHomeHotPresenter) this.mPresenter).getClass();
            if (i == true) {
                return true;
            }
        }
        return true;
    }

    public /* synthetic */ void lambda$onDataListSuccess$5$MLHomeHotFragment() {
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
        sendRequest(false);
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

    public void onTypeTagDataListSuccess(List<LabelEntity> list) {
        this.headView.initTypeTagDataList(list);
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

    private void onDestroyPlay() {
        PlayManager playManager = this.playManager;
        if (playManager != null) {
            playManager.onDestroyPlay();
        }
    }

    private boolean isEnableHomeStartLive() {
        return SLLiveSDK.getSingleton().isEnableHomeStartLive();
    }
}
