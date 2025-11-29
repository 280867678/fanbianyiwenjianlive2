package com.slzhibo.library.p095ui.fragment;

import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.p005v7.widget.GridLayoutManager;
import android.support.p005v7.widget.RecyclerView;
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
import com.slzhibo.library.p095ui.adapter.HomeLiveAllAdapter;
import com.slzhibo.library.p095ui.fragment.HomeAllFragment;
import com.slzhibo.library.p095ui.presenter.HomeAllPresenter;
import com.slzhibo.library.p095ui.view.divider.RVDividerLiveAll;
import com.slzhibo.library.p095ui.view.emptyview.RecyclerEmptyView;
import com.slzhibo.library.p095ui.view.iview.IHomeAllView;
import com.slzhibo.library.p095ui.view.widget.StateView;
import com.slzhibo.library.p095ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.p095ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.p095ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.live.PlayManager;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import p114io.reactivex.Observable;
import p114io.reactivex.android.schedulers.AndroidSchedulers;
import p114io.reactivex.schedulers.Schedulers;

/* renamed from: com.slzhibo.library.ui.fragment.HomeAllFragment */
public class HomeAllFragment extends BaseFragment<HomeAllPresenter> implements IHomeAllView {
    private int bannerSpanPosition = 6;
    private RVDividerLiveAll itemDecoration;
    private HomeLiveAllAdapter mAdapter;
    private List<LiveEntity> mListData = new ArrayList();
    private RecyclerView mRecyclerView;
    private SmartRefreshLayout mSmartRefreshLayout;
    private PlayManager playManager;

