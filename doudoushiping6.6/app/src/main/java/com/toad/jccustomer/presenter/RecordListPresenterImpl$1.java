package com.toad.jccustomer.presenter;

import co.tinode.tinodesdk.http.RequestCallback;
import co.tinode.tinodesdk.http.ResponseBean;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.toad.jccustomer.JCCustomerInterface;
import com.toad.jccustomer.bean.OrderWorkBean;
import java.util.List;
import p477jc.customer.p481c.C18842m;

/* loaded from: classes5.dex */
public class RecordListPresenterImpl$1 extends RequestCallback {
    public final /* synthetic */ C18842m this$0;

    public RecordListPresenterImpl$1(C18842m mVar) {
        this.this$0 = mVar;
    }

    @Override // co.tinode.tinodesdk.http.RequestCallback
    public void onFailure(int i, String str, ResponseBean responseBean) {
        this.this$0.f59549a.mo14663a(2);
    }

    @Override // co.tinode.tinodesdk.http.RequestCallback
    public void onSuccess(ResponseBean responseBean) {
        List<OrderWorkBean> list = (List) new Gson().fromJson(responseBean.getData(), new TypeToken<List<OrderWorkBean>>() { // from class: com.toad.jccustomer.presenter.RecordListPresenterImpl$1.1
        }.getType());
        if (list != null && list.size() > 0) {
            OrderWorkBean orderWorkBean = list.get(0);
            if (orderWorkBean.getStatus() == 1 || orderWorkBean.getStatus() == 2) {
                JCCustomerInterface.getInstance().setServiceUnread(orderWorkBean);
            }
        }
        this.this$0.f59554f = list.size() >= this.this$0.f59553e;
        C18842m mVar = this.this$0;
        if (mVar.f59552d == 1) {
            mVar.f59549a.mo14660b(list);
            if (list.size() < 1) {
                this.this$0.f59549a.mo14663a(3);
                return;
            }
        } else {
            mVar.f59549a.mo14661a(list);
        }
        this.this$0.f59549a.mo14663a(0);
    }
}
