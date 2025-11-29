package e.t.a.h.e;

import android.content.Context;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.model.NobilityRecommendHistoryEntity;
import com.slzhibo.library.ui.view.widget.StateView;
import e.t.a.h.f.g.n0;

/* compiled from: NobilityRecommendHistoryPresenter.java */
/* loaded from: classes2.dex */
public class t0 extends e.t.a.e.a<n0> {

    /* compiled from: NobilityRecommendHistoryPresenter.java */
    /* loaded from: classes2.dex */
    public class a implements ResultCallBack<HttpResultPageModel<NobilityRecommendHistoryEntity>> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ boolean f12611a;

        public a(boolean z) {
            this.f12611a = z;
        }

        /* renamed from: a */
        public void onSuccess(HttpResultPageModel<NobilityRecommendHistoryEntity> httpResultPageModel) {
            if (httpResultPageModel != null) {
                ((n0) t0.this.e()).a(httpResultPageModel.dataList, httpResultPageModel.isMorePage(), this.f12611a);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            ((n0) t0.this.e()).a(this.f12611a);
        }
    }

    public t0(Context context, n0 n0Var) {
        super(context, n0Var);
    }

    public void a(StateView stateView, int i2, boolean z, boolean z2) {
        a(this.f11813a.getNobilityRecommendListtService(new RequestParams().getPageListParams(i2)), new HttpRxObserver(c(), new a(z2), stateView, z));
    }
}
