package com.toad.jccustomer.presenter;

import android.graphics.Color;
import android.support.p022v7.widget.Toolbar;
import android.widget.TextView;
import co.tinode.tinodesdk.JCCoreApplication;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.JCCoreInterface;
import co.tinode.tinodesdk.http.RequestCallback;
import co.tinode.tinodesdk.http.ResponseBean;
import co.tinode.tinodesdk.p041db.TopicDb;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.toad.jccustomer.bean.ProblemBean;
import com.toad.jccustomer.presenter.ProblemDetailPresenterImpl;
import com.toad.jccustomer.view.ProblemDetailActivity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import p477jc.customer.p480b.AbstractC18826i;
import p477jc.customer.p480b.C18827j;
import p477jc.customer.p481c.AbstractC18839j;
import p477jc.customer.p482d.AbstractC18849g;

/* loaded from: classes5.dex */
public class ProblemDetailPresenterImpl implements AbstractC18839j {

    /* renamed from: a */
    public AbstractC18849g f48688a;

    /* renamed from: b */
    public AbstractC18826i f48689b = new C18827j();

    /* renamed from: com.toad.jccustomer.presenter.ProblemDetailPresenterImpl$1 */
    /* loaded from: classes5.dex */
    public class C141381 extends RequestCallback {
        public C141381() {
        }

        @Override // co.tinode.tinodesdk.http.RequestCallback
        public void onFailure(int i, String str, ResponseBean responseBean) {
            final ProblemDetailActivity problemDetailActivity = (ProblemDetailActivity) ProblemDetailPresenterImpl.this.f48688a;
            if (problemDetailActivity != null) {
                problemDetailActivity.runOnUiThread(new Runnable() { // from class: com.toad.jccustomer.view.ProblemDetailActivity.8
                    @Override // java.lang.Runnable
                    public void run() {
                        ProblemDetailActivity problemDetailActivity2 = problemDetailActivity;
                        problemDetailActivity2.f48852d.setAdapter(problemDetailActivity2.f48853e);
                        ProblemDetailActivity problemDetailActivity3 = problemDetailActivity;
                        problemDetailActivity3.f48852d.setEmptyView(problemDetailActivity3.f48861m);
                    }
                });
                return;
            }
            throw null;
        }

