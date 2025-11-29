package com.seven.movie.pay.mvp.presenter;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import androidx.exifinterface.media.ExifInterface;
import com.jess.arms.di.scope.FragmentScope;
import com.jess.arms.integration.AppManager;
import com.jess.arms.mvp.IView;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonres.utils.TimesUtils;
import com.seven.movie.commonres.widget.dialog.JumpDialog;
import com.seven.movie.commonservice.api.ApiConstant.PAY;
import com.seven.movie.commonservice.pay.bean.req.CaseInq;
import com.seven.movie.commonservice.pay.service.PayModelService;
import com.seven.movie.commonservice.utils.MoneyUtils;
import com.seven.movie.pay.R;
import com.seven.movie.pay.mvp.contract.BindUsdtContract.Model;
import com.seven.movie.pay.mvp.contract.BindUsdtContract.View;
import com.seven.movie.pay.mvp.model.entity.rep.LiveConfigIncomep;
import com.seven.movie.pay.mvp.model.entity.rep.UsdtConfigp;
import java.util.Arrays;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u0010\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0006\u0010\u0016\u001a\u00020\u0010J\u0010\u0010\u0017\u001a\u00020\u00122\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019J\u0012\u0010\u001a\u001a\u00020\u00102\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\u0010\u0010\u001d\u001a\u00020\u00102\b\u0010\u001e\u001a\u0004\u0018\u00010\u0012J\u0006\u0010\u001f\u001a\u00020\u0010R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\t\u001a\u00020\n8BX\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\f¨\u0006 "}, d2 = {"Lcom/seven/movie/pay/mvp/presenter/BindUsdtPresenter;", "Lcom/seven/movie/common/base/HLWBasePresenter;", "Lcom/seven/movie/pay/mvp/contract/BindUsdtContract$Model;", "Lcom/seven/movie/pay/mvp/contract/BindUsdtContract$View;", "model", "rootView", "(Lcom/seven/movie/pay/mvp/contract/BindUsdtContract$Model;Lcom/seven/movie/pay/mvp/contract/BindUsdtContract$View;)V", "mLiveConfigIncomep", "Lcom/seven/movie/pay/mvp/model/entity/rep/LiveConfigIncomep;", "mPayModelService", "Lcom/seven/movie/commonservice/pay/service/PayModelService;", "getMPayModelService", "()Lcom/seven/movie/commonservice/pay/service/PayModelService;", "mPayModelService$delegate", "Lkotlin/Lazy;", "bindErc20", "", "text", "", "getAgentCaseInInfo", "money", "", "getBindCard", "getPayFree", "mUsdtConfigp", "Lcom/seven/movie/pay/mvp/model/entity/rep/UsdtConfigp;", "init", "dataBundle", "Landroid/os/Bundle;", "payment", "moneyStr", "showCaseInSuccessDialog", "module_pay_hlwRelease"}, k = 1, mv = {1, 4, 0})
@FragmentScope
public final class BindUsdtPresenter extends HLWBasePresenter<Model, View> {
    private LiveConfigIncomep mLiveConfigIncomep;
    private final Lazy mPayModelService$delegate = LazyKt.lazy(BindUsdtPresenter$mPayModelService$2.INSTANCE);

    private final PayModelService getMPayModelService() {
        return (PayModelService) this.mPayModelService$delegate.getValue();
    }

