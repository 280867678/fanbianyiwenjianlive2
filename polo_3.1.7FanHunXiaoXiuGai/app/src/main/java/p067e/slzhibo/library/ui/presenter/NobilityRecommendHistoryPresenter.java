package p067e.slzhibo.library.ui.presenter;

import android.content.Context;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.model.NobilityRecommendHistoryEntity;
import com.slzhibo.library.ui.view.widget.StateView;
import p067e.slzhibo.library.base.BasePresenter;
import p067e.slzhibo.library.ui.view.iview.INobilityRecommendHistoryView;

/* renamed from: e.t.a.h.e.t0 */
/* loaded from: classes2.dex */
public class NobilityRecommendHistoryPresenter extends BasePresenter<INobilityRecommendHistoryView> {

    /* compiled from: NobilityRecommendHistoryPresenter.java */
    /* renamed from: e.t.a.h.e.t0$a */
    /* loaded from: classes2.dex */
    public class C5443a implements ResultCallBack<HttpResultPageModel<NobilityRecommendHistoryEntity>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f18403a;

        public C5443a(boolean z) {
            this.f18403a = z;
        }

        /* renamed from: a */
        public void onSuccess(HttpResultPageModel<NobilityRecommendHistoryEntity> httpResultPageModel) {
            if (httpResultPageModel != null) {
                ((INobilityRecommendHistoryView) NobilityRecommendHistoryPresenter.this.m4430e()).mo3079a(httpResultPageModel.dataList, httpResultPageModel.isMorePage(), this.f18403a);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            ((INobilityRecommendHistoryView) NobilityRecommendHistoryPresenter.this.m4430e()).mo3078a(this.f18403a);
        }
    }

    public NobilityRecommendHistoryPresenter(Context context, INobilityRecommendHistoryView n0Var) {
        super(context, n0Var);
    }

    /* renamed from: a */
    public void m3657a(StateView stateView, int i, boolean z, boolean z2) {
        m4435a(this.f17605a.getNobilityRecommendListtService(new RequestParams().getPageListParams(i)), new HttpRxObserver(m4432c(), new C5443a(z2), stateView, z));
    }
}
