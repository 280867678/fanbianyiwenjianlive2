package com.one.tomato.mvp.p080ui.feedback.presenter;

import com.one.tomato.mvp.base.presenter.MvpBasePresenter;
import com.one.tomato.mvp.net.ApiImplService;
import com.one.tomato.mvp.p080ui.feedback.impl.IFeedbackIssuesContact;
import com.one.tomato.mvp.p080ui.feedback.impl.IFeedbackIssuesContact$IFeedbackIssuesView;
import com.one.tomato.utils.RxUtils;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.feedback.presenter.FeedbackIssuesPresenter */
/* compiled from: FeedbackIssuesPresenter.kt */
public final class FeedbackIssuesPresenter extends MvpBasePresenter<IFeedbackIssuesContact$IFeedbackIssuesView> implements IFeedbackIssuesContact {
    @Override // com.one.tomato.mvp.base.presenter.MvpBasePresenter
    public void onCreate() {
    }

    public static final /* synthetic */ IFeedbackIssuesContact$IFeedbackIssuesView access$getMView$p(FeedbackIssuesPresenter feedbackIssuesPresenter) {
        return (IFeedbackIssuesContact$IFeedbackIssuesView) feedbackIssuesPresenter.getMView();
    }

    public void requestIssues(HashMap<String, Object> hashMap) {
        Intrinsics.checkParameterIsNotNull(hashMap, "map");
        ApiImplService.Companion.getApiImplService().requestIssues(hashMap).compose(RxUtils.bindToLifecycler(getLifecycleProvider())).compose(RxUtils.schedulersTransformer()).subscribe(new FeedbackIssuesPresenter$requestIssues$1(this));
    }
}
