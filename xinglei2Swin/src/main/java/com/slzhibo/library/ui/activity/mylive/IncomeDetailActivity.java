package com.slzhibo.library.ui.activity.mylive;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.StringRes;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.slzhibo.library.R;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.IncomeEntity;
import com.slzhibo.library.model.PaidLiveIncomeExpenseEntity;
import com.slzhibo.library.ui.adapter.IncomeDetailAdapter;
import com.slzhibo.library.ui.presenter.IncomeDetailPresenter;
import com.slzhibo.library.ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.ui.view.headview.IncomeListHeadView;
import com.slzhibo.library.ui.view.iview.IIncomeDetailView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshLoadMoreListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.DateUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener;
import java.util.Date;
import java.util.List;

public class IncomeDetailActivity extends BaseActivity<IncomeDetailPresenter> implements IIncomeDetailView {
    private int incomeType;
    private boolean isExpend = false;
    private boolean isFree = true;
    private IncomeDetailAdapter mAdapter;
    private String mChoosedDate = DateUtils.getCurrentDateTime("yyyy-MM-dd");
    private IncomeListHeadView mDateQueryView;
    private RecyclerView mRecyclerView;
    private SmartRefreshLayout mSmartRefreshLayout;

    public void onResultError(int i) {
    }

    protected IncomeDetailPresenter createPresenter() {
        return new IncomeDetailPresenter(this.mContext, this);
    }

    protected int getLayoutId() {
        return R.layout.fq_activity_income_detail;
    }

    protected View injectStateView() {
        return findViewById(R.id.fl_content_view);
    }

    public void initView(Bundle bundle) {
        this.incomeType = getIntent().getIntExtra(ConstantUtils.RESULT_ITEM, 1);
        this.isExpend = getIntent().getBooleanExtra(ConstantUtils.RESULT_FLAG, false);
        bundle = getIntent().getStringExtra(ConstantUtils.RESULT_DATE);
        if (!TextUtils.isEmpty(bundle)) {
            this.mChoosedDate = bundle;
        }
        setActivityTitle(formatTitleStr());
        this.mSmartRefreshLayout = (SmartRefreshLayout) findViewById(R.id.refreshLayout);
        this.mRecyclerView = (RecyclerView) findViewById(R.id.recycler_view);
        this.mDateQueryView = (IncomeListHeadView) findViewById(R.id.date_query_view);
        this.mDateQueryView.initData(this.incomeType, this.isExpend);
        initAdapter();
        this.mDateQueryView.setSelectDate(this.mChoosedDate);
    }

