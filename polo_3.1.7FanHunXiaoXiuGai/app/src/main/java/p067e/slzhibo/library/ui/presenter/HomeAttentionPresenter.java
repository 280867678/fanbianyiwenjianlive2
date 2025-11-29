package p067e.slzhibo.library.ui.presenter;

import android.content.Context;
import com.slzhibo.library.R$string;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.bean.HttpResultPageModel;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.BannerEntity;
import com.slzhibo.library.model.HJProductEntity;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.rxlifecycle2.LifecycleTransformer;
import java.util.ArrayList;
import java.util.List;
import p067e.slzhibo.library.base.BasePresenter;
import p067e.slzhibo.library.ui.view.iview.IHomeAttentionView;
import p067e.slzhibo.library.utils.C5991i;
import io1.reactivex.Observable;
import io1.reactivex.ObservableSource;
import io1.reactivex.ObservableTransformer;
import io1.reactivex.Observer;
import io1.reactivex.functions.BiFunction;
import io1.reactivex.functions.Function;
import io1.reactivex.schedulers.Schedulers;
import io1.reactivex.android.schedulers.AndroidSchedulers;

/* renamed from: e.t.a.h.e.b0 */
/* loaded from: classes2.dex */
public class HomeAttentionPresenter extends BasePresenter<IHomeAttentionView> {

    /* compiled from: HomeAttentionPresenter.java */
    /* renamed from: e.t.a.h.e.b0$a */
    /* loaded from: classes2.dex */
    public class C5202a extends ServerResultFunction<HttpResultPageModel<LiveEntity>> {
        public C5202a(HomeAttentionPresenter b0Var) {
        }
    }

    /* compiled from: HomeAttentionPresenter.java */
    /* renamed from: e.t.a.h.e.b0$b */
    /* loaded from: classes2.dex */
    public class C5203b implements Function<HttpResultPageModel<HJProductEntity>, ObservableSource<List<BannerEntity>>> {
        public C5203b() {
        }

        /* renamed from: a */
        public ObservableSource<List<BannerEntity>> apply(HttpResultPageModel<HJProductEntity> httpResultPageModel) throws Exception {
            List<HJProductEntity> list;
            ArrayList arrayList = new ArrayList();
            if (!(httpResultPageModel == null || (list = httpResultPageModel.dataList) == null)) {
                for (HJProductEntity hJProductEntity : list) {
                    BannerEntity bannerEntity = new BannerEntity();
                    bannerEntity.f4626id = hJProductEntity.productId;
                    bannerEntity.content = HomeAttentionPresenter.this.m4432c().getString(R$string.fq_hj_attention_dynamic_subscribe_tips, hJProductEntity.anchorName, C5991i.m1487b(NumberUtils.string2long(hJProductEntity.createTime) * 1000), hJProductEntity.productName);
                    arrayList.add(bannerEntity);
                }
            }
            return Observable.m503a(arrayList);
        }
    }

    /* compiled from: HomeAttentionPresenter.java */
    /* renamed from: e.t.a.h.e.b0$c */
    /* loaded from: classes2.dex */
    public class C5204c extends ServerResultFunction<HttpResultPageModel<HJProductEntity>> {
        public C5204c(HomeAttentionPresenter b0Var) {
        }
    }

    /* compiled from: HomeAttentionPresenter.java */
    /* renamed from: e.t.a.h.e.b0$d */
    /* loaded from: classes2.dex */
    public class C5205d implements ResultCallBack<List<AnchorEntity>> {
        public C5205d() {
        }

        /* renamed from: a */
        public void onSuccess(List<AnchorEntity> list) {
            if (!HomeAttentionPresenter.this.m4427h() && list != null) {
                ((IHomeAttentionView) HomeAttentionPresenter.this.m4430e()).mo2983c(list);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            if (!HomeAttentionPresenter.this.m4427h()) {
                ((IHomeAttentionView) HomeAttentionPresenter.this.m4430e()).mo2986C();
            }
        }
    }

    /* compiled from: HomeAttentionPresenter.java */
    /* renamed from: e.t.a.h.e.b0$e */
    /* loaded from: classes2.dex */
    public class C5206e implements ResultCallBack<Object> {
        public C5206e() {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            if (!HomeAttentionPresenter.this.m4427h()) {
                ((IHomeAttentionView) HomeAttentionPresenter.this.m4430e()).mo2985a();
            }
        }
    }

    /* compiled from: HomeAttentionPresenter.java */
    /* renamed from: e.t.a.h.e.b0$f */
    /* loaded from: classes2.dex */
    public class C5207f implements ResultCallBack<HttpResultPageModel<LiveEntity>> {

