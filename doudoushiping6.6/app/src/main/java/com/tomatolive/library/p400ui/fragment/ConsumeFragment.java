package com.tomatolive.library.p400ui.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.AbstractC0209ag;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.p316a.AbstractC11536j;
import com.scwang.smartrefresh.layout.p317b.AbstractC11541d;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.base.BaseFragment;
import com.tomatolive.library.model.ExpenseMenuEntity;
import com.tomatolive.library.model.TotalAccountEntity;
import com.tomatolive.library.p400ui.activity.mylive.IncomeDetailActivity;
import com.tomatolive.library.p400ui.adapter.IncomeMenuAdapter;
import com.tomatolive.library.p400ui.presenter.ConsumePresenter;
import com.tomatolive.library.p400ui.view.emptyview.RecyclerIncomeEmptyView;
import com.tomatolive.library.p400ui.view.headview.IncomeListHeadView;
import com.tomatolive.library.p400ui.view.iview.IConsumeView;
import com.tomatolive.library.p400ui.view.widget.StateView;
import com.tomatolive.library.utils.ConstantUtils;
import com.tomatolive.library.utils.DateUtils;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/* renamed from: com.tomatolive.library.ui.fragment.ConsumeFragment */
/* loaded from: classes5.dex */
public class ConsumeFragment extends BaseFragment<ConsumePresenter> implements IConsumeView {
    private IncomeMenuAdapter mAdapter;
    private String mChoosedDate = DateUtils.getCurrentDateTime("yyyy-MM-dd");
    private IncomeListHeadView mDateQueryView;
    private RecyclerView mRecyclerView;
    private SmartRefreshLayout mSmartRefreshLayout;

    @Override // com.tomatolive.library.base.BaseView
    public void onResultError(int i) {
    }

