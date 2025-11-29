package com.slzhibo.library.p115ui.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.slzhibo.library.C6134R;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.ExpenseMenuEntity;
import com.slzhibo.library.model.TotalAccountEntity;
import com.slzhibo.library.p115ui.activity.mylive.IncomeDetailActivity;
import com.slzhibo.library.p115ui.adapter.IncomeMenuAdapter;
import com.slzhibo.library.p115ui.presenter.ConsumePresenter;
import com.slzhibo.library.p115ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.p115ui.view.headview.IncomeListHeadView;
import com.slzhibo.library.p115ui.view.iview.IConsumeView;
import com.slzhibo.library.p115ui.view.widget.StateView;
import com.slzhibo.library.p115ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.p115ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.p115ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.DateUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/* renamed from: com.slzhibo.library.ui.fragment.ConsumeFragment */
/* loaded from: classes6.dex */
public class ConsumeFragment extends BaseFragment<ConsumePresenter> implements IConsumeView {
    private IncomeMenuAdapter mAdapter;
    private String mChoosedDate = DateUtils.getCurrentDateTime("yyyy-MM-dd");
    private IncomeListHeadView mDateQueryView;
    private RecyclerView mRecyclerView;
    private SmartRefreshLayout mSmartRefreshLayout;

    @Override // com.slzhibo.library.base.BaseView
    public void onResultError(int i) {
    }

