package e.t.a.h.e;

import android.content.Context;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.MyAccountEntity;
import com.slzhibo.library.ui.view.widget.StateView;
import e.t.a.h.f.g.d0;

/* compiled from: MyAccountPresenter.java */
/* loaded from: classes2.dex */
public class j0 extends e.t.a.e.a<d0> {

    /* compiled from: MyAccountPresenter.java */
    /* loaded from: classes2.dex */
    public class a implements ResultCallBack<MyAccountEntity> {
        public a() {
        }

        /* renamed from: a */
        public void onSuccess(MyAccountEntity myAccountEntity) {
            if (myAccountEntity == null) {
                ((d0) j0.this.e()).b();
            } else {
                ((d0) j0.this.e()).a(myAccountEntity);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            ((d0) j0.this.e()).b();
        }
    }

    public j0(Context context, d0 d0Var) {
        super(context, d0Var);
    }

    public void a(StateView stateView) {
        a(this.f11813a.getQueryBalanceService(new RequestParams().getDefaultParams()), new HttpRxObserver(c(), (ResultCallBack) new a(), stateView, true));
    }
}
