package com.one.tomato.mvp.p080ui.feedback.view;

import android.view.View;

/* renamed from: com.one.tomato.mvp.ui.feedback.view.FeedbackRechargeActivity$initView$1 */
/* compiled from: FeedbackRechargeActivity.kt */
final class FeedbackRechargeActivity$initView$1 implements View.OnClickListener {
    final /* synthetic */ FeedbackRechargeActivity this$0;

    FeedbackRechargeActivity$initView$1(FeedbackRechargeActivity feedbackRechargeActivity) {
        this.this$0 = feedbackRechargeActivity;
    }

    public final void onClick(View view) {
        FeedbackRechargeActivity.access$setRecharge_type$p(this.this$0, "feedback_jc");
        FeedbackRechargeActivity.access$updateRechargeSelect(this.this$0);
    }
}
