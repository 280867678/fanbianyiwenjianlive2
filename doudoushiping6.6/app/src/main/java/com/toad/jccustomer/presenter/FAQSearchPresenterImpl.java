package com.toad.jccustomer.presenter;

import android.app.Activity;
import co.tinode.tinodesdk.http.RequestCallback;
import co.tinode.tinodesdk.http.ResponseBean;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.toad.jccustomer.C14030R;
import com.toad.jccustomer.bean.ProblemBean;
import com.toad.jccustomer.view.FAQMaterialSearchView;
import java.util.List;
import p477jc.customer.p480b.AbstractC18820c;
import p477jc.customer.p480b.C18821d;
import p477jc.customer.p481c.AbstractC18832c;
import p477jc.customer.p482d.AbstractC18843a;

/* loaded from: classes5.dex */
public class FAQSearchPresenterImpl implements AbstractC18832c {

    /* renamed from: a */
    public AbstractC18843a f48648a;

    /* renamed from: c */
    public int f48650c = 1;

    /* renamed from: d */
    public int f48651d = 20;

    /* renamed from: e */
    public boolean f48652e = false;

    /* renamed from: b */
    public AbstractC18820c f48649b = new C18821d();

    public FAQSearchPresenterImpl(AbstractC18843a aVar) {
        this.f48648a = aVar;
    }

    /* renamed from: a */
    public void m25366a(String str, String str2) {
        if (this.f48650c == 1) {
            ((FAQMaterialSearchView) this.f48648a).m25332a();
        }
        ((C18821d) this.f48649b).m14673a(str, str2, this.f48650c, this.f48651d, new RequestCallback() { // from class: com.toad.jccustomer.presenter.FAQSearchPresenterImpl.1
            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onFailure(int i, String str3, ResponseBean responseBean) {
                final FAQMaterialSearchView fAQMaterialSearchView = (FAQMaterialSearchView) FAQSearchPresenterImpl.this.f48648a;
                Activity activity = fAQMaterialSearchView.f48741s;
                if (activity != null && !activity.isFinishing()) {
                    fAQMaterialSearchView.f48741s.runOnUiThread(new Runnable() { // from class: com.toad.jccustomer.view.FAQMaterialSearchView.13
                        @Override // java.lang.Runnable
                        public void run() {
                            FAQMaterialSearchView fAQMaterialSearchView2 = fAQMaterialSearchView;
                            fAQMaterialSearchView2.f48729g.setEmptyView(fAQMaterialSearchView2.f48742t);
                        }
                    });
                }
            }

            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onSuccess(ResponseBean responseBean) {
                final FAQMaterialSearchView fAQMaterialSearchView = (FAQMaterialSearchView) FAQSearchPresenterImpl.this.f48648a;
                Activity activity = fAQMaterialSearchView.f48741s;
                if (activity != null && !activity.isFinishing()) {
                    fAQMaterialSearchView.f48741s.runOnUiThread(new Runnable() { // from class: com.toad.jccustomer.view.FAQMaterialSearchView.12
                        @Override // java.lang.Runnable
                        public void run() {
                            FAQMaterialSearchView fAQMaterialSearchView2 = fAQMaterialSearchView;
                            fAQMaterialSearchView2.f48729g.setEmptyView(fAQMaterialSearchView2.findViewById(C14030R.C14033id.jccore_layout_empty));
                        }
                    });
                }
                final List<ProblemBean> list = (List) new Gson().fromJson(responseBean.getData(), new TypeToken<List<ProblemBean>>() { // from class: com.toad.jccustomer.presenter.FAQSearchPresenterImpl.1.1
                }.getType());
                if (list != null) {
                    ((FAQMaterialSearchView) FAQSearchPresenterImpl.this.f48648a).m25327a(list);
                    FAQSearchPresenterImpl fAQSearchPresenterImpl = FAQSearchPresenterImpl.this;
                    boolean z = true;
                    if (fAQSearchPresenterImpl.f48650c == 1) {
                        ((FAQMaterialSearchView) fAQSearchPresenterImpl.f48648a).m25327a(list);
                    } else {
                        final FAQMaterialSearchView fAQMaterialSearchView2 = (FAQMaterialSearchView) fAQSearchPresenterImpl.f48648a;
                        Activity activity2 = fAQMaterialSearchView2.f48741s;
                        if (activity2 != null && !activity2.isFinishing()) {
                            fAQMaterialSearchView2.f48741s.runOnUiThread(new Runnable() { // from class: com.toad.jccustomer.view.FAQMaterialSearchView.15
                                @Override // java.lang.Runnable
                                public void run() {
                                    FAQSearchAdapter fAQSearchAdapter = fAQMaterialSearchView2.f48738p;
                                    fAQSearchAdapter.f48749b.addAll(list);
                                    fAQSearchAdapter.notifyDataSetChanged();
                                }
                            });
                        }
                    }
                    FAQSearchPresenterImpl fAQSearchPresenterImpl2 = FAQSearchPresenterImpl.this;
                    if (list.size() < FAQSearchPresenterImpl.this.f48651d) {
                        z = false;
                    }
                    fAQSearchPresenterImpl2.f48652e = z;
                }
            }
        });
    }
}
