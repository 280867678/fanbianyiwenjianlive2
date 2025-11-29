package p067e.slzhibo.library.ui.presenter;

import android.content.Context;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.ui.view.widget.StateView;
import p067e.slzhibo.library.base.BasePresenter;
import p067e.slzhibo.library.ui.view.iview.ISearchAnchorView;

/* renamed from: e.t.a.h.e.e1 */
/* loaded from: classes2.dex */
public class SearchAnchorPresenter extends BasePresenter<ISearchAnchorView> {

    /* compiled from: SearchAnchorPresenter.java */
    /* renamed from: e.t.a.h.e.e1$a */
    /* loaded from: classes2.dex */
    public class C5350a implements ResultCallBack<HttpResultPageModel<AnchorEntity>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f18264a;

        public C5350a(boolean z) {
            this.f18264a = z;
        }

        /* renamed from: a */
        public void onSuccess(HttpResultPageModel<AnchorEntity> httpResultPageModel) {
            if (httpResultPageModel != null) {
                ((ISearchAnchorView) SearchAnchorPresenter.this.m4430e()).mo2970a(httpResultPageModel.dataList, httpResultPageModel.isMorePage(), this.f18264a);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            ((ISearchAnchorView) SearchAnchorPresenter.this.m4430e()).onResultError(i);
        }
    }

    /* compiled from: SearchAnchorPresenter.java */
    /* renamed from: e.t.a.h.e.e1$b */
    /* loaded from: classes2.dex */
    public class C5351b implements ResultCallBack<Object> {
        public C5351b() {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            ((ISearchAnchorView) SearchAnchorPresenter.this.m4430e()).mo2971a();
        }
    }

    public SearchAnchorPresenter(Context context, ISearchAnchorView w0Var) {
        super(context, w0Var);
    }

    /* renamed from: a */
    public void m3951a(StateView stateView, String str, int i, boolean z, boolean z2) {
        m4435a(this.f17605a.getSearchAnchorListService(new RequestParams().getSearchAnchorListParams(str, i)), new HttpRxObserver(m4432c(), new C5350a(z2), stateView, z));
    }

    /* renamed from: a */
    public void m3949a(String str, int i) {
        m4435a(this.f17605a.getAttentionAnchorService(new RequestParams().getAttentionAnchorParams(str, i)), new HttpRxObserver(m4432c(), new C5351b()));
    }
}
