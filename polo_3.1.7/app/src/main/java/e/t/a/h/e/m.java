package e.t.a.h.e;

import android.content.Context;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.model.AppealHistoryEntity;
import com.slzhibo.library.ui.view.widget.StateView;
import e.t.a.h.f.g.f;

/* compiled from: AppealHistoryPresenter.java */
/* loaded from: classes2.dex */
public class m extends e.t.a.e.a<f> {

    /* compiled from: AppealHistoryPresenter.java */
    /* loaded from: classes2.dex */
    public class a implements ResultCallBack<HttpResultPageModel<AppealHistoryEntity>> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ boolean f12537a;

        public a(boolean z) {
            this.f12537a = z;
        }

        /* renamed from: a */
        public void onSuccess(HttpResultPageModel<AppealHistoryEntity> httpResultPageModel) {
            if (httpResultPageModel != null) {
                ((f) m.this.e()).a(httpResultPageModel.dataList, httpResultPageModel.isMorePage(), this.f12537a);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            ((f) m.this.e()).a(this.f12537a);
        }
    }

    public m(Context context, f fVar) {
        super(context, fVar);
    }

    public void a(StateView stateView, int i2, boolean z, boolean z2) {
        a(this.f11813a.getAppealListService(new RequestParams().getPageListParams(i2)), new HttpRxObserver(c(), new a(z2), stateView, z));
    }
}
