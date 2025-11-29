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
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.BannerEntity;
import com.slzhibo.library.model.IndexRankEntity;
import com.slzhibo.library.model.LiveAdEntity;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.model.LiveHelperAppConfigEntity;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.utils.CacheUtils;
import com.slzhibo.library.utils.GsonUtils;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import com.slzhibo.library.utils.rxlifecycle2.LifecycleTransformer;
import java.util.List;
import p067e.slzhibo.library.base.BasePresenter;
import p067e.slzhibo.library.ui.view.iview.IHomeHotView;
import io1.reactivex.Observable;
import io1.reactivex.ObservableTransformer;
import io1.reactivex.Observer;
import io1.reactivex.schedulers.Schedulers;
import io1.reactivex.android.schedulers.AndroidSchedulers;

/* renamed from: e.t.a.h.e.c0 */
/* loaded from: classes2.dex */
public class HomeHotPresenter extends BasePresenter<IHomeHotView> {

    /* compiled from: HomeHotPresenter.java */
    /* renamed from: e.t.a.h.e.c0$a */
    /* loaded from: classes2.dex */
    public class C5210a implements ResultCallBack<HttpResultPageModel<LiveEntity>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f18128a;

        public C5210a(boolean z) {
            this.f18128a = z;
        }

        /* renamed from: a */
        public void onSuccess(HttpResultPageModel<LiveEntity> httpResultPageModel) {
            if (!HomeHotPresenter.this.m4427h() && httpResultPageModel != null) {
                ((IHomeHotView) HomeHotPresenter.this.m4430e()).mo2976a(httpResultPageModel.dataList, httpResultPageModel.isMorePage(), this.f18128a);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            if (!HomeHotPresenter.this.m4427h()) {
                ((IHomeHotView) HomeHotPresenter.this.m4430e()).mo2975a(this.f18128a);
            }
        }
    }

    /* compiled from: HomeHotPresenter.java */
    /* renamed from: e.t.a.h.e.c0$b */
    /* loaded from: classes2.dex */
    public class C5211b extends ServerResultFunction<HttpResultPageModel<LiveAdEntity>> {
        public C5211b(HomeHotPresenter c0Var) {
        }
    }

    /* compiled from: HomeHotPresenter.java */
    /* renamed from: e.t.a.h.e.c0$c */
    /* loaded from: classes2.dex */
    public class C5212c implements ResultCallBack<AnchorEntity> {
        public C5212c() {
        }

        /* renamed from: a */
        public void onSuccess(AnchorEntity anchorEntity) {
            if (!HomeHotPresenter.this.m4427h() && anchorEntity != null) {
                ((IHomeHotView) HomeHotPresenter.this.m4430e()).mo2978a(anchorEntity);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
        }
    }

    /* compiled from: HomeHotPresenter.java */
    /* renamed from: e.t.a.h.e.c0$d */
    /* loaded from: classes2.dex */
    public class C5213d implements SLLiveSDK.OnAdvChannelCallbackListener {

        /* renamed from: a */
        public final /* synthetic */ String f18131a;

        /* compiled from: HomeHotPresenter.java */
        /* renamed from: e.t.a.h.e.c0$d$a */
        /* loaded from: classes2.dex */
        public class C5214a extends TypeToken<List<BannerEntity>> {
            public C5214a(C5213d dVar) {
            }
        }

        public C5213d(String str) {
            this.f18131a = str;
        }

        @Override // com.slzhibo.library.SLLiveSDK.OnAdvChannelCallbackListener
        public void onAdvDataFail(int i, String str) {
            HomeHotPresenter.this.m4165b(this.f18131a);
        }

        @Override // com.slzhibo.library.SLLiveSDK.OnAdvChannelCallbackListener
        public void onAdvDataSuccess(Context context, String str) {
            try {
                if (TextUtils.isEmpty(str)) {
                    HomeHotPresenter.this.m4165b(this.f18131a);
                    return;
                }
                List<BannerEntity> list = (List) GsonUtils.fromJson(str, new C5214a(this).getType());
                if (list != null && !list.isEmpty()) {
                    if (!HomeHotPresenter.this.m4427h()) {
                        ((IHomeHotView) HomeHotPresenter.this.m4430e()).mo2973o(list);
                        return;
                    }
                    return;
                }
                HomeHotPresenter.this.m4165b(this.f18131a);
            } catch (Exception e) {
                e.printStackTrace();
                HomeHotPresenter.this.m4165b(this.f18131a);
            }
        }
    }

    /* compiled from: HomeHotPresenter.java */
    /* renamed from: e.t.a.h.e.c0$e */
    /* loaded from: classes2.dex */
    public class C5215e extends SimpleRxObserver<List<BannerEntity>> {
        public C5215e() {
        }

