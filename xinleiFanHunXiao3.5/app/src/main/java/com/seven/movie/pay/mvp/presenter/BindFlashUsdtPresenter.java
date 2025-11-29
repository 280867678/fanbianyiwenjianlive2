package com.seven.movie.pay.mvp.presenter;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import com.alipay.sdk.widget.C1065j;
import com.common.use.util.StringUtils;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonres.widget.dialog.JumpDialog;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.pay.bean.rep.BindBankAlipayInfop;
import com.seven.movie.commonservice.pay.bean.rep.CaseInp;
import com.seven.movie.commonservice.pay.bean.req.CaseInq;
import com.seven.movie.commonservice.pay.listener.PayPwListener;
import com.seven.movie.commonservice.pay.service.PayModelService;
import com.seven.movie.commonservice.pay.service.PayPwService;
import com.seven.movie.commonservice.utils.MoneyUtils;
import com.seven.movie.pay.C5080R;
import com.seven.movie.pay.mvp.contract.BindFlashUsdtContract;
import com.seven.movie.pay.mvp.model.entity.rep.LiveConfigIncomep;
import com.seven.movie.pay.mvp.model.entity.rep.UsdtConfigp;
import com.seven.movie.pay.mvp.model.entity.rep.UsdtNewConfigp;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;

