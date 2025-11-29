package com.one.tomato.mvp.p080ui.feedback.view;

import android.view.View;
import com.one.tomato.R$id;
import com.shizhefei.view.largeimage.LargeImageView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.feedback.view.FeedbackRechargeActivity$initView$5 */
/* compiled from: FeedbackRechargeActivity.kt */
final class FeedbackRechargeActivity$initView$5 implements View.OnClickListener {
    final /* synthetic */ FeedbackRechargeActivity this$0;

    FeedbackRechargeActivity$initView$5(FeedbackRechargeActivity feedbackRechargeActivity) {
        this.this$0 = feedbackRechargeActivity;
    }

    public final void onClick(View view) {
        LargeImageView largeImageView = (LargeImageView) this.this$0._$_findCachedViewById(R$id.iv_demo_full_screen);
        Intrinsics.checkExpressionValueIsNotNull(largeImageView, "iv_demo_full_screen");
        largeImageView.setVisibility(8);
    }
}
