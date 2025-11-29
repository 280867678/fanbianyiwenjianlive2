package e.t.a.h.e;

import android.content.Context;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.ui.view.widget.StateView;
import e.t.a.h.f.g.p0;
import java.util.List;

/* compiled from: RankingFragmentPresenter.java */
/* loaded from: classes2.dex */
public class x0 extends e.t.a.e.a<p0> {

    /* compiled from: RankingFragmentPresenter.java */
    /* loaded from: classes2.dex */
    public class a implements ResultCallBack<List<AnchorEntity>> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ boolean f12644a;

        public a(boolean z) {
            this.f12644a = z;
        }

        /* renamed from: a */
        public void onSuccess(List<AnchorEntity> list) {
            if (list != null) {
                ((p0) x0.this.e()).a(list, this.f12644a);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            ((p0) x0.this.e()).onResultError(i2);
        }
    }

    /* compiled from: RankingFragmentPresenter.java */
    /* loaded from: classes2.dex */
    public class b implements ResultCallBack<List<AnchorEntity>> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ boolean f12646a;

        public b(boolean z) {
            this.f12646a = z;
        }

        /* renamed from: a */
        public void onSuccess(List<AnchorEntity> list) {
            if (list != null) {
                ((p0) x0.this.e()).a(list, this.f12646a);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            ((p0) x0.this.e()).onResultError(i2);
        }
    }

    /* compiled from: RankingFragmentPresenter.java */
    /* loaded from: classes2.dex */
    public class c implements ResultCallBack<Object> {
        public c() {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            ((p0) x0.this.e()).a();
        }
    }

    public x0(Context context, p0 p0Var) {
        super(context, p0Var);
    }

    public void a(StateView stateView, String str, boolean z, boolean z2) {
        a(this.f11813a.getCharmTopListService(new RequestParams().getHomeTopParams(str)), new HttpRxObserver(c(), new a(z2), stateView, z));
    }

    public void b(StateView stateView, String str, boolean z, boolean z2) {
        a(this.f11813a.getStrengthTopListService(new RequestParams().getHomeStrengthTopParams(str)), new HttpRxObserver(c(), new b(z2), stateView, z));
    }

    public void a(String str, int i2) {
        a(this.f11813a.getAttentionAnchorService(new RequestParams().getAttentionAnchorParams(str, i2)), new HttpRxObserver(c(), new c()));
    }
}
