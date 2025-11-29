package com.seven.movie.dialog.view;

import android.view.View;
import android.view.View.OnClickListener;
import com.seven.movie.common.Transformer;
import kotlin.Metadata;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 4, 0})
final class PaymentView$showCountDialog$1 implements OnClickListener {
    final /* synthetic */ PaymentView this$0;

    PaymentView$showCountDialog$1(PaymentView paymentView) {
        this.this$0 = paymentView;
    }

    public final void onClick(View view) {
        Transformer.getInstance().unDispose();
        view = this.this$0.getPayModelService();
        if (view != null) {
            view.cancelDepositOrder(Transformer.getInstance().composeNoLoading(), null, this.this$0.getDecryptCode());
        }
    }
}
