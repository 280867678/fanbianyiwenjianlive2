package p067e.slzhibo.library.ui.presenter;

import android.content.Context;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.MyNobilityEntity;
import com.slzhibo.library.ui.view.widget.StateView;
import p067e.slzhibo.library.base.BasePresenter;
import p067e.slzhibo.library.ui.view.iview.INobilityPrivilegeView;

/* renamed from: e.t.a.h.e.s0 */
/* loaded from: classes2.dex */
public class NobilityPrivilegePresenter extends BasePresenter<INobilityPrivilegeView> {

    /* compiled from: NobilityPrivilegePresenter.java */
    /* renamed from: e.t.a.h.e.s0$a */
    /* loaded from: classes2.dex */
    public class C5440a implements ResultCallBack<MyNobilityEntity> {
        public C5440a() {
        }

        /* renamed from: a */
        public void onSuccess(MyNobilityEntity myNobilityEntity) {
            if (myNobilityEntity != null) {
                ((INobilityPrivilegeView) NobilityPrivilegePresenter.this.m4430e()).mo3084b(myNobilityEntity);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            ((INobilityPrivilegeView) NobilityPrivilegePresenter.this.m4430e()).mo3082f();
        }
    }

    /* compiled from: NobilityPrivilegePresenter.java */
    /* renamed from: e.t.a.h.e.s0$b */
    /* loaded from: classes2.dex */
    public class C5441b implements ResultCallBack<Object> {

        /* renamed from: a */
        public final /* synthetic */ boolean f18400a;

        public C5441b(boolean z) {
            this.f18400a = z;
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            ((INobilityPrivilegeView) NobilityPrivilegePresenter.this.m4430e()).mo3081f(str);
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            if (obj != null) {
                ((INobilityPrivilegeView) NobilityPrivilegePresenter.this.m4430e()).mo3083c(this.f18400a);
            }
        }
    }

    public NobilityPrivilegePresenter(Context context, INobilityPrivilegeView m0Var) {
        super(context, m0Var);
    }

    /* renamed from: a */
    public void m3667a(StateView stateView) {
        m4435a(this.f17605a.getMyNobilityService(new RequestParams().getDefaultParams()), new HttpRxObserver(m4432c(), (ResultCallBack) new C5440a(), stateView, true));
    }

    /* renamed from: a */
    public void m3665a(boolean z) {
        m4435a(this.f17605a.getEnterHideService(new RequestParams().getNobilityEnterHideParams(z)), new HttpRxObserver(m4432c(), new C5441b(z)));
    }
}
