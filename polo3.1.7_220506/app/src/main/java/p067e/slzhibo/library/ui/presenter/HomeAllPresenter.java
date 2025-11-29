package p067e.slzhibo.library.ui.presenter;

import android.content.Context;
import android.text.TextUtils;
import com.google.gson.reflect.TypeToken;
import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.BannerEntity;
import com.slzhibo.library.model.LiveAdEntity;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.utils.CacheUtils;
import com.slzhibo.library.utils.GsonUtils;
import com.slzhibo.library.utils.rxlifecycle2.LifecycleTransformer;
import java.util.List;
import p067e.slzhibo.library.base.BasePresenter;
import p067e.slzhibo.library.ui.view.iview.IHomeAllView;
import io1.reactivex.Observable;
import io1.reactivex.ObservableTransformer;
import io1.reactivex.Observer;
import io1.reactivex.schedulers.Schedulers;
import io1.reactivex.android.schedulers.AndroidSchedulers;

/* renamed from: e.t.a.h.e.a0 */
/* loaded from: classes2.dex */
public class HomeAllPresenter extends BasePresenter<IHomeAllView> {

    /* compiled from: HomeAllPresenter.java */
    /* renamed from: e.t.a.h.e.a0$a */
    /* loaded from: classes2.dex */
    public class C5191a implements ResultCallBack<HttpResultPageModel<LiveEntity>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f18110a;

        public C5191a(boolean z) {
            this.f18110a = z;
        }

        /* renamed from: a */
        public void onSuccess(HttpResultPageModel<LiveEntity> httpResultPageModel) {
            if (!HomeAllPresenter.this.m4427h() && httpResultPageModel != null) {
                ((IHomeAllView) HomeAllPresenter.this.m4430e()).mo3027a(httpResultPageModel.dataList, false, httpResultPageModel.isMorePage(), this.f18110a);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            if (!HomeAllPresenter.this.m4427h()) {
                ((IHomeAllView) HomeAllPresenter.this.m4430e()).mo3026a(this.f18110a);
            }
        }
    }

    /* compiled from: HomeAllPresenter.java */
    /* renamed from: e.t.a.h.e.a0$b */
    /* loaded from: classes2.dex */
    public class C5192b extends ServerResultFunction<HttpResultPageModel<LiveAdEntity>> {
        public C5192b(HomeAllPresenter a0Var) {
        }
    }

    /* compiled from: HomeAllPresenter.java */
    /* renamed from: e.t.a.h.e.a0$c */
    /* loaded from: classes2.dex */
    public class C5193c implements SLLiveSDK.OnAdvChannelCallbackListener {

        /* renamed from: a */
        public final /* synthetic */ StateView f18112a;

        /* renamed from: b */
        public final /* synthetic */ int f18113b;

        /* renamed from: c */
        public final /* synthetic */ boolean f18114c;

        /* renamed from: d */
        public final /* synthetic */ boolean f18115d;

        /* renamed from: e */
        public final /* synthetic */ LifecycleTransformer f18116e;

        /* compiled from: HomeAllPresenter.java */
        /* renamed from: e.t.a.h.e.a0$c$a */
        /* loaded from: classes2.dex */
        public class C5194a extends TypeToken<List<BannerEntity>> {
            public C5194a(C5193c cVar) {
            }
        }

        /* compiled from: HomeAllPresenter.java */
        /* renamed from: e.t.a.h.e.a0$c$b */
        /* loaded from: classes2.dex */
        public class C5195b extends ServerResultFunction<HttpResultPageModel<LiveAdEntity>> {
            public C5195b(C5193c cVar) {
            }
        }

        public C5193c(StateView stateView, int i, boolean z, boolean z2, LifecycleTransformer lifecycleTransformer) {
            this.f18112a = stateView;
            this.f18113b = i;
            this.f18114c = z;
            this.f18115d = z2;
            this.f18116e = lifecycleTransformer;
        }

        @Override // com.slzhibo.library.SLLiveSDK.OnAdvChannelCallbackListener
        public void onAdvDataFail(int i, String str) {
            HomeAllPresenter.this.m4210c(this.f18112a, this.f18113b, this.f18114c, this.f18115d, this.f18116e);
        }

        @Override // com.slzhibo.library.SLLiveSDK.OnAdvChannelCallbackListener
        public void onAdvDataSuccess(Context context, String str) {
            try {
                if (TextUtils.isEmpty(str)) {
                    HomeAllPresenter.this.m4210c(this.f18112a, this.f18113b, this.f18114c, this.f18115d, this.f18116e);
                    return;
                }
                List list = (List) GsonUtils.fromJson(str, new C5194a(this).getType());
                if (list != null && !list.isEmpty()) {
                    HomeAllPresenter.this.m4217a(this.f18112a, this.f18114c, this.f18115d, HomeAllPresenter.this.f17605a.getV03AllListService(new RequestParams().getAdvChannelPageListParams(this.f18113b)).m484c(new C5195b(this)).m522a(C5190a.f18109b).m479d(new HttpResultFunction()), Observable.m503a(list), this.f18116e);
                    return;
                }
                HomeAllPresenter.this.m4210c(this.f18112a, this.f18113b, this.f18114c, this.f18115d, this.f18116e);
            } catch (Exception unused) {
                HomeAllPresenter.this.m4210c(this.f18112a, this.f18113b, this.f18114c, this.f18115d, this.f18116e);
            }
        }
    }

