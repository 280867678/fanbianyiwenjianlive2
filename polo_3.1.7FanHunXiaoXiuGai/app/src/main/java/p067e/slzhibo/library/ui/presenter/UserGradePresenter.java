package p067e.slzhibo.library.ui.presenter;

import android.content.Context;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.ui.view.widget.StateView;
import p067e.slzhibo.library.base.BasePresenter;
import p067e.slzhibo.library.ui.view.iview.IUserGradeView;

/* renamed from: e.t.a.h.e.i1 */
/* loaded from: classes2.dex */
public class UserGradePresenter extends BasePresenter<IUserGradeView> {

    /* compiled from: UserGradePresenter.java */
    /* renamed from: e.t.a.h.e.i1$a */
    /* loaded from: classes2.dex */
    public class C5372a implements ResultCallBack<UserEntity> {
        public C5372a() {
        }

        /* renamed from: a */
        public void onSuccess(UserEntity userEntity) {
            if (userEntity != null) {
                ((IUserGradeView) UserGradePresenter.this.m4430e()).mo3172a(userEntity);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
        }
    }

    public UserGradePresenter(Context context, IUserGradeView a1Var) {
        super(context, a1Var);
    }

    /* renamed from: a */
    public void m3881a(StateView stateView, boolean z) {
        m4435a(this.f17605a.getUserInfoService(new RequestParams().getUserIdByIdParams()), new HttpRxObserver(m4432c(), new C5372a(), stateView, z));
    }
}
