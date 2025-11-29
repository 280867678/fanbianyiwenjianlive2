package com.slzhibo.library.ui.activity.mylive;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.slzhibo.library.R;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.AppealHistoryEntity;
import com.slzhibo.library.ui.adapter.AppealHistoryAdapter;
import com.slzhibo.library.ui.presenter.AppealHistoryPresenter;
import com.slzhibo.library.ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.ui.view.iview.IAppealListView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import java.util.List;

public class AppealHistoryActivity extends BaseActivity<AppealHistoryPresenter> implements IAppealListView {
    private AppealHistoryAdapter mAdapter;
    private RecyclerView mRecyclerView;
    private SmartRefreshLayout mSmartRefreshLayout;

    public void onResultError(int i) {
    }

    protected AppealHistoryPresenter createPresenter() {
        return new AppealHistoryPresenter(this.mContext, this);
    }

    protected int getLayoutId() {
        return R.layout.fq_activity_awards_history;
    }

    protected View injectStateView() {
        return findViewById(R.id.fl_content_view);
    }

    public void initView(Bundle bundle) {
        setActivityTitle(R.string.fq_hd_appeal_history);
        this.mRecyclerView = (RecyclerView) findViewById(R.id.recycler_view);
        this.mSmartRefreshLayout = (SmartRefreshLayout) findViewById(R.id.refreshLayout);
        initAdapter();
        sendRequest(true, true);
    }

    private void initAdapter() {
        this.mRecyclerView.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.mAdapter = new AppealHistoryAdapter(R.layout.fq_item_list_awards_history);
        this.mRecyclerView.setAdapter(this.mAdapter);
        this.mAdapter.bindToRecyclerView(this.mRecyclerView);
        this.mAdapter.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, 55));
        this.mAdapter.setOnItemClickListener(new -$$Lambda$AppealHistoryActivity$-eYPcC3cSwWBGqR64Ono6Ff9r7Y());
    }

    public /* synthetic */ void lambda$initAdapter$0$AppealHistoryActivity(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        AppealHistoryEntity appealHistoryEntity = (AppealHistoryEntity) baseQuickAdapter.getItem(i);
        if (appealHistoryEntity != null) {
            view = new Intent(this.mContext, AppealDetailActivity.class);
            view.putExtra(ConstantUtils.RESULT_ID, appealHistoryEntity.getId());
            view.putExtra(ConstantUtils.RESULT_FLAG, appealHistoryEntity.getAppealStatus());
            startActivity(view);
        }
    }

    private void sendRequest(boolean z, boolean z2) {
        ((AppealHistoryPresenter) this.mPresenter).getDataList(this.mStateView, this.pageNum, z, z2);
    }

    public void initListener() {
        super.initListener();
        this.mStateView.setOnRetryClickListener(new -$$Lambda$AppealHistoryActivity$ZjrO65cUeO2U5a1hhJcAZsLaLpw());
        this.mSmartRefreshLayout.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                refreshLayout = AppealHistoryActivity.this;
                refreshLayout.pageNum++;
                refreshLayout.sendRequest(false, false);
            }

            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                refreshLayout.resetNoMoreData();
                BaseActivity baseActivity = AppealHistoryActivity.this;
                baseActivity.pageNum = 1;
                baseActivity.sendRequest(false, true);
                refreshLayout.finishRefresh();
            }
        });
    }

    public /* synthetic */ void lambda$initListener$1$AppealHistoryActivity() {
        sendRequest(true, true);
    }

    public void onDataListSuccess(List<AppealHistoryEntity> list, boolean z, boolean z2) {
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
