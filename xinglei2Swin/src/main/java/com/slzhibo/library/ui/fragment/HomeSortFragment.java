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
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.model.event.BaseEvent;
import com.slzhibo.library.model.event.ListDataUpdateEvent;
import com.slzhibo.library.ui.adapter.HomeLiveAdapter;
import com.slzhibo.library.ui.presenter.HomeSortPresenter;
import com.slzhibo.library.ui.view.divider.RVDividerLive;
import com.slzhibo.library.ui.view.emptyview.RecyclerEmptyView;
import com.slzhibo.library.ui.view.iview.IHomeSortView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.live.PlayManager;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.List;

public class HomeSortFragment extends BaseFragment<HomeSortPresenter> implements IHomeSortView {
    private boolean isFeeTag = false;
    private HomeLiveAdapter mAdapter;
    private RecyclerView mRecyclerView;
    private SmartRefreshLayout mSmartRefreshLayout;
    private PlayManager playManager;
    private String tagId;
    private int tagType;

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

    public static HomeSortFragment newInstance(String str) {
        Bundle bundle = new Bundle();
        Fragment homeSortFragment = new HomeSortFragment();
        bundle.putString(ConstantUtils.TAB_TAG_ID, str);
        bundle.putInt(ConstantUtils.RESULT_FLAG, 1);
        homeSortFragment.setArguments(bundle);
        return homeSortFragment;
    }

    public static HomeSortFragment newInstance(int i) {
        Bundle bundle = new Bundle();
        Fragment homeSortFragment = new HomeSortFragment();
        bundle.putInt(ConstantUtils.RESULT_FLAG, i);
        homeSortFragment.setArguments(bundle);
        return homeSortFragment;
    }

    protected HomeSortPresenter createPresenter() {
        return new HomeSortPresenter(this.mContext, this);
    }

    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.tagId = bundle.getString(ConstantUtils.TAB_TAG_ID);
        boolean z = true;
        this.tagType = bundle.getInt(ConstantUtils.RESULT_FLAG, 1);
        if (this.tagType != 2) {
            z = false;
        }
        this.isFeeTag = z;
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
        this.mAdapter = new HomeLiveAdapter(this, R.layout.fq_item_list_live_view_new);
        this.mRecyclerView.setLayoutManager(new GridLayoutManager(this.mContext, 2));
        this.mRecyclerView.setHasFixedSize(true);
        this.mRecyclerView.addItemDecoration(new RVDividerLive(this.mContext, R.color.fq_colorWhite));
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
        this.mStateView.setOnRetryClickListener(new -$$Lambda$HomeSortFragment$b1PYqf9P516rG7CpUO7O3_n3j0g());
        this.mSmartRefreshLayout.setOnRefreshListener(new OnRefreshListener() {
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                refreshLayout.resetNoMoreData();
                HomeSortFragment.this.pageNum = 1;
                HomeSortFragment.this.sendRequest(false, true);
                refreshLayout.finishRefresh();
            }
        });
        this.mAdapter.setOnItemClickListener(new -$$Lambda$HomeSortFragment$AbV6p3OQaSsyR2-Co3pvStdMHzk());
        this.mAdapter.setOnItemLongClickListener(new -$$Lambda$HomeSortFragment$hKytnJSoJ1R6lwPcK5gcUwe_8mc());
        this.mRecyclerView.addOnScrollListener(new OnScrollListener() {
            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                super.onScrolled(recyclerView, i, i2);
            }

            public void onScrollStateChanged(RecyclerView recyclerView, int i) {
                if (i == 0) {
                    recyclerView.postDelayed(new -$$Lambda$HomeSortFragment$2$AyZJVDGoYsQJPIGtYc23RC959b8(), 300);
                }
                if (HomeSortFragment.this.isAutoPreLoadingMore(recyclerView) != null) {
                    HomeSortFragment.this.isLoadingMore = 1;
                    HomeSortFragment.this.pageNum = HomeSortFragment.this.pageNum + 1;
                    HomeSortFragment.this.sendRequest(false, false);
                }
            }

            public /* synthetic */ void lambda$onScrollStateChanged$0$HomeSortFragment$2() {
                if (HomeSortFragment.this.playManager != null) {
                    HomeSortFragment.this.playManager.onScrolled();
                    HomeSortFragment.this.playManager.onScrollStateChanged();
                }
            }
        });
    }

    public /* synthetic */ void lambda$initListener$0$HomeSortFragment() {
        this.pageNum = 1;
        sendRequest(true, true);
    }

    public /* synthetic */ void lambda$initListener$1$HomeSortFragment(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        AppUtils.startSLLiveActivityByHomeList(this.mContext, (LiveEntity) baseQuickAdapter.getItem(i), getString(R.string.fq_other_list));
    }

    public /* synthetic */ boolean lambda$initListener$2$HomeSortFragment(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        LiveEntity liveEntity = (LiveEntity) baseQuickAdapter.getItem(i);
        if (!(liveEntity == null || liveEntity.isCoverPreview() == null)) {
            view = this.playManager;
            if (view != null) {
                view.playVideoByPosition(i + baseQuickAdapter.getHeaderLayoutCount());
            }
        }
        return true;
    }

    public void onDataListSuccess(List<LiveEntity> list, boolean z, boolean z2) {
        stopPlay();
        if (z2) {
            this.mRecyclerView.postDelayed(new -$$Lambda$HomeSortFragment$23yh6eG42Whml1E5-A0K0q1iIVQ(), 800);
            this.mAdapter.setNewData(list);
        } else {
            this.isLoadingMore = false;
            Observable.just(AppUtils.removeDuplicateList(this.mAdapter.getData(), list)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<List<LiveEntity>>(this.mContext, false) {
                public void accept(List<LiveEntity> list) {
                    HomeSortFragment.this.mAdapter.addData(list);
                }
            });
        }
        this.isNoMoreData = z;
        AppUtils.updateRefreshLayoutFinishStatus(this.mSmartRefreshLayout, z, z2);
    }

    public /* synthetic */ void lambda$onDataListSuccess$3$HomeSortFragment() {
        resumePlay();
    }

    public void onDataListFail(boolean z) {
        if (!z) {
            this.isLoadingMore = false;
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
        return this.tagId;
    }

    private void sendRequest(boolean z, boolean z2) {
        int i = this.tagType;
        if (i == 1) {
            ((HomeSortPresenter) this.mPresenter).getLiveList(this.mStateView, this.tagId, this.pageNum, z, z2);
        } else if (i == 2) {
            ((HomeSortPresenter) this.mPresenter).getFeeLiveList(this.mStateView, this.pageNum, z, z2);
        } else if (i == 3) {
            ((HomeSortPresenter) this.mPresenter).getBluetoothLiveList(this.mStateView, this.pageNum, z, z2);
        } else if (i == 4) {
            ((HomeSortPresenter) this.mPresenter).getVoiceList(this.mStateView, this.pageNum, z, z2);
        }
    }

    private void stopPlay() {
        if (!this.isFeeTag) {
            PlayManager playManager = this.playManager;
            if (playManager != null) {
                playManager.stopPlayByRecyclerMode();
            }
        }
    }

    private void resumePlay() {
        if (!this.isFeeTag) {
            PlayManager playManager = this.playManager;
            if (playManager != null) {
                playManager.onRecyclerViewResume();
            }
        }
    }

    private void pausePlay() {
        if (!this.isFeeTag) {
            PlayManager playManager = this.playManager;
            if (playManager != null) {
                playManager.onRecyclerViewPause();
            }
        }
    }

    private void onDestroyPlay() {
        if (!this.isFeeTag) {
        }
    }
}
