package com.seven.movie.pay.mvp.ui.activity;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView.LayoutManager;
import butterknife.BindView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonres.widget.stickyview.StickyItemDecoration;
import com.seven.movie.pay.R;
import com.seven.movie.pay.di.component.DaggerCashInOderNewComponent;
import com.seven.movie.pay.mvp.contract.CashInOderNewContract.View;
import com.seven.movie.pay.mvp.model.data.AccountDataHelper;
import com.seven.movie.pay.mvp.model.entity.req.MultiTypePayData;
import com.seven.movie.pay.mvp.presenter.CashInOderNewPresenter;
import com.seven.movie.pay.mvp.ui.adapter.AccountDetailNewAdapter;
import com.seven.movie.pay.mvp.ui.widget.AccountDetailView;
import com.seven.movie.pay.mvp.ui.widget.AccountRefreshView;
import java.util.List;

@Route(path = "/pay/CashInOderNewActivity")
public class CashInOderNewActivity extends HLWBaseActivity<CashInOderNewPresenter> implements View {
    @BindView(2131427419)
    AccountRefreshView arvList;
    private AccountDetailNewAdapter mAccountDetailAdapter;
    AccountDetailView mAccountDetailView;
    private LayoutManager mLayoutManager;

    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerCashInOderNewComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    protected int getLayoutId() {
        return R.layout.activity_cash_in_oder_new;
    }

    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle(ArmsUtils.getString(this, R.string.buy_withdraw_order));
        this.mTitleBarView.chooseWhiteTheme();
    }

    protected void initWidget() {
        super.initWidget();
        AccountDataHelper.getInstance().getSixMonthString();
        AccountDataHelper.getInstance().getYearAndMonthSixMonth();
        initRecyclerView();
        initView();
    }

    public void initView() {
        this.mAccountDetailView = new AccountDetailView(this);
        this.arvList.addFlHeadView(this.mAccountDetailView);
        this.mAccountDetailView.setOnFilterClickListener(new -$$Lambda$CashInOderNewActivity$0ttniLbZl_a_msuxtVkiyIdhiqQ(this));
        this.mAccountDetailView.setTimeListener(new -$$Lambda$CashInOderNewActivity$IWXn0szVnqQqdyVlcQm0uqUdeC4(this));
        this.mAccountDetailView.setOnFilterPrivateTimer(new -$$Lambda$CashInOderNewActivity$iOa5Zw9g5EVtQCi82HaQXvfNvns(this));
        this.arvList.setOnRefreshListener(new CashInOderNewActivity$1(this));
    }

    public /* synthetic */ void lambda$initView$0$CashInOderNewActivity(android.view.View view) {
        ((CashInOderNewPresenter) this.mPresenter).initFilterDialog();
    }

    public /* synthetic */ void lambda$initView$1$CashInOderNewActivity(android.view.View view) {
        ((CashInOderNewPresenter) this.mPresenter).initBuyTime();
    }

    public /* synthetic */ void lambda$initView$2$CashInOderNewActivity(android.view.View view) {
        ((CashInOderNewPresenter) this.mPresenter).initFilterPrivateTime();
    }

    public void initRecyclerView() {
        this.mLayoutManager = new LinearLayoutManager(this);
        this.mAccountDetailAdapter = new AccountDetailNewAdapter(this);
        this.arvList.setLayoutManager(this.mLayoutManager);
        this.arvList.getListview().addItemDecoration(new StickyItemDecoration());
        this.arvList.setAdapter(this.mAccountDetailAdapter);
    }

    public void setBalance(String str) {
        this.mAccountDetailView.setMoney(str);
    }

    public void setUnUseIncome(String str) {
        this.mAccountDetailView.setUnUserIncome(str);
    }

    public void setInfo(String str) {
        this.mAccountDetailView.setMsgInfo(str);
    }

    public void setData(List<MultiTypePayData> list) {
        this.arvList.showData();
        this.mAccountDetailAdapter.setData(list);
        this.arvList.setScrollToTop();
        this.arvList.finishRefresh();
        this.arvList.resetNoMoreData();
    }

    public void addData(List<MultiTypePayData> list) {
        this.arvList.showData();
        this.mAccountDetailAdapter.addData(list);
        this.arvList.finishLoadMore();
    }

    public void setNoMore() {
        this.arvList.finishLoadMoreWithNoMoreData();
    }

    public void finishRefresh() {
        this.arvList.finishRefresh();
    }

    public int getDataSize() {
        AccountDetailNewAdapter accountDetailNewAdapter = this.mAccountDetailAdapter;
        return accountDetailNewAdapter != null ? accountDetailNewAdapter.getDataListSize() : 0;
    }

    public void setError() {
        this.arvList.showError();
    }

    public void setEmpty() {
        this.arvList.showEmpty();
    }

    public void setLoading() {
        this.arvList.showLoading();
    }

    public void setTime(String str) {
        this.mAccountDetailView.setTime(str);
    }

    public void finishLoadMore() {
        this.arvList.finishLoadMore();
    }

    public void setFilterText(String str) {
        this.mAccountDetailView.setFilterText(str);
    }

    public void clearData() {
        this.mAccountDetailAdapter.clearData();
    }

    public boolean isExistMonth(int i) {
        AccountDetailNewAdapter accountDetailNewAdapter = this.mAccountDetailAdapter;
        return accountDetailNewAdapter != null ? accountDetailNewAdapter.isExistMonth(i) : false;
    }
}
