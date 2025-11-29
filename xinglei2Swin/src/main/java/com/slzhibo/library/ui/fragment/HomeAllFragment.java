package com.slzhibo.library.ui.fragment;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.OnScrollListener;
import com.slzhibo.library.R;
import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.model.event.BaseEvent;
import com.slzhibo.library.model.event.ListDataUpdateEvent;
import com.slzhibo.library.ui.adapter.HomeLiveAllAdapter;
import com.slzhibo.library.ui.presenter.HomeAllPresenter;
import com.slzhibo.library.ui.view.divider.RVDividerLiveAll;
import com.slzhibo.library.ui.view.emptyview.RecyclerEmptyView;
import com.slzhibo.library.ui.view.iview.IHomeAllView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.live.PlayManager;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;

public class HomeAllFragment extends BaseFragment<HomeAllPresenter> implements IHomeAllView {
    private int bannerSpanPosition = 4;
    private RVDividerLiveAll itemDecoration;
    private HomeLiveAllAdapter mAdapter;
    private List<LiveEntity> mListData = new ArrayList();
    private RecyclerView mRecyclerView;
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

    public boolean isLazyLoad() {
        return true;
    }

    public void onResultError(int i) {
    }

    public static HomeAllFragment newInstance() {
        Bundle bundle = new Bundle();
        Fragment homeAllFragment = new HomeAllFragment();
        homeAllFragment.setArguments(bundle);
        return homeAllFragment;
    }

    protected HomeAllPresenter createPresenter() {
        return new HomeAllPresenter(this.mContext, this);
    }

    public int getLayoutId() {
        return R.layout.fq_fragment_home_sort;
    }

    protected View injectStateView(View view) {
        return view.findViewById(R.id.fl_content_view);
    }

    public void initView(View view, @Nullable Bundle bundle) {
        this.mSmartRefreshLayout = (SmartRefreshLayout) view.findViewById(R.id.refreshLayout);
        this.mRecyclerView = (RecyclerView) view.findViewById(R.id.recycler_view);
        this.playManager = new PlayManager(this.mContext);
        initAdapter();
    }

    private void initAdapter() {
        this.itemDecoration = new RVDividerLiveAll(this.mContext, R.color.fq_colorWhite);
        this.mAdapter = new HomeLiveAllAdapter(this.mListData);
        this.mRecyclerView.setHasFixedSize(true);
        this.mRecyclerView.setLayoutManager(new GridLayoutManager(this.mContext, 2));
        this.mRecyclerView.addItemDecoration(this.itemDecoration);
        this.mRecyclerView.setAdapter(this.mAdapter);
        this.mAdapter.bindToRecyclerView(this.mRecyclerView);
        this.mAdapter.setEmptyView(new RecyclerEmptyView(this.mContext));
        this.playManager.initRecyclerViewPlayManager(this.mRecyclerView);
    }

    public void onLazyLoad() {
        sendRequest(true, true);
    }

