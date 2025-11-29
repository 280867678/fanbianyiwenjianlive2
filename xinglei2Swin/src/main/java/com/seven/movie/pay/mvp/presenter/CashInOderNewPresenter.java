package com.seven.movie.pay.mvp.presenter;

import android.content.Intent;
import android.view.View.OnClickListener;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonres.utils.data.MoneyDataHelper;
import com.seven.movie.commonsdk.core.RouterHub.DialogComponent;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.pay.bean.rep.AccountDetailp;
import com.seven.movie.commonservice.pay.bean.rep.AccountRecordDetailp;
import com.seven.movie.commonservice.pay.bean.rep.TransactionTypep;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.pay.mvp.contract.CashInOderNewContract.Model;
import com.seven.movie.pay.mvp.contract.CashInOderNewContract.View;
import com.seven.movie.pay.mvp.model.data.AccountDataHelper;
import com.seven.movie.pay.mvp.model.data.AccountRequestBuilder;
import com.seven.movie.pay.mvp.model.entity.req.MultiTypePayData;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;

@ActivityScope
public class CashInOderNewPresenter extends HLWBasePresenter<Model, View> {
    private int PAGE_SIZE = 30;
    private AccountRequestBuilder mAccountRequestBuilder;
    private List<Integer> mMonthList = AccountDataHelper.getInstance().getSixMonthString();
    private List<MultiTypePayData> mMultiTypePayData;
    PopupWindowService mPopupWindowService = ((PopupWindowService) ARouterUtils.convertServiceForUri(DialogComponent.POPUP_WINDOW_SERVICE));
    private Integer transactionTime = Integer.valueOf(null);
    private int transactionTypePosition;
    private int type;

    @Inject
    public CashInOderNewPresenter(Model model, View view) {
        super(model, view);
    }

