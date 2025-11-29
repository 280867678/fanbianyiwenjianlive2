package p067e.slzhibo.library.ui.presenter;

import android.content.Context;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.ui.view.widget.StateView;
import p067e.slzhibo.library.base.BasePresenter;
import p067e.slzhibo.library.ui.view.iview.ISearchAllView;

/* renamed from: e.t.a.h.e.d1 */
/* loaded from: classes2.dex */
public class SearchAllPresenter extends BasePresenter<ISearchAllView> {

    /* compiled from: SearchAllPresenter.java */
    /* renamed from: e.t.a.h.e.d1$a */
    /* loaded from: classes2.dex */
    public class C5344a implements ResultCallBack<HttpResultPageModel<AnchorEntity>> {
        public C5344a() {
        }

        /* renamed from: a */
        public void onSuccess(HttpResultPageModel<AnchorEntity> httpResultPageModel) {
            if (httpResultPageModel != null) {
                ((ISearchAllView) SearchAllPresenter.this.m4430e()).mo2979k(httpResultPageModel.dataList);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            ((ISearchAllView) SearchAllPresenter.this.m4430e()).mo2981R();
        }
    }

    /* compiled from: SearchAllPresenter.java */
    /* renamed from: e.t.a.h.e.d1$b */
    /* loaded from: classes2.dex */
    public class C5345b implements ResultCallBack<HttpResultPageModel<LiveEntity>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f18254a;

        public C5345b(boolean z) {
            this.f18254a = z;
        }

        /* renamed from: a */
        public void onSuccess(HttpResultPageModel<LiveEntity> httpResultPageModel) {
            if (httpResultPageModel != null) {
                ((ISearchAllView) SearchAllPresenter.this.m4430e()).mo2980d(httpResultPageModel.dataList, httpResultPageModel.isMorePage(), this.f18254a);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            ((ISearchAllView) SearchAllPresenter.this.m4430e()).onResultError(i);
        }
    }

    public SearchAllPresenter(Context context, ISearchAllView v0Var) {
        super(context, v0Var);
    }

    /* renamed from: a */
    public void m3975a(String str) {
        m4435a(this.f17605a.getSearchAnchorListService(new RequestParams().getSearchAnchorListParams(str, 1)), new HttpRxObserver(m4432c(), new C5344a()));
    }

    /* renamed from: a */
    public void m3977a(StateView stateView, String str, int i, boolean z, boolean z2) {
        m4435a(this.f17605a.getSearchLiveListService(new RequestParams().getPageListByKeyParams(str, i)), new HttpRxObserver(m4432c(), new C5345b(z2), stateView, z));
    }
}
