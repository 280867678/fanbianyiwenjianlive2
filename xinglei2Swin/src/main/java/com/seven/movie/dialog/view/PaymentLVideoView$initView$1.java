package com.seven.movie.dialog.view;

import android.view.View;
import android.view.View.OnClickListener;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonservice.cache.session.SessionManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 4, 0})
final class PaymentLVideoView$initView$1 implements OnClickListener {
    final /* synthetic */ PaymentLVideoView this$0;

    PaymentLVideoView$initView$1(PaymentLVideoView paymentLVideoView) {
        this.this$0 = paymentLVideoView;
    }

    public final void onClick(View view) {
        this.this$0.dismiss();
        if (PaymentLVideoView.access$isLong$p(this.this$0) != null) {
            view = SessionManager.getDefault();
            Intrinsics.checkNotNullExpressionValue(view, "MMKVSessionManager.getDefault()");
            if (view.isSVIPUP() != null) {
                view = PaymentLVideoView.access$getPaymentListener$p(this.this$0);
                if (view != null) {
                    view.uploadVideo();
                    return;
                }
                return;
            }
            StartActivityUtils.promotionVIPBuy();
            return;
        }
        view = PaymentLVideoView.access$getPaymentListener$p(this.this$0);
        if (view != null) {
            view.uploadVideo();
        }
    }
}
