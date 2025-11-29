package com.seven.movie.pay.mvp.presenter;

import com.seven.movie.commonres.utils.data.MoneyDataHelper;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.commonservice.user.bean.PaymentTypep;
import com.seven.movie.pay.mvp.utils.PayUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\t"}, d2 = {"com/seven/movie/pay/mvp/presenter/SVipBuyPresenter$getPaymentTypes$1", "Lcom/seven/movie/commonservice/common/NetModelCallback;", "Lcom/seven/movie/commonservice/user/bean/PaymentTypep;", "onFail", "", "code", "", "onSuccess", "paymentTypep1", "module_pay_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class SVipBuyPresenter$getPaymentTypes$1 implements NetModelCallback<PaymentTypep> {
    final /* synthetic */ int $price;
    final /* synthetic */ SVipBuyPresenter this$0;

    public /* synthetic */ void onError(Throwable th) {
        -CC.$default$onError(this, th);
    }

    SVipBuyPresenter$getPaymentTypes$1(SVipBuyPresenter sVipBuyPresenter, int i) {
        this.this$0 = sVipBuyPresenter;
        this.$price = i;
    }

    public void onSuccess(@Nullable PaymentTypep paymentTypep) {
        SVipBuyPresenter.access$getMRootView$p(this.this$0).hiddenLoading();
        SVipBuyPresenter sVipBuyPresenter = this.this$0;
        PayUtils access$getPayUtils$p = SVipBuyPresenter.access$getPayUtils$p(sVipBuyPresenter);
        int i = 0;
        sVipBuyPresenter.setAgentPayDelayTime(access$getPayUtils$p != null ? access$getPayUtils$p.getAgentDelayTime(paymentTypep) : 0);
        sVipBuyPresenter = this.this$0;
        access$getPayUtils$p = SVipBuyPresenter.access$getPayUtils$p(sVipBuyPresenter);
        SVipBuyPresenter.access$setPaymentTypep$p(sVipBuyPresenter, access$getPayUtils$p != null ? access$getPayUtils$p.getPaymentType(paymentTypep) : null);
        if (this.this$0.isWalletPay()) {
            sVipBuyPresenter = this.this$0;
            sVipBuyPresenter.handleWalletGoodsList(SVipBuyPresenter.access$getWalletPayp$p(sVipBuyPresenter), SVipBuyPresenter.access$getPaymentTypep$p(this.this$0));
            if (paymentTypep != null) {
                i = paymentTypep.getWallet();
            }
            MoneyDataHelper.saveMoneyInfo(i);
            return;
        }
        paymentTypep = SVipBuyPresenter.access$getMRootView$p(this.this$0);
        sVipBuyPresenter = this.this$0;
        paymentTypep.setEnableBtn(sVipBuyPresenter.isSelectPayment(sVipBuyPresenter.getPayment(this.$price)));
    }

    public void onFail(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "code");
        SVipBuyPresenter.access$getMRootView$p(this.this$0).showErrorView();
        SVipBuyPresenter.access$getMRootView$p(this.this$0).setEnableBtn(false);
    }
}
