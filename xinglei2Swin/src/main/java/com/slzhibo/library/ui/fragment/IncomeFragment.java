package com.slzhibo.library.ui.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.slzhibo.library.R;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.model.IncomeMenuEntity;
import com.slzhibo.library.model.TotalAccountEntity;
import com.slzhibo.library.ui.activity.mylive.IncomeDetailActivity;
import com.slzhibo.library.ui.adapter.IncomeMenuAdapter;
import com.slzhibo.library.ui.presenter.IncomePresenter;
import com.slzhibo.library.ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.ui.view.headview.IncomeListHeadView;
import com.slzhibo.library.ui.view.iview.IIncomeView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.DateUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class IncomeFragment extends BaseFragment<IncomePresenter> implements IIncomeView {
    private IncomeMenuAdapter mAdapter;
    private String mChoosedDate = DateUtils.getCurrentDateTime("yyyy-MM-dd");
    private IncomeListHeadView mDateQueryView;
    private RecyclerView mRecyclerView;
    private SmartRefreshLayout mSmartRefreshLayout;

    public void onResultError(int i) {
    }

    public static IncomeFragment newInstance() {
        Bundle bundle = new Bundle();
        Fragment incomeFragment = new IncomeFragment();
        incomeFragment.setArguments(bundle);
        return incomeFragment;
    }

    protected IncomePresenter createPresenter() {
        return new IncomePresenter(this.mContext, this);
    }

    public int getLayoutId() {
        return R.layout.fq_fragment_income;
    }

    protected View injectStateView(View view) {
        return view.findViewById(R.id.fl_content_view);
    }

    public void initView(View view, @Nullable Bundle bundle) {
        this.mSmartRefreshLayout = (SmartRefreshLayout) view.findViewById(R.id.refreshLayout);
        this.mRecyclerView = (RecyclerView) view.findViewById(R.id.recycler_view);
        this.mDateQueryView = (IncomeListHeadView) view.findViewById(R.id.date_query_view);
        this.mSmartRefreshLayout.setEnableLoadMore(false);
        this.mDateQueryView.initData(-1, false);
        initAdapter();
    }

    private void initAdapter() {
        this.mRecyclerView.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.mAdapter = new IncomeMenuAdapter(R.layout.fq_item_list_income_menu);
        this.mRecyclerView.setAdapter(this.mAdapter);
        this.mAdapter.bindToRecyclerView(this.mRecyclerView);
        this.mAdapter.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, 32));
        ((IncomePresenter) this.mPresenter).getDataList(this.mStateView, true, this.mChoosedDate);
    }

    public void initListener(View view) {
        super.initListener(view);
        this.mDateQueryView.setOnDateSelectedListener(new -$$Lambda$IncomeFragment$-hkvQRXk0V6e8DsVL2LAv1PIOHY());
        this.mStateView.setOnRetryClickListener(new -$$Lambda$IncomeFragment$RNKkbf_TOqP5Pa7zBkXndPwrGic());
        this.mSmartRefreshLayout.setOnRefreshListener(new -$$Lambda$IncomeFragment$UYKXErctUNkwQ2yqUKZHZ9GCBbU());
        this.mAdapter.setOnItemClickListener(new -$$Lambda$IncomeFragment$E3sYIOkLoCk0Crs5045J1uCB5d8());
    }

    public /* synthetic */ void lambda$initListener$0$IncomeFragment(Date date) {
        this.mChoosedDate = DateUtils.dateToString(date, "yyyy-MM-dd");
        ((IncomePresenter) this.mPresenter).getDataList(this.mStateView, true, this.mChoosedDate);
    }

    public /* synthetic */ void lambda$initListener$1$IncomeFragment() {
        ((IncomePresenter) this.mPresenter).getDataList(this.mStateView, true, this.mChoosedDate);
    }

    public /* synthetic */ void lambda$initListener$2$IncomeFragment(RefreshLayout refreshLayout) {
        ((IncomePresenter) this.mPresenter).getDataList(this.mStateView, false, this.mChoosedDate);
        this.mSmartRefreshLayout.finishRefresh();
    }

    public /* synthetic */ void lambda$initListener$3$IncomeFragment(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        TotalAccountEntity totalAccountEntity = (TotalAccountEntity) baseQuickAdapter.getItem(i);
        if (totalAccountEntity != null) {
            view = new Intent(this.mContext, IncomeDetailActivity.class);
            view.putExtra(ConstantUtils.RESULT_ITEM, totalAccountEntity.getType());
            view.putExtra(ConstantUtils.RESULT_FLAG, null);
            view.putExtra(ConstantUtils.RESULT_DATE, this.mChoosedDate);
            startActivity(view);
        }
    }

    public void onDataListSuccess(IncomeMenuEntity incomeMenuEntity) {
        this.mDateQueryView.setCurrentGold(incomeMenuEntity.getTotalIncomePrice());
        this.mAdapter.setNewData(getTotalAccount(incomeMenuEntity));
    }

    private List<TotalAccountEntity> getTotalAccount(IncomeMenuEntity incomeMenuEntity) {
        List<TotalAccountEntity> arrayList = new ArrayList();
        arrayList.add(new TotalAccountEntity(1, R.drawable.fq_ic_gift, R.string.fq_gift_income, incomeMenuEntity.getGiftIncomePrice()));
        arrayList.add(new TotalAccountEntity(2, R.drawable.fq_ic_my_live_guard, R.string.fq_guard_income, incomeMenuEntity.getGuardIncomePrice()));
        arrayList.add(new TotalAccountEntity(5, R.drawable.fq_icons_nobilityxf, R.string.fq_noble_income, incomeMenuEntity.getNobilityIncomePrice()));
        arrayList.add(new TotalAccountEntity(4, R.drawable.fq_ic_props, R.string.fq_props_income, incomeMenuEntity.getPropsIncome()));
        arrayList.add(new TotalAccountEntity(10, R.drawable.fq_ic_ml_secret, R.string.fq_ml_income_title, incomeMenuEntity.getVideoCallIncomePrice()));
        arrayList.add(new TotalAccountEntity(6, R.drawable.fq_ic_turntable_gift, R.string.fq_turntable_gift, incomeMenuEntity.getLuckyGiftIncomePrice()));
        arrayList.add(new TotalAccountEntity(7, R.drawable.fq_ic_score_gift, R.string.fq_score_gift, incomeMenuEntity.getScoreGiftIncomePrice(), false));
        arrayList.add(new TotalAccountEntity(8, R.drawable.fq_ic_paidlive, R.string.fq_paid_live, incomeMenuEntity.getPaidLiveIncomePrice()));
        arrayList.add(new TotalAccountEntity(9, R.drawable.fq_ic_my_live_hj, R.string.fq_hj_product_sell, incomeMenuEntity.getProductIncomePrice()));
        return arrayList;
    }
}
