package com.slzhibo.library.ui.activity.ml;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.slzhibo.library.R;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.MLBlacklistEntity;
import com.slzhibo.library.ui.adapter.MLBlacklistAdapter;
import com.slzhibo.library.ui.presenter.MLBlacklistPresenter;
import com.slzhibo.library.ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.ui.view.iview.IMLBlacklistView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import java.util.List;

public class MLBlacklistActivity extends BaseActivity<MLBlacklistPresenter> implements IMLBlacklistView {
    private MLBlacklistAdapter mAdapter;
    private RecyclerView mRecyclerView;
    private SmartRefreshLayout mSmartRefreshLayout;

    public void onResultError(int i) {
    }

    protected MLBlacklistPresenter createPresenter() {
        return new MLBlacklistPresenter(this.mContext, this);
    }

    protected int getLayoutId() {
        return R.layout.fq_ml_activity_blacklist;
    }

    protected View injectStateView() {
        return findViewById(R.id.fl_content_view);
    }

    public void initView(Bundle bundle) {
        setActivityTitle(R.string.fq_ml_blacklist_title);
        this.mRecyclerView = (RecyclerView) findViewById(R.id.recycler_view);
        this.mSmartRefreshLayout = (SmartRefreshLayout) findViewById(R.id.refreshLayout);
        initAdapter();
        sendDataListRequest(true, true);
    }

    public void initListener() {
        super.initListener();
        this.mSmartRefreshLayout.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                refreshLayout = MLBlacklistActivity.this;
                refreshLayout.pageNum++;
                refreshLayout.sendDataListRequest(false, false);
            }

            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                refreshLayout.resetNoMoreData();
                MLBlacklistActivity.this.sendDataListRequest(false, true);
                refreshLayout.finishRefresh();
            }
        });
        this.mStateView.setOnRetryClickListener(new -$$Lambda$MLBlacklistActivity$fBcPqbT6KPZcS_F6ksyfxu70BVk());
        this.mAdapter.setOnItemChildClickListener(new -$$Lambda$MLBlacklistActivity$aZ8xsONyZNFJK52pBVb4AgCbZfA());
    }

    public /* synthetic */ void lambda$initListener$0$MLBlacklistActivity() {
        sendDataListRequest(true, true);
    }

    public /* synthetic */ void lambda$initListener$1$MLBlacklistActivity(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        MLBlacklistEntity mLBlacklistEntity = (MLBlacklistEntity) baseQuickAdapter.getItem(i);
        if (mLBlacklistEntity != null && view.getId() == R.id.tv_remove_blacklist) {
            ((MLBlacklistPresenter) this.mPresenter).sendMoveBlacklistRequest(i, mLBlacklistEntity.blacklistUserId);
        }
    }

    private void initAdapter() {
        ((DefaultItemAnimator) this.mRecyclerView.getItemAnimator()).setSupportsChangeAnimations(false);
        this.mRecyclerView.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.mAdapter = new MLBlacklistAdapter(R.layout.fq_ml_item_list_blacklist);
        this.mRecyclerView.setAdapter(this.mAdapter);
        this.mAdapter.bindToRecyclerView(this.mRecyclerView);
        this.mAdapter.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, 68));
    }

    private void sendDataListRequest(boolean z, boolean z2) {
        if (z2) {
            this.pageNum = 1;
        }
        ((MLBlacklistPresenter) this.mPresenter).sendDataListRequest(this.mStateView, z, this.pageNum, z2);
    }

    public void onDataListSuccess(List<MLBlacklistEntity> list, boolean z, boolean z2) {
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

    public void onMoveBlacklistSuccess(int i) {
        showToast(R.string.fq_ml_remove_blacklist_success_toast);
        this.mAdapter.remove(i);
    }
}
