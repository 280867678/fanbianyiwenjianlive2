package e.t.a.h.e;

import android.content.Context;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.ui.view.widget.StateView;
import e.t.a.h.f.g.a1;

/* compiled from: UserGradePresenter.java */
/* loaded from: classes2.dex */
public class i1 extends e.t.a.e.a<a1> {

    /* compiled from: UserGradePresenter.java */
    /* loaded from: classes2.dex */
    public class a implements ResultCallBack<UserEntity> {
        public a() {
        }

        /* renamed from: a */
        public void onSuccess(UserEntity userEntity) {
            if (userEntity != null) {
                ((a1) i1.this.e()).a(userEntity);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
        }
    }

    public i1(Context context, a1 a1Var) {
        super(context, a1Var);
    }

    public void a(StateView stateView, boolean z) {
        a(this.f11813a.getUserInfoService(new RequestParams().getUserIdByIdParams()), new HttpRxObserver(c(), new a(), stateView, z));
    }
}
