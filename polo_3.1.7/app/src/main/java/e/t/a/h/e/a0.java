package e.t.a.h.e;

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
import e.t.a.h.f.g.u;
import f.a.m;
import f.a.q;
import f.a.r;
import java.util.List;

/* compiled from: HomeAllPresenter.java */
/* loaded from: classes2.dex */
public class a0 extends e.t.a.e.a<u> {

    /* compiled from: HomeAllPresenter.java */
    /* loaded from: classes2.dex */
    public class a implements ResultCallBack<HttpResultPageModel<LiveEntity>> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ boolean f12318a;

        public a(boolean z) {
            this.f12318a = z;
        }

        /* renamed from: a */
        public void onSuccess(HttpResultPageModel<LiveEntity> httpResultPageModel) {
            if (!a0.this.h() && httpResultPageModel != null) {
                ((u) a0.this.e()).a(httpResultPageModel.dataList, false, httpResultPageModel.isMorePage(), this.f12318a);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            if (!a0.this.h()) {
                ((u) a0.this.e()).a(this.f12318a);
            }
        }
    }

    /* compiled from: HomeAllPresenter.java */
    /* loaded from: classes2.dex */
    public class b extends ServerResultFunction<HttpResultPageModel<LiveAdEntity>> {
        public b(a0 a0Var) {
        }
    }

    /* compiled from: HomeAllPresenter.java */
    /* loaded from: classes2.dex */
    public class c implements SLLiveSDK.OnAdvChannelCallbackListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ StateView f12320a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ int f12321b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ boolean f12322c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ boolean f12323d;

        /* renamed from: e  reason: collision with root package name */
        public final /* synthetic */ LifecycleTransformer f12324e;

        /* compiled from: HomeAllPresenter.java */
        /* loaded from: classes2.dex */
        public class a extends TypeToken<List<BannerEntity>> {
            public a(c cVar) {
            }
        }

        /* compiled from: HomeAllPresenter.java */
        /* loaded from: classes2.dex */
        public class b extends ServerResultFunction<HttpResultPageModel<LiveAdEntity>> {
            public b(c cVar) {
            }
        }

        public c(StateView stateView, int i2, boolean z, boolean z2, LifecycleTransformer lifecycleTransformer) {
            this.f12320a = stateView;
            this.f12321b = i2;
            this.f12322c = z;
            this.f12323d = z2;
            this.f12324e = lifecycleTransformer;
        }

        @Override // com.slzhibo.library.SLLiveSDK.OnAdvChannelCallbackListener
        public void onAdvDataFail(int i2, String str) {
            a0.this.c(this.f12320a, this.f12321b, this.f12322c, this.f12323d, this.f12324e);
        }

        @Override // com.slzhibo.library.SLLiveSDK.OnAdvChannelCallbackListener
        public void onAdvDataSuccess(Context context, String str) {
            try {
                if (TextUtils.isEmpty(str)) {
                    a0.this.c(this.f12320a, this.f12321b, this.f12322c, this.f12323d, this.f12324e);
                    return;
                }
                List list = (List) GsonUtils.fromJson(str, new a(this).getType());
                if (list != null && !list.isEmpty()) {
                    a0.this.a(this.f12320a, this.f12322c, this.f12323d, a0.this.f11813a.getV03AllListService(new RequestParams().getAdvChannelPageListParams(this.f12321b)).c(new b(this)).a(e.t.a.h.e.a.f12317b).d(new HttpResultFunction()), m.a(list), this.f12324e);
                    return;
                }
                a0.this.c(this.f12320a, this.f12321b, this.f12322c, this.f12323d, this.f12324e);
            } catch (Exception unused) {
                a0.this.c(this.f12320a, this.f12321b, this.f12322c, this.f12323d, this.f12324e);
            }
        }
    }

    /* compiled from: HomeAllPresenter.java */
    /* loaded from: classes2.dex */
    public class d extends ServerResultFunction<HttpResultPageModel<LiveAdEntity>> {
        public d(a0 a0Var) {
        }
    }

    /* compiled from: HomeAllPresenter.java */
    /* loaded from: classes2.dex */
    public class e extends ServerResultFunction<List<BannerEntity>> {
        public e(a0 a0Var) {
        }
    }

    /* compiled from: HomeAllPresenter.java */
    /* loaded from: classes2.dex */
    public class f implements ResultCallBack<HttpResultPageModel<LiveEntity>> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ boolean f12326a;

        public f(boolean z) {
            this.f12326a = z;
        }

        /* renamed from: a */
        public void onSuccess(HttpResultPageModel<LiveEntity> httpResultPageModel) {
            if (!a0.this.h() && httpResultPageModel != null) {
                ((u) a0.this.e()).a(httpResultPageModel.dataList, httpResultPageModel.isHasBanner, httpResultPageModel.isMorePage(), this.f12326a);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            if (!a0.this.h()) {
                ((u) a0.this.e()).a(this.f12326a);
            }
        }
    }

    public a0(Context context, u uVar) {
        super(context, uVar);
    }

    public void b(StateView stateView, int i2, boolean z, boolean z2, LifecycleTransformer lifecycleTransformer) {
        if (SLLiveSDK.getSingleton().isLiveAdvChannel()) {
            c(stateView, i2, z, z2, lifecycleTransformer);
            return;
        }
        if (stateView != null && z) {
            stateView.c();
        }
        if (SLLiveSDK.getSingleton().sdkCallbackListener != null) {
            SLLiveSDK.getSingleton().sdkCallbackListener.onAdvChannelListener(c(), "5", new c(stateView, i2, z, z2, lifecycleTransformer));
        }
    }

    public final void c(StateView stateView, int i2, boolean z, boolean z2, LifecycleTransformer lifecycleTransformer) {
        m<List<BannerEntity>> mVar;
        m<HttpResultPageModel<LiveEntity>> d2 = this.f11813a.getV03AllListService(new RequestParams().getAdvChannelPageListParams(i2)).c(new d(this)).a(e.t.a.h.e.c.f12335b).d(new HttpResultFunction());
        if (CacheUtils.isBannerListByCacheDisk("5")) {
            mVar = m.a(CacheUtils.getBannerListByCacheDisk("5"));
        } else {
            mVar = this.f11813a.getBannerListService(new RequestParams().getBannerListParams("5")).c(new e(this)).d(new HttpResultFunction());
        }
        a(stateView, z, z2, d2, mVar, lifecycleTransformer);
    }

    public void a(StateView stateView, int i2, boolean z, boolean z2, LifecycleTransformer lifecycleTransformer) {
        this.f11813a.getV03AllListService(new RequestParams().getAdvChannelPageListParams(i2)).c(new b(this)).a(e.t.a.h.e.b.f12329b).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((q) lifecycleTransformer).a((r) new HttpRxObserver(c(), new a(z2), stateView, z, false));
    }

    public final void a(StateView stateView, boolean z, boolean z2, m<HttpResultPageModel<LiveEntity>> mVar, m<List<BannerEntity>> mVar2, LifecycleTransformer lifecycleTransformer) {
        m.b(mVar, mVar2, e.t.a.h.e.d.f12453a).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((q) lifecycleTransformer).a((r) new HttpRxObserver(c(), new f(z2), stateView, z, false));
    }

    public static /* synthetic */ HttpResultPageModel a(HttpResultPageModel httpResultPageModel, List list) throws Exception {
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
