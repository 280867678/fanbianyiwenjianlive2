package p067e.slzhibo.library.ui.presenter;

import android.content.Context;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.MyNobilityEntity;
import p067e.slzhibo.library.base.BasePresenter;
import p067e.slzhibo.library.ui.view.iview.IRecommendSearchView;

/* renamed from: e.t.a.h.e.u0 */
/* loaded from: classes2.dex */
public class NobleRecommendPresenter extends BasePresenter<IRecommendSearchView> {

    /* compiled from: NobleRecommendPresenter.java */
    /* renamed from: e.t.a.h.e.u0$a */
    /* loaded from: classes2.dex */
    public class C5445a implements ResultCallBack<AnchorEntity> {
        public C5445a() {
        }

        /* renamed from: a */
        public void onSuccess(AnchorEntity anchorEntity) {
            if (anchorEntity != null) {
                ((IRecommendSearchView) NobleRecommendPresenter.this.m4430e()).mo3034b(anchorEntity);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            ((IRecommendSearchView) NobleRecommendPresenter.this.m4430e()).mo3032f();
        }
    }

    /* compiled from: NobleRecommendPresenter.java */
    /* renamed from: e.t.a.h.e.u0$b */
    /* loaded from: classes2.dex */
    public class C5446b implements ResultCallBack<Object> {
        public C5446b() {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            ((IRecommendSearchView) NobleRecommendPresenter.this.m4430e()).mo3033c(i, str);
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            ((IRecommendSearchView) NobleRecommendPresenter.this.m4430e()).mo3036E();
        }
    }

    /* compiled from: NobleRecommendPresenter.java */
    /* renamed from: e.t.a.h.e.u0$c */
    /* loaded from: classes2.dex */
    public class C5447c implements ResultCallBack<MyNobilityEntity> {
        public C5447c() {
        }

        /* renamed from: a */
        public void onSuccess(MyNobilityEntity myNobilityEntity) {
            if (myNobilityEntity != null) {
                ((IRecommendSearchView) NobleRecommendPresenter.this.m4430e()).mo3035a(myNobilityEntity);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
        }
    }

    public NobleRecommendPresenter(Context context, IRecommendSearchView s0Var) {
        super(context, s0Var);
    }

    /* renamed from: i */
    public void m3643i() {
        m4435a(this.f17605a.getMyNobilityService(new RequestParams().getDefaultParams()), new HttpRxObserver(m4432c(), new C5447c()));
    }

    /* renamed from: a */
    public void m3649a(String str) {
        m4435a(this.f17605a.searchLive(new RequestParams().getLiveId(str)), new HttpRxObserver(m4432c(), new C5445a(), true));
    }

    /* renamed from: a */
    public void m3648a(String str, String str2) {
        m4435a(this.f17605a.recommend(new RequestParams().getRecommendParams(str, str2)), new HttpRxObserver(m4432c(), new C5446b(), true));
    }
}
