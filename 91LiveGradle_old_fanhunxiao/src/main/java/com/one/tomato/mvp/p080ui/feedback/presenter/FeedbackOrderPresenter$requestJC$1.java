package com.one.tomato.mvp.p080ui.feedback.presenter;

import com.one.tomato.entity.JCOrderRecord;
import com.one.tomato.mvp.p080ui.feedback.impl.IFeedbackOrderContact$IFeedbackOrderView;
import com.one.tomato.utils.LogUtil;
import kotlin.jvm.internal.Intrinsics;
import p114io.reactivex.Observer;
import p114io.reactivex.disposables.Disposable;

/* renamed from: com.one.tomato.mvp.ui.feedback.presenter.FeedbackOrderPresenter$requestJC$1 */
/* compiled from: FeedbackOrderPresenter.kt */
public final class FeedbackOrderPresenter$requestJC$1 implements Observer<JCOrderRecord> {
    final /* synthetic */ FeedbackOrderPresenter this$0;

    /* JADX WARN: Incorrect args count in method signature: ()V */
    FeedbackOrderPresenter$requestJC$1(FeedbackOrderPresenter feedbackOrderPresenter) {
        this.this$0 = feedbackOrderPresenter;
    }

    @Override // p114io.reactivex.Observer
    public void onComplete() {
        LogUtil.m2060i("complete");
    }

    @Override // p114io.reactivex.Observer
    public void onSubscribe(Disposable disposable) {
        Intrinsics.checkParameterIsNotNull(disposable, "d");
        LogUtil.m2060i("onSubscribe");
    }

    public void onNext(JCOrderRecord jCOrderRecord) {
        Intrinsics.checkParameterIsNotNull(jCOrderRecord, "t");
        IFeedbackOrderContact$IFeedbackOrderView access$getMView$p = FeedbackOrderPresenter.access$getMView$p(this.this$0);
        if (access$getMView$p != null) {
            access$getMView$p.handleJC(jCOrderRecord);
        }
    }

    @Override // p114io.reactivex.Observer
    public void onError(Throwable th) {
        Intrinsics.checkParameterIsNotNull(th, "e");
        LogUtil.m2060i("onError : " + th.getMessage());
        IFeedbackOrderContact$IFeedbackOrderView access$getMView$p = FeedbackOrderPresenter.access$getMView$p(this.this$0);
        if (access$getMView$p != null) {
            access$getMView$p.onError("");
        }
    }
}
