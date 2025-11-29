package e.t.a.h.e;

import android.content.Context;
import android.widget.LinearLayout;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.ui.view.widget.LoadingView;
import com.slzhibo.library.ui.view.widget.StateView;
import e.t.a.h.f.g.r0;
import java.util.List;

/* compiled from: RankingPresenter.java */
/* loaded from: classes2.dex */
public class y0 extends e.t.a.e.a<r0> {

    /* compiled from: RankingPresenter.java */
    /* loaded from: classes2.dex */
    public class a implements ResultCallBack<List<AnchorEntity>> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ int f12657a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ boolean f12658b;

        public a(int i2, boolean z) {
            this.f12657a = i2;
            this.f12658b = z;
        }

        /* renamed from: a */
        public void onSuccess(List<AnchorEntity> list) {
            if (list != null) {
                ((r0) y0.this.e()).b(list, this.f12657a, this.f12658b);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            ((r0) y0.this.e()).onResultError(i2);
        }
    }

    /* compiled from: RankingPresenter.java */
    /* loaded from: classes2.dex */
    public class b implements ResultCallBack<List<AnchorEntity>> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ int f12660a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ boolean f12661b;

        public b(int i2, boolean z) {
            this.f12660a = i2;
            this.f12661b = z;
        }

        /* renamed from: a */
        public void onSuccess(List<AnchorEntity> list) {
            if (list != null) {
                ((r0) y0.this.e()).a(list, this.f12660a, this.f12661b);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            ((r0) y0.this.e()).onResultError(i2);
        }
    }

    /* compiled from: RankingPresenter.java */
    /* loaded from: classes2.dex */
    public class c implements ResultCallBack<Object> {
        public c() {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            ((r0) y0.this.e()).a();
        }
    }

    /* compiled from: RankingPresenter.java */
    /* loaded from: classes2.dex */
    public class d implements ResultCallBack<List<String>> {
        public d() {
        }

        /* renamed from: a */
        public void onSuccess(List<String> list) {
            ((r0) y0.this.e()).a(list);
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            ((r0) y0.this.e()).d();
        }
    }

    public y0(Context context, r0 r0Var) {
        super(context, r0Var);
    }

    public void a(StateView stateView, String str, int i2, boolean z, boolean z2) {
        a(this.f11813a.getCharmTopListService(new RequestParams().getHomeTopParams(str)), new HttpRxObserver(c(), new a(i2, z2), stateView, z));
    }

    public void b(StateView stateView, String str, int i2, boolean z, boolean z2) {
        a(this.f11813a.getStrengthTopListService(new RequestParams().getHomeStrengthTopParams(str)), new HttpRxObserver(c(), new b(i2, z2), stateView, z));
    }

    public void a(String str, int i2) {
        a(this.f11813a.getAttentionAnchorService(new RequestParams().getAttentionAnchorParams(str, i2)), new HttpRxObserver(c(), new c()));
    }

    public void a(LoadingView loadingView, LinearLayout linearLayout) {
        if (loadingView != null) {
            loadingView.setVisibility(0);
            loadingView.b();
        }
        a(this.f11813a.getIndexRankConfigService(new RequestParams().getDefaultParams()), new HttpRxObserver(c(), new d()));
    }
}
