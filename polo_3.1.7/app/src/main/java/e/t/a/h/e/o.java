package e.t.a.h.e;

import android.content.Context;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.model.AwardHistoryEntity;
import com.slzhibo.library.ui.view.widget.StateView;
import e.t.a.h.f.g.h;

/* compiled from: AwardHistoryPresenter.java */
/* loaded from: classes2.dex */
public class o extends e.t.a.e.a<h> {

    /* compiled from: AwardHistoryPresenter.java */
    /* loaded from: classes2.dex */
    public class a implements ResultCallBack<HttpResultPageModel<AwardHistoryEntity>> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ boolean f12572a;

        public a(boolean z) {
            this.f12572a = z;
        }

        /* renamed from: a */
        public void onSuccess(HttpResultPageModel<AwardHistoryEntity> httpResultPageModel) {
            if (httpResultPageModel != null) {
                ((h) o.this.e()).a(httpResultPageModel.dataList, httpResultPageModel.isMorePage(), this.f12572a);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            ((h) o.this.e()).a(this.f12572a);
        }
    }

    /* compiled from: AwardHistoryPresenter.java */
    /* loaded from: classes2.dex */
    public class b implements ResultCallBack<HttpResultPageModel<AwardHistoryEntity>> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ boolean f12574a;

        public b(boolean z) {
            this.f12574a = z;
        }

        /* renamed from: a */
        public void onSuccess(HttpResultPageModel<AwardHistoryEntity> httpResultPageModel) {
            if (httpResultPageModel != null) {
                ((h) o.this.e()).a(httpResultPageModel.dataList, httpResultPageModel.isMorePage(), this.f12574a);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            ((h) o.this.e()).a(this.f12574a);
        }
    }

    public o(Context context, h hVar) {
        super(context, hVar);
    }

    public void a(boolean z, String str, String str2, StateView stateView, int i2, boolean z2, boolean z3) {
        if (z) {
            a(this.f11813a.getAwardListService(new RequestParams().getAwardListParams(i2)), new HttpRxObserver(c(), new a(z3), stateView, z2));
        } else {
            a(this.f11813a.getGivenAwardListService(new RequestParams().getGivenAwardHistoryInfoParams(str, str2, i2)), new HttpRxObserver(c(), new b(z3), stateView, z2));
        }
    }
}
