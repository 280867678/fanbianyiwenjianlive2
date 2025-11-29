package com.seven.movie.pay.mvp.presenter;

import android.app.Dialog;
import android.os.Bundle;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonres.widget.dialog.JumpDialog;
import com.seven.movie.commonservice.pay.bean.req.CaseInq;
import com.seven.movie.commonservice.utils.MoneyUtils;
import com.seven.movie.pay.R;
import com.seven.movie.pay.mvp.contract.BindAlipayNewContract.Model;
import com.seven.movie.pay.mvp.contract.BindAlipayNewContract.View;
import com.seven.movie.pay.mvp.model.entity.rep.LiveConfigIncomep;
import com.seven.movie.pay.mvp.model.entity.req.BindAlipayInfoq;
import javax.inject.Inject;
import org.simple.eventbus.Subscriber;

@FragmentScope
public class BindAlipayNewPresenter extends HLWBasePresenter<Model, View> {
    private LiveConfigIncomep liveIncomeResponse;

    @Inject
    public BindAlipayNewPresenter(Model model, View view) {
        super(model, view);
    }

    public void init(Bundle bundle) {
        super.init(bundle);
        this.liveIncomeResponse = (LiveConfigIncomep) bundle.getParcelable("balance");
        getBindBankInfo();
    }

    public void getBindBankInfo() {
        ((Model) this.mModel).getBindBankInfo().compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new BindAlipayNewPresenter$1(this, this.mApplication));
    }

    public void setBindAlipayInfo(String str, String str2) {
        BindAlipayInfoq bindAlipayInfoq = new BindAlipayInfoq();
        bindAlipayInfoq.setAlipayName(str);
        bindAlipayInfoq.setAlipayAccount(str2);
        ((Model) this.mModel).setBindAlipayInfo(bindAlipayInfoq).compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new BindAlipayNewPresenter$2(this, this.mApplication));
    }

    public void getCaseInInfo(String str, String str2, String str3) {
        CaseInq caseInq = new CaseInq();
        caseInq.setWithdrawAmount(MoneyUtils.getRealMoney(str));
        caseInq.setWithdrawFullname(str2);
        caseInq.setWithdrawAccount(str3);
        caseInq.setWithdrawWay("alipay");
        ((Model) this.mModel).getCaseInInfo(caseInq).compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new BindAlipayNewPresenter$3(this, this.mApplication));
    }

    public void showSuccessDialog() {
        Dialog jumpDialog = new JumpDialog(((View) this.mRootView).getHActivity());
        jumpDialog.setTtitle("温馨提示");
        jumpDialog.setGravLeft(true);
        jumpDialog.setContent(((View) this.mRootView).getHActivity().getResources().getString(R.string.withdraw_success_tips));
        jumpDialog.setOneBtnText("确定");
        jumpDialog.setStatus(1);
        jumpDialog.show();
    }

    @Subscriber(tag = "balance")
    public void refreshBalance(LiveConfigIncomep liveConfigIncomep) {
        this.liveIncomeResponse = liveConfigIncomep;
        ((View) this.mRootView).setBindInfo(liveConfigIncomep);
    }
}
