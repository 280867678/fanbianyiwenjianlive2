package com.seven.movie.pay.mvp.presenter;

import android.text.TextUtils;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.common.NetModelCallback.-CC;
import com.seven.movie.commonservice.pay.bean.rep.WalletPayp;
import com.seven.movie.pay.mvp.contract.SVipBuyContract.View.DefaultImpls;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\u0012\u0010\u0007\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\t"}, d2 = {"com/seven/movie/pay/mvp/presenter/SVipBuyPresenter$requestWalletData$1", "Lcom/seven/movie/commonservice/common/NetModelCallback;", "Lcom/seven/movie/commonservice/pay/bean/rep/WalletPayp;", "onFail", "", "code", "", "onSuccess", "data", "module_pay_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class SVipBuyPresenter$requestWalletData$1 implements NetModelCallback<WalletPayp> {
    final /* synthetic */ SVipBuyPresenter this$0;

    public /* synthetic */ void onError(Throwable th) {
        -CC.$default$onError(this, th);
    }

    SVipBuyPresenter$requestWalletData$1(SVipBuyPresenter sVipBuyPresenter) {
        this.this$0 = sVipBuyPresenter;
    }

    public void onSuccess(@Nullable WalletPayp walletPayp) {
        if (walletPayp != null) {
            SVipBuyPresenter sVipBuyPresenter = this.this$0;
            String vipGiveAwayDays = walletPayp.getVipGiveAwayDays();
            Intrinsics.checkNotNullExpressionValue(vipGiveAwayDays, "data.vipGiveAwayDays");
            SVipBuyPresenter.access$setPriceInterval$p(sVipBuyPresenter, vipGiveAwayDays);
            if (!TextUtils.isEmpty(SVipBuyPresenter.access$getPriceInterval$p(this.this$0))) {
                SVipBuyPresenter.access$getMRootView$p(this.this$0).showWalletMarquee();
            }
            SVipBuyPresenter.access$setWalletPayp$p(this.this$0, walletPayp);
            Collection prices = walletPayp.getPrices();
            if (prices != null && (prices.isEmpty() ^ 1) == 1) {
                this.this$0.setWalletPrice(((Number) walletPayp.getPrices().get(0)).intValue() / 100);
            }
            SVipBuyPresenter.access$getPaymentTypes(this.this$0, 0);
            return;
        }
        SVipBuyPresenter.access$getMRootView$p(this.this$0).hiddenLoading();
        SVipBuyPresenter.access$getMRootView$p(this.this$0).setWalletPayList(new ArrayList());
        DefaultImpls.setDefualtPrice$default(SVipBuyPresenter.access$getMRootView$p(this.this$0), 0, 0, false, false, 8, null);
    }

    public void onFail(@Nullable String str) {
        SVipBuyPresenter.access$getMRootView$p(this.this$0).showErrorView();
        DefaultImpls.setDefualtPrice$default(SVipBuyPresenter.access$getMRootView$p(this.this$0), 0, 0, false, false, 8, null);
    }
}
