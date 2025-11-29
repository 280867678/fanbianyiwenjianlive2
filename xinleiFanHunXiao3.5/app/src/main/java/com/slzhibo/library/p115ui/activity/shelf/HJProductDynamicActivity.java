package com.slzhibo.library.p115ui.activity.shelf;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.slzhibo.library.C6134R;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.HJProductEntity;
import com.slzhibo.library.model.HJProductSectionEntity;
import com.slzhibo.library.p115ui.adapter.HJProductDynamicAdapter;
import com.slzhibo.library.p115ui.presenter.HJProductDynamicPresenter;
import com.slzhibo.library.p115ui.view.iview.IHJProductDynamicView;
import com.slzhibo.library.p115ui.view.widget.StateView;
import com.slzhibo.library.p115ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.p115ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.p115ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.slzhibo.library.ui.activity.shelf.HJProductDynamicActivity */
/* loaded from: classes6.dex */
public class HJProductDynamicActivity extends BaseActivity<HJProductDynamicPresenter> implements IHJProductDynamicView {
    private List<HJProductSectionEntity> dataList;
    private HJProductDynamicAdapter dynamicAdapter;
    private RecyclerView mRecyclerView;
    private SmartRefreshLayout mSmartRefreshLayout;

    @Override // com.slzhibo.library.base.BaseView
    public void onResultError(int i) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseActivity
    public HJProductDynamicPresenter createPresenter() {
        return new HJProductDynamicPresenter(this.mContext, this);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    protected int getLayoutId() {
        return C6134R.C6141layout.fq_activity_hj_product_dynamic;
    }

    @Override // com.slzhibo.library.base.BaseActivity
    protected View injectStateView() {
        return findViewById(C6134R.C6139id.fl_content_view);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        setActivityTitle(C6134R.string.fq_hj_subscribe_dynamic);
        this.mRecyclerView = (RecyclerView) findViewById(C6134R.C6139id.recycler_view);
        this.mSmartRefreshLayout = (SmartRefreshLayout) findViewById(C6134R.C6139id.refreshLayout);
        this.dataList = new ArrayList();
        initAdapter();
        sendDataListRequest(true, true);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initListener() {
        super.initListener();
        this.mSmartRefreshLayout.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() { // from class: com.slzhibo.library.ui.activity.shelf.HJProductDynamicActivity.1
            @Override // com.slzhibo.library.p115ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                HJProductDynamicActivity hJProductDynamicActivity = HJProductDynamicActivity.this;
                hJProductDynamicActivity.pageNum++;
                hJProductDynamicActivity.sendDataListRequest(false, false);
            }

            @Override // com.slzhibo.library.p115ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                refreshLayout.resetNoMoreData();
                HJProductDynamicActivity.this.sendDataListRequest(false, true);
                refreshLayout.finishRefresh();
            }
        });
        this.mStateView.setOnRetryClickListener(new StateView.OnRetryClickListener() { // from class: com.slzhibo.library.ui.activity.shelf.HJProductDynamicActivity.2
            @Override // com.slzhibo.library.p115ui.view.widget.StateView.OnRetryClickListener
            public void onRetryClick() {
                HJProductDynamicActivity.this.sendDataListRequest(true, true);
            }
        });
        this.dynamicAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.slzhibo.library.ui.activity.shelf.HJProductDynamicActivity.3
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                HJProductEntity hJProductEntity;
                HJProductSectionEntity hJProductSectionEntity = (HJProductSectionEntity) baseQuickAdapter.getItem(i);
                if (hJProductSectionEntity != null && !hJProductSectionEntity.isHeader && (hJProductEntity = (HJProductEntity) hJProductSectionEntity.f3211t) != null && !hJProductEntity.isForbiddenFlag()) {
                    Intent intent = new Intent(((BaseActivity) HJProductDynamicActivity.this).mContext, HJProductBuyDetailActivity.class);
                    intent.putExtra(ConstantUtils.RESULT_ID, hJProductEntity.productId);
                    HJProductDynamicActivity.this.startActivity(intent);
                }
            }
        });
    }

    private void initAdapter() {
        this.mRecyclerView.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.dynamicAdapter = new HJProductDynamicAdapter(C6134R.C6141layout.fq_item_list_hj_subscribe_dynamic, C6134R.C6141layout.fq_item_list_hj_subscribe_dynamic_section, this.dataList);
        this.mRecyclerView.setAdapter(this.dynamicAdapter);
        this.dynamicAdapter.bindToRecyclerView(this.mRecyclerView);
    }

    @Override // com.slzhibo.library.p115ui.view.iview.IHJProductDynamicView
    public void onDataListSuccess(List<HJProductSectionEntity> list, boolean z, boolean z2) {
        this.dynamicAdapter.setNewData(list);
        AppUtils.updateRefreshLayoutFinishStatus(this.mSmartRefreshLayout, z, z2);
    }

    @Override // com.slzhibo.library.p115ui.view.iview.IHJProductDynamicView
    public void onDataListFail(boolean z) {
        if (!z) {
            this.mSmartRefreshLayout.finishLoadMore();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void sendDataListRequest(boolean z, boolean z2) {
        List data = this.dynamicAdapter.getData();
        if (z2) {
            this.pageNum = 1;
            data = new ArrayList();
        }
        ((HJProductDynamicPresenter) this.mPresenter).sendDataListRequest(this.mStateView, z, this.pageNum, z2, data);
    }
}
