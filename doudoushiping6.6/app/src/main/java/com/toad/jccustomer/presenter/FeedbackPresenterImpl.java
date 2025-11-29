package com.toad.jccustomer.presenter;

import android.content.Intent;
import co.tinode.tinodesdk.JCCoreApplication;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.http.RequestCallback;
import co.tinode.tinodesdk.http.ResponseBean;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.toad.jccustomer.bean.ProblemTypesBean;
import com.toad.jccustomer.view.FeedbackActivity;
import com.toad.jccustomer.view.FeedbackSuccessActivity;
import java.util.HashMap;
import java.util.List;
import p477jc.customer.p480b.AbstractC18820c;
import p477jc.customer.p480b.AbstractC18822e;
import p477jc.customer.p480b.C18821d;
import p477jc.customer.p480b.C18823f;
import p477jc.customer.p481c.AbstractC18836g;
import p477jc.customer.p482d.AbstractC18846d;

/* loaded from: classes5.dex */
public class FeedbackPresenterImpl implements AbstractC18836g {

    /* renamed from: a */
    public AbstractC18846d f48657a;

    /* renamed from: b */
    public AbstractC18820c f48658b = new C18821d();

    /* renamed from: c */
    public AbstractC18822e f48659c = new C18823f();

    /* renamed from: d */
    public List<ProblemTypesBean> f48660d;

    public FeedbackPresenterImpl(AbstractC18846d dVar) {
        this.f48657a = dVar;
    }

    /* renamed from: a */
    public void m25364a(final int i) {
        if (i == 1) {
            ((FeedbackActivity) this.f48657a).showWaitDialog();
        }
        AbstractC18820c cVar = this.f48658b;
        RequestCallback requestCallback = new RequestCallback() { // from class: com.toad.jccustomer.presenter.FeedbackPresenterImpl.1
            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onFailure(int i2, String str, ResponseBean responseBean) {
                JCCoreApplication.showJcToast(str);
                ((FeedbackActivity) FeedbackPresenterImpl.this.f48657a).hideWwatDialog();
            }

            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onSuccess(ResponseBean responseBean) {
                ((FeedbackActivity) FeedbackPresenterImpl.this.f48657a).hideWwatDialog();
                FeedbackPresenterImpl.this.f48660d = (List) new Gson().fromJson(responseBean.getData(), new TypeToken<List<ProblemTypesBean>>() { // from class: com.toad.jccustomer.presenter.FeedbackPresenterImpl.1.1
                }.getType());
                if (i == 1) {
                    FeedbackActivity feedbackActivity = (FeedbackActivity) FeedbackPresenterImpl.this.f48657a;
                    if (feedbackActivity != null) {
                        feedbackActivity.runOnUiThread(new FeedbackActivity.RunnableC141863());
                        return;
                    }
                    throw null;
                }
            }
        };
        C18821d dVar = (C18821d) cVar;
        if (dVar != null) {
            dVar.getClient().mo7596a(JCCoreHttpInterface.getRequestBody(JCCoreHttpInterface.RequestType.GET, "/application/api/all/types", new HashMap())).mo8430a(requestCallback);
            return;
        }
        throw null;
    }

    /* renamed from: a */
    public void m25363a(ProblemTypesBean problemTypesBean, String str, String str2, String str3) {
        ((FeedbackActivity) this.f48657a).showWaitDialog();
        ((C18823f) this.f48659c).m14672a(problemTypesBean.getId(), problemTypesBean.getName(), str, str2, str3, new RequestCallback() { // from class: com.toad.jccustomer.presenter.FeedbackPresenterImpl.2
            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onFailure(int i, String str4, ResponseBean responseBean) {
                ((FeedbackActivity) FeedbackPresenterImpl.this.f48657a).hideWwatDialog();
                JCCoreApplication.showJcToast(str4);
            }

            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onSuccess(ResponseBean responseBean) {
                ((FeedbackActivity) FeedbackPresenterImpl.this.f48657a).hideWwatDialog();
                FeedbackActivity feedbackActivity = (FeedbackActivity) FeedbackPresenterImpl.this.f48657a;
                if (feedbackActivity != null) {
                    feedbackActivity.startActivity(new Intent(feedbackActivity, FeedbackSuccessActivity.class));
                    feedbackActivity.finish();
                    return;
                }
                throw null;
            }
        });
    }
}
