package com.one.tomato.mvp.p080ui.feedback.presenter;

import com.one.tomato.entity.FeedbackOrderCheck;
import com.one.tomato.entity.RechargeProblemOrder;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import com.one.tomato.mvp.p080ui.feedback.impl.IFeedbackOrderContact$IFeedbackOrderView;

/* renamed from: com.one.tomato.mvp.ui.feedback.presenter.FeedbackOrderPresenter$requestCheckOrder$1 */
/* compiled from: FeedbackOrderPresenter.kt */
public final class FeedbackOrderPresenter$requestCheckOrder$1 extends ApiDisposableObserver<FeedbackOrderCheck> {
    final /* synthetic */ RechargeProblemOrder $rechargeProblemOrder;
    final /* synthetic */ FeedbackOrderPresenter this$0;

    FeedbackOrderPresenter$requestCheckOrder$1(FeedbackOrderPresenter feedbackOrderPresenter, RechargeProblemOrder rechargeProblemOrder) {
        this.this$0 = feedbackOrderPresenter;
        this.$rechargeProblemOrder = rechargeProblemOrder;
    }

    public void onResult(FeedbackOrderCheck feedbackOrderCheck) {
        this.this$0.dismissDialog();
        IFeedbackOrderContact$IFeedbackOrderView access$getMView$p = FeedbackOrderPresenter.access$getMView$p(this.this$0);
        if (access$getMView$p != null) {
            access$getMView$p.handleCheckOrder(feedbackOrderCheck, this.$rechargeProblemOrder);
        }
    }

    @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
    public void onResultError(ResponseThrowable responseThrowable) {
        this.this$0.dismissDialog();
    }
}