    /* compiled from: HomeAllPresenter.java */
    /* renamed from: e.t.a.h.e.a0$d */
    /* loaded from: classes2.dex */
    public class C5196d extends ServerResultFunction<HttpResultPageModel<LiveAdEntity>> {
        public C5196d(HomeAllPresenter a0Var) {
        }
    }

    /* compiled from: HomeAllPresenter.java */
    /* renamed from: e.t.a.h.e.a0$e */
    /* loaded from: classes2.dex */
    public class C5197e extends ServerResultFunction<List<BannerEntity>> {
        public C5197e(HomeAllPresenter a0Var) {
        }
    }

    /* compiled from: HomeAllPresenter.java */
    /* renamed from: e.t.a.h.e.a0$f */
    /* loaded from: classes2.dex */
    public class C5198f implements ResultCallBack<HttpResultPageModel<LiveEntity>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f18118a;

        public C5198f(boolean z) {
            this.f18118a = z;
        }

        /* renamed from: a */
        public void onSuccess(HttpResultPageModel<LiveEntity> httpResultPageModel) {
            if (!HomeAllPresenter.this.m4427h() && httpResultPageModel != null) {
                ((IHomeAllView) HomeAllPresenter.this.m4430e()).mo3027a(httpResultPageModel.dataList, httpResultPageModel.isHasBanner, httpResultPageModel.isMorePage(), this.f18118a);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            if (!HomeAllPresenter.this.m4427h()) {
                ((IHomeAllView) HomeAllPresenter.this.m4430e()).mo3026a(this.f18118a);
            }
        }
    }

    public HomeAllPresenter(Context context, IHomeAllView uVar) {
        super(context, uVar);
    }

    /* renamed from: b */
    public void m4212b(StateView stateView, int i, boolean z, boolean z2, LifecycleTransformer lifecycleTransformer) {
        if (SLLiveSDK.getSingleton().isLiveAdvChannel()) {
            m4210c(stateView, i, z, z2, lifecycleTransformer);
            return;
        }
        if (stateView != null && z) {
            stateView.m14289c();
        }
        if (SLLiveSDK.getSingleton().sdkCallbackListener != null) {
            SLLiveSDK.getSingleton().sdkCallbackListener.onAdvChannelListener(m4432c(), "5", new C5193c(stateView, i, z, z2, lifecycleTransformer));
        }
    }

    /* renamed from: c */
    public final void m4210c(StateView stateView, int i, boolean z, boolean z2, LifecycleTransformer lifecycleTransformer) {
        Observable<List<BannerEntity>> mVar;
        Observable<HttpResultPageModel<LiveEntity>> d = this.f17605a.getV03AllListService(new RequestParams().getAdvChannelPageListParams(i)).m484c(new C5196d(this)).m522a(C5209c.f18127b).m479d(new HttpResultFunction());
        if (CacheUtils.isBannerListByCacheDisk("5")) {
            mVar = Observable.m503a(CacheUtils.getBannerListByCacheDisk("5"));
        } else {
            mVar = this.f17605a.getBannerListService(new RequestParams().getBannerListParams("5")).m484c(new C5197e(this)).m479d(new HttpResultFunction());
        }
        m4217a(stateView, z, z2, d, mVar, lifecycleTransformer);
    }

    /* renamed from: a */
    public void m4218a(StateView stateView, int i, boolean z, boolean z2, LifecycleTransformer lifecycleTransformer) {
        this.f17605a.getV03AllListService(new RequestParams().getAdvChannelPageListParams(i)).m484c(new C5192b(this)).m522a(C5201b.f18121b).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) lifecycleTransformer).mo118a((Observer) new HttpRxObserver(m4432c(), new C5191a(z2), stateView, z, false));
    }

    /* renamed from: a */
    public final void m4217a(StateView stateView, boolean z, boolean z2, Observable<HttpResultPageModel<LiveEntity>> mVar, Observable<List<BannerEntity>> mVar2, LifecycleTransformer lifecycleTransformer) {
        Observable.m490b(mVar, mVar2, C5337d.f18245a).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) lifecycleTransformer).mo118a((Observer) new HttpRxObserver(m4432c(), new C5198f(z2), stateView, z, false));
    }

    /* renamed from: a */
    public static /* synthetic */ HttpResultPageModel m4219a(HttpResultPageModel httpResultPageModel, List list) throws Exception {
        if (list == null || list.isEmpty()) {
            httpResultPageModel.isHasBanner = false;
            return httpResultPageModel;
        }
        httpResultPageModel.isHasBanner = false;
        List<T> list2 = httpResultPageModel.dataList;
        if (list2 != 0 && list2.size() >= 6) {
            httpResultPageModel.isHasBanner = true;
            LiveEntity liveEntity = new LiveEntity();
            liveEntity.itemType = 2;
            liveEntity.bannerList = list;
            list2.add(6, liveEntity);
            CacheUtils.saveBannerListByCacheDisk("5", list);
        }
        return httpResultPageModel;
    }
}
