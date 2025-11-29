package com.one.tomato.mvp.p080ui.feedback.view;

import com.one.tomato.thirdpart.pictureselector.SelectGridImageAdapter;

/* renamed from: com.one.tomato.mvp.ui.feedback.view.FeedbackRechargeActivity$initGridImgAdapter$2 */
/* compiled from: FeedbackRechargeActivity.kt */
final class FeedbackRechargeActivity$initGridImgAdapter$2 implements SelectGridImageAdapter.OnAddPicClickListener {
    final /* synthetic */ FeedbackRechargeActivity this$0;

    FeedbackRechargeActivity$initGridImgAdapter$2(FeedbackRechargeActivity feedbackRechargeActivity) {
        this.this$0 = feedbackRechargeActivity;
    }

    @Override // com.one.tomato.thirdpart.pictureselector.SelectGridImageAdapter.OnAddPicClickListener
    public final void onAddPicClick() {
        if (FeedbackRechargeActivity.access$isFirstSelect$p(this.this$0)) {
            FeedbackRechargeActivity.access$setFirstSelect$p(this.this$0, false);
            FeedbackRechargeActivity.access$showSelectRechargeImgDialog(this.this$0);
            return;
        }
        FeedbackRechargeActivity.access$selectRechargeImg(this.this$0);
    }
}
