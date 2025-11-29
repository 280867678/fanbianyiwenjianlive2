package com.seven.movie.pay.mvp.presenter;

import android.os.Bundle;
import android.text.TextUtils;
import com.jess.arms.mvp.BasePresenter;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonres.widget.dialog.JumpDialog;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.pay.bean.rep.BindBankAlipayInfop;
import com.seven.movie.commonservice.pay.bean.rep.CaseInp;
import com.seven.movie.commonservice.pay.bean.req.CaseInq;
import com.seven.movie.commonservice.pay.listener.PayPwListener;
import com.seven.movie.commonservice.pay.service.PayPwService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.commonservice.utils.MoneyUtils;
import com.seven.movie.pay.C5080R;
import com.seven.movie.pay.mvp.contract.BindAlipayNewContract;
import com.seven.movie.pay.mvp.model.entity.rep.LiveConfigIncomep;
import com.seven.movie.pay.mvp.model.entity.req.BindAlipayInfoq;
import javax.inject.Inject;
import org.simple.eventbus.Subscriber;

@FragmentScope
/* loaded from: classes.dex */
public class BindAlipayNewPresenter extends HLWBasePresenter<BindAlipayNewContract.Model, BindAlipayNewContract.View> {
    private LiveConfigIncomep liveIncomeResponse;
    private PayPwService payPwService;

    @Inject
    public BindAlipayNewPresenter(BindAlipayNewContract.Model model, BindAlipayNewContract.View view) {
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
        ((BindAlipayNewContract.Model) this.mModel).getBindBankInfo().compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber<BindBankAlipayInfop>(this.mApplication) { // from class: com.seven.movie.pay.mvp.presenter.BindAlipayNewPresenter.1
            public void onSuccessHandler(BindBankAlipayInfop bindBankAlipayInfop) throws Exception {
                if (bindBankAlipayInfop == null) {
                    return;
                }
                if (!TextUtils.isEmpty(bindBankAlipayInfop.getAlipayAccount())) {
                    ((BindAlipayNewContract.View) ((BasePresenter) BindAlipayNewPresenter.this).mRootView).showBindAlipay(bindBankAlipayInfop);
                    ((BindAlipayNewContract.View) ((BasePresenter) BindAlipayNewPresenter.this).mRootView).setBindInfo(BindAlipayNewPresenter.this.liveIncomeResponse);
                    return;
                }
                ((BindAlipayNewContract.View) ((BasePresenter) BindAlipayNewPresenter.this).mRootView).showUnBindBank();
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                ((BindAlipayNewContract.View) ((BasePresenter) BindAlipayNewPresenter.this).mRootView).showErrorView();
            }
        });
    }

    public void setBindAlipayInfo(String str, String str2) {
        BindAlipayInfoq bindAlipayInfoq = new BindAlipayInfoq();
        bindAlipayInfoq.setAlipayName(str);
        bindAlipayInfoq.setAlipayAccount(str2);
        ((BindAlipayNewContract.Model) this.mModel).setBindAlipayInfo(bindAlipayInfoq).compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber(this.mApplication) { // from class: com.seven.movie.pay.mvp.presenter.BindAlipayNewPresenter.2
            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onSuccessHandler(Object obj) throws Exception {
                ((BindAlipayNewContract.View) ((BasePresenter) BindAlipayNewPresenter.this).mRootView).bindSuccess();
            }
        });
    }

    public void pay(final String str, final String str2, final String str3) {
        this.payPwService.onPwOnClick(new PayPwListener() { // from class: com.seven.movie.pay.mvp.presenter.BindAlipayNewPresenter.3
            @Override // com.seven.movie.commonservice.pay.listener.PayPwListener
            public void pay() {
                BindAlipayNewPresenter.this.getCaseInInfo(str, str2, str3);
            }
        });
    }

    public void getCaseInInfo(String str, String str2, String str3) {
        CaseInq caseInq = new CaseInq();
        caseInq.setWithdrawAmount(MoneyUtils.getRealMoney(str));
        caseInq.setWithdrawFullname(str2);
        caseInq.setWithdrawAccount(str3);
        caseInq.setWithdrawWay("alipay");
        ((BindAlipayNewContract.Model) this.mModel).getCaseInInfo(caseInq).compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber<CaseInp>(this.mApplication) { // from class: com.seven.movie.pay.mvp.presenter.BindAlipayNewPresenter.4
            public void onSuccessHandler(CaseInp caseInp) throws Exception {
                ((BindAlipayNewContract.View) ((BasePresenter) BindAlipayNewPresenter.this).mRootView).setCaseInSuccess();
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onSuccessMsg(String str4) {
                BindAlipayNewPresenter.this.showSuccessDialog();
            }
        });
    }

    public void showSuccessDialog() {
        JumpDialog jumpDialog = new JumpDialog(((BindAlipayNewContract.View) this.mRootView).getHActivity());
        jumpDialog.setTtitle("温馨提示");
        jumpDialog.setGravLeft(true);
        jumpDialog.setContent(((BindAlipayNewContract.View) this.mRootView).getHActivity().getResources().getString(C5080R.string.withdraw_success_tips));
        jumpDialog.setOneBtnText("确定");
        jumpDialog.setStatus(1);
        jumpDialog.show();
    }

    @Subscriber(tag = "balance")
    public void refreshBalance(LiveConfigIncomep liveConfigIncomep) {
        this.liveIncomeResponse = liveConfigIncomep;
        ((BindAlipayNewContract.View) this.mRootView).setBindInfo(liveConfigIncomep);
    }
}
