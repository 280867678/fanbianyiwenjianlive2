package com.slzhibo.library.ui.activity.shelf;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.slzhibo.library.R;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.HJProductEntity;
import com.slzhibo.library.model.HJProductSectionEntity;
import com.slzhibo.library.ui.adapter.HJProductDynamicAdapter;
import com.slzhibo.library.ui.presenter.HJProductDynamicPresenter;
import com.slzhibo.library.ui.view.iview.IHJProductDynamicView;
import com.slzhibo.library.ui.view.widget.StateView.OnRetryClickListener;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener;
import java.util.ArrayList;
import java.util.List;

public class HJProductDynamicActivity extends BaseActivity<HJProductDynamicPresenter> implements IHJProductDynamicView {
    private List<HJProductSectionEntity> dataList;
    private HJProductDynamicAdapter dynamicAdapter;
    private RecyclerView mRecyclerView;
    private SmartRefreshLayout mSmartRefreshLayout;

    public void onResultError(int i) {
    }

    protected HJProductDynamicPresenter createPresenter() {
        return new HJProductDynamicPresenter(this.mContext, this);
    }

    protected int getLayoutId() {
        return R.layout.fq_activity_hj_product_dynamic;
    }

    protected View injectStateView() {
        return findViewById(R.id.fl_content_view);
    }

    public void initView(Bundle bundle) {
        setActivityTitle(R.string.fq_hj_subscribe_dynamic);
        this.mRecyclerView = (RecyclerView) findViewById(R.id.recycler_view);
        this.mSmartRefreshLayout = (SmartRefreshLayout) findViewById(R.id.refreshLayout);
        this.dataList = new ArrayList();
        initAdapter();
        sendDataListRequest(true, true);
    }

    public void initListener() {
        super.initListener();
        this.mSmartRefreshLayout.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                refreshLayout = HJProductDynamicActivity.this;
                refreshLayout.pageNum++;
                refreshLayout.sendDataListRequest(false, false);
            }

            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                refreshLayout.resetNoMoreData();
                HJProductDynamicActivity.this.sendDataListRequest(false, true);
                refreshLayout.finishRefresh();
            }
        });
        this.mStateView.setOnRetryClickListener(new OnRetryClickListener() {
            public void onRetryClick() {
                HJProductDynamicActivity.this.sendDataListRequest(true, true);
            }
        });
        this.dynamicAdapter.setOnItemClickListener(new OnItemClickListener() {
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                HJProductSectionEntity hJProductSectionEntity = (HJProductSectionEntity) baseQuickAdapter.getItem(i);
                if (hJProductSectionEntity == null) {
                    return;
                }
                if (hJProductSectionEntity.isHeader == null) {
                    HJProductEntity hJProductEntity = (HJProductEntity) hJProductSectionEntity.t;
                    if (hJProductEntity == null) {
                        return;
                    }
                    if (hJProductEntity.isForbiddenFlag() == null) {
                        view = new Intent(HJProductDynamicActivity.this.mContext, HJProductBuyDetailActivity.class);
                        view.putExtra(ConstantUtils.RESULT_ID, hJProductEntity.productId);
                        HJProductDynamicActivity.this.startActivity(view);
                    }
                }
            }
        });
    }

    private void initAdapter() {
        this.mRecyclerView.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.dynamicAdapter = new HJProductDynamicAdapter(R.layout.fq_item_list_hj_subscribe_dynamic, R.layout.fq_item_list_hj_subscribe_dynamic_section, this.dataList);
        this.mRecyclerView.setAdapter(this.dynamicAdapter);
        this.dynamicAdapter.bindToRecyclerView(this.mRecyclerView);
    }

    public void onDataListSuccess(List<HJProductSectionEntity> list, boolean z, boolean z2) {
        this.dynamicAdapter.setNewData(list);
        AppUtils.updateRefreshLayoutFinishStatus(this.mSmartRefreshLayout, z, z2);
    }

    public void onDataListFail(boolean z) {
        if (!z) {
            this.mSmartRefreshLayout.finishLoadMore();
        }
    }

    private void sendDataListRequest(boolean z, boolean z2) {
        List data = this.dynamicAdapter.getData();
        if (z2) {
            this.pageNum = 1;
            data = new ArrayList();
        }
        boolean z3 = z;
        ((HJProductDynamicPresenter) this.mPresenter).sendDataListRequest(this.mStateView, z3, this.pageNum, z2, data);
    }
}
