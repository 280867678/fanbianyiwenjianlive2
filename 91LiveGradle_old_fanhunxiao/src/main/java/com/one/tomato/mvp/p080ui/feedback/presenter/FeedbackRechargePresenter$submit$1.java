package com.one.tomato.mvp.p080ui.feedback.presenter;

import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import com.one.tomato.mvp.p080ui.feedback.impl.IFeedbackRechargeContact$IFeedbackRechargeView;

/* renamed from: com.one.tomato.mvp.ui.feedback.presenter.FeedbackRechargePresenter$submit$1 */
/* compiled from: FeedbackRechargePresenter.kt */
public final class FeedbackRechargePresenter$submit$1 extends ApiDisposableObserver<Object> {
    final /* synthetic */ FeedbackRechargePresenter this$0;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    FeedbackRechargePresenter$submit$1(FeedbackRechargePresenter feedbackRechargePresenter) {
        this.this$0 = feedbackRechargePresenter;
    }

    @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
    public void onResult(Object obj) {
        IFeedbackRechargeContact$IFeedbackRechargeView access$getMView$p = FeedbackRechargePresenter.access$getMView$p(this.this$0);
        if (access$getMView$p != null) {
            access$getMView$p.handleSubmit();
        }
    }

    @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
    public void onResultError(ResponseThrowable responseThrowable) {
        this.this$0.dismissDialog();
    }
}
