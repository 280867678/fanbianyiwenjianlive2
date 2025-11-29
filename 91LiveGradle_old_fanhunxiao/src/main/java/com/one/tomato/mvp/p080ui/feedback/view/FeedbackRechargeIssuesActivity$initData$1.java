package com.one.tomato.mvp.p080ui.feedback.view;

import android.view.View;
import com.one.tomato.thirdpart.p082jc.JCRechargeUtil;

/* renamed from: com.one.tomato.mvp.ui.feedback.view.FeedbackRechargeIssuesActivity$initData$1 */
/* compiled from: FeedbackRechargeIssuesActivity.kt */
final class FeedbackRechargeIssuesActivity$initData$1 implements View.OnClickListener {
    final /* synthetic */ FeedbackRechargeIssuesActivity this$0;

    FeedbackRechargeIssuesActivity$initData$1(FeedbackRechargeIssuesActivity feedbackRechargeIssuesActivity) {
        this.this$0 = feedbackRechargeIssuesActivity;
    }

    public final void onClick(View view) {
        JCRechargeUtil.startHelp(this.this$0);
    }
}
