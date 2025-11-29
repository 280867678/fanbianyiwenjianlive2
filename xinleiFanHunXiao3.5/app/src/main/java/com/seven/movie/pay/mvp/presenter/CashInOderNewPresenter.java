package com.seven.movie.pay.mvp.presenter;

import android.content.Intent;
import android.view.View;
import com.jess.arms.mvp.BasePresenter;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonres.utils.data.MoneyDataHelper;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.dialog.service.OnTimeListener;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.dialog.service.TransactionTypeListener;
import com.seven.movie.commonservice.pay.bean.rep.AccountDetailp;
import com.seven.movie.commonservice.pay.bean.rep.AccountRecordDetailp;
import com.seven.movie.commonservice.pay.bean.rep.TransactionTypep;
import com.seven.movie.commonservice.pay.bean.req.AccountRecordq;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.pay.mvp.contract.CashInOderNewContract;
import com.seven.movie.pay.mvp.model.data.AccountDataHelper;
import com.seven.movie.pay.mvp.model.data.AccountRequestBuilder;
import com.seven.movie.pay.mvp.model.entity.req.MultiTypePayData;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;

@ActivityScope
/* loaded from: classes2.dex */
public class CashInOderNewPresenter extends HLWBasePresenter<CashInOderNewContract.Model, CashInOderNewContract.View> {
    private AccountRequestBuilder mAccountRequestBuilder;
    private List<MultiTypePayData> mMultiTypePayData;
    private int transactionTypePosition;
    private int type;
    private Integer transactionTime = 0;
    private int PAGE_SIZE = 30;
    private List<Integer> mMonthList = AccountDataHelper.getInstance().getSixMonthString();
    PopupWindowService mPopupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(RouterHub.DialogComponent.POPUP_WINDOW_SERVICE);

    @Inject
    public CashInOderNewPresenter(CashInOderNewContract.Model model, CashInOderNewContract.View view) {
        super(model, view);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Intent intent) {
        super.init(intent);
        ((CashInOderNewContract.View) this.mRootView).setBalance(MoneyDataHelper.getTwoDecimalBalance());
        ((CashInOderNewContract.View) this.mRootView).setUnUseIncome(MoneyDataHelper.getTwoDecimalUnUseMoney());
        ((CashInOderNewContract.View) this.mRootView).setInfo(MoneyDataHelper.getFindMyWalletInfo().getUnusedMsg());
        this.mAccountRequestBuilder = new AccountRequestBuilder();
        this.mAccountRequestBuilder.setMonthList(this.mMonthList).setRefresh(true).setShowLoading(true);
        this.type = intent.getIntExtra("type", 1);
        if (this.type == 2) {
            initPromotionIncome();
        } else {
            refreshData();
        }
    }

    public void findExchangeRecord() {
        if (this.mAccountRequestBuilder.isShowLoading()) {
            ((CashInOderNewContract.View) this.mRootView).setLoading();
        }
        BasePageReq<AccountRecordq> basePageReq = new BasePageReq<>();
        basePageReq.setData(this.mAccountRequestBuilder.build());
        basePageReq.setPageSize(this.PAGE_SIZE);
        basePageReq.setCurrentPage(this.mAccountRequestBuilder.getCurrentPage());
        ((CashInOderNewContract.Model) this.mModel).findExchangeRecord(basePageReq).compose(composeNoLoading()).subscribe(new ResultHandleSubscriber<List<AccountDetailp>>(this.mApplication) { // from class: com.seven.movie.pay.mvp.presenter.CashInOderNewPresenter.1
            public void onSuccessHandler(List<AccountDetailp> list) throws Exception {
                CashInOderNewPresenter cashInOderNewPresenter = CashInOderNewPresenter.this;
                cashInOderNewPresenter.noFilterSetData(list, cashInOderNewPresenter.mAccountRequestBuilder.isRefresh());
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                if (CashInOderNewPresenter.this.mAccountRequestBuilder.isTimeFilter()) {
                    CashInOderNewPresenter.this.setErrorFilter();
                } else {
                    CashInOderNewPresenter.this.setErrorNoFilter();
                }
            }
        });
    }

