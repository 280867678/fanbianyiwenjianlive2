package e.t.a.h.e;

import android.content.Context;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.model.NobilityOpenRecordEntity;
import com.slzhibo.library.ui.view.widget.StateView;
import e.t.a.h.f.g.k0;

/* compiled from: NobilityOpenRecordPresenter.java */
/* loaded from: classes2.dex */
public class r0 extends e.t.a.e.a<k0> {

    /* compiled from: NobilityOpenRecordPresenter.java */
    /* loaded from: classes2.dex */
    public class a implements ResultCallBack<HttpResultPageModel<NobilityOpenRecordEntity>> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ boolean f12598a;

        public a(boolean z) {
            this.f12598a = z;
        }

        /* renamed from: a */
        public void onSuccess(HttpResultPageModel<NobilityOpenRecordEntity> httpResultPageModel) {
            if (httpResultPageModel != null) {
                ((k0) r0.this.e()).a(httpResultPageModel.dataList, httpResultPageModel.isMorePage(), this.f12598a);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            ((k0) r0.this.e()).a(this.f12598a);
        }
    }

    public r0(Context context, k0 k0Var) {
        super(context, k0Var);
    }

    public void a(StateView stateView, int i2, boolean z, boolean z2) {
        a(this.f11813a.getNobilityOpenRecordListService(new RequestParams().getPageListParams(i2)), new HttpRxObserver(c(), new a(z2), stateView, z));
    }
}
