package p067e.slzhibo.library.ui.presenter;

import android.content.Context;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.ui.view.widget.StateView;
import p067e.slzhibo.library.base.BasePresenter;
import p067e.slzhibo.library.ui.view.iview.ISearchLiveView;

/* renamed from: e.t.a.h.e.f1 */
/* loaded from: classes2.dex */
public class SearchLivePresenter extends BasePresenter<ISearchLiveView> {

    /* compiled from: SearchLivePresenter.java */
    /* renamed from: e.t.a.h.e.f1$a */
    /* loaded from: classes2.dex */
    public class C5356a implements ResultCallBack<HttpResultPageModel<LiveEntity>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f18274a;

        public C5356a(boolean z) {
            this.f18274a = z;
        }

        /* renamed from: a */
        public void onSuccess(HttpResultPageModel<LiveEntity> httpResultPageModel) {
            if (httpResultPageModel != null) {
                ((ISearchLiveView) SearchLivePresenter.this.m4430e()).mo2967a(httpResultPageModel.dataList, httpResultPageModel.isMorePage(), this.f18274a);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            ((ISearchLiveView) SearchLivePresenter.this.m4430e()).mo2966a(this.f18274a);
        }
    }

    public SearchLivePresenter(Context context, ISearchLiveView x0Var) {
        super(context, x0Var);
    }

    /* renamed from: a */
    public void m3937a(StateView stateView, String str, int i, boolean z, boolean z2) {
        m4435a(this.f17605a.getSearchLiveListService(new RequestParams().getPageListByKeyParams(str, i)), new HttpRxObserver(m4432c(), new C5356a(z2), stateView, z));
    }
}
