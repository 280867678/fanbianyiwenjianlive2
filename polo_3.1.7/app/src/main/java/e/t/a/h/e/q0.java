package e.t.a.h.e;

import android.content.Context;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.NobilityEntity;
import com.slzhibo.library.ui.view.widget.StateView;
import e.t.a.h.f.g.l0;
import java.util.List;

/* compiled from: NobilityOpenPresenter.java */
/* loaded from: classes2.dex */
public class q0 extends e.t.a.e.a<l0> {

    /* compiled from: NobilityOpenPresenter.java */
    /* loaded from: classes2.dex */
    public class a implements ResultCallBack<List<NobilityEntity>> {
        public a() {
        }

        /* renamed from: a */
        public void onSuccess(List<NobilityEntity> list) {
            if (list != null) {
                ((l0) q0.this.e()).j(list);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            ((l0) q0.this.e()).O();
        }
    }

    public q0(Context context, l0 l0Var) {
        super(context, l0Var);
    }

    public void a(StateView stateView) {
        a(this.f11813a.getNobilityListService(new RequestParams().getDefaultParams()), new HttpRxObserver(c(), (ResultCallBack) new a(), stateView, true));
    }
}
