package tencent.p108cp;

import com.qq.ssw.v2.nidongde.yingtao.api.model.response.YTCategory;
import com.qq.ssw.v2.nidongde.yingtao.api.model.response.YTLoginResponse;
import com.qq.ssw.v2.nidongde.yingtao.api.model.response.YTResponse;
import com.qq.ssw.v2.nidongde.yingtao.api.model.response.YTVideo;
import java.util.List;
import tencent.p081bu.Retrofit;
import tencent.p113cu.RxJava2CallAdapterFactory;
import tencent.p145du.GsonConverterFactory;
import tencent.p177eu.Field;
import tencent.p177eu.FormUrlEncoded;
import tencent.p177eu.GET;
import tencent.p177eu.Header;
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

/* renamed from: tencent.cp.i */
/* loaded from: classes.dex */
public interface YTApi {

    /* renamed from: a */
    public static final C1430a f7026a = C1430a.f7027a;

    /* compiled from: YTApi.kt */
    /* renamed from: tencent.cp.i$a */
    /* loaded from: classes.dex */
    public static final class C1430a {

        /* renamed from: b */
        public static YTApi f7028b;

        /* renamed from: a */
        public static final /* synthetic */ C1430a f7027a = new C1430a();

        /* renamed from: c */
        public static final AbstractC3560e<Retrofit.C1167b> f7029c = RxJavaPlugins.m7682i(C1431a.f7030a);

        /* compiled from: YTApi.kt */
        /* renamed from: tencent.cp.i$a$a */
        /* loaded from: classes.dex */
        public static final class C1431a extends Lambda implements Functions<Retrofit.C1167b> {

            /* renamed from: a */
            public static final C1431a f7030a = new C1431a();

            public C1431a() {
                super(0);
            }

            @Override // tencent.p672us.Functions
            /* renamed from: b */
            public Retrofit.C1167b mo62b() {
                Retrofit.C1167b bVar = new Retrofit.C1167b();
                OkHttpClient a0Var = RetrofitClient.f20599b;
                OkHttpClient.C2775b f0 = outline.m3628f0(a0Var, a0Var);
                f0.m7675a(new YTInterceptor());
                bVar.m9603c(new OkHttpClient(f0));
                bVar.f6255d.add(new GsonConverterFactory(new C4098j()));
                bVar.f6256e.add(RxJava2CallAdapterFactory.m9304b());
                return bVar;
            }
        }
    }

    @GET("/api/v3/node/detail")
    /* renamed from: a */
    Single<YTResponse<YTVideo>> m9334a(@Query("id") String str, @Header("xx-device-type") String str2, @Header("xx-token") String str3);

    @POST("/api/v3/user/anonymous_login")
    @FormUrlEncoded
    /* renamed from: b */
    Single<YTResponse<YTLoginResponse>> m9333b(@Field("device_id") String str, @Field("device_type") String str2);

    @GET("/api/v3/node/index")
    /* renamed from: c */
    Single<YTResponse<List<YTVideo>>> m9332c(@Header("xx-device-type") String str, @Header("xx-token") String str2, @Query("key") String str3, @Query("tag_id") String str4, @Query("actress_id") String str5, @Query("filter") String str6, @Query("category_id") String str7, @Query("page") String str8, @Query("user_search_keys") String str9, @Query("limit") String str10);

    @GET("/api/v3/taxonomy/category")
    /* renamed from: d */
    Single<YTResponse<List<YTCategory>>> m9331d();
}