@FragmentScope
@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017J\u0010\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0006\u0010\u001b\u001a\u00020\u0015J\u0012\u0010\u001c\u001a\u00020\u00152\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\u0010\u0010\u001f\u001a\u00020\u00152\b\u0010 \u001a\u0004\u0018\u00010\u0017J\u0010\u0010!\u001a\u00020\u00152\b\u0010 \u001a\u0004\u0018\u00010\u0017J\u0010\u0010\"\u001a\u00020\u00152\u0006\u0010#\u001a\u00020$H\u0007J\u0006\u0010%\u001a\u00020\u0015R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0011\u0010\u0012¨\u0006&"}, m104d2 = {"Lcom/seven/movie/pay/mvp/presenter/BindFlashUsdtPresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/pay/mvp/contract/BindFlashUsdtContract$Model;", "Lcom/seven/movie/pay/mvp/contract/BindFlashUsdtContract$View;", "model", "rootView", "(Lcom/seven/movie/pay/mvp/contract/BindFlashUsdtContract$Model;Lcom/seven/movie/pay/mvp/contract/BindFlashUsdtContract$View;)V", "mLiveConfigIncomep", "Lcom/seven/movie/pay/mvp/model/entity/rep/LiveConfigIncomep;", "mPayModelService", "Lcom/seven/movie/commonservice/pay/service/PayModelService;", "getMPayModelService", "()Lcom/seven/movie/commonservice/pay/service/PayModelService;", "mPayModelService$delegate", "Lkotlin/Lazy;", "payPwService", "Lcom/seven/movie/commonservice/pay/service/PayPwService;", "getPayPwService", "()Lcom/seven/movie/commonservice/pay/service/PayPwService;", "payPwService$delegate", "bindErc20", "", "text", "", "getAgentCaseInInfo", "money", "", "getBindCard", "init", "dataBundle", "Landroid/os/Bundle;", "pay", "moneyStr", "payment", "refreshBindErc", C1065j.f703l, "", "showSuccessDialog", "module_pay_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* loaded from: classes.dex */
public final class BindFlashUsdtPresenter extends HLWBasePresenter<BindFlashUsdtContract.Model, BindFlashUsdtContract.View> {
    private LiveConfigIncomep mLiveConfigIncomep;
    private final Lazy mPayModelService$delegate;
    private final Lazy payPwService$delegate;

    private final PayModelService getMPayModelService() {
        return (PayModelService) this.mPayModelService$delegate.getValue();
    }

    private final PayPwService getPayPwService() {
        return (PayPwService) this.payPwService$delegate.getValue();
    }

    public static final /* synthetic */ BindFlashUsdtContract.View access$getMRootView$p(BindFlashUsdtPresenter bindFlashUsdtPresenter) {
        return (BindFlashUsdtContract.View) bindFlashUsdtPresenter.mRootView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public BindFlashUsdtPresenter(@NotNull BindFlashUsdtContract.Model model, @NotNull BindFlashUsdtContract.View rootView) {
        super(model, rootView);
        Lazy lazy;
        Lazy lazy2;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        lazy = LazyKt__LazyJVMKt.lazy(BindFlashUsdtPresenter$mPayModelService$2.INSTANCE);
        this.mPayModelService$delegate = lazy;
        lazy2 = LazyKt__LazyJVMKt.lazy(BindFlashUsdtPresenter$payPwService$2.INSTANCE);
        this.payPwService$delegate = lazy2;
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(@Nullable Bundle bundle) {
        super.init(bundle);
        this.mLiveConfigIncomep = bundle != null ? (LiveConfigIncomep) bundle.getParcelable("balance") : null;
        getBindCard();
    }

    public final void getBindCard() {
        getMPayModelService().getBindCard(composeHasLoading(this.mRootView), new NetModelCallback<BindBankAlipayInfop>() { // from class: com.seven.movie.pay.mvp.presenter.BindFlashUsdtPresenter$getBindCard$1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(@Nullable BindBankAlipayInfop bindBankAlipayInfop) {
                LiveConfigIncomep liveConfigIncomep;
                LiveConfigIncomep liveConfigIncomep2;
                String str = null;
                SessionManager.getDefault().putCommonCache(ApiConstant.USDT_CREATE_HELP, StringUtils.emptyString(bindBankAlipayInfop != null ? bindBankAlipayInfop.getUsdtHelp() : null));
                if (!TextUtils.isEmpty(bindBankAlipayInfop != null ? bindBankAlipayInfop.getErc20() : null)) {
                    BindFlashUsdtPresenter.access$getMRootView$p(BindFlashUsdtPresenter.this).showBindErc(bindBankAlipayInfop != null ? bindBankAlipayInfop.getErc20() : null);
                } else {
                    BindFlashUsdtPresenter.access$getMRootView$p(BindFlashUsdtPresenter.this).showUnBindErc();
                    BindFlashUsdtPresenter.access$getMRootView$p(BindFlashUsdtPresenter.this).initWalletTips();
                }
                float f = 0.0f;
                if (bindBankAlipayInfop == null || bindBankAlipayInfop.getUsdtRate() != 0.0f) {
                    BindFlashUsdtContract.View access$getMRootView$p = BindFlashUsdtPresenter.access$getMRootView$p(BindFlashUsdtPresenter.this);
                    if (bindBankAlipayInfop != null) {
                        f = bindBankAlipayInfop.getUsdtRate();
                    }
                    access$getMRootView$p.setUsdtRate(f);
                } else {
                    BindFlashUsdtPresenter.access$getMRootView$p(BindFlashUsdtPresenter.this).setUsdtRate(0.0f);
                }
                liveConfigIncomep = BindFlashUsdtPresenter.this.mLiveConfigIncomep;
                if (liveConfigIncomep != null) {
                    BindFlashUsdtContract.View access$getMRootView$p2 = BindFlashUsdtPresenter.access$getMRootView$p(BindFlashUsdtPresenter.this);
                    liveConfigIncomep2 = BindFlashUsdtPresenter.this.mLiveConfigIncomep;
                    if (bindBankAlipayInfop != null) {
                        str = bindBankAlipayInfop.getErc20();
                    }
                    access$getMRootView$p2.setLiveConfig(liveConfigIncomep2, !TextUtils.isEmpty(str));
                }
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(@Nullable String str) {
                BindFlashUsdtPresenter.access$getMRootView$p(BindFlashUsdtPresenter.this).showErrorView();
            }
        });
    }

    public final void bindErc20(@NotNull final String text) {
        boolean startsWith$default;
        Intrinsics.checkNotNullParameter(text, "text");
        startsWith$default = StringsKt__StringsJVMKt.startsWith$default(text, ExifInterface.GPS_DIRECTION_TRUE, false, 2, null);
        if (!startsWith$default) {
            ((BindFlashUsdtContract.View) this.mRootView).showMessage("请输入正确TRC20钱包地址(T开头)");
        } else {
            getMPayModelService().bindErc20(composeHasLoading(this.mRootView), new NetModelCallback<Boolean>() { // from class: com.seven.movie.pay.mvp.presenter.BindFlashUsdtPresenter$bindErc20$1
                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onError(Throwable th) {
                    NetModelCallback.CC.$default$onError(this, th);
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public void onFail(@Nullable String str) {
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onFail(String str, String str2) {
                    NetModelCallback.CC.$default$onFail(this, str, str2);
                }

                public void onSuccess(@Nullable Boolean bool) {
                    BindFlashUsdtPresenter.access$getMRootView$p(BindFlashUsdtPresenter.this).showMessage("绑定USDT钱包成功");
                    BindFlashUsdtPresenter.access$getMRootView$p(BindFlashUsdtPresenter.this).showBindErc(text);
                    BindFlashUsdtPresenter.this.getBindCard();
                    EventBus.getDefault().post(true, EventBusHub.REFRESH_BINDERC);
                }
            }, text);
        }
    }

    public final void pay(@Nullable final String str) {
        getPayPwService().onPwOnClick(new PayPwListener() { // from class: com.seven.movie.pay.mvp.presenter.BindFlashUsdtPresenter$pay$1
            @Override // com.seven.movie.commonservice.pay.listener.PayPwListener
            public void pay() {
                BindFlashUsdtPresenter.this.payment(str);
            }
        });
    }

    public final void payment(@Nullable String str) {
        UsdtConfigp usdt;
        UsdtNewConfigp usdtFlash;
        int realMoney = MoneyUtils.getRealMoney(str);
        LiveConfigIncomep liveConfigIncomep = this.mLiveConfigIncomep;
        int i = 0;
        if (realMoney % ((liveConfigIncomep == null || (usdtFlash = liveConfigIncomep.getUsdtFlash()) == null) ? 0 : usdtFlash.getRealCardinalNumber()) == 0) {
            getAgentCaseInInfo(realMoney);
            return;
        }
        BindFlashUsdtContract.View view = (BindFlashUsdtContract.View) this.mRootView;
        StringBuilder sb = new StringBuilder();
        sb.append("提现金额必须为");
        LiveConfigIncomep liveConfigIncomep2 = this.mLiveConfigIncomep;
        if (!(liveConfigIncomep2 == null || (usdt = liveConfigIncomep2.getUsdt()) == null)) {
            i = usdt.getRealCardinalNumber();
        }
        sb.append(i);
        sb.append("的倍数");
        view.showMessage(sb.toString());
    }

    private final void getAgentCaseInInfo(int i) {
        CaseInq caseInq = new CaseInq();
        caseInq.setWithdrawWay(ApiConstant.PAY.USDT_FLASH);
        caseInq.setWithdrawAmount(i);
        getMPayModelService().getAgentCaseInInfo(composeHasLoading(this.mRootView), new NetModelCallback<CaseInp>() { // from class: com.seven.movie.pay.mvp.presenter.BindFlashUsdtPresenter$getAgentCaseInInfo$1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(@Nullable String str) {
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(@Nullable CaseInp caseInp) {
                BindFlashUsdtPresenter.this.showSuccessDialog();
                BindFlashUsdtPresenter.access$getMRootView$p(BindFlashUsdtPresenter.this).setCaseInSuccess();
            }
        }, caseInq);
    }

    public final void showSuccessDialog() {
        V mRootView = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
        JumpDialog jumpDialog = new JumpDialog(((BindFlashUsdtContract.View) mRootView).getHActivity());
        jumpDialog.setTtitle("温馨提示");
        jumpDialog.setGravLeft(true);
        V mRootView2 = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(mRootView2, "mRootView");
        Activity hActivity = ((BindFlashUsdtContract.View) mRootView2).getHActivity();
        Intrinsics.checkNotNullExpressionValue(hActivity, "mRootView.hActivity");
        jumpDialog.setContent(hActivity.getResources().getString(C5080R.string.withdraw_success_tips));
        jumpDialog.setOneBtnText("确定");
        jumpDialog.setStatus(1);
        jumpDialog.show();
    }

    @Subscriber(tag = EventBusHub.REFRESH_BINDERC)
    public final void refreshBindErc(boolean z) {
        if (!z) {
            getBindCard();
        }
    }
}
