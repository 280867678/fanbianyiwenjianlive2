package e.t.a.h.e;

import android.content.Context;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.ui.view.widget.StateView;
import e.t.a.h.f.g.v0;

/* compiled from: SearchAllPresenter.java */
/* loaded from: classes2.dex */
public class d1 extends e.t.a.e.a<v0> {

    /* compiled from: SearchAllPresenter.java */
    /* loaded from: classes2.dex */
    public class a implements ResultCallBack<HttpResultPageModel<AnchorEntity>> {
        public a() {
        }

        /* renamed from: a */
        public void onSuccess(HttpResultPageModel<AnchorEntity> httpResultPageModel) {
            if (httpResultPageModel != null) {
                ((v0) d1.this.e()).k(httpResultPageModel.dataList);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            ((v0) d1.this.e()).R();
        }
    }

    /* compiled from: SearchAllPresenter.java */
    /* loaded from: classes2.dex */
    public class b implements ResultCallBack<HttpResultPageModel<LiveEntity>> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ boolean f12462a;

        public b(boolean z) {
            this.f12462a = z;
        }

        /* renamed from: a */
        public void onSuccess(HttpResultPageModel<LiveEntity> httpResultPageModel) {
            if (httpResultPageModel != null) {
                ((v0) d1.this.e()).d(httpResultPageModel.dataList, httpResultPageModel.isMorePage(), this.f12462a);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            ((v0) d1.this.e()).onResultError(i2);
        }
    }

    public d1(Context context, v0 v0Var) {
        super(context, v0Var);
    }

    public void a(String str) {
        a(this.f11813a.getSearchAnchorListService(new RequestParams().getSearchAnchorListParams(str, 1)), new HttpRxObserver(c(), new a()));
    }

    public void a(StateView stateView, String str, int i2, boolean z, boolean z2) {
        a(this.f11813a.getSearchLiveListService(new RequestParams().getPageListByKeyParams(str, i2)), new HttpRxObserver(c(), new b(z2), stateView, z));
    }
}
