package com.toad.jccustomer.presenter;

import co.tinode.tinodesdk.http.RequestCallback;
import co.tinode.tinodesdk.http.ResponseBean;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.toad.jccustomer.bean.ProblemBean;
import com.toad.jccustomer.view.ProblemListActivity;
import java.util.List;
import p477jc.customer.p480b.AbstractC18820c;
import p477jc.customer.p480b.C18821d;
import p477jc.customer.p481c.AbstractC18840k;
import p477jc.customer.p482d.AbstractC18850h;

/* loaded from: classes5.dex */
public class ProblemPresenterImpl implements AbstractC18840k {

    /* renamed from: a */
    public AbstractC18850h f48690a;

    /* renamed from: c */
    public int f48692c = 1;

    /* renamed from: d */
    public int f48693d = 20;

    /* renamed from: e */
    public boolean f48694e = false;

    /* renamed from: b */
    public AbstractC18820c f48691b = new C18821d();

    public ProblemPresenterImpl(AbstractC18850h hVar) {
        this.f48690a = hVar;
    }

    /* renamed from: a */
    public void m25341a(String str, String str2) {
        if (this.f48692c == 1) {
            final ProblemListActivity problemListActivity = (ProblemListActivity) this.f48690a;
            if (problemListActivity != null) {
                problemListActivity.runOnUiThread(new Runnable() { // from class: com.toad.jccustomer.view.ProblemListActivity.7
                    @Override // java.lang.Runnable
                    public void run() {
                        FAQAdapter fAQAdapter = problemListActivity.f48871e;
                        fAQAdapter.f48720b.clear();
                        fAQAdapter.notifyDataSetChanged();
                    }
                });
                ((ProblemListActivity) this.f48690a).m25290b(1);
            } else {
                throw null;
            }
        }
        ((C18821d) this.f48691b).m14673a(str, str2, this.f48692c, this.f48693d, new RequestCallback() { // from class: com.toad.jccustomer.presenter.ProblemPresenterImpl.1
            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onFailure(int i, String str3, ResponseBean responseBean) {
                ((ProblemListActivity) ProblemPresenterImpl.this.f48690a).m25290b(2);
            }

            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onSuccess(ResponseBean responseBean) {
                final List list = (List) new Gson().fromJson(responseBean.getData(), new TypeToken<List<ProblemBean>>() { // from class: com.toad.jccustomer.presenter.ProblemPresenterImpl.1.1
                }.getType());
                if (list != null) {
                    ProblemPresenterImpl problemPresenterImpl = ProblemPresenterImpl.this;
                    boolean z = false;
                    if (problemPresenterImpl.f48692c == 1) {
                        final ProblemListActivity problemListActivity2 = (ProblemListActivity) problemPresenterImpl.f48690a;
                        if (problemListActivity2 != null) {
                            problemListActivity2.runOnUiThread(new Runnable() { // from class: com.toad.jccustomer.view.ProblemListActivity.5
                                @Override // java.lang.Runnable
                                public void run() {
                                    int i;
                                    ProblemListActivity problemListActivity3;
                                    FAQAdapter fAQAdapter = problemListActivity2.f48871e;
                                    List list2 = list;
                                    fAQAdapter.f48720b.clear();
                                    fAQAdapter.f48720b.addAll(list2);
                                    fAQAdapter.notifyDataSetChanged();
                                    if (list.size() < 20) {
                                        problemListActivity3 = problemListActivity2;
                                        i = -1;
                                    } else {
                                        problemListActivity3 = problemListActivity2;
                                        i = 2;
                                    }
                                    problemListActivity3.m25291a(i);
                                }
                            });
                            if (list.size() < 1) {
                                ((ProblemListActivity) ProblemPresenterImpl.this.f48690a).m25290b(3);
                            } else {
                                ((ProblemListActivity) ProblemPresenterImpl.this.f48690a).m25290b(0);
                            }
                        } else {
                            throw null;
                        }
                    } else {
                        final ProblemListActivity problemListActivity3 = (ProblemListActivity) problemPresenterImpl.f48690a;
                        if (problemListActivity3 != null) {
                            problemListActivity3.runOnUiThread(new Runnable() { // from class: com.toad.jccustomer.view.ProblemListActivity.6
                                @Override // java.lang.Runnable
                                public void run() {
                                    FAQAdapter fAQAdapter = problemListActivity3.f48871e;
                                    fAQAdapter.f48720b.addAll(list);
                                    fAQAdapter.notifyDataSetChanged();
                                }
                            });
                            ((ProblemListActivity) ProblemPresenterImpl.this.f48690a).m25290b(0);
                        } else {
                            throw null;
                        }
                    }
                    ProblemPresenterImpl problemPresenterImpl2 = ProblemPresenterImpl.this;
                    if (list.size() >= ProblemPresenterImpl.this.f48693d) {
                        z = true;
                    }
                    problemPresenterImpl2.f48694e = z;
                }
            }
        });
    }
}
