package com.slzhibo.library.ui.activity.shelf;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.slzhibo.library.R;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.HJProductDetailEntity;
import com.slzhibo.library.model.HJProductEntity;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.ui.adapter.HJProductBuyAdapter;
import com.slzhibo.library.ui.presenter.HJProductBuyPresenter;
import com.slzhibo.library.ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.ui.view.iview.IHJProductBuyView;
import com.slzhibo.library.ui.view.widget.StateView.OnRetryClickListener;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemChildClickListener;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener;
import java.util.List;

public class HJProductBuyActivity extends BaseActivity<HJProductBuyPresenter> implements IHJProductBuyView {
    private RecyclerView mRecyclerView;
    private SmartRefreshLayout mSmartRefreshLayout;
    private HJProductBuyAdapter productBuyAdapter;

    public void onDataDetailSuccess(HJProductEntity hJProductEntity) {
    }

    public void onDetailListFail(boolean z) {
    }

    public void onDetailListSuccess(List<HJProductDetailEntity> list, boolean z, boolean z2, int i) {
    }

    public void onProductBuySuccess() {
    }

    public void onResultError(int i) {
    }

    protected HJProductBuyPresenter createPresenter() {
        return new HJProductBuyPresenter(this.mContext, this);
    }

    protected int getLayoutId() {
        return R.layout.fq_activity_hj_product_buy;
    }

    protected View injectStateView() {
        return findViewById(R.id.fl_content_view);
    }

    public void initView(Bundle bundle) {
        setActivityTitle(R.string.fq_hj_buy_product_title);
        this.mRecyclerView = (RecyclerView) findViewById(R.id.recycler_view);
        this.mSmartRefreshLayout = (SmartRefreshLayout) findViewById(R.id.refreshLayout);
        initAdapter();
        sendDataListRequest(true, true);
    }

    public void initListener() {
        super.initListener();
        this.mSmartRefreshLayout.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                refreshLayout = HJProductBuyActivity.this;
                refreshLayout.pageNum++;
                refreshLayout.sendDataListRequest(false, false);
            }

            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                refreshLayout.resetNoMoreData();
                HJProductBuyActivity.this.sendDataListRequest(false, true);
                refreshLayout.finishRefresh();
            }
        });
        this.mStateView.setOnRetryClickListener(new OnRetryClickListener() {
            public void onRetryClick() {
                HJProductBuyActivity.this.sendDataListRequest(true, true);
            }
        });
        this.productBuyAdapter.setOnItemClickListener(new OnItemClickListener() {
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                HJProductEntity hJProductEntity = (HJProductEntity) baseQuickAdapter.getItem(i);
                if (hJProductEntity == null) {
                    return;
                }
                if (hJProductEntity.isForbiddenFlag() == null) {
                    if (hJProductEntity.isUpdateFlag() != null) {
                        ((HJProductBuyPresenter) HJProductBuyActivity.this.mPresenter).sendRemoveIsUpdateStatusRequest(hJProductEntity, i);
                    }
                    view = new Intent(HJProductBuyActivity.this.mContext, HJProductBuyDetailActivity.class);
                    view.putExtra(ConstantUtils.RESULT_ID, hJProductEntity.productId);
                    HJProductBuyActivity.this.startActivity(view);
                }
            }
        });
        this.productBuyAdapter.setOnItemChildClickListener(new OnItemChildClickListener() {
            public void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                HJProductEntity hJProductEntity = (HJProductEntity) baseQuickAdapter.getItem(i);
                if (hJProductEntity != null) {
                    if (hJProductEntity.isUpdateFlag() != null) {
                        ((HJProductBuyPresenter) HJProductBuyActivity.this.mPresenter).sendRemoveIsUpdateStatusRequest(hJProductEntity, i);
                    }
                    view = new LiveEntity();
                    view.liveId = hJProductEntity.shopLiveId;
                    AppUtils.startSLLiveActivity(HJProductBuyActivity.this.mContext, view, "2", HJProductBuyActivity.this.getString(R.string.fq_hot_list));
                }
            }
        });
    }

    private void initAdapter() {
        this.mRecyclerView.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.productBuyAdapter = new HJProductBuyAdapter(R.layout.fq_item_list_hj_product_buy);
        this.mRecyclerView.setAdapter(this.productBuyAdapter);
        this.productBuyAdapter.bindToRecyclerView(this.mRecyclerView);
        this.productBuyAdapter.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, 66));
    }

    private void sendDataListRequest(boolean z, boolean z2) {
        if (z2) {
            this.pageNum = 1;
        }
        ((HJProductBuyPresenter) this.mPresenter).sendDataListRequest(this.mStateView, z, this.pageNum, z2);
    }

    public void onDataListSuccess(List<HJProductEntity> list, boolean z, boolean z2) {
        if (z2) {
            this.productBuyAdapter.setNewData(list);
        } else {
            this.productBuyAdapter.addData(list);
        }
        AppUtils.updateRefreshLayoutFinishStatus(this.mSmartRefreshLayout, z, z2);
    }

    public void onDataListFail(boolean z) {
        if (!z) {
            this.mSmartRefreshLayout.finishLoadMore();
        }
    }

    public void onUpdateFlagStatusSuccess(HJProductEntity hJProductEntity, int i) {
        hJProductEntity.setUpdateFlag(false);
        this.productBuyAdapter.setData(i, hJProductEntity);
    }
}