    @Inject
    public BindUsdtPresenter(@NotNull Model model, @NotNull View view) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(view, "rootView");
        super(model, view);
    }

    public void init(@Nullable Bundle bundle) {
        super.init(bundle);
        this.mLiveConfigIncomep = bundle != null ? (LiveConfigIncomep) bundle.getParcelable("balance") : null;
        getBindCard();
    }

    public final void getBindCard() {
        getMPayModelService().getBindCard(composeHasLoading(this.mRootView), new BindUsdtPresenter$getBindCard$1(this));
    }

    @NotNull
    public final String getPayFree(@Nullable UsdtConfigp usdtConfigp) {
        String str = "USDT提现不需要手续费";
        if (usdtConfigp == null) {
            return str;
        }
        if (usdtConfigp.getPerTaxRate() == 0) {
            return str;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("手续费");
        stringBuilder.append(usdtConfigp.getPerTaxRate());
        stringBuilder.append('%');
        return stringBuilder.toString();
    }

    public final void bindErc20(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "text");
        if (StringsKt__StringsJVMKt.startsWith$default(str, ExifInterface.GPS_DIRECTION_TRUE, false, 2, null)) {
            getMPayModelService().bindErc20(composeHasLoading(this.mRootView), new BindUsdtPresenter$bindErc20$1(this, str), str);
        } else {
            ((View) this.mRootView).showMessage("请输入正确TRC20钱包地址(T开头)");
        }
    }

    public final void payment(@Nullable String str) {
        int realCardinalNumber;
        LiveConfigIncomep liveConfigIncomep;
        UsdtConfigp usdt;
        str = MoneyUtils.getRealMoney(str);
        LiveConfigIncomep liveConfigIncomep2 = this.mLiveConfigIncomep;
        int i = 0;
        if (liveConfigIncomep2 != null) {
            UsdtConfigp usdt2 = liveConfigIncomep2.getUsdt();
            if (usdt2 != null) {
                realCardinalNumber = usdt2.getRealCardinalNumber();
                if (str % realCardinalNumber != 0) {
                    getAgentCaseInInfo(str);
                }
                View view = (View) this.mRootView;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("提现金额必须为");
                liveConfigIncomep = this.mLiveConfigIncomep;
                if (liveConfigIncomep != null) {
                    usdt = liveConfigIncomep.getUsdt();
                    if (usdt != null) {
                        i = usdt.getRealCardinalNumber();
                    }
                }
                stringBuilder.append(i);
                stringBuilder.append("的倍数");
                view.showMessage(stringBuilder.toString());
                return;
            }
        }
        realCardinalNumber = 0;
        if (str % realCardinalNumber != 0) {
            View view2 = (View) this.mRootView;
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("提现金额必须为");
            liveConfigIncomep = this.mLiveConfigIncomep;
            if (liveConfigIncomep != null) {
                usdt = liveConfigIncomep.getUsdt();
                if (usdt != null) {
                    i = usdt.getRealCardinalNumber();
                }
            }
            stringBuilder2.append(i);
            stringBuilder2.append("的倍数");
            view2.showMessage(stringBuilder2.toString());
            return;
        }
        getAgentCaseInInfo(str);
    }

    private final void getAgentCaseInInfo(int i) {
        CaseInq caseInq = new CaseInq();
        caseInq.setWithdrawWay(PAY.USDT);
        caseInq.setWithdrawAmount(i);
        getMPayModelService().getAgentCaseInInfo(composeHasLoading(this.mRootView), new BindUsdtPresenter$getAgentCaseInInfo$1(this), caseInq);
    }

    public final void showCaseInSuccessDialog() {
        long realPayTime;
        AppManager appManager = AppManager.getAppManager();
        Intrinsics.checkNotNullExpressionValue(appManager, "AppManager.getAppManager()");
        Context topActivity = appManager.getTopActivity();
        Intrinsics.checkNotNull(topActivity);
        Dialog jumpDialog = new JumpDialog(topActivity);
        jumpDialog.setTtitle("查看原因");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        IView iView = this.mRootView;
        Intrinsics.checkNotNullExpressionValue(iView, "mRootView");
        Activity hActivity = ((View) iView).getHActivity();
        Intrinsics.checkNotNullExpressionValue(hActivity, "mRootView.hActivity");
        String string = hActivity.getResources().getString(R.string.withdraw_usdt_success_info);
        Intrinsics.checkNotNullExpressionValue(string, "mRootView.hActivity.reso…thdraw_usdt_success_info)");
        Object[] objArr = new Object[1];
        LiveConfigIncomep liveConfigIncomep = this.mLiveConfigIncomep;
        if (liveConfigIncomep != null) {
            UsdtConfigp usdt = liveConfigIncomep.getUsdt();
            if (usdt != null) {
                realPayTime = usdt.getRealPayTime();
                objArr[0] = TimesUtils.getYMDTime(realPayTime);
                string = String.format(string, Arrays.copyOf(objArr, objArr.length));
                Intrinsics.checkNotNullExpressionValue(string, "java.lang.String.format(format, *args)");
                jumpDialog.setContent(string);
                jumpDialog.setOneBtnText("确定");
                jumpDialog.show();
                jumpDialog.setStatus(1);
            }
        }
        realPayTime = 0;
        objArr[0] = TimesUtils.getYMDTime(realPayTime);
        string = String.format(string, Arrays.copyOf(objArr, objArr.length));
        Intrinsics.checkNotNullExpressionValue(string, "java.lang.String.format(format, *args)");
        jumpDialog.setContent(string);
        jumpDialog.setOneBtnText("确定");
        jumpDialog.show();
        jumpDialog.setStatus(1);
    }
}
