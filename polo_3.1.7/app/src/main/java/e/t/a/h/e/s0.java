package e.t.a.h.e;

import android.content.Context;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.MyNobilityEntity;
import com.slzhibo.library.ui.view.widget.StateView;
import e.t.a.h.f.g.m0;

/* compiled from: NobilityPrivilegePresenter.java */
/* loaded from: classes2.dex */
public class s0 extends e.t.a.e.a<m0> {

    /* compiled from: NobilityPrivilegePresenter.java */
    /* loaded from: classes2.dex */
    public class a implements ResultCallBack<MyNobilityEntity> {
        public a() {
        }

        /* renamed from: a */
        public void onSuccess(MyNobilityEntity myNobilityEntity) {
            if (myNobilityEntity != null) {
                ((m0) s0.this.e()).b(myNobilityEntity);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            ((m0) s0.this.e()).f();
        }
    }

    /* compiled from: NobilityPrivilegePresenter.java */
    /* loaded from: classes2.dex */
    public class b implements ResultCallBack<Object> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ boolean f12608a;

        public b(boolean z) {
            this.f12608a = z;
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            ((m0) s0.this.e()).f(str);
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            if (obj != null) {
                ((m0) s0.this.e()).c(this.f12608a);
            }
        }
    }

    public s0(Context context, m0 m0Var) {
        super(context, m0Var);
    }

    public void a(StateView stateView) {
        a(this.f11813a.getMyNobilityService(new RequestParams().getDefaultParams()), new HttpRxObserver(c(), (ResultCallBack) new a(), stateView, true));
    }

    public void a(boolean z) {
        a(this.f11813a.getEnterHideService(new RequestParams().getNobilityEnterHideParams(z)), new HttpRxObserver(c(), new b(z)));
    }
}
