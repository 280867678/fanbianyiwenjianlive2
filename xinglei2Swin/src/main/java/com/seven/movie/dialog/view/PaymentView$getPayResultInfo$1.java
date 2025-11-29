package com.seven.movie.dialog.view;

import android.view.View;
import android.view.View.OnClickListener;
import com.seven.movie.commonservice.pay.bean.rep.Payp;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 4, 0})
final class PaymentView$getPayResultInfo$1 implements OnClickListener {
    final /* synthetic */ int $id;
    final /* synthetic */ Payp $payp;
    final /* synthetic */ int $position;
    final /* synthetic */ int $quotaMoney;
    final /* synthetic */ PaymentView this$0;

    PaymentView$getPayResultInfo$1(PaymentView paymentView, Payp payp, int i, int i2, int i3) {
        this.this$0 = paymentView;
        this.$payp = payp;
        this.$quotaMoney = i;
        this.$id = i2;
        this.$position = i3;
    }

    public final void onClick(View view) {
        PaymentView.access$getPayNoQuotaResultInfo(this.this$0, this.$payp.getTypeInt(), this.$quotaMoney, this.$id, true, this.$position);
    }
}
