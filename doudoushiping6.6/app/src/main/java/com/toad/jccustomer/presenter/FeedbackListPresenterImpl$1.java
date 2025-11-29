package com.toad.jccustomer.presenter;

import co.tinode.tinodesdk.http.RequestCallback;
import co.tinode.tinodesdk.http.ResponseBean;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.toad.jccustomer.bean.OrderWorkBean;
import java.util.List;
import p477jc.customer.p481c.C18835f;

/* loaded from: classes5.dex */
public class FeedbackListPresenterImpl$1 extends RequestCallback {
    public final /* synthetic */ C18835f this$0;

    public FeedbackListPresenterImpl$1(C18835f fVar) {
        this.this$0 = fVar;
    }

    @Override // co.tinode.tinodesdk.http.RequestCallback
    public void onFailure(int i, String str, ResponseBean responseBean) {
        this.this$0.f59543a.mo14663a(2);
    }

    @Override // co.tinode.tinodesdk.http.RequestCallback
    public void onSuccess(ResponseBean responseBean) {
        List<OrderWorkBean> list = (List) new Gson().fromJson(responseBean.getData(), new TypeToken<List<OrderWorkBean>>() { // from class: com.toad.jccustomer.presenter.FeedbackListPresenterImpl$1.1
        }.getType());
        this.this$0.f59548f = list.size() >= this.this$0.f59547e;
        C18835f fVar = this.this$0;
        if (fVar.f59546d == 1) {
            fVar.f59543a.mo14660b(list);
            if (list.size() < 1) {
                this.this$0.f59543a.mo14663a(3);
                return;
            }
        } else {
            fVar.f59543a.mo14661a(list);
        }
        this.this$0.f59543a.mo14663a(0);
    }
}
