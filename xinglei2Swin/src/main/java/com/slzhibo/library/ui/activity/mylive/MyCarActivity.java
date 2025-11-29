package com.slzhibo.library.ui.activity.mylive;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.slzhibo.library.R;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.MyCarEntity;
import com.slzhibo.library.ui.activity.home.WebViewActivity;
import com.slzhibo.library.ui.adapter.MyCarAdapter;
import com.slzhibo.library.ui.presenter.MyCarPresenter;
import com.slzhibo.library.ui.view.divider.RVDividerCarMall;
import com.slzhibo.library.ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.ui.view.iview.IMyCarView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import java.util.List;

public class MyCarActivity extends BaseActivity<MyCarPresenter> implements IMyCarView {
    private MyCarAdapter mAdapter;
    private RecyclerView mRecyclerView;
    private SmartRefreshLayout mSmartRefreshLayout;

    static /* synthetic */ void lambda$initListener$2(BaseQuickAdapter baseQuickAdapter, View view, int i) {
    }

    public void onResultError(int i) {
    }

    public void onUseCarFail() {
    }

    protected MyCarPresenter createPresenter() {
        return new MyCarPresenter(this.mContext, this);
    }

    protected int getLayoutId() {
        return R.layout.fq_activity_car_my;
    }

    protected View injectStateView() {
        return findViewById(R.id.fl_content_view);
    }

    public void initView(Bundle bundle) {
        this.mRecyclerView = (RecyclerView) findViewById(R.id.recycler_view);
        this.mSmartRefreshLayout = (SmartRefreshLayout) findViewById(R.id.refreshLayout);
        setActivityRightIconTitle(getString(R.string.fq_my_live_my_garage), R.drawable.fq_ic_my_live_car_help, new -$$Lambda$MyCarActivity$y4VKyOVLBPz2waXibMirZTmjsKs());
        initAdapter();
        ((MyCarPresenter) this.mPresenter).getMyCar(this.mStateView, this.pageNum, true, true);
    }

    public /* synthetic */ void lambda$initView$0$MyCarActivity(View view) {
        view = new Intent(this.mContext, WebViewActivity.class);
        view.putExtra(ConstantUtils.WEB_VIEW_FROM_SERVICE, true);
        view.putExtra("url", ConstantUtils.APP_PARAM_CAR_DESC);
        view.putExtra("title", this.mContext.getString(R.string.fq_car_desc));
        this.mContext.startActivity(view);
    }

    private void initAdapter() {
        ((DefaultItemAnimator) this.mRecyclerView.getItemAnimator()).setSupportsChangeAnimations(false);
        this.mRecyclerView.setLayoutManager(new GridLayoutManager(this.mContext, 2));
        this.mRecyclerView.addItemDecoration(new RVDividerCarMall(this.mContext, 17170445));
        this.mAdapter = new MyCarAdapter(R.layout.fq_item_list_car_mall);
        this.mRecyclerView.setAdapter(this.mAdapter);
        this.mAdapter.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, 41));
        this.mAdapter.bindToRecyclerView(this.mRecyclerView);
    }

    public void initListener() {
        super.initListener();
        this.mStateView.setOnRetryClickListener(new -$$Lambda$MyCarActivity$R1nKM0yS6PgCJFWjZDy6XPrct3I());
        this.mSmartRefreshLayout.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                refreshLayout = MyCarActivity.this;
                refreshLayout.pageNum++;
                ((MyCarPresenter) refreshLayout.mPresenter).getMyCar(MyCarActivity.this.mStateView, MyCarActivity.this.pageNum, false, false);
            }

            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                refreshLayout.resetNoMoreData();
                BaseActivity baseActivity = MyCarActivity.this;
                baseActivity.pageNum = 1;
                ((MyCarPresenter) baseActivity.mPresenter).getMyCar(MyCarActivity.this.mStateView, MyCarActivity.this.pageNum, false, true);
                refreshLayout.finishRefresh();
            }
        });
        this.mAdapter.setOnItemClickListener(-$$Lambda$MyCarActivity$vWB3j4wCv9UopXW4kXpk5WtSWu8.INSTANCE);
        this.mAdapter.setOnItemChildClickListener(new -$$Lambda$MyCarActivity$D4Dh3oYL2GJiyoHwifU-VFrsrxc());
    }

    public /* synthetic */ void lambda$initListener$1$MyCarActivity() {
        this.pageNum = 1;
        ((MyCarPresenter) this.mPresenter).getMyCar(this.mStateView, this.pageNum, true, true);
    }

    public /* synthetic */ void lambda$initListener$3$MyCarActivity(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        MyCarEntity myCarEntity = (MyCarEntity) baseQuickAdapter.getItem(i);
        if (view.getId() == R.id.tv_money && myCarEntity != null) {
            myCarEntity.isUsed = myCarEntity.isEquipage() != null ? "0" : "1";
            baseQuickAdapter.setData(i, myCarEntity);
            showToast(myCarEntity.isEquipage() != null ? R.string.fq_car_equipage_success_tips : R.string.fq_car_equipage_cancel_tips);
            ((MyCarPresenter) this.mPresenter).useCar(myCarEntity);
        }
    }

    public void onDataListSuccess(List<MyCarEntity> list, boolean z, boolean z2) {
        this.mAdapter.setNewData(list);
        AppUtils.updateRefreshLayoutFinishStatus(this.mSmartRefreshLayout, z, z2);
    }

    public void onDataListFail(boolean z) {
        if (!z) {
            this.mSmartRefreshLayout.finishLoadMore();
        }
    }

    public void onUseCarSuccess(MyCarEntity myCarEntity) {
        ((MyCarPresenter) this.mPresenter).getMyCar(this.mStateView, this.pageNum, false, true);
    }
}
