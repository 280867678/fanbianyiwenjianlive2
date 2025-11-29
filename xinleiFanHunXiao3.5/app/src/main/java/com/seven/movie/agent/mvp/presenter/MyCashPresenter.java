package com.seven.movie.agent.mvp.presenter;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import com.common.use.util.StringUtils;
import com.common.use.util.ToastUtils;
import com.jess.arms.mvp.BasePresenter;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.agent.C3715R;
import com.seven.movie.agent.mvp.contract.MyCashContract;
import com.seven.movie.agent.mvp.model.rep.AccountExistp;
import com.seven.movie.agent.mvp.model.req.CountryInfoq;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commondata.entity.rep.PromotionOTCTp;
import com.seven.movie.commonres.utils.CommonUtils;
import com.seven.movie.commonres.utils.TimesUtils;
import com.seven.movie.commonres.utils.data.MoneyDataHelper;
import com.seven.movie.commonres.widget.dialog.JumpDialog;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.entity.SessionSysConfig;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.user.service.UserModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.commonservice.utils.MoneyUtils;
import com.seven.movie.commonservice.wallet.bean.Blockp;
import com.seven.movie.commonservice.wallet.bean.CashConfigp;
import com.seven.movie.commonservice.wallet.service.WalletModelService;
import javax.inject.Inject;
import org.apache.commons.cli.HelpFormatter;
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;

@ActivityScope
/* loaded from: classes.dex */
public class MyCashPresenter extends HLWBasePresenter<MyCashContract.Model, MyCashContract.View> {
    public static final int REQUEST_CODE = 1;
    private double balance;
    public CashConfigp cashConfigp;
    UserModelService mUserModelService;
    WalletModelService mWalletModelService;

    @Inject
    public MyCashPresenter(MyCashContract.Model model, MyCashContract.View view) {
        super(model, view);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Intent intent) {
        super.init(intent);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Bundle bundle) {
        super.init(bundle);
        this.mUserModelService = (UserModelService) ARouterUtils.convertServiceForUri(RouterHub.USER_MODEL_SERVICE);
        this.mWalletModelService = (WalletModelService) ARouterUtils.convertServiceForUri(RouterHub.AgentComponent.AGRENT_MODEL_SERVICE);
        this.cashConfigp = (CashConfigp) bundle.getParcelable(ApiConstant.DATA);
        this.balance = bundle.getDouble("balance");
        ((MyCashContract.View) this.mRootView).setBalance(MoneyUtils.getRealMoneyCent(this.balance));
        isPromotionSwitch();
    }

    public void isPromotionSwitch() {
        ((MyCashContract.View) this.mRootView).setValue(this.cashConfigp);
        queryBlockUrl();
    }