        @Override // co.tinode.tinodesdk.http.RequestCallback
        public void onSuccess(ResponseBean responseBean) {
            ((ProblemDetailActivity) ProblemDetailPresenterImpl.this.f48688a).m25293a();
            final ProblemBean problemBean = (ProblemBean) new Gson().fromJson(responseBean.getData(), new TypeToken<ProblemBean>() { // from class: com.toad.jccustomer.presenter.ProblemDetailPresenterImpl.1.1
            }.getType());
            final ProblemDetailActivity problemDetailActivity = (ProblemDetailActivity) ProblemDetailPresenterImpl.this.f48688a;
            if (problemDetailActivity != null) {
                problemDetailActivity.runOnUiThread(new Runnable() { // from class: com.toad.jccustomer.view.ProblemDetailActivity.9
                    @Override // java.lang.Runnable
                    public void run() {
                        TextView textView;
                        String str;
                        Toolbar toolbar = problemDetailActivity.f48860l;
                        toolbar.setTitle("" + problemBean.getProblemTypeName());
                        ProblemDetailAdapter problemDetailAdapter = problemDetailActivity.f48853e;
                        ProblemBean problemBean2 = problemBean;
                        problemDetailAdapter.f48865c.clear();
                        problemDetailAdapter.f48865c.add(problemBean2);
                        problemDetailAdapter.notifyDataSetChanged();
                        if (problemBean.getIsUseful() == 1) {
                            problemDetailActivity.f48854f.setVisibility(8);
                            problemDetailActivity.f48857i.setVisibility(0);
                            ProblemDetailActivity problemDetailActivity2 = problemDetailActivity;
                            problemDetailActivity2.f48851c.setCompoundDrawables(problemDetailActivity2.f48858j, null, null, null);
                            problemDetailActivity.f48851c.setText("有用   +1");
                            textView = problemDetailActivity.f48851c;
                            str = "#FFAC48";
                        } else if (problemBean.getIsUseful() == 2) {
                            problemDetailActivity.f48854f.setVisibility(8);
                            problemDetailActivity.f48857i.setVisibility(0);
                            ProblemDetailActivity problemDetailActivity3 = problemDetailActivity;
                            problemDetailActivity3.f48851c.setCompoundDrawables(problemDetailActivity3.f48859k, null, null, null);
                            problemDetailActivity.f48851c.setText("无用   +1");
                            textView = problemDetailActivity.f48851c;
                            str = "#999999";
                        } else {
                            problemDetailActivity.f48854f.setVisibility(0);
                            problemDetailActivity.f48857i.setVisibility(8);
                            AbstractC18839j jVar = problemDetailActivity.f48850b;
                            int problemType = problemBean.getProblemType();
                            String id = problemBean.getId();
                            final ProblemDetailPresenterImpl problemDetailPresenterImpl = (ProblemDetailPresenterImpl) jVar;
                            ((ProblemDetailActivity) problemDetailPresenterImpl.f48688a).m25292b();
                            ((C18827j) problemDetailPresenterImpl.f48689b).m14670a("", problemType, id, 1, 10, new RequestCallback() { // from class: com.toad.jccustomer.presenter.ProblemDetailPresenterImpl.2
                                @Override // co.tinode.tinodesdk.http.RequestCallback
                                public void onFailure(int i, String str2, ResponseBean responseBean2) {
                                    AbstractC18849g gVar = ProblemDetailPresenterImpl.this.f48688a;
                                    ArrayList arrayList = new ArrayList();
                                    ProblemDetailActivity problemDetailActivity4 = (ProblemDetailActivity) gVar;
                                    if (problemDetailActivity4 != null) {
                                        problemDetailActivity4.runOnUiThread(new ProblemDetailActivity.RunnableC1427910(arrayList));
                                        ((ProblemDetailActivity) ProblemDetailPresenterImpl.this.f48688a).m25293a();
                                        return;
                                    }
                                    throw null;
                                }

                                @Override // co.tinode.tinodesdk.http.RequestCallback
                                public void onSuccess(ResponseBean responseBean2) {
                                    ((ProblemDetailActivity) ProblemDetailPresenterImpl.this.f48688a).m25293a();
                                    List list = (List) new Gson().fromJson(responseBean2.getData(), new TypeToken<List<ProblemBean>>() { // from class: com.toad.jccustomer.presenter.ProblemDetailPresenterImpl.2.1
                                    }.getType());
                                    if (list != null) {
                                        ProblemDetailActivity problemDetailActivity4 = (ProblemDetailActivity) ProblemDetailPresenterImpl.this.f48688a;
                                        if (problemDetailActivity4 != null) {
                                            problemDetailActivity4.runOnUiThread(new ProblemDetailActivity.RunnableC1427910(list));
                                            return;
                                        }
                                        throw null;
                                    }
                                }
                            });
                        }
                        textView.setTextColor(Color.parseColor(str));
                        AbstractC18839j jVar2 = problemDetailActivity.f48850b;
                        int problemType2 = problemBean.getProblemType();
                        String id2 = problemBean.getId();
                        final ProblemDetailPresenterImpl problemDetailPresenterImpl2 = (ProblemDetailPresenterImpl) jVar2;
                        ((ProblemDetailActivity) problemDetailPresenterImpl2.f48688a).m25292b();
                        ((C18827j) problemDetailPresenterImpl2.f48689b).m14670a("", problemType2, id2, 1, 10, new RequestCallback() { // from class: com.toad.jccustomer.presenter.ProblemDetailPresenterImpl.2
                            @Override // co.tinode.tinodesdk.http.RequestCallback
                            public void onFailure(int i, String str2, ResponseBean responseBean2) {
                                AbstractC18849g gVar = ProblemDetailPresenterImpl.this.f48688a;
                                ArrayList arrayList = new ArrayList();
                                ProblemDetailActivity problemDetailActivity4 = (ProblemDetailActivity) gVar;
                                if (problemDetailActivity4 != null) {
                                    problemDetailActivity4.runOnUiThread(new ProblemDetailActivity.RunnableC1427910(arrayList));
                                    ((ProblemDetailActivity) ProblemDetailPresenterImpl.this.f48688a).m25293a();
                                    return;
                                }
                                throw null;
                            }

                            @Override // co.tinode.tinodesdk.http.RequestCallback
                            public void onSuccess(ResponseBean responseBean2) {
                                ((ProblemDetailActivity) ProblemDetailPresenterImpl.this.f48688a).m25293a();
                                List list = (List) new Gson().fromJson(responseBean2.getData(), new TypeToken<List<ProblemBean>>() { // from class: com.toad.jccustomer.presenter.ProblemDetailPresenterImpl.2.1
                                }.getType());
                                if (list != null) {
                                    ProblemDetailActivity problemDetailActivity4 = (ProblemDetailActivity) ProblemDetailPresenterImpl.this.f48688a;
                                    if (problemDetailActivity4 != null) {
                                        problemDetailActivity4.runOnUiThread(new ProblemDetailActivity.RunnableC1427910(list));
                                        return;
                                    }
                                    throw null;
                                }
                            }
                        });
                    }
                });
                return;
            }
            throw null;
        }
    }

    public ProblemDetailPresenterImpl(AbstractC18849g gVar) {
        this.f48688a = gVar;
    }

    /* renamed from: a */
    public void m25343a(int i, String str, String str2) {
        ((ProblemDetailActivity) this.f48688a).m25292b();
        AbstractC18826i iVar = this.f48689b;
        RequestCallback requestCallback = new RequestCallback() { // from class: com.toad.jccustomer.presenter.ProblemDetailPresenterImpl.3
            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onFailure(int i2, String str3, ResponseBean responseBean) {
                ((ProblemDetailActivity) ProblemDetailPresenterImpl.this.f48688a).m25293a();
                if (((ProblemDetailActivity) ProblemDetailPresenterImpl.this.f48688a) != null) {
                    JCCoreApplication.showJcToast("评价成功");
                    return;
                }
                throw null;
            }

            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onSuccess(ResponseBean responseBean) {
                ((ProblemDetailActivity) ProblemDetailPresenterImpl.this.f48688a).m25293a();
                if (((ProblemDetailActivity) ProblemDetailPresenterImpl.this.f48688a) != null) {
                    JCCoreApplication.showJcToast("评价成功");
                    return;
                }
                throw null;
            }
        };
        C18827j jVar = (C18827j) iVar;
        if (jVar != null) {
            HashMap hashMap = new HashMap();
            hashMap.put("isUseful", Integer.valueOf(i));
            hashMap.put("problemId", str);
            if (!JCCoreHttpInterface.isNull(str2)) {
                hashMap.put("workOrderId", str2);
            }
            hashMap.put(TopicDb.COLUMN_NAME_USERID, Long.valueOf(JCCoreInterface.getInstance().getJcCoreUserData().getId()));
            jVar.getClient().mo7596a(JCCoreHttpInterface.getRequestBody(JCCoreHttpInterface.RequestType.POST, "/application/api/problem/evaluate", hashMap)).mo8430a(requestCallback);
            return;
        }
        throw null;
    }
}