        public void accept(List<BannerEntity> list) {
            if (!HomeHotPresenter.this.m4427h()) {
                ((IHomeHotView) HomeHotPresenter.this.m4430e()).mo2973o(list);
            }
        }
    }

    /* compiled from: HomeHotPresenter.java */
    /* renamed from: e.t.a.h.e.c0$f */
    /* loaded from: classes2.dex */
    public class C5216f implements ResultCallBack<List<BannerEntity>> {

        /* renamed from: a */
        public final /* synthetic */ String f18134a;

        public C5216f(String str) {
            this.f18134a = str;
        }

        /* renamed from: a */
        public void onSuccess(List<BannerEntity> list) {
            CacheUtils.saveBannerListByCacheDisk(this.f18134a, list);
            if (!HomeHotPresenter.this.m4427h()) {
                ((IHomeHotView) HomeHotPresenter.this.m4430e()).mo2973o(list);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
        }
    }

    /* compiled from: HomeHotPresenter.java */
    /* renamed from: e.t.a.h.e.c0$g */
    /* loaded from: classes2.dex */
    public class C5217g implements ResultCallBack<List<IndexRankEntity>> {
        public C5217g() {
        }

        /* renamed from: a */
        public void onSuccess(List<IndexRankEntity> list) {
            if (!HomeHotPresenter.this.m4427h() && list != null) {
                ((IHomeHotView) HomeHotPresenter.this.m4430e()).mo2972p(list);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
        }
    }

    /* compiled from: HomeHotPresenter.java */
    /* renamed from: e.t.a.h.e.c0$h */
    /* loaded from: classes2.dex */
    public class C5218h implements ResultCallBack<LiveHelperAppConfigEntity> {
        public C5218h() {
        }

        /* renamed from: a */
        public void onSuccess(LiveHelperAppConfigEntity liveHelperAppConfigEntity) {
            if (!HomeHotPresenter.this.m4427h()) {
                ((IHomeHotView) HomeHotPresenter.this.m4430e()).mo2977a(liveHelperAppConfigEntity);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            if (!HomeHotPresenter.this.m4427h()) {
                ((IHomeHotView) HomeHotPresenter.this.m4430e()).mo2974e();
            }
        }
    }

    public HomeHotPresenter(Context context, IHomeHotView wVar) {
        super(context, wVar);
    }

    /* renamed from: b */
    public final void m4165b(String str) {
        if (CacheUtils.isBannerListByCacheDisk(str)) {
            Observable.m503a(CacheUtils.getBannerListByCacheDisk(str)).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C5215e());
        } else {
            m4435a(this.f17605a.getBannerListService(new RequestParams().getBannerListParams(str)), new HttpRxObserver(m4432c(), (ResultCallBack) new C5216f(str), false, false));
        }
    }

    /* renamed from: i */
    public void m4158i() {
        m4435a(this.f17605a.getStartLiveAppConfigService(new RequestParams().getDefaultParams()), new HttpRxObserver(m4432c(), new C5218h()));
    }

    /* renamed from: j */
    public void m4156j() {
        m4435a(this.f17605a.getIndexRankService(new RequestParams().getDefaultParams()), new HttpRxObserver(m4432c(), (ResultCallBack) new C5217g(), false, false));
    }

    /* renamed from: k */
    public void m4154k() {
        m4435a(this.f17605a.getAnchorAuthService(new RequestParams().getUserIdParams()), new HttpRxObserver(m4432c(), new C5212c(), true));
    }

    /* renamed from: a */
    public void m4171a(StateView stateView, int i, boolean z, boolean z2, LifecycleTransformer lifecycleTransformer) {
        this.f17605a.getV03RecommendListService(new RequestParams().getAdvChannelPageListParams(i)).m484c(new C5211b(this)).m522a(C5352f.f18267b).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) lifecycleTransformer).mo118a((Observer) new HttpRxObserver(m4432c(), new C5210a(z2), stateView, z, false));
    }

    /* renamed from: a */
    public void m4167a(String str) {
        if (SLLiveSDK.getSingleton().isLiveAdvChannel()) {
            m4165b(str);
        } else if (SLLiveSDK.getSingleton().sdkCallbackListener != null) {
            SLLiveSDK.getSingleton().sdkCallbackListener.onAdvChannelListener(m4432c(), str, new C5213d(str));
        }
    }

    /* renamed from: a */
    public void m4170a(LifecycleTransformer lifecycleTransformer) {
        SLLiveSDK.getSingleton().onAllLiveListUpdate(lifecycleTransformer);
    }
}
