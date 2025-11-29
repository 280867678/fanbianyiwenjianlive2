package p067e.slzhibo.library.ui.presenter;

import android.content.Context;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.MyAccountEntity;
import com.slzhibo.library.ui.view.widget.StateView;
import p067e.slzhibo.library.base.BasePresenter;
import p067e.slzhibo.library.ui.view.iview.IMyAccountView;

/* renamed from: e.t.a.h.e.j0 */
/* loaded from: classes2.dex */
public class MyAccountPresenter extends BasePresenter<IMyAccountView> {

    /* compiled from: MyAccountPresenter.java */
    /* renamed from: e.t.a.h.e.j0$a */
    /* loaded from: classes2.dex */
    public class C5374a implements ResultCallBack<MyAccountEntity> {
        public C5374a() {
        }

        /* renamed from: a */
        public void onSuccess(MyAccountEntity myAccountEntity) {
            if (myAccountEntity == null) {
                ((IMyAccountView) MyAccountPresenter.this.m4430e()).mo3154b();
            } else {
                ((IMyAccountView) MyAccountPresenter.this.m4430e()).mo3155a(myAccountEntity);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            ((IMyAccountView) MyAccountPresenter.this.m4430e()).mo3154b();
        }
    }

    public MyAccountPresenter(Context context, IMyAccountView d0Var) {
        super(context, d0Var);
    }

    /* renamed from: a */
    public void m3875a(StateView stateView) {
        m4435a(this.f17605a.getQueryBalanceService(new RequestParams().getDefaultParams()), new HttpRxObserver(m4432c(), (ResultCallBack) new C5374a(), stateView, true));
    }
}
