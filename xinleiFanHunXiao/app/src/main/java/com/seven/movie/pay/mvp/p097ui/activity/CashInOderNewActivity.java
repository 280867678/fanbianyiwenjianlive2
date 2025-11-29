package com.seven.movie.pay.mvp.p097ui.activity;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.BindView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.base.BaseActivity;
import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.utils.ArmsUtils;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonres.widget.stickyview.StickyItemDecoration;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.pay.C5080R;
import com.seven.movie.pay.mvp.contract.CashInOderNewContract;
import com.seven.movie.pay.mvp.model.data.AccountDataHelper;
import com.seven.movie.pay.mvp.model.entity.req.MultiTypePayData;
import com.seven.movie.pay.mvp.p097ui.adapter.AccountDetailNewAdapter;
import com.seven.movie.pay.mvp.p097ui.widget.AccountDetailView;
import com.seven.movie.pay.mvp.p097ui.widget.AccountRefreshView;
import com.seven.movie.pay.mvp.presenter.CashInOderNewPresenter;
import com.seven.movie.pay.p096di.component.DaggerCashInOderNewComponent;
import java.util.List;

@Route(path = RouterHub.PAY_CASHIN_ORDER)
/* renamed from: com.seven.movie.pay.mvp.ui.activity.CashInOderNewActivity */
/* loaded from: classes3.dex */
public class CashInOderNewActivity extends HLWBaseActivity<CashInOderNewPresenter> implements CashInOderNewContract.View {
    @BindView(2131427419)
    AccountRefreshView arvList;
    private AccountDetailNewAdapter mAccountDetailAdapter;
    AccountDetailView mAccountDetailView;
    private RecyclerView.LayoutManager mLayoutManager;

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerCashInOderNewComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C5080R.C5087layout.activity_cash_in_oder_new;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle(ArmsUtils.getString(this, C5080R.string.buy_withdraw_order));
        this.mTitleBarView.chooseWhiteTheme();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        AccountDataHelper.getInstance().getSixMonthString();
        AccountDataHelper.getInstance().getYearAndMonthSixMonth();
        initRecyclerView();
        initView();
    }

    public void initView() {
        this.mAccountDetailView = new AccountDetailView(this);
        this.arvList.addFlHeadView(this.mAccountDetailView);
        this.mAccountDetailView.setOnFilterClickListener(new View.OnClickListener() { // from class: com.seven.movie.pay.mvp.ui.activity.-$$Lambda$CashInOderNewActivity$0ttniLbZl_a_msuxtVkiyIdhiqQ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CashInOderNewActivity.this.lambda$initView$0$CashInOderNewActivity(view);
            }
        });
        this.mAccountDetailView.setTimeListener(new View.OnClickListener() { // from class: com.seven.movie.pay.mvp.ui.activity.-$$Lambda$CashInOderNewActivity$IWXn0szVnqQqdyVlcQm0uqUdeC4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CashInOderNewActivity.this.lambda$initView$1$CashInOderNewActivity(view);
            }
        });
        this.mAccountDetailView.setOnFilterPrivateTimer(new View.OnClickListener() { // from class: com.seven.movie.pay.mvp.ui.activity.-$$Lambda$CashInOderNewActivity$iOa5Zw9g5EVtQCi82HaQXvfNvns
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CashInOderNewActivity.this.lambda$initView$2$CashInOderNewActivity(view);
            }
        });
        this.arvList.setOnRefreshListener(new AccountRefreshView.OnAccountRefreshListener() { // from class: com.seven.movie.pay.mvp.ui.activity.CashInOderNewActivity.1
            @Override // com.seven.movie.pay.mvp.p097ui.widget.AccountRefreshView.OnAccountRefreshListener
            public void onRefresh(RefreshLayout refreshLayout) {
                ((CashInOderNewPresenter) ((BaseActivity) CashInOderNewActivity.this).mPresenter).getAccountRequestBuilder().setShowLoading(false).setRefresh(true);
                ((CashInOderNewPresenter) ((BaseActivity) CashInOderNewActivity.this).mPresenter).refreshData();
            }

            @Override // com.seven.movie.pay.mvp.p097ui.widget.AccountRefreshView.OnAccountRefreshListener
            public void onLoadMore(RefreshLayout refreshLayout) {
                ((CashInOderNewPresenter) ((BaseActivity) CashInOderNewActivity.this).mPresenter).getAccountRequestBuilder().setShowLoading(false).setRefresh(false);
                ((CashInOderNewPresenter) ((BaseActivity) CashInOderNewActivity.this).mPresenter).refreshData();
            }

            @Override // com.seven.movie.pay.mvp.p097ui.widget.AccountRefreshView.OnAccountRefreshListener
            public void onReloadRefresh() {
                ((CashInOderNewPresenter) ((BaseActivity) CashInOderNewActivity.this).mPresenter).getAccountRequestBuilder().setShowLoading(true).setRefresh(true);
                ((CashInOderNewPresenter) ((BaseActivity) CashInOderNewActivity.this).mPresenter).refreshData();
            }
        });
    }

    public /* synthetic */ void lambda$initView$0$CashInOderNewActivity(View view) {
        ((CashInOderNewPresenter) this.mPresenter).initFilterDialog();
    }

    public /* synthetic */ void lambda$initView$1$CashInOderNewActivity(View view) {
        ((CashInOderNewPresenter) this.mPresenter).initBuyTime();
    }

    public /* synthetic */ void lambda$initView$2$CashInOderNewActivity(View view) {
        ((CashInOderNewPresenter) this.mPresenter).initFilterPrivateTime();
    }

    public void initRecyclerView() {
        this.mLayoutManager = new LinearLayoutManager(this);
        this.mAccountDetailAdapter = new AccountDetailNewAdapter(this);
        this.arvList.setLayoutManager(this.mLayoutManager);
        this.arvList.getListview().addItemDecoration(new StickyItemDecoration());
        this.arvList.setAdapter(this.mAccountDetailAdapter);
    }

    @Override // com.seven.movie.pay.mvp.contract.CashInOderNewContract.View
    public void setBalance(String str) {
        this.mAccountDetailView.setMoney(str);
    }

    @Override // com.seven.movie.pay.mvp.contract.CashInOderNewContract.View
    public void setUnUseIncome(String str) {
        this.mAccountDetailView.setUnUserIncome(str);
    }

    @Override // com.seven.movie.pay.mvp.contract.CashInOderNewContract.View
    public void setInfo(String str) {
        this.mAccountDetailView.setMsgInfo(str);
    }

    @Override // com.seven.movie.pay.mvp.contract.CashInOderNewContract.View
    public void setData(List<MultiTypePayData> list) {
        this.arvList.showData();
        this.mAccountDetailAdapter.setData(list);
        this.arvList.setScrollToTop();
        this.arvList.finishRefresh();
        this.arvList.resetNoMoreData();
    }

    @Override // com.seven.movie.pay.mvp.contract.CashInOderNewContract.View
    public void addData(List<MultiTypePayData> list) {
        this.arvList.showData();
        this.mAccountDetailAdapter.addData(list);
        this.arvList.finishLoadMore();
    }

    @Override // com.seven.movie.pay.mvp.contract.CashInOderNewContract.View
    public void setNoMore() {
        this.arvList.finishLoadMoreWithNoMoreData();
    }

    @Override // com.seven.movie.pay.mvp.contract.CashInOderNewContract.View
    public void finishRefresh() {
        this.arvList.finishRefresh();
    }

    @Override // com.seven.movie.pay.mvp.contract.CashInOderNewContract.View
    public int getDataSize() {
        AccountDetailNewAdapter accountDetailNewAdapter = this.mAccountDetailAdapter;
        if (accountDetailNewAdapter != null) {
            return accountDetailNewAdapter.getDataListSize();
        }
        return 0;
    }

    @Override // com.seven.movie.pay.mvp.contract.CashInOderNewContract.View
    public void setError() {
        this.arvList.showError();
    }

    @Override // com.seven.movie.pay.mvp.contract.CashInOderNewContract.View
    public void setEmpty() {
        this.arvList.showEmpty();
    }

    @Override // com.seven.movie.pay.mvp.contract.CashInOderNewContract.View
    public void setLoading() {
        this.arvList.showLoading();
    }

    @Override // com.seven.movie.pay.mvp.contract.CashInOderNewContract.View
    public void setTime(String str) {
        this.mAccountDetailView.setTime(str);
    }

    @Override // com.seven.movie.pay.mvp.contract.CashInOderNewContract.View
    public void finishLoadMore() {
        this.arvList.finishLoadMore();
    }

    @Override // com.seven.movie.pay.mvp.contract.CashInOderNewContract.View
    public void setFilterText(String str) {
        this.mAccountDetailView.setFilterText(str);
    }

    @Override // com.seven.movie.pay.mvp.contract.CashInOderNewContract.View
    public void clearData() {
        this.mAccountDetailAdapter.clearData();
    }

    @Override // com.seven.movie.pay.mvp.contract.CashInOderNewContract.View
    public boolean isExistMonth(int i) {
        AccountDetailNewAdapter accountDetailNewAdapter = this.mAccountDetailAdapter;
        if (accountDetailNewAdapter != null) {
            return accountDetailNewAdapter.isExistMonth(i);
        }
        return false;
    }
}
