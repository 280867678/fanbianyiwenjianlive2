package com.slzhibo.library.p095ui.activity.shelf;

import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.p005v7.widget.LinearLayoutManager;
import android.support.p005v7.widget.RecyclerView;
import android.view.View;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.HJProductSectionEntity;
import com.slzhibo.library.p095ui.adapter.HJProductDynamicAdapter;
import com.slzhibo.library.p095ui.presenter.HJProductDynamicPresenter;
import com.slzhibo.library.p095ui.view.iview.IHJProductDynamicView;
import com.slzhibo.library.p095ui.view.widget.StateView;
import com.slzhibo.library.p095ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.p095ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.p095ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.slzhibo.library.ui.activity.shelf.HJProductDynamicActivity */
public class HJProductDynamicActivity extends BaseActivity<HJProductDynamicPresenter> implements IHJProductDynamicView {
    private List<HJProductSectionEntity> dataList;
    private HJProductDynamicAdapter dynamicAdapter;
    private RecyclerView mRecyclerView;
    private SmartRefreshLayout mSmartRefreshLayout;

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseActivity
    public HJProductDynamicPresenter createPresenter() {
        return new HJProductDynamicPresenter(this.mContext, this);
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseActivity
    public int getLayoutId() {
        return R$layout.fq_activity_hj_product_dynamic;
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseActivity
    public View injectStateView() {
        return findViewById(R$id.fl_content_view);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initView(Bundle bundle) {
        setActivityTitle(R$string.fq_hj_subscribe_dynamic);
        this.mRecyclerView = (RecyclerView) findViewById(R$id.recycler_view);
        this.mSmartRefreshLayout = (SmartRefreshLayout) findViewById(R$id.refreshLayout);
        this.dataList = new ArrayList();
        initAdapter();
        sendDataListRequest(true, true);
    }

    @Override // com.slzhibo.library.base.BaseActivity
    public void initListener() {
        super.initListener();
        this.mSmartRefreshLayout.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            /* class com.slzhibo.library.p095ui.activity.shelf.HJProductDynamicActivity.C31381 */

            @Override // com.slzhibo.library.p095ui.view.widget.smartrefreshlayout.layout.listener.OnLoadMoreListener
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                HJProductDynamicActivity hJProductDynamicActivity = HJProductDynamicActivity.this;
                hJProductDynamicActivity.pageNum++;
                hJProductDynamicActivity.sendDataListRequest(false, false);
            }

            @Override // com.slzhibo.library.p095ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                refreshLayout.resetNoMoreData();
                HJProductDynamicActivity.this.sendDataListRequest(false, true);
                refreshLayout.finishRefresh();
            }
        });
        this.mStateView.setOnRetryClickListener(new StateView.OnRetryClickListener() {
            /* class com.slzhibo.library.p095ui.activity.shelf.HJProductDynamicActivity.C31392 */

            @Override // com.slzhibo.library.p095ui.view.widget.StateView.OnRetryClickListener
            public void onRetryClick() {
                HJProductDynamicActivity.this.sendDataListRequest(true, true);
            }
        });
        this.dynamicAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() {
            /* class com.slzhibo.library.p095ui.activity.shelf.HJProductDynamicActivity.C31403 */

            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                T t;
                HJProductSectionEntity hJProductSectionEntity = (HJProductSectionEntity) baseQuickAdapter.getItem(i);
                if (hJProductSectionEntity != null && !hJProductSectionEntity.isHeader && (t = hJProductSectionEntity.f1982t) != null && !t.isForbiddenFlag()) {
                    Intent intent = new Intent(((BaseActivity) HJProductDynamicActivity.this).mContext, HJProductBuyDetailActivity.class);
                    intent.putExtra(ConstantUtils.RESULT_ID, t.productId);
                    HJProductDynamicActivity.this.startActivity(intent);
                }
            }
        });
    }

    private void initAdapter() {
        this.mRecyclerView.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.dynamicAdapter = new HJProductDynamicAdapter(R$layout.fq_item_list_hj_subscribe_dynamic, R$layout.fq_item_list_hj_subscribe_dynamic_section, this.dataList);
        this.mRecyclerView.setAdapter(this.dynamicAdapter);
        this.dynamicAdapter.bindToRecyclerView(this.mRecyclerView);
    }

    @Override // com.slzhibo.library.p095ui.view.iview.IHJProductDynamicView
    public void onDataListSuccess(List<HJProductSectionEntity> list, boolean z, boolean z2) {
        this.dynamicAdapter.setNewData(list);
        AppUtils.updateRefreshLayoutFinishStatus(this.mSmartRefreshLayout, z, z2);
    }

    @Override // com.slzhibo.library.p095ui.view.iview.IHJProductDynamicView
    public void onDataListFail(boolean z) {
        if (!z) {
            this.mSmartRefreshLayout.finishLoadMore();
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void sendDataListRequest(boolean z, boolean z2) {
        List<HJProductSectionEntity> data = this.dynamicAdapter.getData();
        if (z2) {
            this.pageNum = 1;
            data = new ArrayList<>();
        }
        ((HJProductDynamicPresenter) this.mPresenter).sendDataListRequest(this.mStateView, z, this.pageNum, z2, data);
    }
}
