package com.one.tomato.mvp.p080ui.feedback.view;

import android.view.View;
import com.one.tomato.mvp.p080ui.feedback.view.FeedbackOrderActivity;

/* renamed from: com.one.tomato.mvp.ui.feedback.view.FeedbackRechargeActivity$initView$3 */
/* compiled from: FeedbackRechargeActivity.kt */
final class FeedbackRechargeActivity$initView$3 implements View.OnClickListener {
    final /* synthetic */ FeedbackRechargeActivity this$0;

    FeedbackRechargeActivity$initView$3(FeedbackRechargeActivity feedbackRechargeActivity) {
        this.this$0 = feedbackRechargeActivity;
    }

    public final void onClick(View view) {
        FeedbackOrderActivity.Companion companion = FeedbackOrderActivity.Companion;
        FeedbackRechargeActivity feedbackRechargeActivity = this.this$0;
        companion.startActivity(feedbackRechargeActivity, FeedbackRechargeActivity.access$getRecharge_type$p(feedbackRechargeActivity));
    }
}
