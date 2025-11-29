package com.one.tomato.mvp.p080ui.feedback.presenter;

import com.one.tomato.entity.JCParameter;
import com.one.tomato.entity.RechargeProblemOrder;
import com.one.tomato.mvp.base.presenter.MvpBasePresenter;
import com.one.tomato.mvp.net.ApiImplService;
import com.one.tomato.mvp.p080ui.feedback.impl.IFeedbackOrderContact;
import com.one.tomato.mvp.p080ui.feedback.impl.IFeedbackOrderContact$IFeedbackOrderView;
import com.one.tomato.thirdpart.domain.DomainServer;
import com.one.tomato.utils.DBUtil;
import com.one.tomato.utils.RxUtils;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.json.JSONObject;

/* renamed from: com.one.tomato.mvp.ui.feedback.presenter.FeedbackOrderPresenter */
/* compiled from: FeedbackOrderPresenter.kt */
public final class FeedbackOrderPresenter extends MvpBasePresenter<IFeedbackOrderContact$IFeedbackOrderView> implements IFeedbackOrderContact {
    @Override // com.one.tomato.mvp.base.presenter.MvpBasePresenter
    public void onCreate() {
    }

    public static final /* synthetic */ IFeedbackOrderContact$IFeedbackOrderView access$getMView$p(FeedbackOrderPresenter feedbackOrderPresenter) {
        return (IFeedbackOrderContact$IFeedbackOrderView) feedbackOrderPresenter.getMView();
    }

    public void requestOnline(int i) {
        ApiImplService.Companion.getApiImplService().requestOnlineProblemOrders(i).compose(RxUtils.bindToLifecycler(getLifecycleProvider())).compose(RxUtils.schedulersTransformer()).subscribe(new FeedbackOrderPresenter$requestOnline$1(this));
    }

    public void requestJC(JCParameter jCParameter, int i, int i2) {
        if (jCParameter != null) {
            DomainServer instance = DomainServer.getInstance();
            Intrinsics.checkExpressionValueIsNotNull(instance, "DomainServer.getInstance()");
            String str = instance.getJCUrl() + ":" + jCParameter.httpPort;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("page", i);
            jSONObject.put("size", i2);
            jSONObject.put("appUserId", DBUtil.getMemberId());
            jSONObject.put("appFlag", jCParameter.appFlag);
            jSONObject.put("clientApiKey", jCParameter.appKey);
            jSONObject.put("clientSecretKey", jCParameter.appSecret);
            RequestBody create = RequestBody.create(MediaType.parse("application/json"), jSONObject.toString());
            Intrinsics.checkExpressionValueIsNotNull(create, "body");
            ApiImplService.Companion.getApiImplService().requestJCOrders(str + "/application/public/order/list", create).compose(RxUtils.schedulersTransformer()).subscribe(new FeedbackOrderPresenter$requestJC$1(this));
        }
    }

    public void requestCheckOrder(int i, RechargeProblemOrder rechargeProblemOrder) {
        Intrinsics.checkParameterIsNotNull(rechargeProblemOrder, "rechargeProblemOrder");
        ApiImplService apiImplService = ApiImplService.Companion.getApiImplService();
        String id = rechargeProblemOrder.getId();
        Intrinsics.checkExpressionValueIsNotNull(id, "rechargeProblemOrder.id");
        apiImplService.requestCheckOrder(i, id).compose(RxUtils.bindToLifecycler(getLifecycleProvider())).compose(RxUtils.schedulersTransformer()).subscribe(new FeedbackOrderPresenter$requestCheckOrder$1(this, rechargeProblemOrder));
    }
}