    public void setErrorFilter() {
        ((CashInOderNewContract.View) this.mRootView).setError();
    }

    public void setErrorNoFilter() {
        if (((CashInOderNewContract.View) this.mRootView).getDataSize() == 0) {
            ((CashInOderNewContract.View) this.mRootView).setError();
        } else if (this.mAccountRequestBuilder.isRefresh()) {
            ((CashInOderNewContract.View) this.mRootView).finishRefresh();
        } else {
            ((CashInOderNewContract.View) this.mRootView).finishLoadMore();
        }
    }

    public void setFilterData(List<AccountDetailp> list, boolean z) {
        if (((CashInOderNewContract.View) this.mRootView).getDataSize() != 0 || (!(list == null || list.size() == 0) || !z)) {
            AccountRequestBuilder accountRequestBuilder = this.mAccountRequestBuilder;
            accountRequestBuilder.setCurrentPage(accountRequestBuilder.getCurrentPage() + 1);
            handleAccountDetailData(list);
            if (z) {
                ((CashInOderNewContract.View) this.mRootView).setData(this.mMultiTypePayData);
                return;
            }
            ((CashInOderNewContract.View) this.mRootView).addData(this.mMultiTypePayData);
            if (!isDataMaxPageSize(list)) {
                ((CashInOderNewContract.View) this.mRootView).setNoMore();
                return;
            }
            return;
        }
        ((CashInOderNewContract.View) this.mRootView).setEmpty();
    }

    public void noFilterSetData(List<AccountDetailp> list, boolean z) {
        if (((CashInOderNewContract.View) this.mRootView).getDataSize() != 0 || (!(list == null || list.size() == 0) || !z)) {
            handleAccountDetailData(list);
            AccountRequestBuilder accountRequestBuilder = this.mAccountRequestBuilder;
            accountRequestBuilder.setCurrentPage(accountRequestBuilder.getCurrentPage() + 1);
            if (z) {
                ((CashInOderNewContract.View) this.mRootView).setData(this.mMultiTypePayData);
            } else {
                ((CashInOderNewContract.View) this.mRootView).addData(this.mMultiTypePayData);
            }
            if (!isDataMaxPageSize(list)) {
                ((CashInOderNewContract.View) this.mRootView).setNoMore();
                return;
            }
            return;
        }
        ((CashInOderNewContract.View) this.mRootView).setEmpty();
    }

    public boolean isDataMaxPageSize(List<AccountDetailp> list) {
        if (!(list == null || list.size() == 0)) {
            int i = 0;
            for (int i2 = 0; i2 < list.size(); i2++) {
                List<AccountRecordDetailp> data = list.get(i2).getData();
                if (data != null && data.size() > 0) {
                    i += data.size();
                }
            }
            if (i == this.PAGE_SIZE) {
                return true;
            }
        }
        return false;
    }

    public void handleAccountDetailData(List<AccountDetailp> list) {
        List<MultiTypePayData> list2 = this.mMultiTypePayData;
        if (list2 == null) {
            this.mMultiTypePayData = new ArrayList();
        } else {
            list2.clear();
        }
        for (int i = 0; i < list.size(); i++) {
            if (!((CashInOderNewContract.View) this.mRootView).isExistMonth(list.get(i).getMonthInt())) {
                this.mMultiTypePayData.add(addAccountDetail(list.get(i)));
            }
            handleAccountRecordDetailData(list.get(i).getData());
        }
    }

    public void handleAccountRecordDetailData(List<AccountRecordDetailp> list) {
        for (int i = 0; i < list.size(); i++) {
            this.mMultiTypePayData.add(addAccountDetailRecord(list.get(i)));
        }
    }

    public MultiTypePayData addAccountDetail(AccountDetailp accountDetailp) {
        MultiTypePayData multiTypePayData = new MultiTypePayData();
        multiTypePayData.setData(accountDetailp);
        multiTypePayData.setPosterType(11);
        return multiTypePayData;
    }

    public MultiTypePayData addAccountDetailRecord(AccountRecordDetailp accountRecordDetailp) {
        MultiTypePayData multiTypePayData = new MultiTypePayData();
        multiTypePayData.setData(accountRecordDetailp);
        multiTypePayData.setPosterType(1);
        return multiTypePayData;
    }