    public static ConsumeFragment newInstance() {
        Bundle bundle = new Bundle();
        ConsumeFragment consumeFragment = new ConsumeFragment();
        consumeFragment.setArguments(bundle);
        return consumeFragment;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.slzhibo.library.base.BaseFragment
    public ConsumePresenter createPresenter() {
        return new ConsumePresenter(this.mContext, this);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public int getLayoutId() {
        return C6134R.C6141layout.fq_fragment_income;
    }

    @Override // com.slzhibo.library.base.BaseFragment
    protected View injectStateView(View view) {
        return view.findViewById(C6134R.C6139id.fl_content_view);
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initView(View view, @Nullable Bundle bundle) {
        this.mSmartRefreshLayout = (SmartRefreshLayout) view.findViewById(C6134R.C6139id.refreshLayout);
        this.mRecyclerView = (RecyclerView) view.findViewById(C6134R.C6139id.recycler_view);
        this.mDateQueryView = (IncomeListHeadView) view.findViewById(C6134R.C6139id.date_query_view);
        this.mSmartRefreshLayout.setEnableLoadMore(false);
        this.mDateQueryView.initData(-1, true);
        initAdapter();
        ((ConsumePresenter) this.mPresenter).getDataList(this.mStateView, true, this.mChoosedDate);
    }

    private void initAdapter() {
        this.mRecyclerView.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.mAdapter = new IncomeMenuAdapter(C6134R.C6141layout.fq_item_list_income_menu);
        this.mRecyclerView.setAdapter(this.mAdapter);
        this.mAdapter.bindToRecyclerView(this.mRecyclerView);
        this.mAdapter.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, 37));
    }

    @Override // com.slzhibo.library.base.BaseFragment
    public void initListener(View view) {
        super.initListener(view);
        this.mDateQueryView.setOnDateSelectedListener(new IncomeListHeadView.OnDateSelectedListener() { // from class: com.slzhibo.library.ui.fragment.-$$Lambda$ConsumeFragment$xedFahXtDOaHlx5K9TmeytxRmaA
            @Override // com.slzhibo.library.p115ui.view.headview.IncomeListHeadView.OnDateSelectedListener
            public final void onDateSelected(Date date) {
                ConsumeFragment.this.lambda$initListener$0$ConsumeFragment(date);
            }
        });
        this.mStateView.setOnRetryClickListener(new StateView.OnRetryClickListener() { // from class: com.slzhibo.library.ui.fragment.-$$Lambda$ConsumeFragment$fAGxZsWpmyR4SH6HMlJfTr88xZg
            @Override // com.slzhibo.library.p115ui.view.widget.StateView.OnRetryClickListener
            public final void onRetryClick() {
                ConsumeFragment.this.lambda$initListener$1$ConsumeFragment();
            }
        });
        this.mSmartRefreshLayout.setOnRefreshListener(new OnRefreshListener() { // from class: com.slzhibo.library.ui.fragment.-$$Lambda$ConsumeFragment$H1WWKhG9kBn_VF_XE8pwiCpZOwo
            @Override // com.slzhibo.library.p115ui.view.widget.smartrefreshlayout.layout.listener.OnRefreshListener
            public final void onRefresh(RefreshLayout refreshLayout) {
                ConsumeFragment.this.lambda$initListener$2$ConsumeFragment(refreshLayout);
            }
        });
        this.mAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.slzhibo.library.ui.fragment.-$$Lambda$ConsumeFragment$ZY9K5X9Y-UQgEI4jZKnWCnkfbsQ
            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view2, int i) {
                ConsumeFragment.this.lambda$initListener$3$ConsumeFragment(baseQuickAdapter, view2, i);
            }
        });
    }

    public /* synthetic */ void lambda$initListener$0$ConsumeFragment(Date date) {
        this.mChoosedDate = DateUtils.dateToString(date, "yyyy-MM-dd");
        ((ConsumePresenter) this.mPresenter).getDataList(this.mStateView, true, this.mChoosedDate);
    }

    public /* synthetic */ void lambda$initListener$1$ConsumeFragment() {
        ((ConsumePresenter) this.mPresenter).getDataList(this.mStateView, true, this.mChoosedDate);
    }

    public /* synthetic */ void lambda$initListener$2$ConsumeFragment(RefreshLayout refreshLayout) {
        ((ConsumePresenter) this.mPresenter).getDataList(this.mStateView, false, this.mChoosedDate);
        this.mSmartRefreshLayout.finishRefresh();
    }

    public /* synthetic */ void lambda$initListener$3$ConsumeFragment(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        TotalAccountEntity totalAccountEntity = (TotalAccountEntity) baseQuickAdapter.getItem(i);
        if (totalAccountEntity != null) {
            Intent intent = new Intent(this.mContext, IncomeDetailActivity.class);
            intent.putExtra(ConstantUtils.RESULT_ITEM, totalAccountEntity.getType());
            intent.putExtra(ConstantUtils.RESULT_FLAG, true);
            intent.putExtra(ConstantUtils.RESULT_DATE, this.mChoosedDate);
            startActivity(intent);
        }
    }

    @Override // com.slzhibo.library.p115ui.view.iview.IConsumeView
    public void onDataListSuccess(ExpenseMenuEntity expenseMenuEntity) {
        this.mDateQueryView.setCurrentGold(expenseMenuEntity.getTotalExpensePrice());
        this.mAdapter.setNewData(getTotalAccount(expenseMenuEntity));
    }

    private List<TotalAccountEntity> getTotalAccount(ExpenseMenuEntity expenseMenuEntity) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new TotalAccountEntity(1, C6134R.C6138drawable.fq_ic_gift, C6134R.string.fq_gift_expend, expenseMenuEntity.getGiftExpensePrice()));
        arrayList.add(new TotalAccountEntity(2, C6134R.C6138drawable.fq_ic_my_live_guard, C6134R.string.fq_guard_expend, expenseMenuEntity.getGuardExpensePrice()));
        arrayList.add(new TotalAccountEntity(5, C6134R.C6138drawable.fq_icons_nobilityxf, C6134R.string.fq_noble_expend, expenseMenuEntity.getNobilityExpensePrice()));
        arrayList.add(new TotalAccountEntity(3, C6134R.C6138drawable.fq_ic_my_live_car, C6134R.string.fq_car_expend, expenseMenuEntity.getCarExpensePrice()));
        arrayList.add(new TotalAccountEntity(4, C6134R.C6138drawable.fq_ic_props, C6134R.string.fq_props_expend, expenseMenuEntity.getPropsExpense()));
        arrayList.add(new TotalAccountEntity(10, C6134R.C6138drawable.fq_ic_ml_secret, C6134R.string.fq_ml_income_title, expenseMenuEntity.getVideoCallExpensePrice()));
        arrayList.add(new TotalAccountEntity(6, C6134R.C6138drawable.fq_ic_turntable_gift, C6134R.string.fq_turntable_gift, expenseMenuEntity.getLuckyGiftExpensePrice()));
        arrayList.add(new TotalAccountEntity(7, C6134R.C6138drawable.fq_ic_score_gift, C6134R.string.fq_score_gift, expenseMenuEntity.getScoreGiftExpensePrice(), false));
        arrayList.add(new TotalAccountEntity(8, C6134R.C6138drawable.fq_ic_paidlive, C6134R.string.fq_paid_live, expenseMenuEntity.getPaidLiveExpensePrice()));
        arrayList.add(new TotalAccountEntity(9, C6134R.C6138drawable.fq_ic_my_live_hj, C6134R.string.fq_hj_product_buy, expenseMenuEntity.getProductExpensePrice()));
        return arrayList;
    }
}
