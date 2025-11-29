package co.tinode.tindroid.presenter;

import co.tinode.tindroid.CashOutActivity;
import co.tinode.tindroid.JCUIInterface;
import co.tinode.tindroid.bean.CurrencyBean;
import co.tinode.tindroid.bean.RateBean;
import co.tinode.tindroid.bean.WalletInfoBean;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.JCCoreInterface;
import co.tinode.tinodesdk.http.RequestCallback;
import co.tinode.tinodesdk.http.ResponseBean;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.Iterator;
import java.util.List;
import p477jc.mall.p487e.AbstractC18984a;
import p477jc.mall.p488f.AbstractC18995b;

/* loaded from: classes2.dex */
public class CashOutPresenterImpl implements AbstractC18984a {

    /* renamed from: a */
    public WalletInfoBean f3873a;

    /* renamed from: b */
    public double f3874b = 0.0d;

    /* renamed from: c */
    public String f3875c = null;

    /* renamed from: d */
    public AbstractC18995b f3876d;

    /* renamed from: e */
    public CurrencyBean f3877e;

    public CashOutPresenterImpl(WalletInfoBean walletInfoBean, AbstractC18995b bVar) {
        this.f3873a = walletInfoBean;
        this.f3876d = bVar;
    }

    /* renamed from: a */
    public void m68515a() {
        this.f3874b = 0.0d;
        ((CashOutActivity) this.f3876d).m68590b(1);
        JCUIInterface.getInstance().jcCurrencyList(new RequestCallback() { // from class: co.tinode.tindroid.presenter.CashOutPresenterImpl.1
            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onFailure(int i, String str, ResponseBean responseBean) {
                ((CashOutActivity) CashOutPresenterImpl.this.f3876d).m68590b(2);
            }

            @Override // co.tinode.tinodesdk.http.RequestCallback
            public void onSuccess(ResponseBean responseBean) {
                CashOutPresenterImpl.this.f3875c = responseBean.getSourceString("rmbId");
                Iterator it2 = ((List) new Gson().fromJson(responseBean.getSourceString("list"), new TypeToken<List<RateBean>>() { // from class: co.tinode.tindroid.presenter.CashOutPresenterImpl.1.1
                }.getType())).iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    RateBean rateBean = (RateBean) it2.next();
                    if (rateBean.getTargetId() == CashOutPresenterImpl.this.f3873a.getCurrencyId()) {
                        if (!JCCoreHttpInterface.isNull(rateBean.getRate())) {
                            CashOutPresenterImpl.this.f3874b = JCCoreInterface.bigDecimalFormat(1.0d / Double.parseDouble(rateBean.getRate()), 2, 1);
                        }
                    }
                }
                CashOutPresenterImpl cashOutPresenterImpl = CashOutPresenterImpl.this;
                if (cashOutPresenterImpl.f3874b <= 0.0d || JCCoreHttpInterface.isNull(cashOutPresenterImpl.f3875c)) {
                    ((CashOutActivity) CashOutPresenterImpl.this.f3876d).m68590b(2);
                } else {
                    ((CashOutActivity) CashOutPresenterImpl.this.f3876d).m68590b(0);
                }
            }
        });
    }
}
