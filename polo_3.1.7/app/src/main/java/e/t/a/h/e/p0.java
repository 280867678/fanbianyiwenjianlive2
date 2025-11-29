package e.t.a.h.e;

import android.content.Context;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.MyAccountEntity;
import com.slzhibo.library.model.NobilityEntity;
import com.slzhibo.library.ui.view.widget.StateView;
import e.t.a.h.f.g.j0;
import java.util.Collections;
import java.util.List;

/* compiled from: NobilityOpenOrderPresenter.java */
/* loaded from: classes2.dex */
public class p0 extends e.t.a.e.a<j0> {

    /* compiled from: NobilityOpenOrderPresenter.java */
    /* loaded from: classes2.dex */
    public class a implements ResultCallBack<List<NobilityEntity>> {
        public a() {
        }

        /* renamed from: a */
        public void onSuccess(List<NobilityEntity> list) {
            if (list != null) {
                Collections.reverse(list);
                ((j0) p0.this.e()).n(list);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            ((j0) p0.this.e()).i();
        }
    }

    /* compiled from: NobilityOpenOrderPresenter.java */
    /* loaded from: classes2.dex */
    public class b implements ResultCallBack<MyAccountEntity> {
        public b() {
        }

        /* renamed from: a */
        public void onSuccess(MyAccountEntity myAccountEntity) {
            if (myAccountEntity == null) {
                ((j0) p0.this.e()).b();
            } else {
                ((j0) p0.this.e()).a(myAccountEntity);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            ((j0) p0.this.e()).b();
        }
    }

    /* compiled from: NobilityOpenOrderPresenter.java */
    /* loaded from: classes2.dex */
    public class c implements ResultCallBack<MyAccountEntity> {
        public c() {
        }

        /* renamed from: a */
        public void onSuccess(MyAccountEntity myAccountEntity) {
            if (myAccountEntity != null) {
                ((j0) p0.this.e()).a(myAccountEntity.getAccountBalance());
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            ((j0) p0.this.e()).g(i2);
        }
    }

    public p0(Context context, j0 j0Var) {
        super(context, j0Var);
    }

    public void i() {
        a(this.f11813a.getQueryBalanceService(new RequestParams().getDefaultParams()), new HttpRxObserver(c(), new b()));
    }

    public void a(StateView stateView, boolean z) {
        a(this.f11813a.getNobilityListService(new RequestParams().getDefaultParams()), new HttpRxObserver(c(), new a(), stateView, z));
    }

    public void a(String str, String str2, String str3, String str4) {
        a(this.f11813a.getNobilityBuyService(new RequestParams().getNobilityBuyParams(str, str2, str3, str4)), new HttpRxObserver(c(), new c(), true));
    }
}
