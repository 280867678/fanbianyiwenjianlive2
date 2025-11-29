package tencent.p473of;

import com.qq.ssw.v2.nidongde.hongxing.api.model.HXCategoryListRequest;
import com.qq.ssw.v2.nidongde.hongxing.api.model.HXCategoryResponse;
import com.qq.ssw.v2.nidongde.hongxing.api.model.HXHomeIndexModel;
import com.qq.ssw.v2.nidongde.hongxing.api.model.HXHotRequest;
import com.qq.ssw.v2.nidongde.hongxing.api.model.HXHotResponse;
import com.qq.ssw.v2.nidongde.hongxing.api.model.HXLiveData;
import com.qq.ssw.v2.nidongde.hongxing.api.model.HXLiveRequest;
import com.qq.ssw.v2.nidongde.hongxing.api.model.HXLiveResponse;
import com.qq.ssw.v2.nidongde.hongxing.api.model.HXResponse;
import com.qq.ssw.v2.nidongde.hongxing.api.model.HXSearchRequest;
import com.qq.ssw.v2.nidongde.hongxing.api.model.HXSearchTuiJianResponse;
import com.qq.ssw.v2.nidongde.hongxing.api.model.HXVideo;
import com.qq.ssw.v2.nidongde.hongxing.api.model.HXVideoDetailResponse;
import com.qq.ssw.v2.nidongde.hongxing.api.model.HongXingDetailRequest;
import com.qq.ssw.v2.nidongde.hongxing.api.model.HongXingLiveDetailRequest;
import java.util.List;
import tencent.p081bu.Retrofit;
import tencent.p113cu.RxJava2CallAdapterFactory;
import tencent.p145du.GsonConverterFactory;
import tencent.p177eu.Body;
import tencent.p177eu.GET;
import tencent.p177eu.POST;
import tencent.p331js.RxJavaPlugins;
import tencent.p332jt.OkHttpClient;
import tencent.p455ns.AbstractC3560e;
import tencent.p468oa.C4098j;
import tencent.p578rr.Observable;
import tencent.p583s1.outline;
import tencent.p624tb.RetrofitClient;
import tencent.p659uf.HXInterceptor;
import tencent.p672us.Functions;
import tencent.p703vs.Lambda;

/* renamed from: tencent.of.m */
/* loaded from: classes.dex */
public interface HXApi {

    /* renamed from: a */
    public static final C4133a f16417a = C4133a.f16418a;

    /* compiled from: HXApi.kt */
    /* renamed from: tencent.of.m$a */
    /* loaded from: classes.dex */
    public static final class C4133a {

        /* renamed from: b */
        public static HXApi f16419b;

        /* renamed from: a */
        public static final /* synthetic */ C4133a f16418a = new C4133a();

        /* renamed from: c */
        public static final AbstractC3560e<Retrofit.C1167b> f16420c = RxJavaPlugins.m7682i(C4134a.f16421a);

        /* compiled from: HXApi.kt */
        /* renamed from: tencent.of.m$a$a */
        /* loaded from: classes.dex */
        public static final class C4134a extends Lambda implements Functions<Retrofit.C1167b> {

            /* renamed from: a */
            public static final C4134a f16421a = new C4134a();

            public C4134a() {
                super(0);
            }

            @Override // tencent.p672us.Functions
            /* renamed from: b */
            public Retrofit.C1167b mo62b() {
                Retrofit.C1167b bVar = new Retrofit.C1167b();
                OkHttpClient a0Var = RetrofitClient.f20599b;
                OkHttpClient.C2775b f0 = outline.m3628f0(a0Var, a0Var);
                f0.m7675a(new HXInterceptor());
                bVar.m9603c(new OkHttpClient(f0));
                bVar.f6255d.add(new GsonConverterFactory(new C4098j()));
                bVar.f6256e.add(RxJava2CallAdapterFactory.m9304b());
                return bVar;
            }
        }
    }

    @GET("/v2/app/home/index")
    /* renamed from: a */
    Observable<HXResponse<HXHomeIndexModel>> m5341a();

    @POST("/v2/app/cate/filter")
    /* renamed from: b */
    Observable<HXResponse<List<HXVideo>>> m5340b(@Body HXCategoryListRequest hXCategoryListRequest);

    @GET("/v2/app/search/index")
    /* renamed from: c */
    Observable<HXResponse<HXSearchTuiJianResponse>> m5339c();

    @GET("/v2/app/cate/index")
    /* renamed from: d */
    Observable<HXResponse<List<HXCategoryResponse>>> m5338d();

    @POST("/v2/app/hot/index")
    /* renamed from: e */
    Observable<HXResponse<HXHotResponse>> m5337e(@Body HXHotRequest hXHotRequest);

    @POST("/v2/app/live/list")
    /* renamed from: f */
    Observable<HXResponse<HXLiveResponse>> m5336f(@Body HXLiveRequest hXLiveRequest);

    @POST("/v2/app/live/detail")
    /* renamed from: g */
    Observable<HXResponse<HXLiveData>> m5335g(@Body HongXingLiveDetailRequest hongXingLiveDetailRequest);

    @POST("/v2/app/search/keyword")
    /* renamed from: h */
    Observable<HXResponse<List<HXVideo>>> m5334h(@Body HXSearchRequest hXSearchRequest);

    @POST("/v2/app/video/detail")
    /* renamed from: i */
    Observable<HXResponse<HXVideoDetailResponse>> m5333i(@Body HongXingDetailRequest hongXingDetailRequest);
}
