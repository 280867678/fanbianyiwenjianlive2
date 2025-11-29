package co.tinode.tindroid.presenter;

import co.tinode.tindroid.JCUIInterface;
import co.tinode.tindroid.WalletActivity;
import co.tinode.tindroid.bean.WalletInfoBean;
import co.tinode.tinodesdk.http.RequestCallback;
import co.tinode.tinodesdk.http.ResponseBean;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.List;
import p477jc.mall.p487e.AbstractC18993j;
import p477jc.mall.p488f.AbstractC19001h;

/* loaded from: classes2.dex */
public class WalletPresenterImpl implements AbstractC18993j {

    /* renamed from: a */
    public AbstractC19001h f3931a;

    public WalletPresenterImpl(AbstractC19001h hVar) {
        this.f3931a = hVar;
    }

    /* renamed from: a */
    public void m68479a() {
        ((WalletActivity) this.f3931a).m68517a(1);
        WalletActivity walletActivity = (WalletActivity) this.f3931a;
        if (walletActivity != null) {
            walletActivity.runOnUiThread(new WalletActivity.RunnableC15473(null));
            JCUIInterface.getInstance().jcWalletInfo(new RequestCallback() { // from class: co.tinode.tindroid.presenter.WalletPresenterImpl.1
                @Override // co.tinode.tinodesdk.http.RequestCallback
                public void onFailure(int i, String str, ResponseBean responseBean) {
                    ((WalletActivity) WalletPresenterImpl.this.f3931a).m68517a(2);
                }

                @Override // co.tinode.tinodesdk.http.RequestCallback
                public void onSuccess(ResponseBean responseBean) {
                    WalletActivity walletActivity2;
                    int i;
                    List list = (List) new Gson().fromJson(responseBean.getData(), new TypeToken<List<WalletInfoBean>>() { // from class: co.tinode.tindroid.presenter.WalletPresenterImpl.1.1
                    }.getType());
                    WalletActivity walletActivity3 = (WalletActivity) WalletPresenterImpl.this.f3931a;
                    if (walletActivity3 != null) {
                        walletActivity3.runOnUiThread(new WalletActivity.RunnableC15473(list));
                        if (list.size() < 1) {
                            walletActivity2 = (WalletActivity) WalletPresenterImpl.this.f3931a;
                            i = 3;
                        } else {
                            walletActivity2 = (WalletActivity) WalletPresenterImpl.this.f3931a;
                            i = 0;
                        }
                        walletActivity2.m68517a(i);
                        return;
                    }
                    throw null;
                }
            });
            return;
        }
        throw null;
    }
}
