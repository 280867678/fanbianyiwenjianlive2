package com.slzhibo.library.ui.fragment;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.slzhibo.library.R;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.model.event.BaseEvent;
import com.slzhibo.library.model.event.SearchEvent;
import com.slzhibo.library.ui.adapter.HomeLiveAdapter;
import com.slzhibo.library.ui.presenter.SearchAllPresenter;
import com.slzhibo.library.ui.view.divider.RVDividerLive;
import com.slzhibo.library.ui.view.emptyview.RecyclerEmptyView;
import com.slzhibo.library.ui.view.headview.SearchAllHeadView;
import com.slzhibo.library.ui.view.iview.ISearchAllView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.LogEventUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import java.util.List;

public class SearchAllFragment extends BaseFragment<SearchAllPresenter> implements ISearchAllView {
    private boolean hasAnchor;
    private String keyword = "";
    private HomeLiveAdapter mAdapter;
    private SearchAllHeadView mHeadView;
    private RecyclerEmptyView mRecyclerEmptyView;
    private RecyclerView mRecyclerView;
    private SmartRefreshLayout mSmartRefreshLayout;
    private OnFragmentInteractionListener onFragmentInteractionListener;
    private SearchEvent searchEvent;

    public interface OnFragmentInteractionListener {
        void onPagerSelectedListener(int i);
    }

    public void onResultError(int i) {
    }

    public static SearchAllFragment newInstance() {
        Bundle bundle = new Bundle();
        Fragment searchAllFragment = new SearchAllFragment();
        searchAllFragment.setArguments(bundle);
        return searchAllFragment;
    }

    public void onAttach(Context context) {
        super.onAttach(context);
        if (context instanceof OnFragmentInteractionListener) {
            this.onFragmentInteractionListener = (OnFragmentInteractionListener) context;
        }
    }

    protected SearchAllPresenter createPresenter() {
        return new SearchAllPresenter(this.mContext, this);
    }

    protected View injectStateView(View view) {
        return view.findViewById(R.id.fl_content_view);
    }

    public int getLayoutId() {
        return R.layout.fq_fragment_search_all;
    }

    public void initView(View view, @Nullable Bundle bundle) {
        this.mSmartRefreshLayout = (SmartRefreshLayout) view.findViewById(R.id.refreshLayout);
        this.mRecyclerView = (RecyclerView) view.findViewById(R.id.recycler_view);
        this.mRecyclerEmptyView = (RecyclerEmptyView) view.findViewById(R.id.empty_view);
        this.mSmartRefreshLayout.setEnableRefresh(false);
        this.mSmartRefreshLayout.setEnableLoadMore(false);
        initAdapter();
    }

    private void initAdapter() {
        ((DefaultItemAnimator) this.mRecyclerView.getItemAnimator()).setSupportsChangeAnimations(false);
        this.mHeadView = new SearchAllHeadView(this.mContext);
        this.mAdapter = new HomeLiveAdapter(this, R.layout.fq_item_list_live_view_new);
        this.mRecyclerView.setLayoutManager(new GridLayoutManager(this.mContext, 2));
        this.mRecyclerView.setHasFixedSize(true);
        this.mRecyclerView.addItemDecoration(new RVDividerLive(this.mContext, R.color.fq_colorWhite, true, true));
        this.mRecyclerView.setAdapter(this.mAdapter);
        this.mAdapter.bindToRecyclerView(this.mRecyclerView);
        this.mAdapter.addHeaderView(this.mHeadView);
        this.mAdapter.setHeaderAndEmpty(true);
        this.mHeadView.findViewById(R.id.tv_anchor_all).setOnClickListener(new -$$Lambda$SearchAllFragment$Nl7mE2Bnb565vyYvoCmJPg3FG74());
        this.mHeadView.findViewById(R.id.tv_live_all).setOnClickListener(new -$$Lambda$SearchAllFragment$2vHyhpsxJU45_pd146Uesb8xxWM());
        this.mAdapter.setOnItemClickListener(new -$$Lambda$SearchAllFragment$zuo9bt-4Sm6uHBjO_PwHEnK_H8A());
        this.mHeadView.setAnchorItemClickListener(new -$$Lambda$SearchAllFragment$TNpUCMohPZ4uEIAOnNBKwQ16aVU());
    }

    public /* synthetic */ void lambda$initAdapter$0$SearchAllFragment(View view) {
        view = this.onFragmentInteractionListener;
        if (view != null) {
            view.onPagerSelectedListener(1);
        }
    }

    public /* synthetic */ void lambda$initAdapter$1$SearchAllFragment(View view) {
        view = this.onFragmentInteractionListener;
        if (view != null) {
            view.onPagerSelectedListener(2);
        }
    }