    public void queryBlockUrl() {
        ((MyCashContract.View) this.mRootView).showLoadingView();
        this.mWalletModelService.queryBlockUrl(composeNoLoading(), new NetModelCallback<Blockp>() { // from class: com.seven.movie.agent.mvp.presenter.MyCashPresenter.1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(Blockp blockp) {
                ((MyCashContract.View) ((BasePresenter) MyCashPresenter.this).mRootView).refreshSysConfig();
                ((MyCashContract.View) ((BasePresenter) MyCashPresenter.this).mRootView).hiddenLoading();
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
                ((MyCashContract.View) ((BasePresenter) MyCashPresenter.this).mRootView).hiddenLoading();
            }
        });
    }

    public void withdraw(int i, String str, String str2, String str3) {
        ((MyCashContract.Model) this.mModel).withdraw(i, str, str2, str3).compose(composeHasLoading((Context) this.mApplication, this.mRootView, true)).subscribe(new ResultHandleSubscriber<String>(this.mApplication) { // from class: com.seven.movie.agent.mvp.presenter.MyCashPresenter.2
            public void onSuccessHandler(String str4) {
                if ("successful".equals(str4)) {
                    EventBus.getDefault().post(true, EventBusHub.MY_BALANCE);
                    MyCashPresenter.this.showSuccessDialog();
                } else if ("risk".equals(str4)) {
                    EventBus.getDefault().post(true, EventBusHub.MY_BALANCE);
                    ToastUtils.showShort("订单正在处理中，可至提现记录随时查看进度");
                } else {
                    ToastUtils.showShort("提现失败");
                }
            }
        });
    }

    public void getPromotionOTCToken() {
        ((MyCashContract.Model) this.mModel).getPromotionOTCToken().compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber<PromotionOTCTp>(this.mApplication) { // from class: com.seven.movie.agent.mvp.presenter.MyCashPresenter.3
            public void onSuccessHandler(PromotionOTCTp promotionOTCTp) throws Exception {
                SessionSysConfig sessionSysConfig = SessionManager.getDefault().getSessionSysConfig();
                sessionSysConfig.setOTCTAppId(StringUtils.emptyString(promotionOTCTp.getAppId()));
                sessionSysConfig.setOTCTtoken(StringUtils.emptyString(promotionOTCTp.getToken()));
                SessionManager.getDefault().setSessionSysConfig(sessionSysConfig);
                ((MyCashContract.View) ((BasePresenter) MyCashPresenter.this).mRootView).startOTCActivity();
            }
        });
    }

    public void getAccount(String str, String str2) {
        CountryInfoq countryInfoq = new CountryInfoq();
        countryInfoq.setCountryCode(str2);
        countryInfoq.setPhone(str);
        ((MyCashContract.Model) this.mModel).getAccount(countryInfoq).compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber<AccountExistp>(this.mApplication) { // from class: com.seven.movie.agent.mvp.presenter.MyCashPresenter.4
            public void onSuccessHandler(AccountExistp accountExistp) throws Exception {
                if (accountExistp.getAccountExist() == 1) {
                    ((MyCashContract.View) ((BasePresenter) MyCashPresenter.this).mRootView).setAccountSuccess();
                } else {
                    ((MyCashContract.View) ((BasePresenter) MyCashPresenter.this).mRootView).showMessage("STOwhite账号不存在");
                }
            }
        });
    }

    public void setOnClickOutAllEvent() {
        CashConfigp cashConfigp = this.cashConfigp;
        if (cashConfigp == null) {
            ((MyCashContract.View) this.mRootView).showMessage("提现配置缺失，请稍后再试");
            return;
        }
        ((MyCashContract.View) this.mRootView).setInputAmount(((((int) this.balance) / 100) / cashConfigp.getBaseTimesMoney()) * this.cashConfigp.getBaseTimesMoney());
    }

    public void setOnClickWithDrawEvent() {
        if (!SessionManager.getDefault().getSessionUser().isWithdrawPwd()) {
            StartActivityUtils.paymentPassword();
            return;
        }
        Integer[] otc = SessionManager.getDefault().getSessionUser().getOtc();
        if (otc.length < 2 || TimesUtils.isTimeWithIn(otc[0].intValue(), otc[1].intValue())) {
            CashConfigp cashConfigp = this.cashConfigp;
            if (cashConfigp == null) {
                ((MyCashContract.View) this.mRootView).showMessage("提现配置缺失，请稍后再试");
            } else if (!cashConfigp.isSwitch()) {
                ((MyCashContract.View) this.mRootView).showMessage("提现功能维护中");
            } else if (StringUtils.isEmpty(((MyCashContract.View) this.mRootView).getPotato())) {
                ((MyCashContract.View) this.mRootView).showMessage("请输入提现账号");
            } else if (StringUtils.emptyString(((MyCashContract.View) this.mRootView).getCountryCode()).equals("86") && ((MyCashContract.View) this.mRootView).getPotato().length() != 11) {
                ((MyCashContract.View) this.mRootView).showMessage("账号格式不正确");
            } else if (StringUtils.isEmpty(((MyCashContract.View) this.mRootView).getAmount())) {
                ((MyCashContract.View) this.mRootView).showMessage("请输入提现金额");
            } else if (this.balance == 0.0d) {
                ((MyCashContract.View) this.mRootView).showMessage("无可提现金额");
            } else {
                double parseDouble = Double.parseDouble(((MyCashContract.View) this.mRootView).getAmount());
                if (parseDouble > MoneyDataHelper.getBalance()) {
                    ((MyCashContract.View) this.mRootView).showMessage("可提现金额不足，无法提现");
                } else if (parseDouble < this.cashConfigp.getMinExchangeMoney() || parseDouble > this.cashConfigp.getMaxExchangeMoney()) {
                    ((MyCashContract.View) this.mRootView).showMessage("单笔提现金额需在" + this.cashConfigp.getMinExchangeMoney() + HelpFormatter.DEFAULT_OPT_PREFIX + this.cashConfigp.getMaxExchangeMoney() + "之间");
                } else {
                    double baseTimesMoney = this.cashConfigp.getBaseTimesMoney();
                    Double.isNaN(baseTimesMoney);
                    if (parseDouble % baseTimesMoney != 0.0d) {
                        ((MyCashContract.View) this.mRootView).showMessage("提现金额必须为" + this.cashConfigp.getBaseTimesMoney() + "的整数倍");
                        return;
                    }
                    ((MyCashContract.View) this.mRootView).setAccountSuccess();
                }
            }
        } else {
            ToastUtils.showShort("目前仅支持北京时间" + otc[0] + HelpFormatter.DEFAULT_OPT_PREFIX + otc[1] + "点提现");
        }
    }

    public void setOnClickinputFinishEvent(String str) {
        if (StringUtils.isEmpty(str) || str.length() < 6) {
            ((MyCashContract.View) this.mRootView).showMessage("密码输入失败, 请重试");
            ((MyCashContract.View) this.mRootView).disimissDialog();
            return;
        }
        withdraw(Integer.parseInt(((MyCashContract.View) this.mRootView).getAmount()), str, ((MyCashContract.View) this.mRootView).getPotato(), ((MyCashContract.View) this.mRootView).getCountryCode());
        ((MyCashContract.View) this.mRootView).disimissDialog();
    }

    public void inputPotato(Editable editable) {
        if (TextUtils.isEmpty(editable.toString())) {
            ((MyCashContract.View) this.mRootView).hidePotatoClear();
        } else {
            ((MyCashContract.View) this.mRootView).showPotatoClear();
        }
    }

    public void inputAmount(Editable editable) {
        if (TextUtils.isEmpty(editable.toString())) {
            ((MyCashContract.View) this.mRootView).hideInputAmount();
        } else {
            ((MyCashContract.View) this.mRootView).showInputAmount(editable);
        }
    }

    public void setAddress() {
        SessionManager.getDefault().setAddressList(this.cashConfigp.getCoinTypeEnum(), "");
    }

    public void closeActivity() {
        EventBus.getDefault().post(true, "close_activity");
        ((MyCashContract.View) this.mRootView).killMyself();
    }

    @Subscriber(tag = EventBusHub.COUNTRY_NUM)
    public void getCountryNum(String str) {
        String[] split = str.split(CommonUtils.COMMA_STR);
        ((MyCashContract.View) this.mRootView).setCountry(split[1].toLowerCase());
        ((MyCashContract.View) this.mRootView).setCountryCode(split[0]);
    }

    @Subscriber(tag = EventBusHub.CASH)
    public void refreshBalance(Long l) {
        this.balance = l.longValue();
        ((MyCashContract.View) this.mRootView).setBalance(MoneyUtils.getRealMoneyCent(l.longValue()));
    }

    public void showSuccessDialog() {
        JumpDialog jumpDialog = new JumpDialog(((MyCashContract.View) this.mRootView).getHActivity());
        jumpDialog.setTtitle("温馨提示");
        jumpDialog.setGravLeft(true);
        jumpDialog.setContent(((MyCashContract.View) this.mRootView).getHActivity().getResources().getString(C3715R.string.withdraw_success_tips));
        jumpDialog.setOneBtnText("确定");
        jumpDialog.setStatus(1);
        jumpDialog.show();
    }
}
