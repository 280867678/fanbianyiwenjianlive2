package p067e.slzhibo.library.ui.presenter;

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
import java.util.List;
import p067e.slzhibo.library.base.BasePresenter;
import p067e.slzhibo.library.ui.view.iview.IHomeView;
import io1.reactivex.ObservableTransformer;
import io1.reactivex.Observer;
import io1.reactivex.schedulers.Schedulers;
import io1.reactivex.android.schedulers.AndroidSchedulers;
import io1.reactivex.disposables.Disposable;

/* renamed from: e.t.a.h.e.d0 */
/* loaded from: classes2.dex */
public class HomePresenter extends BasePresenter<IHomeView> {

    /* compiled from: HomePresenter.java */
    /* renamed from: e.t.a.h.e.d0$a */
    /* loaded from: classes2.dex */
    public class C5338a extends SimpleRxObserver<UserEntity> {

        /* renamed from: b */
        public final /* synthetic */ boolean f18246b;

        /* renamed from: c */
        public final /* synthetic */ StateView f18247c;

        /* renamed from: d */
        public final /* synthetic */ LifecycleTransformer f18248d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5338a(Context context, boolean z, boolean z2, StateView stateView, LifecycleTransformer lifecycleTransformer) {
            super(context, z);
            this.f18246b = z2;
            this.f18247c = stateView;
            this.f18248d = lifecycleTransformer;
        }

        /* renamed from: a */
        public void accept(UserEntity userEntity) {
            if (userEntity != null) {
                UserInfoManager.getInstance().setToken(userEntity.getToken());
                HomePresenter.this.m3983b(this.f18247c, false, this.f18248d);
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
            super.onError(th);
            HomePresenter.this.m3983b(this.f18247c, false, this.f18248d);
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            StateView stateView;
            super.onSubscribe(bVar);
            if (this.f18246b && (stateView = this.f18247c) != null) {
                stateView.m14289c();
            }
        }
    }

    /* compiled from: HomePresenter.java */
    /* renamed from: e.t.a.h.e.d0$b */
    /* loaded from: classes2.dex */
    public class C5339b extends HttpResultFunction<UserEntity> {
        public C5339b(HomePresenter d0Var) {
        }
    }

    /* compiled from: HomePresenter.java */
    /* renamed from: e.t.a.h.e.d0$c */
    /* loaded from: classes2.dex */
    public class C5340c extends ServerResultFunction<UserEntity> {
        public C5340c(HomePresenter d0Var) {
        }
    }

    /* compiled from: HomePresenter.java */
    /* renamed from: e.t.a.h.e.d0$d */
    /* loaded from: classes2.dex */
    public class C5341d extends SimpleRxObserver<List<LabelEntity>> {

        /* renamed from: b */
        public final /* synthetic */ boolean f18250b;

        /* renamed from: c */
        public final /* synthetic */ StateView f18251c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5341d(Context context, boolean z, boolean z2, StateView stateView) {
            super(context, z);
            this.f18250b = z2;
            this.f18251c = stateView;
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
            super.onError(th);
            StateView stateView = this.f18251c;
            if (stateView != null) {
                stateView.m14292b();
            }
            if (!HomePresenter.this.m4427h()) {
                ((IHomeView) HomePresenter.this.m4430e()).onTagListFail();
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            StateView stateView;
            super.onSubscribe(bVar);
            if (this.f18250b && (stateView = this.f18251c) != null) {
                stateView.m14289c();
            }
        }

        public void accept(List<LabelEntity> list) {
            StateView stateView = this.f18251c;
            if (stateView != null) {
                stateView.m14292b();
            }
            if (!HomePresenter.this.m4427h()) {
                ((IHomeView) HomePresenter.this.m4430e()).onTagListSuccess(list);
            }
        }
    }

    /* compiled from: HomePresenter.java */
    /* renamed from: e.t.a.h.e.d0$e */
    /* loaded from: classes2.dex */
    public class C5342e extends HttpResultFunction<List<LabelEntity>> {
        public C5342e(HomePresenter d0Var) {
        }
    }

    /* compiled from: HomePresenter.java */
    /* renamed from: e.t.a.h.e.d0$f */
    /* loaded from: classes2.dex */
    public class C5343f extends ServerResultFunction<List<LabelEntity>> {
        public C5343f(HomePresenter d0Var) {
        }
    }

    public HomePresenter(Context context, IHomeView yVar) {
        super(context, yVar);
    }

    /* renamed from: b */
    public final void m3983b(StateView stateView, boolean z, LifecycleTransformer lifecycleTransformer) {
        SLLiveSDK.getSingleton().initSysConfig();
        m3986a(stateView, z, lifecycleTransformer);
    }

    /* renamed from: c */
    public void m3981c(StateView stateView, boolean z, LifecycleTransformer lifecycleTransformer) {
        if (m4429f()) {
            ApiRetrofit.getInstance().getApiService().getUpdateTokenService(new RequestParams().getDefaultParams()).m484c(new C5340c(this)).m479d(new C5339b(this)).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) lifecycleTransformer).mo118a((Observer) new C5338a(m4432c(), false, z, stateView, lifecycleTransformer));
        } else if (stateView != null) {
            stateView.m14287d();
        }
    }

    /* renamed from: a */
    public void m3986a(StateView stateView, boolean z, LifecycleTransformer lifecycleTransformer) {
        ApiRetrofit.getInstance().getApiService().getLabelListService(new RequestParams().getDefaultParams()).m484c(new C5343f(this)).m479d(new C5342e(this)).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) lifecycleTransformer).mo118a((Observer) new C5341d(m4432c(), false, z, stateView));
    }
}
