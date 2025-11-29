package e.t.a.h.e;

import android.content.Context;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.MyNobilityEntity;
import e.t.a.h.f.g.s0;

/* compiled from: NobleRecommendPresenter.java */
/* loaded from: classes2.dex */
public class u0 extends e.t.a.e.a<s0> {

    /* compiled from: NobleRecommendPresenter.java */
    /* loaded from: classes2.dex */
    public class a implements ResultCallBack<AnchorEntity> {
        public a() {
        }

        /* renamed from: a */
        public void onSuccess(AnchorEntity anchorEntity) {
            if (anchorEntity != null) {
                ((s0) u0.this.e()).b(anchorEntity);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            ((s0) u0.this.e()).f();
        }
    }

    /* compiled from: NobleRecommendPresenter.java */
    /* loaded from: classes2.dex */
    public class b implements ResultCallBack<Object> {
        public b() {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            ((s0) u0.this.e()).c(i2, str);
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            ((s0) u0.this.e()).E();
        }
    }

    /* compiled from: NobleRecommendPresenter.java */
    /* loaded from: classes2.dex */
    public class c implements ResultCallBack<MyNobilityEntity> {
        public c() {
        }

        /* renamed from: a */
        public void onSuccess(MyNobilityEntity myNobilityEntity) {
            if (myNobilityEntity != null) {
                ((s0) u0.this.e()).a(myNobilityEntity);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
        }
    }

    public u0(Context context, s0 s0Var) {
        super(context, s0Var);
    }

    public void i() {
        a(this.f11813a.getMyNobilityService(new RequestParams().getDefaultParams()), new HttpRxObserver(c(), new c()));
    }

    public void a(String str) {
        a(this.f11813a.searchLive(new RequestParams().getLiveId(str)), new HttpRxObserver(c(), new a(), true));
    }

    public void a(String str, String str2) {
        a(this.f11813a.recommend(new RequestParams().getRecommendParams(str, str2)), new HttpRxObserver(c(), new b(), true));
    }
}
