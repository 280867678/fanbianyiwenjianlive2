package p067e.slzhibo.library.ui.presenter;

import android.content.Context;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.NobilityEntity;
import com.slzhibo.library.ui.view.widget.StateView;
import java.util.List;
import p067e.slzhibo.library.base.BasePresenter;
import p067e.slzhibo.library.ui.view.iview.INobilityOpenView;

/* renamed from: e.t.a.h.e.q0 */
/* loaded from: classes2.dex */
public class NobilityOpenPresenter extends BasePresenter<INobilityOpenView> {

    /* compiled from: NobilityOpenPresenter.java */
    /* renamed from: e.t.a.h.e.q0$a */
    /* loaded from: classes2.dex */
    public class C5432a implements ResultCallBack<List<NobilityEntity>> {
        public C5432a() {
        }

        /* renamed from: a */
        public void onSuccess(List<NobilityEntity> list) {
            if (list != null) {
                ((INobilityOpenView) NobilityOpenPresenter.this.m4430e()).mo3086j(list);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            ((INobilityOpenView) NobilityOpenPresenter.this.m4430e()).mo3087O();
        }
    }

    public NobilityOpenPresenter(Context context, INobilityOpenView l0Var) {
        super(context, l0Var);
    }

    /* renamed from: a */
    public void m3695a(StateView stateView) {
        m4435a(this.f17605a.getNobilityListService(new RequestParams().getDefaultParams()), new HttpRxObserver(m4432c(), (ResultCallBack) new C5432a(), stateView, true));
    }
}