    public void onFragmentVisible(boolean z) {
        super.onFragmentVisible(z);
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

    public void initListener(View view) {
        super.initListener(view);
        this.mStateView.setOnRetryClickListener(new -$$Lambda$HomeAllFragment$FfR87_b4XoGNDG1HM4Ut6sii4Vg());
        this.mSmartRefreshLayout.setOnRefreshListener(new OnRefreshListener() {
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                refreshLayout.resetNoMoreData();
                HomeAllFragment.this.pageNum = 1;
                HomeAllFragment.this.sendRequest(false, true);
                refreshLayout.finishRefresh();
            }
        });
        this.mAdapter.setOnItemClickListener(new -$$Lambda$HomeAllFragment$jC5iyaib9lag9Za8VOHxaVs4ohc());
        this.mAdapter.setOnItemLongClickListener(new -$$Lambda$HomeAllFragment$OUpWCpZP9ivmyhCl_fvy3-vCm60());
        this.mRecyclerView.addOnScrollListener(new OnScrollListener() {
            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                super.onScrolled(recyclerView, i, i2);
            }

            public void onScrollStateChanged(RecyclerView recyclerView, int i) {
                if (i == 0) {
                    recyclerView.postDelayed(new -$$Lambda$HomeAllFragment$2$saUOl8FBVM9xBHAXUcHRmlelovQ(), 300);
                }
                if (HomeAllFragment.this.isAutoPreLoadingMore(recyclerView) != null) {
                    HomeAllFragment.this.isLoadingMore = 1;
                    HomeAllFragment.this.pageNum = HomeAllFragment.this.pageNum + 1;
                    ((HomeAllPresenter) HomeAllFragment.this.mPresenter).getLiveList(HomeAllFragment.this.mStateView, HomeAllFragment.this.pageNum, false, false, HomeAllFragment.this.bindToLifecycle());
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
        AppUtils.startSLLiveActivityByHomeList(this.mContext, (LiveEntity) baseQuickAdapter.getItem(i), getString(R.string.fq_all_list));
    }

    public /* synthetic */ boolean lambda$initListener$2$HomeAllFragment(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        LiveEntity liveEntity = (LiveEntity) baseQuickAdapter.getItem(i);
        if (!(liveEntity == null || liveEntity.isCoverPreview() == null)) {
            view = this.playManager;
            if (view != null) {
                view.playVideoByPosition(i + baseQuickAdapter.getHeaderLayoutCount());
            }
        }
        return true;
    }

    public void onDataListSuccess(List<LiveEntity> list, boolean z, boolean z2, boolean z3) {
        stopPlay();
        if (z3) {
            if (this.mRecyclerView.getItemDecorationCount() > 0) {
                this.mRecyclerView.removeItemDecoration(this.itemDecoration);
            }
            this.itemDecoration.setHasBanner(z);
            this.itemDecoration.setBannerSpanPosition(this.bannerSpanPosition);
            this.mRecyclerView.addItemDecoration(this.itemDecoration);
            this.mAdapter.setSpanSizeLookup(new -$$Lambda$HomeAllFragment$8tohl6ysIhtPbfPh_Zjt11hiP1Y(this, z));
            this.mAdapter.setNewData(list);
            this.mRecyclerView.postDelayed(new -$$Lambda$HomeAllFragment$44rI6OwmzBqIRo6N7JEF_vjPMwM(), 800);
        } else {
            this.isLoadingMore = false;
            Observable.just(AppUtils.removeDuplicateList(this.mAdapter.getData(), list)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<List<LiveEntity>>(this.mContext, false) {
                public void accept(List<LiveEntity> list) {
                    HomeAllFragment.this.mAdapter.addData(list);
                }
            });
        }
        this.isNoMoreData = z2;
        AppUtils.updateRefreshLayoutFinishStatus(this.mSmartRefreshLayout, z2, z3);
    }

    public /* synthetic */ int lambda$onDataListSuccess$3$HomeAllFragment(boolean z, GridLayoutManager gridLayoutManager, int i) {
        return (z && i == this.bannerSpanPosition) ? true : true;
    }

    public /* synthetic */ void lambda$onDataListSuccess$4$HomeAllFragment() {
        resumePlay();
    }

    public void onDataListFail(boolean z) {
        if (!z) {
            this.isLoadingMore = false;
            this.mSmartRefreshLayout.finishLoadMore();
        }
    }

    public void onEventMainThread(BaseEvent baseEvent) {
        super.onEventMainThread(baseEvent);
        if ((baseEvent instanceof ListDataUpdateEvent) && ((ListDataUpdateEvent) baseEvent).isAutoRefresh != null && getUserVisibleHint() != null) {
            onAutoRefreshData();
        }
    }

    public void onAutoRefreshData() {
        super.onAutoRefreshData();
        this.pageNum = 1;
        sendRequest(false, true);
    }

    public String getPageStayTimerType() {
        return getString(R.string.fq_all_list);
    }

    private void sendRequest(boolean z, boolean z2) {
        if (z2) {
            SLLiveSDK.getSingleton().onAllLiveListUpdate(bindToLifecycle());
            ((HomeAllPresenter) this.mPresenter).getLiveListFirst(this.mStateView, this.pageNum, z, true, bindToLifecycle());
            return;
        }
        ((HomeAllPresenter) this.mPresenter).getLiveList(this.mStateView, this.pageNum, z, false, bindToLifecycle());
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
}