        /* renamed from: a */
        public final /* synthetic */ boolean f18125a;

        public C5207f(boolean z) {
            this.f18125a = z;
        }

        /* renamed from: a */
        public void onSuccess(HttpResultPageModel<LiveEntity> httpResultPageModel) {
            if (!HomeAttentionPresenter.this.m4427h() && httpResultPageModel != null) {
                ((IHomeAttentionView) HomeAttentionPresenter.this.m4430e()).mo2984a(httpResultPageModel.dataList, httpResultPageModel.isHasBanner, httpResultPageModel.isMorePage(), this.f18125a, httpResultPageModel.adapterSpanPosition);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            if (!HomeAttentionPresenter.this.m4427h()) {
                ((IHomeAttentionView) HomeAttentionPresenter.this.m4430e()).mo2982f(this.f18125a);
            }
        }
    }

    public HomeAttentionPresenter(Context context, IHomeAttentionView vVar) {
        super(context, vVar);
    }

    /* renamed from: a */
    public void m4193a(StateView stateView, int i, boolean z, boolean z2, LifecycleTransformer lifecycleTransformer) {
        m4191a(stateView, z, z2, this.f17605a.getAttentionAnchorListService(new RequestParams().getAdvChannelPageListParams(i)).m484c(new C5202a(this)).m479d(new HttpResultFunction()), this.f17605a.productSubscribeListService(new RequestParams().getPageListParams(1)).m484c(new C5204c(this)).m522a(new C5203b()).m479d(new HttpResultFunction()), lifecycleTransformer);
    }

    /* renamed from: b */
    public final int m4185b(List<LiveEntity> list) {
        if (list != null && !list.isEmpty()) {
            int size = list.size();
            if (size <= 2) {
                return 2;
            }
            if (size <= 4 || size >= 4) {
                return 4;
            }
        }
        return -1;
    }

    /* renamed from: a */
    public void m4192a(StateView stateView, boolean z) {
        m4435a(this.f17605a.getRecommendAnchorService(new RequestParams().getPageListParams(1, 3)), new HttpRxObserver(m4432c(), new C5205d(), stateView, z, false));
    }

    /* renamed from: a */
    public void m4189a(String str, int i) {
        m4435a(this.f17605a.getAttentionAnchorService(new RequestParams().getAttentionAnchorParams(str, i)), new HttpRxObserver(m4432c(), new C5206e()));
    }

    /* renamed from: a */
    public final void m4191a(StateView stateView, boolean z, final boolean z2, Observable<HttpResultPageModel<LiveEntity>> mVar, Observable<List<BannerEntity>> mVar2, LifecycleTransformer lifecycleTransformer) {
        Observable.m490b(mVar, mVar2, new BiFunction() { // from class: e.t.a.h.e.e
            @Override // p481f.p482a.p483a0.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return HomeAttentionPresenter.this.m4187a(z2, (HttpResultPageModel) obj, (List) obj2);
            }
        }).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).m508a((ObservableTransformer) lifecycleTransformer).mo118a((Observer) new HttpRxObserver(m4432c(), new C5207f(z2), stateView, z, false));
    }

    /* renamed from: a */
    public /* synthetic */ HttpResultPageModel m4187a(boolean z, HttpResultPageModel httpResultPageModel, List list) throws Exception {
        if (list == null) {
            httpResultPageModel.isHasBanner = false;
            return httpResultPageModel;
        }
        httpResultPageModel.isHasBanner = false;
        List<T> list2 = httpResultPageModel.dataList;
        int b = m4185b((List<LiveEntity>) list2);
        if (z && list2 != 0 && b > -1) {
            List a = m4188a((List<LiveEntity>) list2);
            httpResultPageModel.isHasBanner = true;
            httpResultPageModel.adapterSpanPosition = b;
            LiveEntity liveEntity = new LiveEntity();
            liveEntity.itemType = 3;
            liveEntity.bannerList = list;
            a.add(b, liveEntity);
            httpResultPageModel.dataList = a;
        }
        return httpResultPageModel;
    }

    /* renamed from: a */
    public final List<LiveEntity> m4188a(List<LiveEntity> list) {
        int size = list.size();
        int b = m4185b(list);
        if (size >= 4) {
            return list;
        }
        ArrayList arrayList = new ArrayList(list);
        int size2 = arrayList.size() % b;
        if (size2 <= 0) {
            return arrayList;
        }
        int i = b - size2;
        for (int i2 = 0; i2 < i; i2++) {
            LiveEntity liveEntity = new LiveEntity();
            liveEntity.itemType = 4;
            arrayList.add(liveEntity);
        }
        return arrayList;
    }
}
