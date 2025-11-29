package com.seven.movie.agent.mvp.presenter;

import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import com.common.use.util.StringUtils;
import com.common.use.util.ToastUtils;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.agent.R;
import com.seven.movie.agent.mvp.contract.MyCashContract$Model;
import com.seven.movie.agent.mvp.contract.MyCashContract$View;
import com.seven.movie.agent.mvp.model.req.CountryInfoq;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.utils.TimesUtils;
import com.seven.movie.commonres.utils.data.MoneyDataHelper;
import com.seven.movie.commonres.widget.dialog.JumpDialog;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.core.RouterHub.AgentComponent;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.user.service.UserModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.commonservice.utils.MoneyUtils;
import com.seven.movie.commonservice.wallet.bean.CashConfigp;
import com.seven.movie.commonservice.wallet.service.WalletModelService;
import javax.inject.Inject;
import org.apache.commons.cli.HelpFormatter;
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;

@ActivityScope
public class MyCashPresenter extends HLWBasePresenter<MyCashContract$Model, MyCashContract$View> {
    public static final int REQUEST_CODE = 1;
    private double balance;
    public CashConfigp cashConfigp;
    UserModelService mUserModelService;
    WalletModelService mWalletModelService;

    @Inject
    public MyCashPresenter(MyCashContract$Model myCashContract$Model, MyCashContract$View myCashContract$View) {
        super(myCashContract$Model, myCashContract$View);
    }

    public void init(Intent intent) {
        super.init(intent);
    }

    public void init(Bundle bundle) {
        super.init(bundle);
        this.mUserModelService = (UserModelService) ARouterUtils.convertServiceForUri(RouterHub.USER_MODEL_SERVICE);
        this.mWalletModelService = (WalletModelService) ARouterUtils.convertServiceForUri(AgentComponent.AGRENT_MODEL_SERVICE);
        this.cashConfigp = (CashConfigp) bundle.getParcelable(ApiConstant.DATA);
        this.balance = bundle.getDouble("balance");
        ((MyCashContract$View) this.mRootView).setBalance(MoneyUtils.getRealMoneyCent(this.balance));
        isPromotionSwitch();
    }

    public void isPromotionSwitch() {
        ((MyCashContract$View) this.mRootView).setValue(this.cashConfigp);
        queryBlockUrl();
    }

    public void queryBlockUrl() {
        ((MyCashContract$View) this.mRootView).showLoadingView();
        this.mWalletModelService.queryBlockUrl(composeNoLoading(), new MyCashPresenter$1(this));
    }

    public void withdraw(int i, String str, String str2, String str3) {
        ((MyCashContract$Model) this.mModel).withdraw(i, str, str2, str3).compose(composeHasLoading(this.mApplication, this.mRootView, true)).subscribe(new MyCashPresenter$2(this, this.mApplication));
    }

