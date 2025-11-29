package com.toad.jccustomer.presenter;

import android.widget.LinearLayout;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.http.RequestCallback;
import co.tinode.tinodesdk.http.ResponseBean;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.toad.jccustomer.bean.OrderWorkBean;
import com.toad.jccustomer.presenter.FeedbackDetailPresenterImpl;
import com.toad.jccustomer.view.FeedbackDetailActivity;
import com.xiaomi.mipush.sdk.C16737c;
import java.util.ArrayList;
import p477jc.customer.p480b.AbstractC18818a;
import p477jc.customer.p480b.C18819b;
import p477jc.customer.p481c.AbstractC18833d;
import p477jc.customer.p482d.AbstractC18845c;

/* loaded from: classes5.dex */
public class FeedbackDetailPresenterImpl implements AbstractC18833d {

    /* renamed from: a */
    public AbstractC18818a f48653a = new C18819b();

    /* renamed from: b */
    public AbstractC18845c f48654b;

    /* renamed from: c */
    public String f48655c;

    /* renamed from: d */
    public OrderWorkBean f48656d;

    public FeedbackDetailPresenterImpl(AbstractC18845c cVar, String str) {
        this.f48655c = str;
        this.f48654b = cVar;
        m25365a();
    }

    /* renamed from: a */
    public void m25365a() {
        if (!JCCoreHttpInterface.isNull(this.f48655c)) {
            FeedbackDetailActivity feedbackDetailActivity = (FeedbackDetailActivity) this.f48654b;
            if (feedbackDetailActivity != null) {
                feedbackDetailActivity.runOnUiThread(new FeedbackDetailActivity.RunnableC141903(true));
                ((C18819b) this.f48653a).m14677a(this.f48655c, new RequestCallback() { // from class: com.toad.jccustomer.presenter.FeedbackDetailPresenterImpl.1
                    @Override // co.tinode.tinodesdk.http.RequestCallback
                    public void onFailure(int i, String str, ResponseBean responseBean) {
                        final FeedbackDetailActivity feedbackDetailActivity2 = (FeedbackDetailActivity) FeedbackDetailPresenterImpl.this.f48654b;
                        if (feedbackDetailActivity2 != null) {
                            feedbackDetailActivity2.runOnUiThread(new Runnable() { // from class: com.toad.jccustomer.view.FeedbackDetailActivity.4
                                @Override // java.lang.Runnable
                                public void run() {
                                    int i2 = 8;
                                    if (feedbackDetailActivity2.f48776k.getVisibility() == 0) {
                                        feedbackDetailActivity2.f48776k.setVisibility(8);
                                    }
                                    LinearLayout linearLayout = feedbackDetailActivity2.f48774i;
                                    if (r2) {
                                        i2 = 0;
                                    }
                                    linearLayout.setVisibility(i2);
                                }
                            });
                            return;
                        }
                        throw null;
                    }

                    @Override // co.tinode.tinodesdk.http.RequestCallback
                    public void onSuccess(ResponseBean responseBean) {
                        FeedbackDetailActivity feedbackDetailActivity2 = (FeedbackDetailActivity) FeedbackDetailPresenterImpl.this.f48654b;
                        if (feedbackDetailActivity2 != null) {
                            feedbackDetailActivity2.runOnUiThread(new FeedbackDetailActivity.RunnableC141903(false));
                            FeedbackDetailPresenterImpl.this.f48656d = (OrderWorkBean) new Gson().fromJson(responseBean.getData(), new TypeToken<OrderWorkBean>() { // from class: com.toad.jccustomer.presenter.FeedbackDetailPresenterImpl.1.1
                            }.getType());
                            final FeedbackDetailActivity feedbackDetailActivity3 = (FeedbackDetailActivity) FeedbackDetailPresenterImpl.this.f48654b;
                            if (feedbackDetailActivity3 != null) {
                                feedbackDetailActivity3.runOnUiThread(new Runnable() { // from class: com.toad.jccustomer.view.FeedbackDetailActivity.2
                                    @Override // java.lang.Runnable
                                    public void run() {
                                        FeedbackDetailActivity feedbackDetailActivity4 = feedbackDetailActivity3;
                                        OrderWorkBean orderWorkBean = ((FeedbackDetailPresenterImpl) feedbackDetailActivity4.f48772g).f48656d;
                                        if (orderWorkBean != null) {
                                            feedbackDetailActivity4.f48771f.setText("" + orderWorkBean.getProblemCategoryName());
                                            feedbackDetailActivity3.f48766a.setText("" + orderWorkBean.getProblemTitle());
                                            feedbackDetailActivity3.f48767b.setText("" + orderWorkBean.getProblemRemark());
                                            String problemImageUrl = orderWorkBean.getProblemImageUrl();
                                            if (JCCoreHttpInterface.isNull(problemImageUrl)) {
                                                feedbackDetailActivity3.f48777l.setVisibility(8);
                                                return;
                                            }
                                            String[] split = problemImageUrl.split(C16737c.f52602r);
                                            ArrayList<String> arrayList = new ArrayList<>();
                                            for (String str : split) {
                                                arrayList.add(str);
                                            }
                                            FeedbackImageDetailAdapter feedbackImageDetailAdapter = feedbackDetailActivity3.f48770e;
                                            if (feedbackImageDetailAdapter != null) {
                                                feedbackImageDetailAdapter.f48782a.clear();
                                                feedbackImageDetailAdapter.f48782a = arrayList;
                                                feedbackImageDetailAdapter.notifyDataSetChanged();
                                                feedbackDetailActivity3.f48777l.setVisibility(0);
                                                return;
                                            }
                                            throw null;
                                        }
                                    }
                                });
                                return;
                            }
                            throw null;
                        }
                        throw null;
                    }
                });
                return;
            }
            throw null;
        }
    }
}
