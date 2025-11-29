package com.seven.movie.agent.mvp.presenter;

import android.content.Intent;
import android.os.Bundle;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.common.use.util.ArrayUtils;
import com.jess.arms.mvp.BasePresenter;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.agent.mvp.adapter.IncomeDetailAdapter;
import com.seven.movie.agent.mvp.contract.AgentWalletContract;
import com.seven.movie.agent.mvp.model.rep.PromotionRecordp;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.commonservice.wallet.bean.Walletp;
import com.seven.movie.commonservice.wallet.service.WalletModelService;
import java.util.List;
import javax.inject.Inject;

@ActivityScope
/* loaded from: classes9.dex */
public class AgentWalletPresenter extends HLWBasePresenter<AgentWalletContract.Model, AgentWalletContract.View> {
    public static final String ARGS_AGENT_INCOME = "ARGS_AGENT_INCOME";
    private BaseQuickAdapter incomeAdapter;
    private WalletModelService mWalletModelService;
    private Walletp mWalletp;

    @Inject
    public AgentWalletPresenter(AgentWalletContract.Model model, AgentWalletContract.View view) {
        super(model, view);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Intent intent) {
        super.init(intent);
        this.incomeAdapter = new IncomeDetailAdapter();
        this.mWalletModelService = (WalletModelService) ARouterUtils.convertServiceForUri(RouterHub.AgentComponent.AGRENT_MODEL_SERVICE);
        this.mWalletModelService.initModelService(this.mRepositoryManager);
        Bundle extras = intent.getExtras();
        if (extras != null) {
            this.mWalletp = (Walletp) extras.getParcelable(ApiConstant.DATA);
        }
        if (this.mWalletp == null) {
            loadAgentIncome();
        } else {
            loadIncomeRecord();
        }
    }

    private void loadAgentIncome() {
        ((AgentWalletContract.View) this.mRootView).showLoadingView();
        this.mWalletModelService.getWalletInfo(composeNoLoading(), new NetModelCallback<Walletp>() { // from class: com.seven.movie.agent.mvp.presenter.AgentWalletPresenter.1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(Walletp walletp) {
                AgentWalletPresenter.this.mWalletp = walletp;
                AgentWalletPresenter.this.loadIncomeRecord();
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
                AgentWalletPresenter.this.loadIncomeRecord();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadIncomeRecord() {
        BasePageReq basePageReq = new BasePageReq();
        basePageReq.setCurrentPage(1);
        basePageReq.setPageSize(5);
        ((AgentWalletContract.View) this.mRootView).showLoadingView();
        ((AgentWalletContract.Model) this.mModel).getRecordInfo(basePageReq).compose(composeNoLoading()).subscribe(new ResultHandleSubscriber<List<PromotionRecordp>>(this.mApplication) { // from class: com.seven.movie.agent.mvp.presenter.AgentWalletPresenter.2
            public void onSuccessHandler(List<PromotionRecordp> list) throws Exception {
                ((AgentWalletContract.View) ((BasePresenter) AgentWalletPresenter.this).mRootView).hiddenLoading();
                AgentWalletPresenter.this.showAgentView(list);
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                ((AgentWalletContract.View) ((BasePresenter) AgentWalletPresenter.this).mRootView).hiddenLoading();
                AgentWalletPresenter.this.showAgentView(null);
            }
        });
    }

    public void showAgentView(List<PromotionRecordp> list) {
        Walletp walletp = this.mWalletp;
        if (walletp != null) {
            String allTotalSettlementString = walletp.getAllTotalSettlementString();
            int promotionNumber = this.mWalletp.getPromotionNumber();
            ((AgentWalletContract.View) this.mRootView).showAgentMoney(allTotalSettlementString, String.valueOf(promotionNumber), this.mWalletp.getMonthIncomeString(), String.valueOf(this.mWalletp.getMonthNumber()));
            List<Integer> promotionNumbers = this.mWalletp.getPromotionNumbers();
            if (promotionNumbers != null || promotionNumbers.size() >= 5) {
                ((AgentWalletContract.View) this.mRootView).showAgentLevelPerson(promotionNumbers.get(0).toString(), promotionNumbers.get(1).toString(), promotionNumbers.get(2).toString(), promotionNumbers.get(3).toString(), promotionNumbers.get(4).toString());
            } else {
                ((AgentWalletContract.View) this.mRootView).showAgentLevelPerson("0", "0", "0", "0", "0");
            }
        }
        if (ArrayUtils.isEmpty(list)) {
            ((AgentWalletContract.View) this.mRootView).hideIncomeDetail();
            return;
        }
        this.incomeAdapter.setNewData(list);
        ((AgentWalletContract.View) this.mRootView).showDownloadPerson(this.incomeAdapter);
    }
}
