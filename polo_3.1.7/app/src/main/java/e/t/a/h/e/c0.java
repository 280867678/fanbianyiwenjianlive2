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
import e.t.a.h.f.g.w;
import f.a.m;
import f.a.q;
import f.a.r;
import java.util.List;

/* compiled from: HomeHotPresenter.java */
/* loaded from: classes2.dex */
public class c0 extends e.t.a.e.a<w> {

    /* compiled from: HomeHotPresenter.java */
    /* loaded from: classes2.dex */
    public class a implements ResultCallBack<HttpResultPageModel<LiveEntity>> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ boolean f12336a;

        public a(boolean z) {
            this.f12336a = z;
        }

        /* renamed from: a */
        public void onSuccess(HttpResultPageModel<LiveEntity> httpResultPageModel) {
            if (!c0.this.h() && httpResultPageModel != null) {
                ((w) c0.this.e()).a(httpResultPageModel.dataList, httpResultPageModel.isMorePage(), this.f12336a);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            if (!c0.this.h()) {
                ((w) c0.this.e()).a(this.f12336a);
            }
        }
    }

    /* compiled from: HomeHotPresenter.java */
    /* loaded from: classes2.dex */
    public class b extends ServerResultFunction<HttpResultPageModel<LiveAdEntity>> {
        public b(c0 c0Var) {
        }
    }

    /* compiled from: HomeHotPresenter.java */
    /* loaded from: classes2.dex */
    public class c implements ResultCallBack<AnchorEntity> {
        public c() {
        }

        /* renamed from: a */
        public void onSuccess(AnchorEntity anchorEntity) {
            if (!c0.this.h() && anchorEntity != null) {
                ((w) c0.this.e()).a(anchorEntity);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
        }
    }

    /* compiled from: HomeHotPresenter.java */
    /* loaded from: classes2.dex */
    public class d implements SLLiveSDK.OnAdvChannelCallbackListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ String f12339a;

        /* compiled from: HomeHotPresenter.java */
        /* loaded from: classes2.dex */
        public class a extends TypeToken<List<BannerEntity>> {
            public a(d dVar) {
            }
        }

        public d(String str) {
            this.f12339a = str;
        }

        @Override // com.slzhibo.library.SLLiveSDK.OnAdvChannelCallbackListener
        public void onAdvDataFail(int i2, String str) {
            c0.this.b(this.f12339a);
        }

        @Override // com.slzhibo.library.SLLiveSDK.OnAdvChannelCallbackListener
        public void onAdvDataSuccess(Context context, String str) {
            try {
                if (TextUtils.isEmpty(str)) {
                    c0.this.b(this.f12339a);
                    return;
                }
                List<BannerEntity> list = (List) GsonUtils.fromJson(str, new a(this).getType());
                if (list != null && !list.isEmpty()) {
                    if (!c0.this.h()) {
                        ((w) c0.this.e()).o(list);
                        return;
                    }
                    return;
                }
                c0.this.b(this.f12339a);
            } catch (Exception e2) {
                e2.printStackTrace();
                c0.this.b(this.f12339a);
            }
        }
    }

    /* compiled from: HomeHotPresenter.java */
    /* loaded from: classes2.dex */
    public class e extends SimpleRxObserver<List<BannerEntity>> {
        public e() {
        }

        public void accept(List<BannerEntity> list) {
            if (!c0.this.h()) {
                ((w) c0.this.e()).o(list);
            }
        }
    }

    /* compiled from: HomeHotPresenter.java */
    /* loaded from: classes2.dex */
    public class f implements ResultCallBack<List<BannerEntity>> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ String f12342a;

        public f(String str) {
            this.f12342a = str;
        }

        /* renamed from: a */
        public void onSuccess(List<BannerEntity> list) {
            CacheUtils.saveBannerListByCacheDisk(this.f12342a, list);
            if (!c0.this.h()) {
                ((w) c0.this.e()).o(list);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
        }
    }

    /* compiled from: HomeHotPresenter.java */
    /* loaded from: classes2.dex */
    public class g implements ResultCallBack<List<IndexRankEntity>> {
        public g() {
        }

        /* renamed from: a */
        public void onSuccess(List<IndexRankEntity> list) {
            if (!c0.this.h() && list != null) {
                ((w) c0.this.e()).p(list);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
        }
    }

    /* compiled from: HomeHotPresenter.java */
    /* loaded from: classes2.dex */
    public class h implements ResultCallBack<LiveHelperAppConfigEntity> {
        public h() {
        }

        /* renamed from: a */
        public void onSuccess(LiveHelperAppConfigEntity liveHelperAppConfigEntity) {
            if (!c0.this.h()) {
                ((w) c0.this.e()).a(liveHelperAppConfigEntity);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            if (!c0.this.h()) {
                ((w) c0.this.e()).e();
            }
        }
    }

    public c0(Context context, w wVar) {
        super(context, wVar);
    }

    public final void b(String str) {
        if (CacheUtils.isBannerListByCacheDisk(str)) {
            m.a(CacheUtils.getBannerListByCacheDisk(str)).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((r) new e());
        } else {
            a(this.f11813a.getBannerListService(new RequestParams().getBannerListParams(str)), new HttpRxObserver(c(), (ResultCallBack) new f(str), false, false));
        }
    }

    public void i() {
        a(this.f11813a.getStartLiveAppConfigService(new RequestParams().getDefaultParams()), new HttpRxObserver(c(), new h()));
    }

    public void j() {
        a(this.f11813a.getIndexRankService(new RequestParams().getDefaultParams()), new HttpRxObserver(c(), (ResultCallBack) new g(), false, false));
    }

    public void k() {
        a(this.f11813a.getAnchorAuthService(new RequestParams().getUserIdParams()), new HttpRxObserver(c(), new c(), true));
    }

    public void a(StateView stateView, int i2, boolean z, boolean z2, LifecycleTransformer lifecycleTransformer) {
        this.f11813a.getV03RecommendListService(new RequestParams().getAdvChannelPageListParams(i2)).c(new b(this)).a(e.t.a.h.e.f.f12475b).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((q) lifecycleTransformer).a((r) new HttpRxObserver(c(), new a(z2), stateView, z, false));
    }

    public void a(String str) {
        if (SLLiveSDK.getSingleton().isLiveAdvChannel()) {
            b(str);
        } else if (SLLiveSDK.getSingleton().sdkCallbackListener != null) {
            SLLiveSDK.getSingleton().sdkCallbackListener.onAdvChannelListener(c(), str, new d(str));
        }
    }

    public void a(LifecycleTransformer lifecycleTransformer) {
        SLLiveSDK.getSingleton().onAllLiveListUpdate(lifecycleTransformer);
    }
}
