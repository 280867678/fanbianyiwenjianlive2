package e.t.a.h.e;

import android.content.Context;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.LabelEntity;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.ui.view.widget.StateView;
import e.t.a.h.f.g.y0;
import java.util.List;

/* compiled from: SearchPresenter.java */
/* loaded from: classes2.dex */
public class g1 extends e.t.a.e.a<y0> {

    /* compiled from: SearchPresenter.java */
    /* loaded from: classes2.dex */
    public class a implements ResultCallBack<List<LiveEntity>> {
        public a() {
        }

        /* renamed from: a */
        public void onSuccess(List<LiveEntity> list) {
            if (list != null) {
                ((y0) g1.this.e()).q(list);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            ((y0) g1.this.e()).onResultError(i2);
        }
    }

    /* compiled from: SearchPresenter.java */
    /* loaded from: classes2.dex */
    public class b implements ResultCallBack<List<LabelEntity>> {
        public b() {
        }

        /* renamed from: a */
        public void onSuccess(List<LabelEntity> list) {
            if (list != null) {
                ((y0) g1.this.e()).h(list);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
        }
    }

    public g1(Context context, y0 y0Var) {
        super(context, y0Var);
    }

    public void i() {
        a(this.f11813a.getHotKeyListService(new RequestParams().getDefaultParams()), new HttpRxObserver(c(), new b()));
    }

    public void a(StateView stateView) {
        a(this.f11813a.getEnjoyListService(new RequestParams().getDefaultParams()), new HttpRxObserver(c(), (ResultCallBack) new a(), stateView, true));
    }
}
