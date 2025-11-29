package com.toad.jccustomer.presenter;

import co.tinode.tinodesdk.http.RequestCallback;
import co.tinode.tinodesdk.http.ResponseBean;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.toad.jccustomer.bean.ProblemTypesBean;
import com.toad.jccustomer.view.FAQActivity;
import java.util.List;
import p477jc.customer.p481c.C18831b;

/* loaded from: classes5.dex */
public class FAQPresenterImpl$1 extends RequestCallback {
    public final /* synthetic */ C18831b this$0;

    public FAQPresenterImpl$1(C18831b bVar) {
        this.this$0 = bVar;
    }

    @Override // co.tinode.tinodesdk.http.RequestCallback
    public void onFailure(int i, String str, ResponseBean responseBean) {
        ((FAQActivity) this.this$0.f59538a).m25333b(2);
    }

    @Override // co.tinode.tinodesdk.http.RequestCallback
    public void onSuccess(ResponseBean responseBean) {
        final List list = (List) new Gson().fromJson(responseBean.getData(), new TypeToken<List<ProblemTypesBean>>() { // from class: com.toad.jccustomer.presenter.FAQPresenterImpl$1.1
        }.getType());
        if (list != null) {
            C18831b bVar = this.this$0;
            if (bVar.f59540c == 1) {
                final FAQActivity fAQActivity = (FAQActivity) bVar.f59538a;
                if (fAQActivity != null) {
                    fAQActivity.runOnUiThread(new Runnable() { // from class: com.toad.jccustomer.view.FAQActivity.6
                        @Override // java.lang.Runnable
                        public void run() {
                            FAQAdapter fAQAdapter = FAQActivity.this.f48709a;
                            fAQAdapter.f48720b.addAll(list);
                            fAQAdapter.notifyDataSetChanged();
                        }
                    });
                    if (list.size() < 1) {
                        ((FAQActivity) this.this$0.f59538a).m25333b(3);
                    } else {
                        ((FAQActivity) this.this$0.f59538a).m25333b(0);
                    }
                } else {
                    throw null;
                }
            } else {
                final FAQActivity fAQActivity2 = (FAQActivity) bVar.f59538a;
                if (fAQActivity2 != null) {
                    fAQActivity2.runOnUiThread(new Runnable() { // from class: com.toad.jccustomer.view.FAQActivity.7
                        @Override // java.lang.Runnable
                        public void run() {
                            FAQAdapter fAQAdapter = FAQActivity.this.f48709a;
                            List list2 = list;
                            fAQAdapter.f48720b.clear();
                            fAQAdapter.f48720b.addAll(list2);
                            fAQAdapter.notifyDataSetChanged();
                        }
                    });
                    ((FAQActivity) this.this$0.f59538a).m25333b(0);
                    return;
                }
                throw null;
            }
        }
    }
}
