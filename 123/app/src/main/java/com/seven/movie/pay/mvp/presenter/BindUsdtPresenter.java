package com.seven.movie.pay.mvp.presenter;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import com.common.use.util.StringUtils;
import com.jess.arms.di.scope.FragmentScope;
import com.jess.arms.integration.AppManager;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonres.utils.TimesUtils;
import com.seven.movie.commonres.widget.dialog.JumpDialog;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.pay.bean.rep.BindBankAlipayInfop;
import com.seven.movie.commonservice.pay.bean.rep.CaseInp;
import com.seven.movie.commonservice.pay.bean.req.CaseInq;
import com.seven.movie.commonservice.pay.service.PayModelService;
import com.seven.movie.commonservice.utils.MoneyUtils;
import com.seven.movie.pay.R;
import com.seven.movie.pay.mvp.contract.BindUsdtContract;
import com.seven.movie.pay.mvp.model.entity.rep.LiveConfigIncomep;
import com.seven.movie.pay.mvp.model.entity.rep.UsdtConfigp;
import java.util.Arrays;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@FragmentScope
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u0010\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0006\u0010\u0016\u001a\u00020\u0010J\u0010\u0010\u0017\u001a\u00020\u00122\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019J\u0012\u0010\u001a\u001a\u00020\u00102\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\u0010\u0010\u001d\u001a\u00020\u00102\b\u0010\u001e\u001a\u0004\u0018\u00010\u0012J\u0006\u0010\u001f\u001a\u00020\u0010R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\f¨\u0006 "}, d2 = {"Lcom/seven/movie/pay/mvp/presenter/BindUsdtPresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/pay/mvp/contract/BindUsdtContract$Model;", "Lcom/seven/movie/pay/mvp/contract/BindUsdtContract$View;", "model", "rootView", "(Lcom/seven/movie/pay/mvp/contract/BindUsdtContract$Model;Lcom/seven/movie/pay/mvp/contract/BindUsdtContract$View;)V", "mLiveConfigIncomep", "Lcom/seven/movie/pay/mvp/model/entity/rep/LiveConfigIncomep;", "mPayModelService", "Lcom/seven/movie/commonservice/pay/service/PayModelService;", "getMPayModelService", "()Lcom/seven/movie/commonservice/pay/service/PayModelService;", "mPayModelService$delegate", "Lkotlin/Lazy;", "bindErc20", "", "text", "", "getAgentCaseInInfo", "money", "", "getBindCard", "getPayFree", "mUsdtConfigp", "Lcom/seven/movie/pay/mvp/model/entity/rep/UsdtConfigp;", "init", "dataBundle", "Landroid/os/Bundle;", "payment", "moneyStr", "showCaseInSuccessDialog", "module_pay_hlwRelease"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes2.dex */
public final class BindUsdtPresenter extends HLWBasePresenter<BindUsdtContract.Model, BindUsdtContract.View> {
    private LiveConfigIncomep mLiveConfigIncomep;
    private final Lazy mPayModelService$delegate;

    private final PayModelService getMPayModelService() {
        return (PayModelService) this.mPayModelService$delegate.getValue();
    }

