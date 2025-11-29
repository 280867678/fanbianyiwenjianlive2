package com.slzhibo.library.ui.fragment;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.slzhibo.library.R;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.model.event.BaseEvent;
import com.slzhibo.library.model.event.SearchEvent;
import com.slzhibo.library.ui.adapter.HomeLiveAdapter;
import com.slzhibo.library.ui.presenter.SearchLivePresenter;
import com.slzhibo.library.ui.view.divider.RVDividerLive;
import com.slzhibo.library.ui.view.emptyview.RecyclerEmptyView;
import com.slzhibo.library.ui.view.iview.ISearchLiveView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.LogEventUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import java.util.List;

public class SearchLiveFragment extends BaseFragment<SearchLivePresenter> implements ISearchLiveView {
    private String keyword = "";
    private HomeLiveAdapter mAdapter;
    private RecyclerView mRecyclerView;
    private SmartRefreshLayout mSmartRefreshLayout;

    public void onResultError(int i) {
    }

    public static SearchLiveFragment newInstance() {
        Bundle bundle = new Bundle();
        Fragment searchLiveFragment = new SearchLiveFragment();
        searchLiveFragment.setArguments(bundle);
        return searchLiveFragment;
    }

    protected SearchLivePresenter createPresenter() {
        return new SearchLivePresenter(this.mContext, this);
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
        initAdapter();
    }

    private void initAdapter() {
        this.mAdapter = new HomeLiveAdapter(this, R.layout.fq_item_list_live_view_new);
        this.mRecyclerView.setLayoutManager(new GridLayoutManager(this.mContext, 2));
        this.mRecyclerView.setHasFixedSize(true);
        this.mRecyclerView.addItemDecoration(new RVDividerLive(this.mContext, R.color.fq_colorWhite));
        this.mRecyclerView.setAdapter(this.mAdapter);
        this.mAdapter.bindToRecyclerView(this.mRecyclerView);
        this.mAdapter.setEmptyView(new RecyclerEmptyView(this.mContext, 31));
    }

    public void initListener(View view) {
        super.initListener(view);
        this.mStateView.setOnRetryClickListener(new -$$Lambda$SearchLiveFragment$fEM5G1Yd0WNa-ISx2ZEYQe7xxHM());
        this.mSmartRefreshLayout.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                SearchLiveFragment.this.pageNum = SearchLiveFragment.this.pageNum + 1;
                ((SearchLivePresenter) SearchLiveFragment.this.mPresenter).getLiveList(SearchLiveFragment.this.mStateView, SearchLiveFragment.this.keyword, SearchLiveFragment.this.pageNum, false, false);
            }

            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                refreshLayout.resetNoMoreData();
                SearchLiveFragment.this.pageNum = 1;
                ((SearchLivePresenter) SearchLiveFragment.this.mPresenter).getLiveList(SearchLiveFragment.this.mStateView, SearchLiveFragment.this.keyword, SearchLiveFragment.this.pageNum, false, true);
                refreshLayout.finishRefresh();
            }
        });
        this.mAdapter.setOnItemClickListener(new -$$Lambda$SearchLiveFragment$HQyiumph-cs5K02oO8mc3AsR5kQ());
    }

    public /* synthetic */ void lambda$initListener$0$SearchLiveFragment() {
        this.pageNum = 1;
        ((SearchLivePresenter) this.mPresenter).getLiveList(this.mStateView, this.keyword, this.pageNum, true, true);
    }

    public /* synthetic */ void lambda$initListener$1$SearchLiveFragment(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        LiveEntity liveEntity = (LiveEntity) baseQuickAdapter.getItem(i);
        if (liveEntity != null) {
            liveEntity.chargeType = "";
            LogEventUtils.uploadSearchResultEvent(liveEntity.openId, liveEntity.appId, liveEntity.nickname, this.keyword);
            AppUtils.startSLLiveActivityBySearch(this.mContext, liveEntity);
        }
    }

    public void onEventMainThreadSticky(BaseEvent baseEvent) {
        super.onEventMainThreadSticky(baseEvent);
        if (baseEvent instanceof SearchEvent) {
            this.keyword = ((SearchEvent) baseEvent).keyword;
            this.mSmartRefreshLayout.resetNoMoreData();
            this.pageNum = 1;
            ((SearchLivePresenter) this.mPresenter).getLiveList(this.mStateView, this.keyword, this.pageNum, true, true);
        }
    }

    public void onDataListSuccess(List<LiveEntity> list, boolean z, boolean z2) {
        if (z2) {
            this.mAdapter.setNewData(list);
        } else {
            this.mAdapter.addData(list);
        }
        AppUtils.updateRefreshLayoutFinishStatus(this.mSmartRefreshLayout, z, z2);
    }

    public void onDataListFail(boolean z) {
        if (!z) {
            this.mSmartRefreshLayout.finishLoadMore();
        }
    }
}
