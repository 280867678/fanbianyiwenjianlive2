package com.seven.movie.pay.mvp.presenter;

import android.content.Context;
import android.view.View;
import android.view.View.OnClickListener;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 4, 0})
final class SVipBuyPresenter$showLoginDialog$2 implements OnClickListener {
    final /* synthetic */ int $id;
    final /* synthetic */ String $name;
    final /* synthetic */ int $price;
    final /* synthetic */ SVipBuyPresenter this$0;

    SVipBuyPresenter$showLoginDialog$2(SVipBuyPresenter sVipBuyPresenter, int i, int i2, String str) {
        this.this$0 = sVipBuyPresenter;
        this.$price = i;
        this.$id = i2;
        this.$name = str;
    }

    public final void onClick(View view) {
        PopupWindowService access$getMPopupWindowService$p = SVipBuyPresenter.access$getMPopupWindowService$p(this.this$0);
        view = SVipBuyPresenter.access$getMRootView$p(this.this$0);
        Intrinsics.checkNotNullExpressionValue(view, "mRootView");
        Context hActivity = view.getHActivity();
        List payment = this.this$0.getPayment(this.$price);
        int i = this.$price;
        view = SVipBuyPresenter.access$getPaymentTypep$p(this.this$0);
        View payChannels = view != null ? view.getPayChannels() : null;
        int i2 = this.$id;
        String str = this.$name;
        String access$getPayType$p = SVipBuyPresenter.access$getPayType$p(this.this$0);
        view = SVipBuyPresenter.access$getPaymentTypep$p(this.this$0);
        access$getMPopupWindowService$p.paymentView(hActivity, payment, i, payChannels, i2, str, access$getPayType$p, view != null ? view.getCancelDepositOrderSeconds() : 0, this.this$0.getAgentPayDelayTime(), this.this$0);
    }
}
