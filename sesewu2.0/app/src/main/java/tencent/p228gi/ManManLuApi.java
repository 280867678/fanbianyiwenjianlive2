package tencent.p228gi;

import com.qq.ssw.v2.nidongde.manmanlu.api.model.request.ManManLuRegisterRequest;
import com.qq.ssw.v2.nidongde.manmanlu.api.model.response.ManManLuChapterContentResponse;
import com.qq.ssw.v2.nidongde.manmanlu.api.model.response.ManManLuComicDirectoryResponse;
import com.qq.ssw.v2.nidongde.manmanlu.api.model.response.ManManLuDetailResponse;
import com.qq.ssw.v2.nidongde.manmanlu.api.model.response.ManManLuHanManComicsResponse;
import com.qq.ssw.v2.nidongde.manmanlu.api.model.response.ManManLuHotWordsResponse;
import com.qq.ssw.v2.nidongde.manmanlu.api.model.response.ManManLuNovelCategoryResponse;
import com.qq.ssw.v2.nidongde.manmanlu.api.model.response.ManManLuNovelListResponse;
import com.qq.ssw.v2.nidongde.manmanlu.api.model.response.ManManLuResponse;
import com.qq.ssw.v2.nidongde.manmanlu.api.model.response.ManManLuTokenResponse;
import tencent.p081bu.Retrofit;
import tencent.p113cu.RxJava2CallAdapterFactory;
import tencent.p145du.GsonConverterFactory;
import tencent.p177eu.Body;
import tencent.p177eu.GET;
import tencent.p177eu.Header;
import tencent.p177eu.POST;
import tencent.p177eu.Path;
import tencent.p177eu.Query;
import tencent.p177eu.Url;
import tencent.p331js.RxJavaPlugins;
import tencent.p332jt.AbstractC2797k0;
import tencent.p332jt.OkHttpClient;
import tencent.p455ns.AbstractC3560e;
import tencent.p468oa.C4098j;
import tencent.p578rr.Single;
import tencent.p583s1.outline;
import tencent.p624tb.RetrofitClient;
import tencent.p672us.Functions;
import tencent.p703vs.Lambda;

/* renamed from: tencent.gi.a */
/* loaded from: classes.dex */
public interface ManManLuApi {

    /* renamed from: a */
    public static final C2165a f9900a = C2165a.f9901a;

    /* compiled from: ManManLuApi.kt */
    /* renamed from: tencent.gi.a$a */
    /* loaded from: classes.dex */
    public static final class C2165a {

        /* renamed from: b */
        public static ManManLuApi f9902b;

        /* renamed from: a */
        public static final /* synthetic */ C2165a f9901a = new C2165a();

        /* renamed from: c */
        public static final AbstractC3560e<Retrofit.C1167b> f9903c = RxJavaPlugins.m7682i(C2166a.f9904a);

        /* compiled from: ManManLuApi.kt */
        /* renamed from: tencent.gi.a$a$a */
        /* loaded from: classes.dex */
        public static final class C2166a extends Lambda implements Functions<Retrofit.C1167b> {

            /* renamed from: a */
            public static final C2166a f9904a = new C2166a();

            public C2166a() {
                super(0);
            }

            @Override // tencent.p672us.Functions
            /* renamed from: b */
            public Retrofit.C1167b mo62b() {
                Retrofit.C1167b bVar = new Retrofit.C1167b();
                OkHttpClient a0Var = RetrofitClient.f20599b;
                OkHttpClient.C2775b f0 = outline.m3628f0(a0Var, a0Var);
                f0.m7675a(new ManManLuInterceptor());
                bVar.m9603c(new OkHttpClient(f0));
                bVar.f6255d.add(new GsonConverterFactory(new C4098j()));
                bVar.f6256e.add(RxJava2CallAdapterFactory.m9304b());
                return bVar;
            }
        }
    }

    @POST("/v2/register")
    /* renamed from: a */
    Single<ManManLuResponse<ManManLuTokenResponse>> m8417a(@Body ManManLuRegisterRequest manManLuRegisterRequest);

    @GET("/v2/comic/directory/{comicId}")
    /* renamed from: b */
    Single<ManManLuResponse<ManManLuComicDirectoryResponse>> m8416b(@Path("comicId") String str);

    @GET
    /* renamed from: c */
    Single<ManManLuResponse<ManManLuComicDirectoryResponse>> m8415c(@Url String str);

    @GET("/v2/vcheck")
    /* renamed from: d */
    Single<AbstractC2797k0> m8414d(@Header("x-package") String str);

    @GET("/v2/fiction/categoryText")
    /* renamed from: e */
    Single<ManManLuResponse<ManManLuNovelCategoryResponse>> m8413e();

    @GET("/v2/combine/comic/index")
    /* renamed from: f */
    Single<ManManLuResponse<ManManLuHanManComicsResponse>> m8412f(@Query("type") String str);

    @GET("/v2/search/tag")
    /* renamed from: g */
    Single<ManManLuResponse<ManManLuHotWordsResponse>> m8411g();

    @GET("/v2/comic/read")
    /* renamed from: h */
    Single<ManManLuResponse<ManManLuChapterContentResponse>> m8410h(@Query("id") String str, @Query("counts") String str2, @Query("pages") int i);

    @GET("/v2/common/appinfo")
    /* renamed from: i */
    Single<AbstractC2797k0> m8409i();

    @GET("/v2/combine/comic/internal/{comicId}")
    /* renamed from: j */
    Single<ManManLuResponse<ManManLuDetailResponse>> m8408j(@Path("comicId") int i);

    @GET("/v2/combine/startup")
    /* renamed from: k */
    Single<AbstractC2797k0> m8407k(@Query("platform") int i);

    @GET("/v2/fiction/classic/detail")
    /* renamed from: l */
    Single<ManManLuResponse<ManManLuNovelListResponse>> m8406l(@Query("id") int i, @Query("type") int i2, @Query("sort") int i3, @Query("counts") int i4, @Query("pages") int i5);
}
