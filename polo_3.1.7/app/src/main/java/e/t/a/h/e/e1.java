package e.t.a.h.e;

import android.content.Context;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.ui.view.widget.StateView;
import e.t.a.h.f.g.w0;

/* compiled from: SearchAnchorPresenter.java */
/* loaded from: classes2.dex */
public class e1 extends e.t.a.e.a<w0> {

    /* compiled from: SearchAnchorPresenter.java */
    /* loaded from: classes2.dex */
    public class a implements ResultCallBack<HttpResultPageModel<AnchorEntity>> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ boolean f12472a;

        public a(boolean z) {
            this.f12472a = z;
        }

        /* renamed from: a */
        public void onSuccess(HttpResultPageModel<AnchorEntity> httpResultPageModel) {
            if (httpResultPageModel != null) {
                ((w0) e1.this.e()).a(httpResultPageModel.dataList, httpResultPageModel.isMorePage(), this.f12472a);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            ((w0) e1.this.e()).onResultError(i2);
        }
    }

    /* compiled from: SearchAnchorPresenter.java */
    /* loaded from: classes2.dex */
    public class b implements ResultCallBack<Object> {
        public b() {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            ((w0) e1.this.e()).a();
        }
    }

    public e1(Context context, w0 w0Var) {
        super(context, w0Var);
    }

    public void a(StateView stateView, String str, int i2, boolean z, boolean z2) {
        a(this.f11813a.getSearchAnchorListService(new RequestParams().getSearchAnchorListParams(str, i2)), new HttpRxObserver(c(), new a(z2), stateView, z));
    }

    public void a(String str, int i2) {
        a(this.f11813a.getAttentionAnchorService(new RequestParams().getAttentionAnchorParams(str, i2)), new HttpRxObserver(c(), new b()));
    }
}
