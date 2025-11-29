package com.one.tomato.mvp.p080ui.feedback.presenter;

import com.one.tomato.mvp.base.presenter.MvpBasePresenter;
import com.one.tomato.mvp.net.ApiImplService;
import com.one.tomato.mvp.p080ui.feedback.impl.IFeedbackRechargeContact;
import com.one.tomato.mvp.p080ui.feedback.impl.IFeedbackRechargeContact$IFeedbackRechargeView;
import com.one.tomato.utils.RxUtils;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.feedback.presenter.FeedbackRechargePresenter */
/* compiled from: FeedbackRechargePresenter.kt */
public final class FeedbackRechargePresenter extends MvpBasePresenter<IFeedbackRechargeContact$IFeedbackRechargeView> implements IFeedbackRechargeContact {
    @Override // com.one.tomato.mvp.base.presenter.MvpBasePresenter
    public void onCreate() {
    }

    public static final /* synthetic */ IFeedbackRechargeContact$IFeedbackRechargeView access$getMView$p(FeedbackRechargePresenter feedbackRechargePresenter) {
        return (IFeedbackRechargeContact$IFeedbackRechargeView) feedbackRechargePresenter.getMView();
    }

    public void submit(HashMap<String, String> hashMap) {
        Intrinsics.checkParameterIsNotNull(hashMap, "map");
        ApiImplService.Companion.getApiImplService().feedbackRecharge(hashMap).compose(RxUtils.bindToLifecycler(getLifecycleProvider())).compose(RxUtils.schedulersTransformer()).subscribe(new FeedbackRechargePresenter$submit$1(this));
    }
}
