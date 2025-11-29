package p067e.slzhibo.library.ui.presenter;

import android.content.Context;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.MyAccountEntity;
import com.slzhibo.library.model.NobilityEntity;
import com.slzhibo.library.ui.view.widget.StateView;
import java.util.Collections;
import java.util.List;
import p067e.slzhibo.library.base.BasePresenter;
import p067e.slzhibo.library.ui.view.iview.INobilityOpenOrderView;

/* renamed from: e.t.a.h.e.p0 */
/* loaded from: classes2.dex */
public class NobilityOpenOrderPresenter extends BasePresenter<INobilityOpenOrderView> {

    /* compiled from: NobilityOpenOrderPresenter.java */
    /* renamed from: e.t.a.h.e.p0$a */
    /* loaded from: classes2.dex */
    public class C5425a implements ResultCallBack<List<NobilityEntity>> {
        public C5425a() {
        }

        /* renamed from: a */
        public void onSuccess(List<NobilityEntity> list) {
            if (list != null) {
                Collections.reverse(list);
                ((INobilityOpenOrderView) NobilityOpenOrderPresenter.this.m4430e()).mo3099n(list);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            ((INobilityOpenOrderView) NobilityOpenOrderPresenter.this.m4430e()).mo3100i();
        }
    }

    /* compiled from: NobilityOpenOrderPresenter.java */
    /* renamed from: e.t.a.h.e.p0$b */
    /* loaded from: classes2.dex */
    public class C5426b implements ResultCallBack<MyAccountEntity> {
        public C5426b() {
        }

        /* renamed from: a */
        public void onSuccess(MyAccountEntity myAccountEntity) {
            if (myAccountEntity == null) {
                ((INobilityOpenOrderView) NobilityOpenOrderPresenter.this.m4430e()).mo3102b();
            } else {
                ((INobilityOpenOrderView) NobilityOpenOrderPresenter.this.m4430e()).mo3104a(myAccountEntity);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            ((INobilityOpenOrderView) NobilityOpenOrderPresenter.this.m4430e()).mo3102b();
        }
    }

    /* compiled from: NobilityOpenOrderPresenter.java */
    /* renamed from: e.t.a.h.e.p0$c */
    /* loaded from: classes2.dex */
    public class C5427c implements ResultCallBack<MyAccountEntity> {
        public C5427c() {
        }

        /* renamed from: a */
        public void onSuccess(MyAccountEntity myAccountEntity) {
            if (myAccountEntity != null) {
                ((INobilityOpenOrderView) NobilityOpenOrderPresenter.this.m4430e()).mo3103a(myAccountEntity.getAccountBalance());
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            ((INobilityOpenOrderView) NobilityOpenOrderPresenter.this.m4430e()).mo3101g(i);
        }
    }

    public NobilityOpenOrderPresenter(Context context, INobilityOpenOrderView j0Var) {
        super(context, j0Var);
    }

    /* renamed from: i */
    public void m3713i() {
        m4435a(this.f17605a.getQueryBalanceService(new RequestParams().getDefaultParams()), new HttpRxObserver(m4432c(), new C5426b()));
    }

    /* renamed from: a */
    public void m3722a(StateView stateView, boolean z) {
        m4435a(this.f17605a.getNobilityListService(new RequestParams().getDefaultParams()), new HttpRxObserver(m4432c(), new C5425a(), stateView, z));
    }

    /* renamed from: a */
    public void m3720a(String str, String str2, String str3, String str4) {
        m4435a(this.f17605a.getNobilityBuyService(new RequestParams().getNobilityBuyParams(str, str2, str3, str4)), new HttpRxObserver(m4432c(), new C5427c(), true));
    }
}
