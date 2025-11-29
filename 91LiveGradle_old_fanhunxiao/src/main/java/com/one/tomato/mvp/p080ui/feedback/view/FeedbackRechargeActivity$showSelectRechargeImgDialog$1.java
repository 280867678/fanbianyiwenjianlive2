package com.one.tomato.mvp.p080ui.feedback.view;

import android.view.View;
import com.one.tomato.R$id;
import com.shizhefei.view.largeimage.LargeImageView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;

/* renamed from: com.one.tomato.mvp.ui.feedback.view.FeedbackRechargeActivity$showSelectRechargeImgDialog$1 */
/* compiled from: FeedbackRechargeActivity.kt */
final class FeedbackRechargeActivity$showSelectRechargeImgDialog$1 implements View.OnClickListener {
    final /* synthetic */ Ref$ObjectRef $dialog;
    final /* synthetic */ FeedbackRechargeActivity this$0;

    FeedbackRechargeActivity$showSelectRechargeImgDialog$1(FeedbackRechargeActivity feedbackRechargeActivity, Ref$ObjectRef ref$ObjectRef) {
        this.this$0 = feedbackRechargeActivity;
        this.$dialog = ref$ObjectRef;
    }

    public final void onClick(View view) {
        this.$dialog.element.dismiss();
        LargeImageView largeImageView = (LargeImageView) this.this$0._$_findCachedViewById(R$id.iv_demo_full_screen);
        Intrinsics.checkExpressionValueIsNotNull(largeImageView, "iv_demo_full_screen");
        largeImageView.setVisibility(0);
    }
}
