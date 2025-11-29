package com.slzhibo.library.ui.activity.noble;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.slzhibo.library.R;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.NobilityRecommendHistoryEntity;
import com.slzhibo.library.ui.adapter.NobilityRecommendHistoryAdapter;
import com.slzhibo.library.ui.presenter.NobilityRecommendHistoryPresenter;
import com.slzhibo.library.ui.view.divider.RVDividerNobilityOpenRecord;
import com.slzhibo.library.ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.ui.view.headview.NobilityPrivilegeFooterView;
import com.slzhibo.library.ui.view.iview.INobilityRecommendHistoryView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import java.util.List;

public class NobilityRecommendHistoryActivity extends BaseActivity<NobilityRecommendHistoryPresenter> implements INobilityRecommendHistoryView {
    private NobilityRecommendHistoryAdapter mAdapter;
    private RecyclerView mRecyclerView;
    private SmartRefreshLayout mSmartRefreshLayout;

    public void onResultError(int i) {
    }

    protected NobilityRecommendHistoryPresenter createPresenter() {
        return new NobilityRecommendHistoryPresenter(this.mContext, this);
    }

    protected int getLayoutId() {
        return R.layout.fq_activity_nobility_recommend_history;
    }

    public void initView(Bundle bundle) {
        setActivityTitle(R.string.fq_noble_recommend_history);
        this.mRecyclerView = (RecyclerView) findViewById(R.id.recycler_view);
        this.mSmartRefreshLayout = (SmartRefreshLayout) findViewById(R.id.refreshLayout);
        initAdapter();
        ((NobilityRecommendHistoryPresenter) this.mPresenter).getDataList(this.mStateView, this.pageNum, true, true);
    }

    public void initListener() {
        super.initListener();
        this.mStateView.setOnRetryClickListener(new -$$Lambda$NobilityRecommendHistoryActivity$mEy38pFYjPtvgPYgh4rhz0Ni21U());
        this.mSmartRefreshLayout.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                refreshLayout = NobilityRecommendHistoryActivity.this;
                refreshLayout.pageNum++;
                ((NobilityRecommendHistoryPresenter) refreshLayout.mPresenter).getDataList(NobilityRecommendHistoryActivity.this.mStateView, NobilityRecommendHistoryActivity.this.pageNum, false, false);
            }

            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                refreshLayout.resetNoMoreData();
                BaseActivity baseActivity = NobilityRecommendHistoryActivity.this;
                baseActivity.pageNum = 1;
                ((NobilityRecommendHistoryPresenter) baseActivity.mPresenter).getDataList(NobilityRecommendHistoryActivity.this.mStateView, NobilityRecommendHistoryActivity.this.pageNum, false, true);
                refreshLayout.finishRefresh();
            }
        });
    }

    public /* synthetic */ void lambda$initListener$0$NobilityRecommendHistoryActivity() {
        this.pageNum = 1;
        ((NobilityRecommendHistoryPresenter) this.mPresenter).getDataList(this.mStateView, this.pageNum, true, true);
    }

    private void initAdapter() {
        ((DefaultItemAnimator) this.mRecyclerView.getItemAnimator()).setSupportsChangeAnimations(false);
        this.mRecyclerView.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.mRecyclerView.addItemDecoration(new RVDividerNobilityOpenRecord(this.mContext, 17170445));
        this.mAdapter = new NobilityRecommendHistoryAdapter(R.layout.fq_item_list_nobility_recommend_history);
        this.mRecyclerView.setAdapter(this.mAdapter);
        this.mAdapter.bindToRecyclerView(this.mRecyclerView);
        this.mAdapter.setEmptyView(new RecyclerIncomeEmptyView(this.mContext));
        this.mAdapter.addFooterView(new NobilityPrivilegeFooterView(this.mContext));
    }

    public void onDataListSuccess(List<NobilityRecommendHistoryEntity> list, boolean z, boolean z2) {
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
