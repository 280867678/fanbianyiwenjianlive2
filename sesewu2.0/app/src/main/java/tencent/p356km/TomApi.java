package tencent.p356km;

import com.qq.ssw.v2.nidongde.tom.api.model.response.TomCategoryAndTag;
import com.qq.ssw.v2.nidongde.tom.api.model.response.TomResponse;
import com.qq.ssw.v2.nidongde.tom.api.model.response.TomVideoDetailResponse;
import com.qq.ssw.v2.nidongde.tom.api.model.response.TomVideosResponse;
import com.qq.ssw.v2.nidongde.zyd.api.model.response.ZYDResponse;
import java.util.List;
import java.util.Map;
import tencent.p081bu.Retrofit;
import tencent.p113cu.RxJava2CallAdapterFactory;
import tencent.p145du.GsonConverterFactory;
import tencent.p177eu.FieldMap;
import tencent.p177eu.FormUrlEncoded;
import tencent.p177eu.POST;
import tencent.p331js.RxJavaPlugins;
import tencent.p332jt.OkHttpClient;
import tencent.p455ns.AbstractC3560e;
import tencent.p468oa.C4098j;
import tencent.p578rr.Single;
import tencent.p583s1.outline;
import tencent.p624tb.RetrofitClient;
import tencent.p672us.Functions;
import tencent.p703vs.Lambda;

/* renamed from: tencent.km.i */
/* loaded from: classes.dex */
public interface TomApi {

    /* renamed from: a */
    public static final C2972a f12924a = C2972a.f12925a;

    /* compiled from: TomApi.kt */
    /* renamed from: tencent.km.i$a */
    /* loaded from: classes.dex */
    public static final class C2972a {

        /* renamed from: b */
        public static TomApi f12926b;

        /* renamed from: a */
        public static final /* synthetic */ C2972a f12925a = new C2972a();

        /* renamed from: c */
        public static final AbstractC3560e<Retrofit.C1167b> f12927c = RxJavaPlugins.m7682i(C2973a.f12928a);

        /* compiled from: TomApi.kt */
        /* renamed from: tencent.km.i$a$a */
        /* loaded from: classes.dex */
        public static final class C2973a extends Lambda implements Functions<Retrofit.C1167b> {

            /* renamed from: a */
            public static final C2973a f12928a = new C2973a();

            public C2973a() {
                super(0);
            }

            @Override // tencent.p672us.Functions
            /* renamed from: b */
            public Retrofit.C1167b mo62b() {
                Retrofit.C1167b bVar = new Retrofit.C1167b();
                OkHttpClient a0Var = RetrofitClient.f20599b;
                OkHttpClient.C2775b f0 = outline.m3628f0(a0Var, a0Var);
                f0.m7675a(new TomInterceptor());
                bVar.m9603c(new OkHttpClient(f0));
                bVar.f6255d.add(new GsonConverterFactory(new C4098j()));
                bVar.f6256e.add(RxJava2CallAdapterFactory.m9304b());
                return bVar;
            }
        }
    }

    @POST("/api/getSingleBannerCategoryMovies")
    @FormUrlEncoded
    /* renamed from: a */
    Single<TomResponse<TomVideosResponse>> m7343a(@FieldMap Map<String, String> map);

    @POST("/api/movie/getMovieDetail")
    @FormUrlEncoded
    /* renamed from: b */
    Single<ZYDResponse<TomVideoDetailResponse>> m7342b(@FieldMap Map<String, String> map);

    @POST("/api/movie/movieSearch")
    @FormUrlEncoded
    /* renamed from: c */
    Single<ZYDResponse<TomVideosResponse>> m7341c(@FieldMap Map<String, String> map);

    @POST("/api/getBannerCategories")
    @FormUrlEncoded
    /* renamed from: d */
    Single<TomResponse<List<TomCategoryAndTag>>> m7340d(@FieldMap Map<String, String> map);

    @POST("/api/tag/getTagMoviesDetail")
    @FormUrlEncoded
    /* renamed from: e */
    Single<TomResponse<TomVideosResponse>> m7339e(@FieldMap Map<String, String> map);

    @POST("/api/tag/getTagsInfo")
    @FormUrlEncoded
    /* renamed from: f */
    Single<TomResponse<List<TomCategoryAndTag>>> m7338f(@FieldMap Map<String, String> map);
}
