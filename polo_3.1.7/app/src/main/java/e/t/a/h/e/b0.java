package e.t.a.h.e;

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
import e.t.a.h.f.g.v;
import e.t.a.i.i;
import f.a.a0.h;
import f.a.m;
import f.a.p;
import f.a.q;
import f.a.r;
import java.util.ArrayList;
import java.util.List;

/* compiled from: HomeAttentionPresenter.java */
/* loaded from: classes2.dex */
public class b0 extends e.t.a.e.a<v> {

    /* compiled from: HomeAttentionPresenter.java */
    /* loaded from: classes2.dex */
    public class a extends ServerResultFunction<HttpResultPageModel<LiveEntity>> {
        public a(b0 b0Var) {
        }
    }

    /* compiled from: HomeAttentionPresenter.java */
    /* loaded from: classes2.dex */
    public class b implements h<HttpResultPageModel<HJProductEntity>, p<List<BannerEntity>>> {
        public b() {
        }

        /* renamed from: a */
        public p<List<BannerEntity>> apply(HttpResultPageModel<HJProductEntity> httpResultPageModel) throws Exception {
            List<HJProductEntity> list;
            ArrayList arrayList = new ArrayList();
            if (!(httpResultPageModel == null || (list = httpResultPageModel.dataList) == null)) {
                for (HJProductEntity hJProductEntity : list) {
                    BannerEntity bannerEntity = new BannerEntity();
                    bannerEntity.id = hJProductEntity.productId;
                    bannerEntity.content = b0.this.c().getString(R$string.fq_hj_attention_dynamic_subscribe_tips, hJProductEntity.anchorName, i.b(NumberUtils.string2long(hJProductEntity.createTime) * 1000), hJProductEntity.productName);
                    arrayList.add(bannerEntity);
                }
            }
            return m.a(arrayList);
        }
    }

    /* compiled from: HomeAttentionPresenter.java */
    /* loaded from: classes2.dex */
    public class c extends ServerResultFunction<HttpResultPageModel<HJProductEntity>> {
        public c(b0 b0Var) {
        }
    }

    /* compiled from: HomeAttentionPresenter.java */
    /* loaded from: classes2.dex */
    public class d implements ResultCallBack<List<AnchorEntity>> {
        public d() {
        }

        /* renamed from: a */
        public void onSuccess(List<AnchorEntity> list) {
            if (!b0.this.h() && list != null) {
                ((v) b0.this.e()).c(list);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            if (!b0.this.h()) {
                ((v) b0.this.e()).C();
            }
        }
    }

    /* compiled from: HomeAttentionPresenter.java */
    /* loaded from: classes2.dex */
    public class e implements ResultCallBack<Object> {
        public e() {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            if (!b0.this.h()) {
                ((v) b0.this.e()).a();
            }
        }
    }

    /* compiled from: HomeAttentionPresenter.java */
    /* loaded from: classes2.dex */
    public class f implements ResultCallBack<HttpResultPageModel<LiveEntity>> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ boolean f12333a;

        public f(boolean z) {
            this.f12333a = z;
        }

        /* renamed from: a */
        public void onSuccess(HttpResultPageModel<LiveEntity> httpResultPageModel) {
            if (!b0.this.h() && httpResultPageModel != null) {
                ((v) b0.this.e()).a(httpResultPageModel.dataList, httpResultPageModel.isHasBanner, httpResultPageModel.isMorePage(), this.f12333a, httpResultPageModel.adapterSpanPosition);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            if (!b0.this.h()) {
                ((v) b0.this.e()).f(this.f12333a);
            }
        }
    }

    public b0(Context context, v vVar) {
        super(context, vVar);
    }

    public void a(StateView stateView, int i2, boolean z, boolean z2, LifecycleTransformer lifecycleTransformer) {
        a(stateView, z, z2, this.f11813a.getAttentionAnchorListService(new RequestParams().getAdvChannelPageListParams(i2)).c(new a(this)).d(new HttpResultFunction()), this.f11813a.productSubscribeListService(new RequestParams().getPageListParams(1)).c(new c(this)).a(new b()).d(new HttpResultFunction()), lifecycleTransformer);
    }

    public final int b(List<LiveEntity> list) {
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

    public void a(StateView stateView, boolean z) {
        a(this.f11813a.getRecommendAnchorService(new RequestParams().getPageListParams(1, 3)), new HttpRxObserver(c(), new d(), stateView, z, false));
    }

    public void a(String str, int i2) {
        a(this.f11813a.getAttentionAnchorService(new RequestParams().getAttentionAnchorParams(str, i2)), new HttpRxObserver(c(), new e()));
    }

    public final void a(StateView stateView, boolean z, final boolean z2, m<HttpResultPageModel<LiveEntity>> mVar, m<List<BannerEntity>> mVar2, LifecycleTransformer lifecycleTransformer) {
        m.b(mVar, mVar2, new f.a.a0.b() { // from class: e.t.a.h.e.e
            @Override // f.a.a0.b
            public final Object apply(Object obj, Object obj2) {
                return b0.this.a(z2, (HttpResultPageModel) obj, (List) obj2);
            }
        }).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((q) lifecycleTransformer).a((r) new HttpRxObserver(c(), new f(z2), stateView, z, false));
    }

    public /* synthetic */ HttpResultPageModel a(boolean z, HttpResultPageModel httpResultPageModel, List list) throws Exception {
        if (list == null) {
            httpResultPageModel.isHasBanner = false;
            return httpResultPageModel;
        }
        httpResultPageModel.isHasBanner = false;
        List<T> list2 = httpResultPageModel.dataList;
        int b2 = b((List<LiveEntity>) list2);
        if (z && list2 != 0 && b2 > -1) {
            List a2 = a((List<LiveEntity>) list2);
            httpResultPageModel.isHasBanner = true;
            httpResultPageModel.adapterSpanPosition = b2;
            LiveEntity liveEntity = new LiveEntity();
            liveEntity.itemType = 3;
            liveEntity.bannerList = list;
            a2.add(b2, liveEntity);
            httpResultPageModel.dataList = a2;
        }
        return httpResultPageModel;
    }

    public final List<LiveEntity> a(List<LiveEntity> list) {
        int size = list.size();
        int b2 = b(list);
        if (size >= 4) {
            return list;
        }
        ArrayList arrayList = new ArrayList(list);
        int size2 = arrayList.size() % b2;
        if (size2 <= 0) {
            return arrayList;
        }
        int i2 = b2 - size2;
        for (int i3 = 0; i3 < i2; i3++) {
            LiveEntity liveEntity = new LiveEntity();
            liveEntity.itemType = 4;
            arrayList.add(liveEntity);
        }
        return arrayList;
    }
}
