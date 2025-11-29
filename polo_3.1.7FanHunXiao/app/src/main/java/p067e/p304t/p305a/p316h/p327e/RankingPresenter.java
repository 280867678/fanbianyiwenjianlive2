package p067e.p304t.p305a.p316h.p327e;

import android.content.Context;
import android.widget.LinearLayout;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.p018ui.view.widget.LoadingView;
import com.slzhibo.library.p018ui.view.widget.StateView;
import java.util.List;
import p067e.p304t.p305a.p311e.BasePresenter;
import p067e.p304t.p305a.p316h.p328f.p341g.IRankingView;

/* renamed from: e.t.a.h.e.y0 */
/* loaded from: classes2.dex */
public class RankingPresenter extends BasePresenter<IRankingView> {

    /* compiled from: RankingPresenter.java */
    /* renamed from: e.t.a.h.e.y0$a */
    /* loaded from: classes2.dex */
    public class C5477a implements ResultCallBack<List<AnchorEntity>> {

        /* renamed from: a */
        public final /* synthetic */ int f18449a;

        /* renamed from: b */
        public final /* synthetic */ boolean f18450b;

        public C5477a(int i, boolean z) {
            this.f18449a = i;
            this.f18450b = z;
        }

        /* renamed from: a */
        public void onSuccess(List<AnchorEntity> list) {
            if (list != null) {
                ((IRankingView) RankingPresenter.this.m4430e()).mo3040b(list, this.f18449a, this.f18450b);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            ((IRankingView) RankingPresenter.this.m4430e()).onResultError(i);
        }
    }

    /* compiled from: RankingPresenter.java */
    /* renamed from: e.t.a.h.e.y0$b */
    /* loaded from: classes2.dex */
    public class C5478b implements ResultCallBack<List<AnchorEntity>> {

        /* renamed from: a */
        public final /* synthetic */ int f18452a;

        /* renamed from: b */
        public final /* synthetic */ boolean f18453b;

        public C5478b(int i, boolean z) {
            this.f18452a = i;
            this.f18453b = z;
        }

        /* renamed from: a */
        public void onSuccess(List<AnchorEntity> list) {
            if (list != null) {
                ((IRankingView) RankingPresenter.this.m4430e()).mo3041a(list, this.f18452a, this.f18453b);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            ((IRankingView) RankingPresenter.this.m4430e()).onResultError(i);
        }
    }

    /* compiled from: RankingPresenter.java */
    /* renamed from: e.t.a.h.e.y0$c */
    /* loaded from: classes2.dex */
    public class C5479c implements ResultCallBack<Object> {
        public C5479c() {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            ((IRankingView) RankingPresenter.this.m4430e()).mo3043a();
        }
    }

    /* compiled from: RankingPresenter.java */
    /* renamed from: e.t.a.h.e.y0$d */
    /* loaded from: classes2.dex */
    public class C5480d implements ResultCallBack<List<String>> {
        public C5480d() {
        }

        /* renamed from: a */
        public void onSuccess(List<String> list) {
            ((IRankingView) RankingPresenter.this.m4430e()).mo3042a(list);
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            ((IRankingView) RankingPresenter.this.m4430e()).mo3039d();
        }
    }

    public RankingPresenter(Context context, IRankingView r0Var) {
        super(context, r0Var);
    }

    /* renamed from: a */
    public void m3554a(StateView stateView, String str, int i, boolean z, boolean z2) {
        m4435a(this.f17605a.getCharmTopListService(new RequestParams().getHomeTopParams(str)), new HttpRxObserver(m4432c(), new C5477a(i, z2), stateView, z));
    }

    /* renamed from: b */
    public void m3551b(StateView stateView, String str, int i, boolean z, boolean z2) {
        m4435a(this.f17605a.getStrengthTopListService(new RequestParams().getHomeStrengthTopParams(str)), new HttpRxObserver(m4432c(), new C5478b(i, z2), stateView, z));
    }

    /* renamed from: a */
    public void m3552a(String str, int i) {
        m4435a(this.f17605a.getAttentionAnchorService(new RequestParams().getAttentionAnchorParams(str, i)), new HttpRxObserver(m4432c(), new C5479c()));
    }

    /* renamed from: a */
    public void m3555a(LoadingView loadingView, LinearLayout linearLayout) {
        if (loadingView != null) {
            loadingView.setVisibility(0);
            loadingView.m14360b();
        }
        m4435a(this.f17605a.getIndexRankConfigService(new RequestParams().getDefaultParams()), new HttpRxObserver(m4432c(), new C5480d()));
    }
}
