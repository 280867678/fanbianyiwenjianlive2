package com.one.tomato.mvp.p080ui.feedback.presenter;

import com.one.tomato.entity.RechargeFeedbackIssues;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import com.one.tomato.mvp.p080ui.feedback.impl.IFeedbackIssuesContact$IFeedbackIssuesView;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.feedback.presenter.FeedbackIssuesPresenter$requestIssues$1 */
/* compiled from: FeedbackIssuesPresenter.kt */
public final class FeedbackIssuesPresenter$requestIssues$1 extends ApiDisposableObserver<ArrayList<RechargeFeedbackIssues>> {
    final /* synthetic */ FeedbackIssuesPresenter this$0;

    @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
    public void onResultError(ResponseThrowable responseThrowable) {
    }

    /* JADX WARN: Incorrect args count in method signature: ()V */
    FeedbackIssuesPresenter$requestIssues$1(FeedbackIssuesPresenter feedbackIssuesPresenter) {
        this.this$0 = feedbackIssuesPresenter;
    }

    public void onResult(ArrayList<RechargeFeedbackIssues> arrayList) {
        IFeedbackIssuesContact$IFeedbackIssuesView access$getMView$p = FeedbackIssuesPresenter.access$getMView$p(this.this$0);
        if (access$getMView$p == null) {
            return;
        }
        if (arrayList != null) {
            access$getMView$p.handleIssues(arrayList);
        } else {
            Intrinsics.throwNpe();
            throw null;
        }
    }
}