    private void initAdapter() {
        this.mRecyclerView.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.mAdapter = new IncomeDetailAdapter(R.layout.fq_item_list_income_detail, this.incomeType, this.isExpend);
        this.mRecyclerView.setAdapter(this.mAdapter);
        this.mAdapter.bindToRecyclerView(this.mRecyclerView);
        this.mAdapter.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, this.isExpend ? 37 : 32));
        sendRequest(true, true);
    }

    private void sendRequest(boolean z, boolean z2) {
        int i = this.incomeType;
        if (i == 4) {
            if (this.isExpend) {
                ((IncomeDetailPresenter) this.mPresenter).getPropsExpenseDataList(this.mStateView, this.pageNum, z, z2, this.mChoosedDate, this.isFree);
            } else {
                ((IncomeDetailPresenter) this.mPresenter).getPropsIncomeDataList(this.mStateView, this.pageNum, z, z2, this.mChoosedDate, this.isFree);
            }
            return;
        }
        if (this.isExpend) {
            ((IncomeDetailPresenter) this.mPresenter).getExpenseDataList(this.mStateView, this.pageNum, z, z2, i, this.mChoosedDate);
        } else {
            ((IncomeDetailPresenter) this.mPresenter).getIncomeDataList(this.mStateView, this.pageNum, z, z2, i, this.mChoosedDate);
        }
    }

    public void initListener() {
        super.initListener();
        this.mStateView.setOnRetryClickListener(new -$$Lambda$IncomeDetailActivity$_NansLNxQmQEQrMG3fj2f3QmIsQ());
        this.mSmartRefreshLayout.setOnRefreshLoadMoreListener(new OnRefreshLoadMoreListener() {
            public void onLoadMore(@NonNull RefreshLayout refreshLayout) {
                refreshLayout = IncomeDetailActivity.this;
                refreshLayout.pageNum++;
                refreshLayout.sendRequest(false, false);
            }

            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                refreshLayout.resetNoMoreData();
                BaseActivity baseActivity = IncomeDetailActivity.this;
                baseActivity.pageNum = 1;
                baseActivity.sendRequest(false, true);
                refreshLayout.finishRefresh();
            }
        });
        this.mDateQueryView.setOnDateSelectedListener(new -$$Lambda$IncomeDetailActivity$QBIuksIdOaTqT-lVK7HbHCsLCdo());
        this.mDateQueryView.setOnPropsDateSelectedListener(new -$$Lambda$IncomeDetailActivity$Vbj-H8qCROhWdbvy1LEopqlB-fw());
        this.mAdapter.setOnItemClickListener(new OnItemClickListener() {
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                IncomeEntity incomeEntity = (IncomeEntity) baseQuickAdapter.getItem(i);
                if (incomeEntity != null && IncomeDetailActivity.this.isExpend == null) {
                    if (IncomeDetailActivity.this.incomeType == 8) {
                        if ((incomeEntity instanceof PaidLiveIncomeExpenseEntity) != null) {
                            PaidLiveIncomeExpenseEntity paidLiveIncomeExpenseEntity = (PaidLiveIncomeExpenseEntity) incomeEntity;
                            view = new Intent(IncomeDetailActivity.this.mContext, UserIncomeDetailActivity.class);
                            view.putExtra(ConstantUtils.RESULT_ITEM, paidLiveIncomeExpenseEntity);
                            IncomeDetailActivity.this.startActivity(view);
                        }
                    }
                }
            }
        });
    }

    public /* synthetic */ void lambda$initListener$0$IncomeDetailActivity() {
        this.pageNum = 1;
        sendRequest(true, true);
    }

    public /* synthetic */ void lambda$initListener$1$IncomeDetailActivity(Date date) {
        this.pageNum = 1;
        this.mChoosedDate = DateUtils.dateToString(date, "yyyy-MM-dd");
        sendRequest(null, true);
    }

    public /* synthetic */ void lambda$initListener$2$IncomeDetailActivity(Date date, boolean z) {
        this.isFree = z;
        this.pageNum = 1;
        this.mChoosedDate = DateUtils.dateToString(date, "yyyy-MM-dd");
        sendRequest(null, true);
    }

    public void onDataListSuccess(List<? extends IncomeEntity> list, boolean z, boolean z2, String str) {
        this.mDateQueryView.setCurrentGold(str);
        if (z2) {
            this.mAdapter.replaceData(list);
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

    @StringRes
    private int formatTitleStr() {
        boolean z;
        switch (this.incomeType) {
            case 1:
                return this.isExpend ? R.string.fq_gift_expend_detail : R.string.fq_gift_income_detail;
            case 2:
                return this.isExpend ? R.string.fq_guard_expend_detail : R.string.fq_guard_income_detail;
            case 3:
                return this.isExpend ? R.string.fq_car_expend_detail : R.string.fq_my_live_consume_detail;
            case 4:
                return this.isExpend ? R.string.fq_props_expend_detail : R.string.fq_props_income_detail;
            case 5:
                return this.isExpend ? R.string.fq_noble_expend : R.string.fq_noble_income;
            case 6:
                z = this.isExpend;
                return R.string.fq_turntable_gift;
            case 7:
                z = this.isExpend;
                return R.string.fq_score_gift;
            case 8:
                z = this.isExpend;
                return R.string.fq_paid_live;
            case 9:
                return this.isExpend ? R.string.fq_hj_product_buy : R.string.fq_hj_product_sell;
            case 10:
                return this.isExpend ? R.string.fq_ml_expend_title : R.string.fq_ml_income_title;
            default:
                return this.isExpend ? R.string.fq_my_live_consume_detail : R.string.fq_my_live_income_detail;
        }
    }
}