    public /* synthetic */ void lambda$initAdapter$2$SearchAllFragment(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        LiveEntity liveEntity = (LiveEntity) baseQuickAdapter.getItem(i);
        if (liveEntity != null) {
            liveEntity.chargeType = "";
            LogEventUtils.uploadSearchResultEvent(liveEntity.openId, liveEntity.appId, liveEntity.nickname, this.keyword);
            AppUtils.startSLLiveActivityBySearch(this.mContext, liveEntity);
        }
    }

    public /* synthetic */ void lambda$initAdapter$3$SearchAllFragment(AnchorEntity anchorEntity, int i) {
        if (anchorEntity != null) {
            LogEventUtils.uploadSearchResultEvent(anchorEntity.openId, anchorEntity.appId, anchorEntity.nickname, this.keyword);
            AppUtils.startSLLiveActivityBySearch(this.mContext, AppUtils.formatLiveEntity(anchorEntity));
        }
    }

    public void initListener(View view) {
        super.initListener(view);
        this.mStateView.setOnRetryClickListener(new -$$Lambda$SearchAllFragment$rMfCuLKXZrZ2IcPU_djtP6JdAfw());
        this.mSmartRefreshLayout.setOnRefreshListener(new -$$Lambda$SearchAllFragment$XQmfcQC1uLsTgnAu9YrZytoekR4()).setOnLoadMoreListener(new -$$Lambda$SearchAllFragment$3pQLt1MH2Y8h8dz7VEOTgeufTeY());
    }

    public /* synthetic */ void lambda$initListener$4$SearchAllFragment() {
        if (!TextUtils.isEmpty(this.keyword)) {
            ((SearchAllPresenter) this.mPresenter).getAnchorList(this.keyword);
        }
    }

    public /* synthetic */ void lambda$initListener$5$SearchAllFragment(RefreshLayout refreshLayout) {
        this.mSmartRefreshLayout.finishRefresh();
    }

    public /* synthetic */ void lambda$initListener$6$SearchAllFragment(RefreshLayout refreshLayout) {
        this.pageNum++;
        ((SearchAllPresenter) this.mPresenter).getLiveList(this.mStateView, this.keyword, this.pageNum, false, false);
        this.mSmartRefreshLayout.finishLoadMore();
    }

    public void onEventMainThreadSticky(BaseEvent baseEvent) {
        super.onEventMainThreadSticky(baseEvent);
        if (baseEvent instanceof SearchEvent) {
            this.searchEvent = (SearchEvent) baseEvent;
            this.keyword = this.searchEvent.keyword;
            baseEvent = this.mStateView;
            if (baseEvent != null) {
                baseEvent.showLoading();
            }
            ((SearchAllPresenter) this.mPresenter).getAnchorList(this.keyword);
        }
    }

    public void onAnchorListSuccess(List<AnchorEntity> list) {
        if (list != null) {
            this.mHeadView.initData(list, this.keyword);
            boolean z = false;
            this.mHeadView.setHideAnchorBg(list.size() == 0);
            if (list.size() > null) {
                z = true;
            }
            this.hasAnchor = z;
            this.pageNum = 1;
            ((SearchAllPresenter) this.mPresenter).getLiveList(this.mStateView, this.keyword, this.pageNum, true, true);
        }
    }

    public void onAnchorListFail() {
        this.pageNum = 1;
        ((SearchAllPresenter) this.mPresenter).getLiveList(this.mStateView, this.keyword, this.pageNum, true, true);
    }

    public void onLiveListSuccess(List<LiveEntity> list, boolean z, boolean z2) {
        boolean z3 = true;
        if (z2) {
            this.mAdapter.setNewData(list);
            this.mHeadView.setHideLiveBg(list.size() == 0);
        } else {
            this.mAdapter.addData(list);
        }
        AppUtils.updateRefreshLayoutFinishStatus(this.mSmartRefreshLayout, z, z2);
        z = this.mRecyclerEmptyView;
        int i = 4;
        z2 = (this.mHeadView.isAnchorListData() || (list != null && list.size())) ? true : false;
        z.setVisibility(z2);
        z = this.mRecyclerView;
        if (this.mHeadView.isAnchorListData() || (list != null && list.size() <= false)) {
            i = 0;
        }
        z.setVisibility(i);
        if (!this.hasAnchor) {
            if (list.size() <= null) {
                z3 = false;
            }
        }
        list = this.searchEvent;
        LogEventUtils.uploadSendSearchRequest(z3, list.isHistory, list.isRecommend, this.keyword);
    }
}
