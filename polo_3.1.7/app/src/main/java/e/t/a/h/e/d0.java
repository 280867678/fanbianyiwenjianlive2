package e.t.a.h.e;

import android.content.Context;
import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.LabelEntity;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import com.slzhibo.library.utils.rxlifecycle2.LifecycleTransformer;
import e.t.a.h.f.g.y;
import f.a.q;
import f.a.r;
import java.util.List;

/* compiled from: HomePresenter.java */
/* loaded from: classes2.dex */
public class d0 extends e.t.a.e.a<y> {

    /* compiled from: HomePresenter.java */
    /* loaded from: classes2.dex */
    public class a extends SimpleRxObserver<UserEntity> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ boolean f12454b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ StateView f12455c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ LifecycleTransformer f12456d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, boolean z, boolean z2, StateView stateView, LifecycleTransformer lifecycleTransformer) {
            super(context, z);
            this.f12454b = z2;
            this.f12455c = stateView;
            this.f12456d = lifecycleTransformer;
        }

        /* renamed from: a */
        public void accept(UserEntity userEntity) {
            if (userEntity != null) {
                UserInfoManager.getInstance().setToken(userEntity.getToken());
                d0.this.b(this.f12455c, false, this.f12456d);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
            super.onError(th);
            d0.this.b(this.f12455c, false, this.f12456d);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            StateView stateView;
            super.onSubscribe(bVar);
            if (this.f12454b && (stateView = this.f12455c) != null) {
                stateView.c();
            }
        }
    }

    /* compiled from: HomePresenter.java */
    /* loaded from: classes2.dex */
    public class b extends HttpResultFunction<UserEntity> {
        public b(d0 d0Var) {
        }
    }

    /* compiled from: HomePresenter.java */
    /* loaded from: classes2.dex */
    public class c extends ServerResultFunction<UserEntity> {
        public c(d0 d0Var) {
        }
    }

    /* compiled from: HomePresenter.java */
    /* loaded from: classes2.dex */
    public class d extends SimpleRxObserver<List<LabelEntity>> {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ boolean f12458b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ StateView f12459c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Context context, boolean z, boolean z2, StateView stateView) {
            super(context, z);
            this.f12458b = z2;
            this.f12459c = stateView;
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
            super.onError(th);
            StateView stateView = this.f12459c;
            if (stateView != null) {
                stateView.b();
            }
            if (!d0.this.h()) {
                ((y) d0.this.e()).onTagListFail();
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            StateView stateView;
            super.onSubscribe(bVar);
            if (this.f12458b && (stateView = this.f12459c) != null) {
                stateView.c();
            }
        }

        public void accept(List<LabelEntity> list) {
            StateView stateView = this.f12459c;
            if (stateView != null) {
                stateView.b();
            }
            if (!d0.this.h()) {
                ((y) d0.this.e()).onTagListSuccess(list);
            }
        }
    }

    /* compiled from: HomePresenter.java */
    /* loaded from: classes2.dex */
    public class e extends HttpResultFunction<List<LabelEntity>> {
        public e(d0 d0Var) {
        }
    }

    /* compiled from: HomePresenter.java */
    /* loaded from: classes2.dex */
    public class f extends ServerResultFunction<List<LabelEntity>> {
        public f(d0 d0Var) {
        }
    }

    public d0(Context context, y yVar) {
        super(context, yVar);
    }

    public final void b(StateView stateView, boolean z, LifecycleTransformer lifecycleTransformer) {
        SLLiveSDK.getSingleton().initSysConfig();
        a(stateView, z, lifecycleTransformer);
    }

    public void c(StateView stateView, boolean z, LifecycleTransformer lifecycleTransformer) {
        if (f()) {
            ApiRetrofit.getInstance().getApiService().getUpdateTokenService(new RequestParams().getDefaultParams()).c(new c(this)).d(new b(this)).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((q) lifecycleTransformer).a((r) new a(c(), false, z, stateView, lifecycleTransformer));
        } else if (stateView != null) {
            stateView.d();
        }
    }

    public void a(StateView stateView, boolean z, LifecycleTransformer lifecycleTransformer) {
        ApiRetrofit.getInstance().getApiService().getLabelListService(new RequestParams().getDefaultParams()).c(new f(this)).d(new e(this)).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((q) lifecycleTransformer).a((r) new d(c(), false, z, stateView));
    }
}