    public static ConsumeFragment newInstance() {
        Bundle bundle = new Bundle();
        ConsumeFragment consumeFragment = new ConsumeFragment();
        consumeFragment.setArguments(bundle);
        return consumeFragment;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tomatolive.library.base.BaseFragment
    public ConsumePresenter createPresenter() {
        return new ConsumePresenter(this.mContext, this);
    }

    @Override // com.tomatolive.library.base.BaseFragment
    public int getLayoutId() {
        return C14375R.C14379layout.fq_fragment_income;
    }

    @Override // com.tomatolive.library.base.BaseFragment
    protected View injectStateView(View view) {
        return view.findViewById(C14375R.C14378id.fl_content_view);
    }

    @Override // com.tomatolive.library.base.BaseFragment
    public void initView(View view, @AbstractC0209ag Bundle bundle) {
        this.mSmartRefreshLayout = (SmartRefreshLayout) view.findViewById(C14375R.C14378id.refreshLayout);
        this.mRecyclerView = (RecyclerView) view.findViewById(C14375R.C14378id.recycler_view);
        this.mDateQueryView = (IncomeListHeadView) view.findViewById(C14375R.C14378id.date_query_view);
        this.mSmartRefreshLayout.mo33368b(false);
        this.mDateQueryView.initData(-1, true);
        initAdapter();
        ((ConsumePresenter) this.mPresenter).getDataList(this.mStateView, true, this.mChoosedDate);
    }

    private void initAdapter() {
        this.mRecyclerView.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.mAdapter = new IncomeMenuAdapter(C14375R.C14379layout.fq_item_list_income_menu);
        this.mRecyclerView.setAdapter(this.mAdapter);
        this.mAdapter.bindToRecyclerView(this.mRecyclerView);
        this.mAdapter.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, 37));
    }

    @Override // com.tomatolive.library.base.BaseFragment
    public void initListener(View view) {
        super.initListener(view);
        this.mDateQueryView.setOnDateSelectedListener(new IncomeListHeadView.OnDateSelectedListener() { // from class: com.tomatolive.library.ui.fragment.-$$Lambda$ConsumeFragment$ZnDQTmwxqBDBrOh_sjtUkzJukOY
            @Override // com.tomatolive.library.p400ui.view.headview.IncomeListHeadView.OnDateSelectedListener
            public final void onDateSelected(Date date) {
                ConsumeFragment.this.lambda$initListener$0$ConsumeFragment(date);
            }
        });
        this.mStateView.setOnRetryClickListener(new StateView.OnRetryClickListener() { // from class: com.tomatolive.library.ui.fragment.-$$Lambda$ConsumeFragment$hGAmTjfI7H42CJtjMCFaA2WhPRk
            @Override // com.tomatolive.library.p400ui.view.widget.StateView.OnRetryClickListener
            public final void onRetryClick() {
                ConsumeFragment.this.lambda$initListener$1$ConsumeFragment();
            }
        });
        this.mSmartRefreshLayout.mo33374a(new AbstractC11541d() { // from class: com.tomatolive.library.ui.fragment.-$$Lambda$ConsumeFragment$2MlQaXtf1js367BBJjU9wNFQklU
            @Override // com.scwang.smartrefresh.layout.p317b.AbstractC11541d
            public final void onRefresh(AbstractC11536j jVar) {
                ConsumeFragment.this.lambda$initListener$2$ConsumeFragment(jVar);
            }
        });
        this.mAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.tomatolive.library.ui.fragment.-$$Lambda$ConsumeFragment$pOPCBuunI0-1c6v9EKu3Uy6s9X4
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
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

    public /* synthetic */ void lambda$initListener$2$ConsumeFragment(AbstractC11536j jVar) {
        ((ConsumePresenter) this.mPresenter).getDataList(this.mStateView, false, this.mChoosedDate);
        this.mSmartRefreshLayout.mo33366c();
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

    @Override // com.tomatolive.library.p400ui.view.iview.IConsumeView
    public void onDataListSuccess(ExpenseMenuEntity expenseMenuEntity) {
        this.mDateQueryView.setCurrentGold(expenseMenuEntity.getTotalExpensePrice());
        this.mAdapter.setNewData(getTotalAccount(expenseMenuEntity));
    }

    private List<TotalAccountEntity> getTotalAccount(ExpenseMenuEntity expenseMenuEntity) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new TotalAccountEntity(1, C14375R.C14377drawable.fq_ic_gift, C14375R.string.fq_gift_expend, expenseMenuEntity.getGiftExpensePrice()));
        arrayList.add(new TotalAccountEntity(2, C14375R.C14377drawable.fq_ic_my_live_guard, C14375R.string.fq_guard_expend, expenseMenuEntity.getGuardExpensePrice()));
        arrayList.add(new TotalAccountEntity(5, C14375R.C14377drawable.fq_icons_nobilityxf, C14375R.string.fq_noble_expend, expenseMenuEntity.getNobilityExpensePrice()));
        arrayList.add(new TotalAccountEntity(3, C14375R.C14377drawable.fq_ic_my_live_car, C14375R.string.fq_car_expend, expenseMenuEntity.getCarExpensePrice()));
        arrayList.add(new TotalAccountEntity(4, C14375R.C14377drawable.fq_ic_props, C14375R.string.fq_props_expend, expenseMenuEntity.getPropsExpense()));
        arrayList.add(new TotalAccountEntity(6, C14375R.C14377drawable.fq_ic_turntable_gift, C14375R.string.fq_turntable_gift, expenseMenuEntity.getLuckyGiftExpensePrice()));
        arrayList.add(new TotalAccountEntity(7, C14375R.C14377drawable.fq_ic_score_gift, C14375R.string.fq_score_gift, expenseMenuEntity.getScoreGiftExpensePrice(), false));
        arrayList.add(new TotalAccountEntity(8, C14375R.C14377drawable.fq_ic_paidlive, C14375R.string.fq_paid_live, expenseMenuEntity.getPaidLiveExpensePrice()));
        return arrayList;
    }
}
