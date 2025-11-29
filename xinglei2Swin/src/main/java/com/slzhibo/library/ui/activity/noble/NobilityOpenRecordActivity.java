package com.slzhibo.library.ui.activity.noble;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.slzhibo.library.R;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.NobilityOpenRecordEntity;
import com.slzhibo.library.ui.adapter.NobilityOpenRecordAdapter;
import com.slzhibo.library.ui.presenter.NobilityOpenRecordPresenter;
import com.slzhibo.library.ui.view.divider.RVDividerNobilityOpenRecord;
import com.slzhibo.library.ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.ui.view.headview.NobilityPrivilegeFooterView;
import com.slzhibo.library.ui.view.iview.INobilityOpenRecordView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import java.util.List;

public class NobilityOpenRecordActivity extends BaseActivity<NobilityOpenRecordPresenter> implements INobilityOpenRecordView {
    private NobilityOpenRecordAdapter mAdapter;
    private RecyclerView mRecyclerView;
    private SmartRefreshLayout mSmartRefreshLayout;

    public boolean isAutoRefreshDataEnable() {
        return true;
    }

    public void onResultError(int i) {
    }

    protected NobilityOpenRecordPresenter createPresenter() {
        return new NobilityOpenRecordPresenter(this.mContext, this);
    }

    protected int getLayoutId() {
        return R.layout.fq_activity_nobility_open_record;
    }

    protected View injectStateView() {
        return findViewById(R.id.fl_content_view);
    }

    public void initView(Bundle bundle) {
        setActivityTitle(R.string.fq_nobility_open_record);
        this.mRecyclerView = (RecyclerView) findViewById(R.id.recycler_view);
        this.mSmartRefreshLayout = (SmartRefreshLayout) findViewById(R.id.refreshLayout);
        initAdapter();
        ((NobilityOpenRecordPresenter) this.mPresenter).getDataList(this.mStateView, this.pageNum, true, true);
    }

    public void initListener() {
        super.initListener();
        this.mStateView.setOnRetryClickListener(new -$$Lambda$NobilityOpenRecordActivity$1uk8H8IkJKviSXKlE8YHqB2opvk());
        this.mSmartRefreshLayout.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                refreshLayout = NobilityOpenRecordActivity.this;
                refreshLayout.pageNum++;
                ((NobilityOpenRecordPresenter) refreshLayout.mPresenter).getDataList(NobilityOpenRecordActivity.this.mStateView, NobilityOpenRecordActivity.this.pageNum, false, false);
            }

            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                refreshLayout.resetNoMoreData();
                BaseActivity baseActivity = NobilityOpenRecordActivity.this;
                baseActivity.pageNum = 1;
                ((NobilityOpenRecordPresenter) baseActivity.mPresenter).getDataList(NobilityOpenRecordActivity.this.mStateView, NobilityOpenRecordActivity.this.pageNum, false, true);
                refreshLayout.finishRefresh();
            }
        });
    }

    public /* synthetic */ void lambda$initListener$0$NobilityOpenRecordActivity() {
        this.pageNum = 1;
        ((NobilityOpenRecordPresenter) this.mPresenter).getDataList(this.mStateView, this.pageNum, true, true);
    }

    public void onAutoRefreshData() {
        super.onAutoRefreshData();
        this.pageNum = 1;
        ((NobilityOpenRecordPresenter) this.mPresenter).getDataList(this.mStateView, this.pageNum, false, true);
    }

    private void initAdapter() {
        ((DefaultItemAnimator) this.mRecyclerView.getItemAnimator()).setSupportsChangeAnimations(false);
        this.mRecyclerView.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.mRecyclerView.addItemDecoration(new RVDividerNobilityOpenRecord(this.mContext, 17170445));
        this.mAdapter = new NobilityOpenRecordAdapter(R.layout.fq_item_list_nobility_open_record);
        this.mRecyclerView.setAdapter(this.mAdapter);
        this.mAdapter.bindToRecyclerView(this.mRecyclerView);
        this.mAdapter.setEmptyView(new RecyclerIncomeEmptyView(this.mContext));
        this.mAdapter.addFooterView(new NobilityPrivilegeFooterView(this.mContext));
    }

    public void onDataListSuccess(List<NobilityOpenRecordEntity> list, boolean z, boolean z2) {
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