    public void refreshData() {
        findExchangeRecord();
    }

    public void initBuyTime() {
        this.mPopupWindowService.BuyTimeView(((CashInOderNewContract.View) this.mRootView).getHActivity(), AccountDataHelper.getInstance().getTimeData(), this.transactionTime, new OnTimeListener() { // from class: com.seven.movie.pay.mvp.presenter.-$$Lambda$CashInOderNewPresenter$32WdUvyuMNe8G-1ZX6V7Tdtd5yg
            @Override // com.seven.movie.commonservice.dialog.service.OnTimeListener
            public final void getTime(Integer num, String str) {
                CashInOderNewPresenter.this.lambda$initBuyTime$0$CashInOderNewPresenter(num, str);
            }
        });
    }

    public /* synthetic */ void lambda$initBuyTime$0$CashInOderNewPresenter(Integer num, String str) {
        this.transactionTime = num;
        ((CashInOderNewContract.View) this.mRootView).clearData();
        ((CashInOderNewContract.View) this.mRootView).setTime(str);
        this.mAccountRequestBuilder.setMonth(num).setTimeFilter(true).setShowLoading(true).setRefresh(true);
        refreshData();
    }

    public void initFilterDialog() {
        this.mPopupWindowService.transcationTypeView(((CashInOderNewContract.View) this.mRootView).getHActivity(), AccountDataHelper.getInstance().getTransactionType(((CashInOderNewContract.View) this.mRootView).getHActivity(), this.transactionTypePosition), new TransactionTypeListener() { // from class: com.seven.movie.pay.mvp.presenter.-$$Lambda$CashInOderNewPresenter$8XFdcdI6wz5FGLOT4jgC5-LKpTI
            @Override // com.seven.movie.commonservice.dialog.service.TransactionTypeListener
            public final void setTransactionPostion(TransactionTypep transactionTypep, int i) {
                CashInOderNewPresenter.this.lambda$initFilterDialog$1$CashInOderNewPresenter(transactionTypep, i);
            }
        });
    }

    public /* synthetic */ void lambda$initFilterDialog$1$CashInOderNewPresenter(TransactionTypep transactionTypep, int i) {
        this.transactionTypePosition = i;
        ((CashInOderNewContract.View) this.mRootView).clearData();
        ((CashInOderNewContract.View) this.mRootView).setFilterText(transactionTypep.getName());
        this.mAccountRequestBuilder.setIncomeType(transactionTypep.getIncomeType()).setShowLoading(true).setRefresh(true);
        refreshData();
    }

    public void initFilterPrivateTime() {
        this.mPopupWindowService.walletPrivateView(((CashInOderNewContract.View) this.mRootView).getHActivity(), new View.OnClickListener() { // from class: com.seven.movie.pay.mvp.presenter.CashInOderNewPresenter.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                CashInOderNewPresenter.this.transactionTypePosition = 0;
                CashInOderNewPresenter.this.mAccountRequestBuilder.clearData();
                ((CashInOderNewContract.View) ((BasePresenter) CashInOderNewPresenter.this).mRootView).clearData();
                ((CashInOderNewContract.View) ((BasePresenter) CashInOderNewPresenter.this).mRootView).setTime("时间");
                ((CashInOderNewContract.View) ((BasePresenter) CashInOderNewPresenter.this).mRootView).setFilterText("筛选");
                CashInOderNewPresenter.this.refreshData();
            }
        });
    }

    public AccountRequestBuilder getAccountRequestBuilder() {
        return this.mAccountRequestBuilder;
    }

    public void initPromotionIncome() {
        List<TransactionTypep> transactionType = AccountDataHelper.getInstance().getTransactionType(((CashInOderNewContract.View) this.mRootView).getHActivity(), this.transactionTypePosition);
        TransactionTypep transactionTypep = transactionType.get(transactionType.size() - 1);
        ((CashInOderNewContract.View) this.mRootView).setFilterText(transactionTypep.getName());
        this.mAccountRequestBuilder.setIncomeType(transactionTypep.getIncomeType()).setShowLoading(true).setRefresh(true);
        refreshData();
    }
}
