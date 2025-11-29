package tencent.p258hh;

import com.qq.ssw.v2.nidongde.lsj.api.model.request.LSJFetchCategoryVideosRequest;
import com.qq.ssw.v2.nidongde.lsj.api.model.response.LSJEncryptResponse;
import com.qq.ssw.v2.nidongde.lsj.api.model.response.LSJTravelerResponse;
import java.util.Map;
import tencent.p081bu.Retrofit;
import tencent.p113cu.RxJava2CallAdapterFactory;
import tencent.p145du.GsonConverterFactory;
import tencent.p177eu.Body;
import tencent.p177eu.GET;
import tencent.p177eu.POST;
import tencent.p177eu.Query;
import tencent.p331js.RxJavaPlugins;
import tencent.p332jt.OkHttpClient;
import tencent.p455ns.AbstractC3560e;
import tencent.p468oa.C4098j;
import tencent.p578rr.Single;
import tencent.p583s1.outline;
import tencent.p624tb.RetrofitClient;
import tencent.p672us.Functions;
import tencent.p703vs.Lambda;

/* renamed from: tencent.hh.e */
/* loaded from: classes.dex */
public interface LSJApi {

    /* renamed from: a */
    public static final C2298a f10317a = C2298a.f10318a;

    /* compiled from: LSJApi.kt */
    /* renamed from: tencent.hh.e$a */
    /* loaded from: classes.dex */
    public static final class C2298a {

        /* renamed from: b */
        public static LSJApi f10319b;

        /* renamed from: a */
        public static final /* synthetic */ C2298a f10318a = new C2298a();

        /* renamed from: c */
        public static final AbstractC3560e<Retrofit.C1167b> f10320c = RxJavaPlugins.m7682i(C2299a.f10321a);

        /* compiled from: LSJApi.kt */
        /* renamed from: tencent.hh.e$a$a */
        /* loaded from: classes.dex */
        public static final class C2299a extends Lambda implements Functions<Retrofit.C1167b> {

            /* renamed from: a */
            public static final C2299a f10321a = new C2299a();

            public C2299a() {
                super(0);
            }

            @Override // tencent.p672us.Functions
            /* renamed from: b */
            public Retrofit.C1167b mo62b() {
                Retrofit.C1167b bVar = new Retrofit.C1167b();
                OkHttpClient a0Var = RetrofitClient.f20599b;
                OkHttpClient.C2775b f0 = outline.m3628f0(a0Var, a0Var);
                f0.m7675a(new LSJInterceptor());
                bVar.m9603c(new OkHttpClient(f0));
                bVar.f6255d.add(new GsonConverterFactory(new C4098j()));
                bVar.f6256e.add(RxJava2CallAdapterFactory.m9304b());
                return bVar;
            }
        }
    }

    @GET("/api/video/queryVideoByTitle")
    /* renamed from: a */
    Single<LSJEncryptResponse> m8263a(@Query("pageSize") int i, @Query("title") String str, @Query("lastId") int i2, @Query("videoType") int i3);

    @GET("/api/video/choice/list")
    /* renamed from: b */
    Single<LSJEncryptResponse> m8262b(@Query("choiceType") int i);

    @GET("/api/video/hot/list")
    /* renamed from: c */
    Single<LSJEncryptResponse> m8261c();

    @GET("/api/video/userWorks")
    /* renamed from: d */
    Single<LSJEncryptResponse> m8260d(@Query("pageSize") int i, @Query("userId") int i2, @Query("page") int i3);

    @POST("/api/user/traveler")
    /* renamed from: e */
    Single<LSJTravelerResponse> m8259e(@Body Map<String, String> map);

    @GET("/api/av/station/getStations")
    /* renamed from: f */
    Single<LSJEncryptResponse> m8258f();

    @GET("/api/av/station/getStationsMore")
    /* renamed from: g */
    Single<LSJEncryptResponse> m8257g(@Query("stationId") String str, @Query("lastId") int i, @Query("pageSize") int i2);

    @POST("/api/video/queryVideoByChoice")
    /* renamed from: h */
    Single<LSJEncryptResponse> m8256h(@Body LSJFetchCategoryVideosRequest lSJFetchCategoryVideosRequest);

    @GET("/api/original/originalGodRecommendList")
    /* renamed from: i */
    Single<LSJEncryptResponse> m8255i(@Query("pageSize") int i, @Query("page") int i2);

    @GET("/api/video/queryNewVideoMore")
    /* renamed from: j */
    Single<LSJEncryptResponse> m8254j(@Query("pageSize") int i, @Query("page") int i2, @Query("recommendDate") String str);

    @GET("/api/video/getGoldVideo")
    /* renamed from: k */
    Single<LSJEncryptResponse> m8253k(@Query("pageSize") int i, @Query("lastId") int i2, @Query("sortBy") int i3);

    @GET("/api/video/searchRecommendHotVideo")
    /* renamed from: l */
    Single<LSJEncryptResponse> m8252l();

    @GET("/api/video/recommendVideo")
    /* renamed from: m */
    Single<LSJEncryptResponse> m8251m();

    @GET("/api/video/queryNewVideo")
    /* renamed from: n */
    Single<LSJEncryptResponse> m8250n();
}
