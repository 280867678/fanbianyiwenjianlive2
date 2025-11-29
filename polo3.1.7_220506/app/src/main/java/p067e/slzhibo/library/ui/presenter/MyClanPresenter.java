package p067e.slzhibo.library.ui.presenter;

import android.content.Context;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.model.MyClanEntity;
import com.slzhibo.library.ui.view.widget.StateView;
import p067e.slzhibo.library.base.BasePresenter;
import p067e.slzhibo.library.ui.view.iview.IMyClanView;

/* renamed from: e.t.a.h.e.l0 */
/* loaded from: classes2.dex */
public class MyClanPresenter extends BasePresenter<IMyClanView> {

    /* compiled from: MyClanPresenter.java */
    /* renamed from: e.t.a.h.e.l0$a */
    /* loaded from: classes2.dex */
    public class C5386a implements ResultCallBack<HttpResultPageModel<MyClanEntity>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f18316a;

        public C5386a(boolean z) {
            this.f18316a = z;
        }

        /* renamed from: a */
        public void onSuccess(HttpResultPageModel<MyClanEntity> httpResultPageModel) {
            if (httpResultPageModel != null) {
                ((IMyClanView) MyClanPresenter.this.m4430e()).mo3132a(httpResultPageModel.dataList, httpResultPageModel.isMorePage(), this.f18316a);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            ((IMyClanView) MyClanPresenter.this.m4430e()).mo3131a(this.f18316a);
        }
    }

    public MyClanPresenter(Context context, IMyClanView f0Var) {
        super(context, f0Var);
    }

    /* renamed from: a */
    public void m3839a(StateView stateView, int i, int i2, boolean z, boolean z2) {
        m4435a(this.f17605a.getMyClanListService(new RequestParams().getMyClanListParams(i, i2)), new HttpRxObserver(m4432c(), new C5386a(z2), stateView, z));
    }
}
