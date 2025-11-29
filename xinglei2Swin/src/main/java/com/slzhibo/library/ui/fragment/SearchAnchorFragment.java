package com.slzhibo.library.ui.fragment;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.slzhibo.library.R;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.event.AttentionEvent;
import com.slzhibo.library.model.event.BaseEvent;
import com.slzhibo.library.model.event.SearchEvent;
import com.slzhibo.library.ui.adapter.SearchAnchorAdapter;
import com.slzhibo.library.ui.presenter.SearchAnchorPresenter;
import com.slzhibo.library.ui.view.divider.RVDividerLinear;
import com.slzhibo.library.ui.view.emptyview.RecyclerEmptyView;
import com.slzhibo.library.ui.view.iview.ISearchAnchorView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.DBUtils;
import com.slzhibo.library.utils.LogEventUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import java.util.List;
import org.greenrobot.eventbus.EventBus;

public class SearchAnchorFragment extends BaseFragment<SearchAnchorPresenter> implements ISearchAnchorView {
    private String keyword = "";
    private SearchAnchorAdapter mAdapter;
    private RecyclerView mRecyclerView;
    private SmartRefreshLayout mSmartRefreshLayout;

    public void onResultError(int i) {
    }

    public static SearchAnchorFragment newInstance() {
        Bundle bundle = new Bundle();
        Fragment searchAnchorFragment = new SearchAnchorFragment();
        searchAnchorFragment.setArguments(bundle);
        return searchAnchorFragment;
    }

    protected SearchAnchorPresenter createPresenter() {
        return new SearchAnchorPresenter(this.mContext, this);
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
        ((DefaultItemAnimator) this.mRecyclerView.getItemAnimator()).setSupportsChangeAnimations(false);
        this.mRecyclerView.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.mRecyclerView.addItemDecoration(new RVDividerLinear(this.mContext, R.color.fq_view_divider_color));
        this.mAdapter = new SearchAnchorAdapter(this, R.layout.fq_item_list_search_attention);
        this.mRecyclerView.setAdapter(this.mAdapter);
        this.mAdapter.bindToRecyclerView(this.mRecyclerView);
        this.mAdapter.setEmptyView(new RecyclerEmptyView(this.mContext, 30));
    }

    public void initListener(View view) {
        super.initListener(view);
        this.mStateView.setOnRetryClickListener(new -$$Lambda$SearchAnchorFragment$nHPpwtGxrDzryEaWuJ20l91Pm9Q());
        this.mSmartRefreshLayout.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                SearchAnchorFragment.this.pageNum = SearchAnchorFragment.this.pageNum + 1;
                ((SearchAnchorPresenter) SearchAnchorFragment.this.mPresenter).getAnchorList(SearchAnchorFragment.this.mStateView, SearchAnchorFragment.this.keyword, SearchAnchorFragment.this.pageNum, false, false);
            }

            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                refreshLayout.resetNoMoreData();
                SearchAnchorFragment.this.pageNum = 1;
                ((SearchAnchorPresenter) SearchAnchorFragment.this.mPresenter).getAnchorList(SearchAnchorFragment.this.mStateView, SearchAnchorFragment.this.keyword, SearchAnchorFragment.this.pageNum, false, true);
                refreshLayout.finishRefresh();
            }
        });
        this.mAdapter.setOnItemClickListener(new -$$Lambda$SearchAnchorFragment$342sgqM8BEOZpH521V1YsmgCu-Q());
        this.mAdapter.setOnItemChildClickListener(new -$$Lambda$SearchAnchorFragment$r11efm07amrSD3vk0G4o6t3CPLE());
    }

    public /* synthetic */ void lambda$initListener$0$SearchAnchorFragment() {
        this.pageNum = 1;
        ((SearchAnchorPresenter) this.mPresenter).getAnchorList(this.mStateView, this.keyword, this.pageNum, true, true);
    }

    public /* synthetic */ void lambda$initListener$1$SearchAnchorFragment(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        AnchorEntity anchorEntity = (AnchorEntity) baseQuickAdapter.getItem(i);
        view = AppUtils.formatLiveEntity(anchorEntity);
        if (anchorEntity != null) {
            LogEventUtils.uploadSearchResultEvent(anchorEntity.openId, anchorEntity.appId, anchorEntity.nickname, this.keyword);
            AppUtils.startSLLiveActivityBySearch(this.mContext, view);
        }
    }

    public /* synthetic */ void lambda$initListener$2$SearchAnchorFragment(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        if (view.getId() == R.id.tv_attention) {
            AnchorEntity anchorEntity = (AnchorEntity) baseQuickAdapter.getItem(i);
            if (anchorEntity == null) {
                return;
            }
            if (AppUtils.isAttentionUser(this.mContext, anchorEntity.userId) != 0) {
                attentionAnchor(anchorEntity, view);
            }
        }
    }

    public void onEventMainThreadSticky(BaseEvent baseEvent) {
        super.onEventMainThreadSticky(baseEvent);
        if (baseEvent instanceof SearchEvent) {
            this.keyword = ((SearchEvent) baseEvent).keyword;
            if (TextUtils.isEmpty(this.keyword) == null) {
                this.mAdapter.setKeyWord(this.keyword);
                this.mSmartRefreshLayout.resetNoMoreData();
                this.pageNum = 1;
                ((SearchAnchorPresenter) this.mPresenter).getAnchorList(this.mStateView, this.keyword, this.pageNum, true, true);
            }
        }
    }

    public void onDataListSuccess(List<AnchorEntity> list, boolean z, boolean z2) {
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

    public void onAttentionSuccess() {
        EventBus.getDefault().postSticky(new AttentionEvent());
    }

    private void attentionAnchor(AnchorEntity anchorEntity, View view) {
        boolean isAttentionAnchor = AppUtils.isAttentionAnchor(anchorEntity.userId) ^ 1;
        showToast(isAttentionAnchor ? R.string.fq_text_attention_success : R.string.fq_text_attention_cancel_success);
        view.setSelected(isAttentionAnchor);
        DBUtils.attentionAnchor(anchorEntity.userId, isAttentionAnchor);
        ((SearchAnchorPresenter) this.mPresenter).attentionAnchor(anchorEntity.userId, isAttentionAnchor);
        LogEventUtils.uploadFollow(anchorEntity.openId, anchorEntity.appId, getString(R.string.fq_home_hot), anchorEntity.expGrade, anchorEntity.nickname, getString(R.string.fq_live_enter_source_search), isAttentionAnchor, anchorEntity.liveId);
    }
}