    public void init(Intent intent) {
        super.init(intent);
        ((View) this.mRootView).setBalance(MoneyDataHelper.getTwoDecimalBalance());
        ((View) this.mRootView).setUnUseIncome(MoneyDataHelper.getTwoDecimalUnUseMoney());
        ((View) this.mRootView).setInfo(MoneyDataHelper.getFindMyWalletInfo().getUnusedMsg());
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
            ((View) this.mRootView).setLoading();
        }
        BaseReq basePageReq = new BasePageReq();
        basePageReq.setData(this.mAccountRequestBuilder.build());
        basePageReq.setPageSize(this.PAGE_SIZE);
        basePageReq.setCurrentPage(this.mAccountRequestBuilder.getCurrentPage());
        ((Model) this.mModel).findExchangeRecord(basePageReq).compose(composeNoLoading()).subscribe(new ResultHandleSubscriber<List<AccountDetailp>>(this.mApplication) {
            public void onSuccessHandler(List<AccountDetailp> list) throws Exception {
                CashInOderNewPresenter cashInOderNewPresenter = CashInOderNewPresenter.this;
                cashInOderNewPresenter.noFilterSetData(list, cashInOderNewPresenter.mAccountRequestBuilder.isRefresh());
            }

            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                if (CashInOderNewPresenter.this.mAccountRequestBuilder.isTimeFilter() != null) {
                    CashInOderNewPresenter.this.setErrorFilter();
                } else {
                    CashInOderNewPresenter.this.setErrorNoFilter();
                }
            }
        });
    }

    public void setErrorFilter() {
        ((View) this.mRootView).setError();
    }

    public void setErrorNoFilter() {
        if (((View) this.mRootView).getDataSize() == 0) {
            ((View) this.mRootView).setError();
        } else if (this.mAccountRequestBuilder.isRefresh()) {
            ((View) this.mRootView).finishRefresh();
        } else {
            ((View) this.mRootView).finishLoadMore();
        }
    }

    public void setFilterData(List<AccountDetailp> list, boolean z) {
        if (((View) this.mRootView).getDataSize() == 0 && ((list == null || list.size() == 0) && z)) {
            ((View) this.mRootView).setEmpty();
            return;
        }
        AccountRequestBuilder accountRequestBuilder = this.mAccountRequestBuilder;
        accountRequestBuilder.setCurrentPage(accountRequestBuilder.getCurrentPage() + 1);
        handleAccountDetailData(list);
        if (z) {
            ((View) this.mRootView).setData(this.mMultiTypePayData);
            return;
        }
        ((View) this.mRootView).addData(this.mMultiTypePayData);
        if (isDataMaxPageSize(list) == null) {
            ((View) this.mRootView).setNoMore();
        }
    }

    public void noFilterSetData(List<AccountDetailp> list, boolean z) {
        if (((View) this.mRootView).getDataSize() == 0 && ((list == null || list.size() == 0) && z)) {
            ((View) this.mRootView).setEmpty();
            return;
        }
        handleAccountDetailData(list);
        AccountRequestBuilder accountRequestBuilder = this.mAccountRequestBuilder;
        accountRequestBuilder.setCurrentPage(accountRequestBuilder.getCurrentPage() + 1);
        if (z) {
            ((View) this.mRootView).setData(this.mMultiTypePayData);
        } else {
            ((View) this.mRootView).addData(this.mMultiTypePayData);
        }
        if (isDataMaxPageSize(list) == null) {
            ((View) this.mRootView).setNoMore();
        }
    }

    public boolean isDataMaxPageSize(List<AccountDetailp> list) {
        if (list != null) {
            if (list.size() != 0) {
                int i = 0;
                for (int i2 = 0; i2 < list.size(); i2++) {
                    List data = ((AccountDetailp) list.get(i2)).getData();
                    if (data != null && data.size() > 0) {
                        i += data.size();
                    }
                }
                if (i == this.PAGE_SIZE) {
                    return true;
                }
            }
        }
        return false;
    }

    public void handleAccountDetailData(List<AccountDetailp> list) {
        List list2 = this.mMultiTypePayData;
        if (list2 == null) {
            this.mMultiTypePayData = new ArrayList();
        } else {
            list2.clear();
        }
        for (int i = 0; i < list.size(); i++) {
            if (!((View) this.mRootView).isExistMonth(((AccountDetailp) list.get(i)).getMonthInt())) {
                this.mMultiTypePayData.add(addAccountDetail((AccountDetailp) list.get(i)));
            }
            handleAccountRecordDetailData(((AccountDetailp) list.get(i)).getData());
        }
    }

    public void handleAccountRecordDetailData(List<AccountRecordDetailp> list) {
        for (int i = 0; i < list.size(); i++) {
            this.mMultiTypePayData.add(addAccountDetailRecord((AccountRecordDetailp) list.get(i)));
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
        this.mPopupWindowService.BuyTimeView(((View) this.mRootView).getHActivity(), AccountDataHelper.getInstance().getTimeData(), this.transactionTime, new -$$Lambda$CashInOderNewPresenter$32WdUvyuMNe8G-1ZX6V7Tdtd5yg());
    }

    public /* synthetic */ void lambda$initBuyTime$0$CashInOderNewPresenter(Integer num, String str) {
        this.transactionTime = num;
        ((View) this.mRootView).clearData();
        ((View) this.mRootView).setTime(str);
        this.mAccountRequestBuilder.setMonth(num).setTimeFilter(true).setShowLoading(true).setRefresh(true);
        refreshData();
    }

    public void initFilterDialog() {
        this.mPopupWindowService.transcationTypeView(((View) this.mRootView).getHActivity(), AccountDataHelper.getInstance().getTransactionType(((View) this.mRootView).getHActivity(), this.transactionTypePosition), new -$$Lambda$CashInOderNewPresenter$8XFdcdI6wz5FGLOT4jgC5-LKpTI());
    }

    public /* synthetic */ void lambda$initFilterDialog$1$CashInOderNewPresenter(TransactionTypep transactionTypep, int i) {
        this.transactionTypePosition = i;
        ((View) this.mRootView).clearData();
        ((View) this.mRootView).setFilterText(transactionTypep.getName());
        this.mAccountRequestBuilder.setIncomeType(transactionTypep.getIncomeType()).setShowLoading(true).setRefresh(true);
        refreshData();
    }

    public void initFilterPrivateTime() {
        this.mPopupWindowService.walletPrivateView(((View) this.mRootView).getHActivity(), new OnClickListener() {
            public void onClick(android.view.View view) {
                CashInOderNewPresenter.this.transactionTypePosition = 0;
                CashInOderNewPresenter.this.mAccountRequestBuilder.clearData();
                ((View) CashInOderNewPresenter.this.mRootView).clearData();
                ((View) CashInOderNewPresenter.this.mRootView).setTime("时间");
                ((View) CashInOderNewPresenter.this.mRootView).setFilterText("筛选");
                CashInOderNewPresenter.this.refreshData();
            }
        });
    }

    public AccountRequestBuilder getAccountRequestBuilder() {
        return this.mAccountRequestBuilder;
    }

    public void initPromotionIncome() {
        List transactionType = AccountDataHelper.getInstance().getTransactionType(((View) this.mRootView).getHActivity(), this.transactionTypePosition);
        TransactionTypep transactionTypep = (TransactionTypep) transactionType.get(transactionType.size() - 1);
        ((View) this.mRootView).setFilterText(transactionTypep.getName());
        this.mAccountRequestBuilder.setIncomeType(transactionTypep.getIncomeType()).setShowLoading(true).setRefresh(true);
        refreshData();
    }
}