    public void getPromotionOTCToken() {
        ((MyCashContract$Model) this.mModel).getPromotionOTCToken().compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new MyCashPresenter$3(this, this.mApplication));
    }

    public void getAccount(String str, String str2) {
        CountryInfoq countryInfoq = new CountryInfoq();
        countryInfoq.setCountryCode(str2);
        countryInfoq.setPhone(str);
        ((MyCashContract$Model) this.mModel).getAccount(countryInfoq).compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new MyCashPresenter$4(this, this.mApplication));
    }

    public void setOnClickOutAllEvent() {
        CashConfigp cashConfigp = this.cashConfigp;
        if (cashConfigp == null) {
            ((MyCashContract$View) this.mRootView).showMessage("提现配置缺失，请稍后再试");
            return;
        }
        ((MyCashContract$View) this.mRootView).setInputAmount(((((int) this.balance) / 100) / cashConfigp.getBaseTimesMoney()) * this.cashConfigp.getBaseTimesMoney());
    }

    public void setOnClickWithDrawEvent() {
        if (SessionManager.getDefault().getSessionUser().isWithdrawPwd()) {
            Integer[] otc = SessionManager.getDefault().getSessionUser().getOtc();
            int length = otc.length;
            String str = HelpFormatter.DEFAULT_OPT_PREFIX;
            if (length < 2 || TimesUtils.isTimeWithIn(otc[0].intValue(), otc[1].intValue())) {
                CashConfigp cashConfigp = this.cashConfigp;
                if (cashConfigp == null) {
                    ((MyCashContract$View) this.mRootView).showMessage("提现配置缺失，请稍后再试");
                    return;
                } else if (!cashConfigp.isSwitch()) {
                    ((MyCashContract$View) this.mRootView).showMessage("提现功能维护中");
                    return;
                } else if (StringUtils.isEmpty(((MyCashContract$View) this.mRootView).getPotato())) {
                    ((MyCashContract$View) this.mRootView).showMessage("请输入提现账号");
                    return;
                } else if (StringUtils.emptyString(((MyCashContract$View) this.mRootView).getCountryCode()).equals("86") && ((MyCashContract$View) this.mRootView).getPotato().length() != 11) {
                    ((MyCashContract$View) this.mRootView).showMessage("账号格式不正确");
                    return;
                } else if (StringUtils.isEmpty(((MyCashContract$View) this.mRootView).getAmount())) {
                    ((MyCashContract$View) this.mRootView).showMessage("请输入提现金额");
                    return;
                } else if (this.balance == 0.0d) {
                    ((MyCashContract$View) this.mRootView).showMessage("无可提现金额");
                    return;
                } else {
                    double parseDouble = Double.parseDouble(((MyCashContract$View) this.mRootView).getAmount());
                    if (parseDouble > MoneyDataHelper.getBalance()) {
                        ((MyCashContract$View) this.mRootView).showMessage("可提现金额不足，无法提现");
                        return;
                    }
                    MyCashContract$View myCashContract$View;
                    StringBuilder stringBuilder;
                    if (parseDouble >= ((double) this.cashConfigp.getMinExchangeMoney())) {
                        if (parseDouble <= ((double) this.cashConfigp.getMaxExchangeMoney())) {
                            double baseTimesMoney = (double) this.cashConfigp.getBaseTimesMoney();
                            Double.isNaN(baseTimesMoney);
                            if (parseDouble % baseTimesMoney != 0.0d) {
                                myCashContract$View = (MyCashContract$View) this.mRootView;
                                stringBuilder = new StringBuilder();
                                stringBuilder.append("提现金额必须为");
                                stringBuilder.append(this.cashConfigp.getBaseTimesMoney());
                                stringBuilder.append("的整数倍");
                                myCashContract$View.showMessage(stringBuilder.toString());
                                return;
                            }
                            ((MyCashContract$View) this.mRootView).setAccountSuccess();
                            return;
                        }
                    }
                    myCashContract$View = (MyCashContract$View) this.mRootView;
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("单笔提现金额需在");
                    stringBuilder.append(this.cashConfigp.getMinExchangeMoney());
                    stringBuilder.append(str);
                    stringBuilder.append(this.cashConfigp.getMaxExchangeMoney());
                    stringBuilder.append("之间");
                    myCashContract$View.showMessage(stringBuilder.toString());
                    return;
                }
            }
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("目前仅支持北京时间");
            stringBuilder2.append(otc[0]);
            stringBuilder2.append(str);
            stringBuilder2.append(otc[1]);
            stringBuilder2.append("点提现");
            ToastUtils.showShort(stringBuilder2.toString());
            return;
        }
        StartActivityUtils.paymentPassword();
    }

    public void setOnClickinputFinishEvent(String str) {
        if (!StringUtils.isEmpty(str)) {
            if (str.length() >= 6) {
                withdraw(Integer.parseInt(((MyCashContract$View) this.mRootView).getAmount()), str, ((MyCashContract$View) this.mRootView).getPotato(), ((MyCashContract$View) this.mRootView).getCountryCode());
                ((MyCashContract$View) this.mRootView).disimissDialog();
                return;
            }
        }
        ((MyCashContract$View) this.mRootView).showMessage("密码输入失败, 请重试");
        ((MyCashContract$View) this.mRootView).disimissDialog();
    }

    public void inputPotato(Editable editable) {
        if (TextUtils.isEmpty(editable.toString()) != null) {
            ((MyCashContract$View) this.mRootView).hidePotatoClear();
        } else {
            ((MyCashContract$View) this.mRootView).showPotatoClear();
        }
    }

    public void inputAmount(Editable editable) {
        if (TextUtils.isEmpty(editable.toString())) {
            ((MyCashContract$View) this.mRootView).hideInputAmount();
        } else {
            ((MyCashContract$View) this.mRootView).showInputAmount(editable);
        }
    }

    public void setAddress() {
        SessionManager.getDefault().setAddressList(this.cashConfigp.getCoinTypeEnum(), "");
    }

    public void closeActivity() {
        EventBus.getDefault().post(Boolean.valueOf(true), "close_activity");
        ((MyCashContract$View) this.mRootView).killMyself();
    }

    @Subscriber(tag = "country_num")
    public void getCountryNum(String str) {
        str = str.split(",");
        ((MyCashContract$View) this.mRootView).setCountry(str[1].toLowerCase());
        ((MyCashContract$View) this.mRootView).setCountryCode(str[0]);
    }

    @Subscriber(tag = "cash")
    public void refreshBalance(Long l) {
        this.balance = (double) l.longValue();
        ((MyCashContract$View) this.mRootView).setBalance(MoneyUtils.getRealMoneyCent(l.longValue()));
    }

    public void showSuccessDialog() {
        Dialog jumpDialog = new JumpDialog(((MyCashContract$View) this.mRootView).getHActivity());
        jumpDialog.setTtitle("温馨提示");
        jumpDialog.setGravLeft(true);
        jumpDialog.setContent(((MyCashContract$View) this.mRootView).getHActivity().getResources().getString(R.string.withdraw_success_tips));
        jumpDialog.setOneBtnText("确定");
        jumpDialog.setStatus(1);
        jumpDialog.show();
    }
}
