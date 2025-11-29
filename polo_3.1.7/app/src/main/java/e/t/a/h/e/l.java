package e.t.a.h.e;

import android.content.Context;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.AppealInfoEntity;
import com.slzhibo.library.ui.view.widget.StateView;
import e.t.a.h.f.g.e;

/* compiled from: AppealDetailPresenter.java */
/* loaded from: classes2.dex */
public class l extends e.t.a.e.a<e> {

    /* compiled from: AppealDetailPresenter.java */
    /* loaded from: classes2.dex */
    public class a implements ResultCallBack<AppealInfoEntity> {
        public a() {
        }

        /* renamed from: a */
        public void onSuccess(AppealInfoEntity appealInfoEntity) {
            ((e) l.this.e()).a(appealInfoEntity);
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            ((e) l.this.e()).b(i2, str);
        }
    }

    /* compiled from: AppealDetailPresenter.java */
    /* loaded from: classes2.dex */
    public class b implements ResultCallBack<Object> {
        public b() {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            ((e) l.this.e()).L();
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            ((e) l.this.e()).X();
        }
    }

    public l(Context context, e eVar) {
        super(context, eVar);
    }

    public void a(StateView stateView, String str, boolean z) {
        a(this.f11813a.getAppealInfoService(new RequestParams().getAppealInfoParams(str)), new HttpRxObserver(c(), new a(), stateView, z));
    }

    public void a(String str) {
        a(this.f11813a.cancelAppealInfoService(new RequestParams().getAppealInfoParams(str)), new HttpRxObserver(c(), new b()));
    }
}
