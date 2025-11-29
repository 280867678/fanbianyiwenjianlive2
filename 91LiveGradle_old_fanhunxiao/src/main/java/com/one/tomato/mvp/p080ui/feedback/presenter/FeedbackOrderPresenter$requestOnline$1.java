package com.one.tomato.mvp.p080ui.feedback.presenter;

import com.one.tomato.entity.RechargeOnlineUnCallback;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import com.one.tomato.mvp.p080ui.feedback.impl.IFeedbackOrderContact$IFeedbackOrderView;
import java.util.ArrayList;

/* renamed from: com.one.tomato.mvp.ui.feedback.presenter.FeedbackOrderPresenter$requestOnline$1 */
/* compiled from: FeedbackOrderPresenter.kt */
public final class FeedbackOrderPresenter$requestOnline$1 extends ApiDisposableObserver<ArrayList<RechargeOnlineUnCallback>> {
    final /* synthetic */ FeedbackOrderPresenter this$0;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    FeedbackOrderPresenter$requestOnline$1(FeedbackOrderPresenter feedbackOrderPresenter) {
        this.this$0 = feedbackOrderPresenter;
    }

    public void onResult(ArrayList<RechargeOnlineUnCallback> arrayList) {
        IFeedbackOrderContact$IFeedbackOrderView access$getMView$p = FeedbackOrderPresenter.access$getMView$p(this.this$0);
        if (access$getMView$p != null) {
            access$getMView$p.handleOnline(arrayList);
        }
    }

    @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
    public void onResultError(ResponseThrowable responseThrowable) {
        IFeedbackOrderContact$IFeedbackOrderView access$getMView$p = FeedbackOrderPresenter.access$getMView$p(this.this$0);
        if (access$getMView$p != null) {
            access$getMView$p.onError("");
        }
    }
}
