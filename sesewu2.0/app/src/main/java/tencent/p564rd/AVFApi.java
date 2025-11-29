package tencent.p564rd;

import com.qq.ssw.v2.nidongde.avfan.api.model.request.AVFFetchCategoryVideoRequest;
import com.qq.ssw.v2.nidongde.avfan.api.model.request.TJJFetchVideoByStyleRequest;
import com.qq.ssw.v2.nidongde.avfan.api.model.request.TJJFetchZhuanTiRequest;
import com.qq.ssw.v2.nidongde.avfan.api.model.response.AVFEncryptResponse;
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

/* renamed from: tencent.rd.a */
/* loaded from: classes.dex */
public interface AVFApi {

    /* renamed from: a */
    public static final C5149a f19867a = C5149a.f19868a;

    /* compiled from: AVFApi.kt */
    /* renamed from: tencent.rd.a$a */
    /* loaded from: classes.dex */
    public static final class C5149a {

        /* renamed from: b */
        public static AVFApi f19869b;

        /* renamed from: a */
        public static final /* synthetic */ C5149a f19868a = new C5149a();

        /* renamed from: c */
        public static final AbstractC3560e<Retrofit.C1167b> f19870c = RxJavaPlugins.m7682i(C5150a.f19871a);

        /* compiled from: AVFApi.kt */
        /* renamed from: tencent.rd.a$a$a */
        /* loaded from: classes.dex */
        public static final class C5150a extends Lambda implements Functions<Retrofit.C1167b> {

            /* renamed from: a */
            public static final C5150a f19871a = new C5150a();

            public C5150a() {
                super(0);
            }

            @Override // tencent.p672us.Functions
            /* renamed from: b */
            public Retrofit.C1167b mo62b() {
                Retrofit.C1167b bVar = new Retrofit.C1167b();
                OkHttpClient a0Var = RetrofitClient.f20599b;
                OkHttpClient.C2775b f0 = outline.m3628f0(a0Var, a0Var);
                f0.m7675a(new AVFInterceptor());
                bVar.m9603c(new OkHttpClient(f0));
                bVar.f6255d.add(new GsonConverterFactory(new C4098j()));
                bVar.f6256e.add(RxJava2CallAdapterFactory.m9304b());
                return bVar;
            }
        }
    }

    @GET("/api/video/hot/list")
    /* renamed from: c */
    Single<AVFEncryptResponse> m3768c();

    @GET("/api/video/classifyList")
    /* renamed from: d */
    Single<AVFEncryptResponse> m3767d();

    @POST("/api/user/traveler")
    /* renamed from: e */
    Single<LSJTravelerResponse> m3766e(@Body Map<String, String> map);

    @GET("/api/video/tags/getBrushTags")
    /* renamed from: f */
    Single<AVFEncryptResponse> m3765f(@Query("hot") boolean z);

    @GET("/api/video/tags/getTagsByClassify")
    /* renamed from: g */
    Single<AVFEncryptResponse> m3764g(@Query("classifyId") int i);

    @GET("/api/content/getContentList")
    /* renamed from: h */
    Single<AVFEncryptResponse> m3763h(@Query("lastId") int i, @Query("pageSize") int i2);

    @GET("/api/station/queryVideoMore")
    /* renamed from: i */
    Single<AVFEncryptResponse> m3762i(@Query("stationId") int i, @Query("lastId") int i2, @Query("pageSize") int i3);

    @POST("/api/video/getVideos")
    /* renamed from: j */
    Single<AVFEncryptResponse> m3761j(@Body AVFFetchCategoryVideoRequest aVFFetchCategoryVideoRequest);

    @POST("/api/video/brushVideo")
    /* renamed from: k */
    Single<AVFEncryptResponse> m3760k(@Body TJJFetchVideoByStyleRequest tJJFetchVideoByStyleRequest);

    @GET("/api/video/queryVideoByTitle")
    /* renamed from: l */
    Single<AVFEncryptResponse> m3759l(@Query("pageSize") int i, @Query("title") String str, @Query("lastId") int i2);

    @POST("/api/video/queryVideoByChoice")
    /* renamed from: m */
    Single<AVFEncryptResponse> m3758m(@Body TJJFetchZhuanTiRequest tJJFetchZhuanTiRequest);

    @GET("/api/station/queryContentVideo")
    /* renamed from: n */
    Single<AVFEncryptResponse> m3757n(@Query("contentId") int i, @Query("lastId") int i2, @Query("pageSize") int i3);
}