    private void onDestroyPlay() {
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

    static /* synthetic */ int access$308(HomeAllFragment homeAllFragment) {
        int i = homeAllFragment.pageNum;
        homeAllFragment.pageNum = i + 1;
        return i;
    }

    public static HomeAllFragment newInstance() {
        Bundle bundle = new Bundle();
        HomeAllFragment homeAllFragment = new HomeAllFragment();
        homeAllFragment.setArguments(bundle);
        return homeAllFragment;
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseFragment
    public HomeAllPresenter createPresenter() {
        return new HomeAllPresenter(this.mContext, this);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public int getLayoutId() {
        return R$layout.fq_fragment_home_sort;
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseFragment
    public View injectStateView(View view) {
        return view.findViewById(R$id.fl_content_view);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initView(View view, @Nullable Bundle bundle) {
        this.mSmartRefreshLayout = (SmartRefreshLayout) view.findViewById(R$id.refreshLayout);
        this.mRecyclerView = (RecyclerView) view.findViewById(R$id.recycler_view);
        this.playManager = new PlayManager(this.mContext);
        initAdapter();
    }

    private void initAdapter() {
        this.mAdapter = new HomeLiveAllAdapter(this.mListData);
        this.mRecyclerView.setHasFixedSize(true);
        this.mRecyclerView.setAdapter(this.mAdapter);
        this.mRecyclerView.setLayoutManager(new GridLayoutManager(this.mContext, 2));
        this.mAdapter.bindToRecyclerView(this.mRecyclerView);
        this.mAdapter.setEmptyView(new RecyclerEmptyView(this.mContext));
        this.playManager.initRecyclerViewPlayManager(this.mRecyclerView);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void onLazyLoad() {
        sendRequest(true, true);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void onFragmentVisible(boolean z) {
        super.onFragmentVisible(z);
        if (z) {
            lambda$onDataListSuccess$3$HomeAllFragment();
        } else {
            pausePlay();
        }
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxFragment, android.support.p002v4.app.Fragment, com.slzhibo.library.base.BaseFragment
    public void onResume() {
        super.onResume();
        if (getUserVisibleHint()) {
            lambda$onDataListSuccess$3$HomeAllFragment();
        }
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxFragment, android.support.p002v4.app.Fragment, com.slzhibo.library.base.BaseFragment
    public void onPause() {
        super.onPause();
        pausePlay();
    }

    @Override // com.slzhibo.library.utils.rxlifecycle2.components.support.RxFragment, android.support.p002v4.app.Fragment, com.slzhibo.library.base.BaseFragment
    public void onDestroy() {
        super.onDestroy();
        onDestroyPlay();
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initListener(View view) {
        super.initListener(view);
        this.mStateView.setOnRetryClickListener(new StateView.OnRetryClickListener() {
            /* class com.slzhibo.library.p095ui.fragment.$$Lambda$HomeAllFragment$FfR87_b4XoGNDG1HM4Ut6sii4Vg */

            @Override // com.slzhibo.library.p095ui.view.widget.StateView.OnRetryClickListener
            public final void onRetryClick() {
                HomeAllFragment.this.lambda$initListener$0$HomeAllFragment();
            }
        });
        this.mSmartRefreshLayout.setOnRefreshListener(new OnRefreshListener() {
            /* class com.slzhibo.library.p095ui.fragment.HomeAllFragment.C31831 */

            @Override // com.slzhibo.library.p095ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                refreshLayout.resetNoMoreData();
                ((BaseFragment) HomeAllFragment.this).pageNum = 1;
                HomeAllFragment.this.sendRequest(false, true);
                refreshLayout.finishRefresh();
            }
        });
        this.mAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() {
            /* class com.slzhibo.library.p095ui.fragment.$$Lambda$HomeAllFragment$jC5iyaib9lag9Za8VOHxaVs4ohc */

            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                HomeAllFragment.this.lambda$initListener$1$HomeAllFragment(baseQuickAdapter, view, i);
            }
        });
        this.mAdapter.setOnItemLongClickListener(new BaseQuickAdapter.OnItemLongClickListener() {
            /* class com.slzhibo.library.p095ui.fragment.$$Lambda$HomeAllFragment$OUpWCpZP9ivmyhCl_fvy3vCm60 */

            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemLongClickListener
            public final boolean onItemLongClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                return HomeAllFragment.this.lambda$initListener$2$HomeAllFragment(baseQuickAdapter, view, i);
            }
        });
        this.mRecyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() {
            /* class com.slzhibo.library.p095ui.fragment.HomeAllFragment.C31842 */

            @Override // android.support.p005v7.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                super.onScrolled(recyclerView, i, i2);
            }

            @Override // android.support.p005v7.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView, int i) {
                if (i == 0) {
                    recyclerView.postDelayed(new Runnable() {
                        /* class com.slzhibo.library.p095ui.fragment.$$Lambda$HomeAllFragment$2$saUOl8FBVM9xBHAXUcHRmlelovQ */

                        public final void run() {
                            HomeAllFragment.C31842.this.lambda$onScrollStateChanged$0$HomeAllFragment$2();
                        }
                    }, 300);
                }
                if (HomeAllFragment.this.isAutoPreLoadingMore(recyclerView)) {
                    ((BaseFragment) HomeAllFragment.this).isLoadingMore = true;
                    HomeAllFragment.access$308(HomeAllFragment.this);
                    ((HomeAllPresenter) ((BaseFragment) HomeAllFragment.this).mPresenter).getLiveList(((BaseFragment) HomeAllFragment.this).mStateView, ((BaseFragment) HomeAllFragment.this).pageNum, false, false, HomeAllFragment.this.bindToLifecycle());
                }
            }

            public /* synthetic */ void lambda$onScrollStateChanged$0$HomeAllFragment$2() {
                if (HomeAllFragment.this.playManager != null) {
                    HomeAllFragment.this.playManager.onScrolled();
                    HomeAllFragment.this.playManager.onScrollStateChanged();
                }
            }
        });
    }

    public /* synthetic */ void lambda$initListener$0$HomeAllFragment() {
        this.pageNum = 1;
        sendRequest(true, true);
    }

    public /* synthetic */ void lambda$initListener$1$HomeAllFragment(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        LiveEntity liveEntity = (LiveEntity) baseQuickAdapter.getItem(i);
        if (liveEntity != null) {
            if (liveEntity.isAd) {
                AppUtils.onLiveListClickAdEvent(this.mContext, liveEntity);
            } else if (liveEntity.isToLiveRoomByItemType()) {
                AppUtils.startSLLiveActivity(this.mContext, liveEntity, "1", getString(R$string.fq_all_list));
            }
        }
    }

    public /* synthetic */ boolean lambda$initListener$2$HomeAllFragment(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        PlayManager playManager2;
        LiveEntity liveEntity = (LiveEntity) baseQuickAdapter.getItem(i);
        if (!(liveEntity == null || !liveEntity.isCoverPreview() || (playManager2 = this.playManager) == null)) {
            playManager2.playVideoByPosition(i + baseQuickAdapter.getHeaderLayoutCount());
        }
        return true;
    }

    @Override // com.slzhibo.library.p095ui.view.iview.IHomeAllView
    public void onDataListSuccess(List<LiveEntity> list, boolean z, boolean z2, boolean z3) {
        stopPlay();
        if (z3) {
            this.mRecyclerView.postDelayed(new Runnable() {
                /* class com.slzhibo.library.p095ui.fragment.$$Lambda$HomeAllFragment$7e0gJRxXYT3i74JND32rxPpu58Y */

                public final void run() {
                    HomeAllFragment.this.lambda$onDataListSuccess$3$HomeAllFragment();
                }
            }, 800);
            if (this.itemDecoration == null) {
                this.itemDecoration = new RVDividerLiveAll(this.mContext, R$color.fq_colorWhite);
            }
            this.itemDecoration.setHasBanner(z);
            this.itemDecoration.setBannerSpanPosition(this.bannerSpanPosition);
            if (this.mRecyclerView.getItemDecorationCount() > 0) {
                this.mRecyclerView.removeItemDecoration(this.itemDecoration);
            }
            this.mRecyclerView.addItemDecoration(this.itemDecoration);
            this.mAdapter.setSpanSizeLookup(new BaseQuickAdapter.SpanSizeLookup(z) {
                /* class com.slzhibo.library.p095ui.fragment.$$Lambda$HomeAllFragment$xmfQ8Eg0m0MA8OOaoBoYDrNANGA */
                private final /* synthetic */ boolean f$1;

                {
                    this.f$1 = r2;
                }

                @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.SpanSizeLookup
                public final int getSpanSize(GridLayoutManager gridLayoutManager, int i) {
                    return HomeAllFragment.this.lambda$onDataListSuccess$4$HomeAllFragment(this.f$1, gridLayoutManager, i);
                }
            });
            this.mAdapter.setNewData(list);
        } else {
            this.isLoadingMore = false;
            Observable.just(AppUtils.removeDuplicateList(this.mAdapter.getData(), list)).subscribeOn(Schedulers.m3306io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<List<LiveEntity>>(this.mContext, false) {
                /* class com.slzhibo.library.p095ui.fragment.HomeAllFragment.C31853 */

                public void accept(List<LiveEntity> list) {
                    HomeAllFragment.this.mAdapter.addData((Collection) list);
                }
            });
        }
        this.isNoMoreData = z2;
        AppUtils.updateRefreshLayoutFinishStatus(this.mSmartRefreshLayout, z2, z3);
    }

    public /* synthetic */ int lambda$onDataListSuccess$4$HomeAllFragment(boolean z, GridLayoutManager gridLayoutManager, int i) {
        return (!z || i != this.bannerSpanPosition) ? 1 : 2;
    }

    @Override // com.slzhibo.library.p095ui.view.iview.IHomeAllView
    public void onDataListFail(boolean z) {
        if (!z) {
            this.isLoadingMore = false;
            this.mSmartRefreshLayout.finishLoadMore();
        }
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void onEventMainThread(BaseEvent baseEvent) {
        super.onEventMainThread(baseEvent);
        if ((baseEvent instanceof ListDataUpdateEvent) && ((ListDataUpdateEvent) baseEvent).isAutoRefresh && getUserVisibleHint()) {
            onAutoRefreshData();
        }
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void onAutoRefreshData() {
        super.onAutoRefreshData();
        this.pageNum = 1;
        sendRequest(false, true);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public String getPageStayTimerType() {
        return getString(R$string.fq_all_list);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void sendRequest(boolean z, boolean z2) {
        if (z2) {
            SLLiveSDK.getSingleton().onAllLiveListUpdate(bindToLifecycle());
            ((HomeAllPresenter) this.mPresenter).getLiveListFirst(this.mStateView, this.pageNum, z, true, bindToLifecycle());
            return;
        }
        ((HomeAllPresenter) this.mPresenter).getLiveList(this.mStateView, this.pageNum, z, false, bindToLifecycle());
    }

    private void stopPlay() {
        PlayManager playManager2 = this.playManager;
        if (playManager2 != null) {
            playManager2.stopPlay();
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: resumePlay */
    public void lambda$onDataListSuccess$3$HomeAllFragment() {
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
}
