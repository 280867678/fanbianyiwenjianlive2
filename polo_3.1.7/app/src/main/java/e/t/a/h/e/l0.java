package e.t.a.h.e;

import android.content.Context;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.model.MyClanEntity;
import com.slzhibo.library.ui.view.widget.StateView;
import e.t.a.h.f.g.f0;

/* compiled from: MyClanPresenter.java */
/* loaded from: classes2.dex */
public class l0 extends e.t.a.e.a<f0> {

    /* compiled from: MyClanPresenter.java */
    /* loaded from: classes2.dex */
    public class a implements ResultCallBack<HttpResultPageModel<MyClanEntity>> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ boolean f12524a;

        public a(boolean z) {
            this.f12524a = z;
        }

        /* renamed from: a */
        public void onSuccess(HttpResultPageModel<MyClanEntity> httpResultPageModel) {
            if (httpResultPageModel != null) {
                ((f0) l0.this.e()).a(httpResultPageModel.dataList, httpResultPageModel.isMorePage(), this.f12524a);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            ((f0) l0.this.e()).a(this.f12524a);
        }
    }

    public l0(Context context, f0 f0Var) {
        super(context, f0Var);
    }

    public void a(StateView stateView, int i2, int i3, boolean z, boolean z2) {
        a(this.f11813a.getMyClanListService(new RequestParams().getMyClanListParams(i2, i3)), new HttpRxObserver(c(), new a(z2), stateView, z));
    }
}
