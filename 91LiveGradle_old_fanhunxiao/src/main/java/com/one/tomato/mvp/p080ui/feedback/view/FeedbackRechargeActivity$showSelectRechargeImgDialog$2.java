package com.one.tomato.mvp.p080ui.feedback.view;

import android.view.View;
import kotlin.jvm.internal.Ref$ObjectRef;

/* renamed from: com.one.tomato.mvp.ui.feedback.view.FeedbackRechargeActivity$showSelectRechargeImgDialog$2 */
/* compiled from: FeedbackRechargeActivity.kt */
final class FeedbackRechargeActivity$showSelectRechargeImgDialog$2 implements View.OnClickListener {
    final /* synthetic */ Ref$ObjectRef $dialog;
    final /* synthetic */ FeedbackRechargeActivity this$0;

    FeedbackRechargeActivity$showSelectRechargeImgDialog$2(FeedbackRechargeActivity feedbackRechargeActivity, Ref$ObjectRef ref$ObjectRef) {
        this.this$0 = feedbackRechargeActivity;
        this.$dialog = ref$ObjectRef;
    }

    public final void onClick(View view) {
        this.$dialog.element.dismiss();
        FeedbackRechargeActivity.access$selectRechargeImg(this.this$0);
    }
}
