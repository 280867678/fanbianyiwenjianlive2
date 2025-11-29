package com.seven.movie.pay.mvp.presenter;

import android.os.Bundle;
import android.text.TextUtils;
import com.jess.arms.mvp.BasePresenter;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonres.widget.dialog.JumpDialog;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.pay.bean.BankInfop;
import com.seven.movie.commonservice.pay.bean.rep.BindBankAlipayInfop;
import com.seven.movie.commonservice.pay.bean.rep.CaseInp;
import com.seven.movie.commonservice.pay.bean.req.CaseInq;
import com.seven.movie.commonservice.pay.listener.PayPwListener;
import com.seven.movie.commonservice.pay.service.PayPwService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.commonservice.utils.MoneyUtils;
import com.seven.movie.pay.C5080R;
import com.seven.movie.pay.mvp.contract.BindBankNewContract;
import com.seven.movie.pay.mvp.model.entity.rep.LiveConfigIncomep;
import com.seven.movie.pay.mvp.model.entity.req.BindBankInfoq;
import java.util.List;
import javax.inject.Inject;
import org.simple.eventbus.Subscriber;

@FragmentScope
/* loaded from: classes.dex */
public class BindBankNewPresenter extends HLWBasePresenter<BindBankNewContract.Model, BindBankNewContract.View> {
    private LiveConfigIncomep liveIncomeResponse;
    private PayPwService payPwService;

    @Inject
    public BindBankNewPresenter(BindBankNewContract.Model model, BindBankNewContract.View view) {
        super(model, view);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Bundle bundle) {
        super.init(bundle);
        this.liveIncomeResponse = (LiveConfigIncomep) bundle.getParcelable("balance");
        this.payPwService = (PayPwService) ARouterUtils.convertServiceForUri(RouterHub.MODULE_PAY.PAY_PW_SERVICE);
        getBindBankInfo();
    }

    public void getBindBankInfo() {
        ((BindBankNewContract.Model) this.mModel).getBindBankInfo().compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber<BindBankAlipayInfop>(this.mApplication) { // from class: com.seven.movie.pay.mvp.presenter.BindBankNewPresenter.1
            public void onSuccessHandler(BindBankAlipayInfop bindBankAlipayInfop) throws Exception {
                if (bindBankAlipayInfop == null) {
                    return;
                }
                if (!TextUtils.isEmpty(bindBankAlipayInfop.getBankAccount())) {
                    ((BindBankNewContract.View) ((BasePresenter) BindBankNewPresenter.this).mRootView).showBindBank(bindBankAlipayInfop);
                    ((BindBankNewContract.View) ((BasePresenter) BindBankNewPresenter.this).mRootView).setBindInfo(BindBankNewPresenter.this.liveIncomeResponse);
                    return;
                }
                ((BindBankNewContract.View) ((BasePresenter) BindBankNewPresenter.this).mRootView).showUnBindBank();
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                ((BindBankNewContract.View) ((BasePresenter) BindBankNewPresenter.this).mRootView).showErrorView();
            }
        });
    }

    public void getBankListInfo() {
        ((BindBankNewContract.Model) this.mModel).getBankInfo().compose(compose(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber<List<BankInfop>>(this.mApplication) { // from class: com.seven.movie.pay.mvp.presenter.BindBankNewPresenter.2
            public void onSuccessHandler(List<BankInfop> list) throws Exception {
                if (list != null && list.size() > 0) {
                    ((BindBankNewContract.View) ((BasePresenter) BindBankNewPresenter.this).mRootView).setData(list);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
            }
        });
    }

    public void setBindBankInfo(BindBankInfoq bindBankInfoq) {
        ((BindBankNewContract.Model) this.mModel).setBindBankInfo(bindBankInfoq).compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber(this.mApplication) { // from class: com.seven.movie.pay.mvp.presenter.BindBankNewPresenter.3
            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onSuccessHandler(Object obj) throws Exception {
                ((BindBankNewContract.View) ((BasePresenter) BindBankNewPresenter.this).mRootView).bindSuccess();
            }
        });
    }

    public void pay(final String str, final String str2, final String str3) {
        this.payPwService.onPwOnClick(new PayPwListener() { // from class: com.seven.movie.pay.mvp.presenter.BindBankNewPresenter.4
            @Override // com.seven.movie.commonservice.pay.listener.PayPwListener
            public void pay() {
                BindBankNewPresenter.this.getCaseInInfo(str, str2, str3);
            }
        });
    }

    public void getCaseInInfo(String str, String str2, String str3) {
        CaseInq caseInq = new CaseInq();
        caseInq.setWithdrawAmount(MoneyUtils.getRealMoney(str));
        caseInq.setWithdrawFullname(str2);
        caseInq.setWithdrawAccount(str3);
        caseInq.setWithdrawWay(ApiConstant.PAY.BANK);
        ((BindBankNewContract.Model) this.mModel).getCaseInInfo(caseInq).compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber<CaseInp>(this.mApplication) { // from class: com.seven.movie.pay.mvp.presenter.BindBankNewPresenter.5
            public void onSuccessHandler(CaseInp caseInp) throws Exception {
                ((BindBankNewContract.View) ((BasePresenter) BindBankNewPresenter.this).mRootView).setCaseInSuccess();
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onSuccessMsg(String str4) {
                BindBankNewPresenter.this.showSuccessDialog();
            }
        });
    }

    public void showSuccessDialog() {
        JumpDialog jumpDialog = new JumpDialog(((BindBankNewContract.View) this.mRootView).getHActivity());
        jumpDialog.setTtitle("温馨提示");
        jumpDialog.setGravLeft(true);
        jumpDialog.setContent(((BindBankNewContract.View) this.mRootView).getHActivity().getResources().getString(C5080R.string.withdraw_success_tips));
        jumpDialog.setOneBtnText("确定");
        jumpDialog.setStatus(1);
        jumpDialog.show();
    }

    @Subscriber(tag = "balance")
    public void refreshBalance(LiveConfigIncomep liveConfigIncomep) {
        this.liveIncomeResponse = liveConfigIncomep;
        ((BindBankNewContract.View) this.mRootView).setBindInfo(liveConfigIncomep);
    }
}
