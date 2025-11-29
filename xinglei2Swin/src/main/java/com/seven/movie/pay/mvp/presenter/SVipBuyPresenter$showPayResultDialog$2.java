package com.seven.movie.pay.mvp.presenter;

import com.common.use.util.StringUtils;
import com.seven.movie.commonservice.lvideo.service.OnConfirm;
import com.seven.movie.commonservice.pay.bean.rep.PayResultp;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "onConfirm"}, k = 3, mv = {1, 4, 0})
final class SVipBuyPresenter$showPayResultDialog$2 implements OnConfirm {
    final /* synthetic */ SVipBuyPresenter this$0;

    SVipBuyPresenter$showPayResultDialog$2(SVipBuyPresenter sVipBuyPresenter) {
        this.this$0 = sVipBuyPresenter;
    }

    public final void onConfirm() {
        SVipBuyPresenter.access$getMRootView$p(this.this$0).showResultDialog();
        if (SVipBuyPresenter.access$getMyPaymentResult$p(this.this$0) != null) {
            SVipBuyPresenter sVipBuyPresenter = this.this$0;
            PayResultp access$getMyPaymentResult$p = SVipBuyPresenter.access$getMyPaymentResult$p(sVipBuyPresenter);
            String emptyString = StringUtils.emptyString(access$getMyPaymentResult$p != null ? access$getMyPaymentResult$p.getBusinessOrderId() : null);
            Intrinsics.checkNotNullExpressionValue(emptyString, "StringUtils.emptyString(…tResult?.businessOrderId)");
            sVipBuyPresenter.buyResult(emptyString);
        }
    }
}
