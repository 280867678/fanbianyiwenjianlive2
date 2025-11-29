package e.t.a.h.e;

import android.content.Context;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.ui.view.widget.StateView;
import e.t.a.h.f.g.x0;

/* compiled from: SearchLivePresenter.java */
/* loaded from: classes2.dex */
public class f1 extends e.t.a.e.a<x0> {

    /* compiled from: SearchLivePresenter.java */
    /* loaded from: classes2.dex */
    public class a implements ResultCallBack<HttpResultPageModel<LiveEntity>> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ boolean f12482a;

        public a(boolean z) {
            this.f12482a = z;
        }

        /* renamed from: a */
        public void onSuccess(HttpResultPageModel<LiveEntity> httpResultPageModel) {
            if (httpResultPageModel != null) {
                ((x0) f1.this.e()).a(httpResultPageModel.dataList, httpResultPageModel.isMorePage(), this.f12482a);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            ((x0) f1.this.e()).a(this.f12482a);
        }
    }

    public f1(Context context, x0 x0Var) {
        super(context, x0Var);
    }

    public void a(StateView stateView, String str, int i2, boolean z, boolean z2) {
        a(this.f11813a.getSearchLiveListService(new RequestParams().getPageListByKeyParams(str, i2)), new HttpRxObserver(c(), new a(z2), stateView, z));
    }
}
