package co.tinode.tindroid.presenter;

import android.widget.TextView;
import co.tinode.tindroid.ConvertActivity;
import co.tinode.tindroid.JCUIInterface;
import co.tinode.tindroid.bean.CurrencyBean;
import co.tinode.tindroid.bean.RateBean;
import co.tinode.tindroid.bean.WalletInfoBean;
import co.tinode.tinodesdk.JCCoreInterface;
import co.tinode.tinodesdk.http.RequestCallback;
import co.tinode.tinodesdk.http.ResponseBean;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.Iterator;
import java.util.List;
import p477jc.mall.p487e.AbstractC18985b;
import p477jc.mall.p488f.AbstractC18996c;

/* loaded from: classes2.dex */
public class ConvertPresenterImpl implements AbstractC18985b {

    /* renamed from: a */
    public AbstractC18996c f3878a;

    /* renamed from: b */
    public WalletInfoBean f3879b;

    /* renamed from: c */
    public List<CurrencyBean> f3880c;

    /* renamed from: d */
    public List<RateBean> f3881d;

    /* renamed from: e */
    public CurrencyBean f3882e;

    /* renamed from: f */
    public double f3883f = 0.0d;

    public ConvertPresenterImpl(WalletInfoBean walletInfoBean, AbstractC18996c cVar) {
        this.f3879b = walletInfoBean;
        this.f3878a = cVar;
    }

    /* renamed from: a */
    public void m68514a() {
        this.f3883f = 0.0d;
        ((ConvertActivity) this.f3878a).m68586a(1);
        JCUIInterface.getInstance().jcCurrencyVirtual(new RequestCallback() { // from class: co.tinode.tindroid.presenter.ConvertPresenterImpl.1
            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onFailure(int i, String str, ResponseBean responseBean) {
                ((ConvertActivity) ConvertPresenterImpl.this.f3878a).m68586a(2);
            }

            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onSuccess(ResponseBean responseBean) {
                ConvertActivity convertActivity;
                int i;
                List<RateBean> list;
                String data = responseBean.getData();
                String sourceString = responseBean.getSourceString("list");
                ConvertPresenterImpl.this.f3880c = (List) new Gson().fromJson(data, new TypeToken<List<CurrencyBean>>() { // from class: co.tinode.tindroid.presenter.ConvertPresenterImpl.1.1
                }.getType());
                Iterator<CurrencyBean> it2 = ConvertPresenterImpl.this.f3880c.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    CurrencyBean next = it2.next();
                    if (next.getId() == ConvertPresenterImpl.this.f3879b.getCurrencyId()) {
                        ConvertPresenterImpl.this.f3880c.remove(next);
                        break;
                    }
                }
                ConvertPresenterImpl.this.f3881d = (List) new Gson().fromJson(sourceString, new TypeToken<List<RateBean>>() { // from class: co.tinode.tindroid.presenter.ConvertPresenterImpl.1.2
                }.getType());
                List<CurrencyBean> list2 = ConvertPresenterImpl.this.f3880c;
                if (list2 == null || list2.size() < 1 || (list = ConvertPresenterImpl.this.f3881d) == null || list.size() < 1) {
                    convertActivity = (ConvertActivity) ConvertPresenterImpl.this.f3878a;
                    i = 2;
                } else {
                    convertActivity = (ConvertActivity) ConvertPresenterImpl.this.f3878a;
                    i = 0;
                }
                convertActivity.m68586a(i);
            }
        });
    }

    /* renamed from: a */
    public void m68513a(CharSequence charSequence) {
        if (charSequence.length() < 1) {
            TextView textView = ((ConvertActivity) this.f3878a).f3604j;
            textView.setText("0.00");
            return;
        }
        AbstractC18996c cVar = this.f3878a;
        StringBuilder sb = new StringBuilder();
        sb.append("");
        sb.append(JCCoreInterface.doubleFormat2(Double.parseDouble("" + ((Object) charSequence)) * this.f3883f));
        String sb2 = sb.toString();
        TextView textView2 = ((ConvertActivity) cVar).f3604j;
        textView2.setText("" + sb2);
    }
}