    public static final /* synthetic */ BindUsdtContract.View access$getMRootView$p(BindUsdtPresenter bindUsdtPresenter) {
        return (BindUsdtContract.View) bindUsdtPresenter.mRootView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public BindUsdtPresenter(@NotNull BindUsdtContract.Model model, @NotNull BindUsdtContract.View rootView) {
        super(model, rootView);
        Lazy lazy;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        lazy = LazyKt__LazyJVMKt.lazy(BindUsdtPresenter$mPayModelService$2.INSTANCE);
        this.mPayModelService$delegate = lazy;
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(@Nullable Bundle bundle) {
        super.init(bundle);
        this.mLiveConfigIncomep = bundle != null ? (LiveConfigIncomep) bundle.getParcelable("balance") : null;
        getBindCard();
    }

    public final void getBindCard() {
        getMPayModelService().getBindCard(composeHasLoading(this.mRootView), new NetModelCallback<BindBankAlipayInfop>() { // from class: com.seven.movie.pay.mvp.presenter.BindUsdtPresenter$getBindCard$1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            public void onSuccess(@Nullable BindBankAlipayInfop bindBankAlipayInfop) {
                LiveConfigIncomep liveConfigIncomep;
                UsdtConfigp usdt;
                LiveConfigIncomep liveConfigIncomep2;
                LiveConfigIncomep liveConfigIncomep3;
                String str = null;
                SessionManager.getDefault().putCommonCache(ApiConstant.USDT_CREATE_HELP, StringUtils.emptyString(bindBankAlipayInfop != null ? bindBankAlipayInfop.getUsdtHelp() : null));
                if (!TextUtils.isEmpty(bindBankAlipayInfop != null ? bindBankAlipayInfop.getErc20() : null)) {
                    BindUsdtContract.View access$getMRootView$p = BindUsdtPresenter.access$getMRootView$p(BindUsdtPresenter.this);
                    if (bindBankAlipayInfop != null) {
                        str = bindBankAlipayInfop.getErc20();
                    }
                    access$getMRootView$p.showBindErc(str);
                    liveConfigIncomep2 = BindUsdtPresenter.this.mLiveConfigIncomep;
                    if (liveConfigIncomep2 != null) {
                        BindUsdtContract.View access$getMRootView$p2 = BindUsdtPresenter.access$getMRootView$p(BindUsdtPresenter.this);
                        UsdtConfigp usdt2 = liveConfigIncomep2.getUsdt();
                        access$getMRootView$p2.setBindPayFree(usdt2 != null ? usdt2.getPerTaxRate() : 0);
                        BindUsdtContract.View access$getMRootView$p3 = BindUsdtPresenter.access$getMRootView$p(BindUsdtPresenter.this);
                        liveConfigIncomep3 = BindUsdtPresenter.this.mLiveConfigIncomep;
                        access$getMRootView$p3.setLiveConfig(liveConfigIncomep3);
                        return;
                    }
                    return;
                }
                BindUsdtPresenter.access$getMRootView$p(BindUsdtPresenter.this).showUnBindErc();
                BindUsdtPresenter.access$getMRootView$p(BindUsdtPresenter.this).initWalletTips();
                liveConfigIncomep = BindUsdtPresenter.this.mLiveConfigIncomep;
                if (liveConfigIncomep != null && (usdt = liveConfigIncomep.getUsdt()) != null) {
                    BindUsdtPresenter.access$getMRootView$p(BindUsdtPresenter.this).setPayFree(BindUsdtPresenter.this.getPayFree(usdt));
                    BindUsdtPresenter.access$getMRootView$p(BindUsdtPresenter.this).setUnBindTips(usdt.getRealPayTime());
                }
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(@Nullable String str) {
                BindUsdtPresenter.access$getMRootView$p(BindUsdtPresenter.this).showErrorView();
            }
        });
    }

    @NotNull
    public final String getPayFree(@Nullable UsdtConfigp usdtConfigp) {
        if (usdtConfigp == null || usdtConfigp.getPerTaxRate() == 0) {
            return "USDT提现不需要手续费";
        }
        return "手续费" + usdtConfigp.getPerTaxRate() + '%';
    }

    public final void bindErc20(@NotNull final String text) {
        boolean startsWith$default;
        Intrinsics.checkNotNullParameter(text, "text");
        startsWith$default = StringsKt__StringsJVMKt.startsWith$default(text, ExifInterface.GPS_DIRECTION_TRUE, false, 2, null);
        if (!startsWith$default) {
            ((BindUsdtContract.View) this.mRootView).showMessage("请输入正确TRC20钱包地址(T开头)");
        } else {
            getMPayModelService().bindErc20(composeHasLoading(this.mRootView), new NetModelCallback<Boolean>() { // from class: com.seven.movie.pay.mvp.presenter.BindUsdtPresenter$bindErc20$1
                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onError(Throwable th) {
                    NetModelCallback.CC.$default$onError(this, th);
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public void onFail(@Nullable String str) {
                }

                public void onSuccess(@Nullable Boolean bool) {
                    LiveConfigIncomep liveConfigIncomep;
                    BindUsdtPresenter.access$getMRootView$p(BindUsdtPresenter.this).showMessage("绑定USDT钱包成功");
                    BindUsdtPresenter.access$getMRootView$p(BindUsdtPresenter.this).showBindErc(text);
                    liveConfigIncomep = BindUsdtPresenter.this.mLiveConfigIncomep;
                    if (liveConfigIncomep != null) {
                        BindUsdtContract.View access$getMRootView$p = BindUsdtPresenter.access$getMRootView$p(BindUsdtPresenter.this);
                        UsdtConfigp usdt = liveConfigIncomep.getUsdt();
                        access$getMRootView$p.setBindPayFree(usdt != null ? usdt.getPerTaxRate() : 0);
                        BindUsdtPresenter.access$getMRootView$p(BindUsdtPresenter.this).setLiveConfig(liveConfigIncomep);
                    }
                }
            }, text);
        }
    }

    public final void payment(@Nullable String str) {
        UsdtConfigp usdt;
        UsdtConfigp usdt2;
        int realMoney = MoneyUtils.getRealMoney(str);
        LiveConfigIncomep liveConfigIncomep = this.mLiveConfigIncomep;
        int i = 0;
        if (realMoney % ((liveConfigIncomep == null || (usdt2 = liveConfigIncomep.getUsdt()) == null) ? 0 : usdt2.getRealCardinalNumber()) == 0) {
            getAgentCaseInInfo(realMoney);
            return;
        }
        BindUsdtContract.View view = (BindUsdtContract.View) this.mRootView;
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
        caseInq.setWithdrawWay(ApiConstant.PAY.USDT);
        caseInq.setWithdrawAmount(i);
        getMPayModelService().getAgentCaseInInfo(composeHasLoading(this.mRootView), new NetModelCallback<CaseInp>() { // from class: com.seven.movie.pay.mvp.presenter.BindUsdtPresenter$getAgentCaseInInfo$1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(@Nullable String str) {
            }

            public void onSuccess(@Nullable CaseInp caseInp) {
                BindUsdtPresenter.this.showCaseInSuccessDialog();
                BindUsdtPresenter.access$getMRootView$p(BindUsdtPresenter.this).setCaseInSuccess();
            }
        }, caseInq);
    }

    public final void showCaseInSuccessDialog() {
        UsdtConfigp usdt;
        AppManager appManager = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
        Activity topActivity = appManager.getTopActivity();
        Intrinsics.checkNotNull(topActivity);
        JumpDialog jumpDialog = new JumpDialog(topActivity);
        jumpDialog.setTtitle("查看原因");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        V mRootView = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
        Activity hActivity = ((BindUsdtContract.View) mRootView).getHActivity();
        Intrinsics.checkNotNullExpressionValue(hActivity, "mRootView.hActivity");
        String string = hActivity.getResources().getString(R.string.withdraw_usdt_success_info);
        Intrinsics.checkNotNullExpressionValue(string, "mRootView.hActivity.reso…thdraw_usdt_success_info)");
        Object[] objArr = new Object[1];
        LiveConfigIncomep liveConfigIncomep = this.mLiveConfigIncomep;
        objArr[0] = TimesUtils.getYMDTime((liveConfigIncomep == null || (usdt = liveConfigIncomep.getUsdt()) == null) ? 0L : usdt.getRealPayTime());
        String format = String.format(string, Arrays.copyOf(objArr, objArr.length));
        Intrinsics.checkNotNullExpressionValue(format, "java.lang.String.format(format, *args)");
        jumpDialog.setContent(format);
        jumpDialog.setOneBtnText("确定");
        jumpDialog.show();
        jumpDialog.setStatus(1);
    }
}
