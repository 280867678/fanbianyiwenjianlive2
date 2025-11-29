package tencent.p483op;

import com.qq.ssw.v2.nidongde.zyd.api.model.request.ZYDCategoryRequest;
import com.qq.ssw.v2.nidongde.zyd.api.model.request.ZYDCategoryVideosRequest;
import com.qq.ssw.v2.nidongde.zyd.api.model.request.ZYDLoginRequest;
import com.qq.ssw.v2.nidongde.zyd.api.model.request.ZYDSearchRequest;
import com.qq.ssw.v2.nidongde.zyd.api.model.request.ZYDVideosRequest;
import com.qq.ssw.v2.nidongde.zyd.api.model.response.ZYDCatesResponse;
import com.qq.ssw.v2.nidongde.zyd.api.model.response.ZYDCommonResponse;
import com.qq.ssw.v2.nidongde.zyd.api.model.response.ZYDIP;
import com.qq.ssw.v2.nidongde.zyd.api.model.response.ZYDLoginResponse;
import com.qq.ssw.v2.nidongde.zyd.api.model.response.ZYDResponse;
import com.qq.ssw.v2.nidongde.zyd.api.model.response.ZYDSearchHotResponse;
import tencent.p081bu.Retrofit;
import tencent.p113cu.RxJava2CallAdapterFactory;
import tencent.p145du.GsonConverterFactory;
import tencent.p177eu.Body;
import tencent.p177eu.GET;
import tencent.p177eu.POST;
import tencent.p177eu.Url;
import tencent.p331js.RxJavaPlugins;
import tencent.p332jt.OkHttpClient;
import tencent.p455ns.AbstractC3560e;
import tencent.p468oa.C4098j;
import tencent.p578rr.Single;
import tencent.p583s1.outline;
import tencent.p624tb.RetrofitClient;
import tencent.p672us.Functions;
import tencent.p703vs.Lambda;

/* renamed from: tencent.op.a */
/* loaded from: classes.dex */
public interface ZYDApi {

    /* renamed from: a */
    public static final C4205a f16538a = C4205a.f16539a;

    /* compiled from: ZYDApi.kt */
    /* renamed from: tencent.op.a$a */
    /* loaded from: classes.dex */
    public static final class C4205a {

        /* renamed from: b */
        public static ZYDApi f16540b;

        /* renamed from: a */
        public static final /* synthetic */ C4205a f16539a = new C4205a();

        /* renamed from: c */
        public static final AbstractC3560e<Retrofit.C1167b> f16541c = RxJavaPlugins.m7682i(C4206a.f16542a);

        /* compiled from: ZYDApi.kt */
        /* renamed from: tencent.op.a$a$a */
        /* loaded from: classes.dex */
        public static final class C4206a extends Lambda implements Functions<Retrofit.C1167b> {

            /* renamed from: a */
            public static final C4206a f16542a = new C4206a();

            public C4206a() {
                super(0);
            }

            @Override // tencent.p672us.Functions
            /* renamed from: b */
            public Retrofit.C1167b mo62b() {
                Retrofit.C1167b bVar = new Retrofit.C1167b();
                OkHttpClient a0Var = RetrofitClient.f20599b;
                OkHttpClient.C2775b f0 = outline.m3628f0(a0Var, a0Var);
                f0.m7675a(new ZYDInterceptor());
                bVar.m9603c(new OkHttpClient(f0));
                bVar.f6255d.add(new GsonConverterFactory(new C4098j()));
                bVar.f6256e.add(RxJava2CallAdapterFactory.m9304b());
                return bVar;
            }
        }
    }

    @POST("/api/v1/search")
    /* renamed from: a */
    Single<ZYDResponse<ZYDSearchHotResponse>> m5298a();

    @POST("/api/v1/login")
    /* renamed from: b */
    Single<ZYDResponse<ZYDLoginResponse>> m5297b(@Body ZYDLoginRequest zYDLoginRequest);

    @POST("/api/v1/search_list")
    /* renamed from: c */
    Single<ZYDResponse<ZYDCommonResponse>> m5296c(@Body ZYDSearchRequest zYDSearchRequest);

    @POST("/api/v1/home")
    /* renamed from: d */
    Single<ZYDResponse<ZYDCommonResponse>> m5295d();

    @GET
    /* renamed from: e */
    Single<ZYDResponse<ZYDIP>> m5294e(@Url String str);

    @POST("/api/v1/cate")
    /* renamed from: f */
    Single<ZYDResponse<ZYDCatesResponse>> m5293f(@Body ZYDCategoryRequest zYDCategoryRequest);

    @POST("/api/v1/video/list")
    /* renamed from: g */
    Single<ZYDResponse<ZYDCommonResponse>> m5292g(@Body ZYDCategoryVideosRequest zYDCategoryVideosRequest);

    @POST("/api/v1/ranking")
    /* renamed from: h */
    Single<ZYDResponse<ZYDCommonResponse>> m5291h(@Body ZYDVideosRequest zYDVideosRequest);

    @POST("/api/v1/news")
    /* renamed from: i */
    Single<ZYDResponse<ZYDCommonResponse>> m5290i(@Body ZYDVideosRequest zYDVideosRequest);
}
