package co.tinode.tindroid.presenter;

import co.tinode.tindroid.BillActivity;
import co.tinode.tindroid.JCUIInterface;
import co.tinode.tindroid.bean.BillBean;
import co.tinode.tinodesdk.http.RequestCallback;
import co.tinode.tinodesdk.http.ResponseBean;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.List;
import p477jc.mall.p487e.AbstractC18992i;
import p477jc.mall.p488f.AbstractC18994a;

/* loaded from: classes2.dex */
public class RecordPresenterImpl implements AbstractC18992i {

    /* renamed from: a */
    public AbstractC18994a f3925a;

    /* renamed from: b */
    public int f3926b = 1;

    /* renamed from: c */
    public int f3927c = 20;

    /* renamed from: d */
    public boolean f3928d = false;

    /* renamed from: e */
    public boolean f3929e = false;

    /* renamed from: f */
    public long f3930f;

    public RecordPresenterImpl(long j, AbstractC18994a aVar) {
        this.f3930f = -1L;
        this.f3930f = j;
        this.f3925a = aVar;
    }

    /* renamed from: a */
    public void m68481a() {
        if (this.f3926b == 1) {
            ((BillActivity) this.f3925a).m68594b(1);
        }
        this.f3928d = false;
        JCUIInterface.getInstance().jcBillList(this.f3930f, this.f3926b, this.f3927c, new RequestCallback() { // from class: co.tinode.tindroid.presenter.RecordPresenterImpl.1
            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onFailure(int i, String str, ResponseBean responseBean) {
                RecordPresenterImpl.this.f3928d = true;
            }

            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onSuccess(ResponseBean responseBean) {
                final List list = (List) new Gson().fromJson(responseBean.getData(), new TypeToken<List<BillBean>>() { // from class: co.tinode.tindroid.presenter.RecordPresenterImpl.1.1
                }.getType());
                int size = list.size();
                RecordPresenterImpl recordPresenterImpl = RecordPresenterImpl.this;
                if (size >= recordPresenterImpl.f3927c) {
                    recordPresenterImpl.f3929e = true;
                } else {
                    recordPresenterImpl.f3929e = false;
                }
                RecordPresenterImpl recordPresenterImpl2 = RecordPresenterImpl.this;
                if (recordPresenterImpl2.f3926b == 1) {
                    final BillActivity billActivity = (BillActivity) recordPresenterImpl2.f3925a;
                    if (billActivity != null) {
                        billActivity.runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.BillActivity.4
                            @Override // java.lang.Runnable
                            public void run() {
                                BillAdapter billAdapter = billActivity.f3537b;
                                billAdapter.f3547b.clear();
                                billAdapter.notifyDataSetChanged();
                                BillAdapter billAdapter2 = billActivity.f3537b;
                                billAdapter2.f3547b.addAll(list);
                                billAdapter2.notifyDataSetChanged();
                            }
                        });
                        if (list.size() > 0) {
                            ((BillActivity) RecordPresenterImpl.this.f3925a).m68594b(0);
                        } else {
                            ((BillActivity) RecordPresenterImpl.this.f3925a).m68594b(3);
                        }
                    } else {
                        throw null;
                    }
                } else {
                    final BillActivity billActivity2 = (BillActivity) recordPresenterImpl2.f3925a;
                    if (billActivity2 != null) {
                        billActivity2.runOnUiThread(new Runnable() { // from class: co.tinode.tindroid.BillActivity.5
                            @Override // java.lang.Runnable
                            public void run() {
                                BillAdapter billAdapter = billActivity2.f3537b;
                                billAdapter.f3547b.addAll(list);
                                billAdapter.notifyDataSetChanged();
                            }
                        });
                        ((BillActivity) RecordPresenterImpl.this.f3925a).m68594b(0);
                    } else {
                        throw null;
                    }
                }
                RecordPresenterImpl.this.f3928d = true;
            }
        });
    }

    /* renamed from: b */
    public void m68480b() {
        this.f3926b = 1;
        m68481a();
    }
}
