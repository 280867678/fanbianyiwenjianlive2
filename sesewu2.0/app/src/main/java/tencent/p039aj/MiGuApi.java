package tencent.p039aj;

import com.franmontiel.persistentcookiejar.ClearableCookieJar;
import com.qq.ssw.v2.nidongde.migu.api.model.MiGuCategory;
import com.qq.ssw.v2.nidongde.migu.api.model.MiGuLoginInfo;
import com.qq.ssw.v2.nidongde.migu.api.model.MiGuResponse;
import com.qq.ssw.v2.nidongde.migu.api.model.MiGuUserInfo;
import com.qq.ssw.v2.nidongde.migu.api.model.MiGuVIdeo;
import com.qq.ssw.v2.nidongde.migu.api.model.MiGuVideoDetailResponse;
import java.util.List;
import java.util.Objects;
import tencent.p081bu.Retrofit;
import tencent.p113cu.RxJava2CallAdapterFactory;
import tencent.p145du.GsonConverterFactory;
import tencent.p177eu.GET;
import tencent.p177eu.Query;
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

/* renamed from: tencent.aj.i */
/* loaded from: classes.dex */
public interface MiGuApi {

    /* renamed from: a */
    public static final C0915a f5538a = C0915a.f5539a;

    /* compiled from: MiGuApi.kt */
    /* renamed from: tencent.aj.i$a */
    /* loaded from: classes.dex */
    public static final class C0915a {

        /* renamed from: b */
        public static MiGuApi f5540b;

        /* renamed from: a */
        public static final /* synthetic */ C0915a f5539a = new C0915a();

        /* renamed from: c */
        public static final AbstractC3560e<Retrofit.C1167b> f5541c = RxJavaPlugins.m7682i(C0916a.f5542a);

        /* compiled from: MiGuApi.kt */
        /* renamed from: tencent.aj.i$a$a */
        /* loaded from: classes.dex */
        public static final class C0916a extends Lambda implements Functions<Retrofit.C1167b> {

            /* renamed from: a */
            public static final C0916a f5542a = new C0916a();

            public C0916a() {
                super(0);
            }

            @Override // tencent.p672us.Functions
            /* renamed from: b */
            public Retrofit.C1167b mo62b() {
                Retrofit.C1167b bVar = new Retrofit.C1167b();
                OkHttpClient a0Var = RetrofitClient.f20599b;
                OkHttpClient.C2775b f0 = outline.m3628f0(a0Var, a0Var);
                ClearableCookieJar clearableCookieJar = RetrofitClient.f20598a;
                Objects.requireNonNull(clearableCookieJar, "cookieJar == null");
                f0.f12063i = clearableCookieJar;
                f0.m7675a(new MiGuInterceptor());
                bVar.m9603c(new OkHttpClient(f0));
                bVar.f6255d.add(new GsonConverterFactory(new C4098j()));
                bVar.f6256e.add(RxJava2CallAdapterFactory.m9304b());
                return bVar;
            }
        }
    }

    @GET("appapi/")
    /* renamed from: a */
    Single<MiGuResponse<List<MiGuCategory>>> m9875a(@Query("service") String str, @Query("sdkver") String str2, @Query("signature") String str3, @Query("sdktype") String str4, @Query("uid") String str5, @Query("token") String str6);

    @GET("appapi/")
    /* renamed from: b */
    Single<MiGuResponse<MiGuVideoDetailResponse>> m9874b(@Query("service") String str, @Query("sdkver") String str2, @Query("signature") String str3, @Query("sdktype") String str4, @Query("hvideoid") String str5, @Query("uid") String str6, @Query("token") String str7);

    @GET("appapi/")
    /* renamed from: c */
    Single<MiGuResponse<List<MiGuLoginInfo>>> m9873c(@Query("service") String str, @Query("sdkver") String str2, @Query("signature") String str3, @Query("sdktype") String str4, @Query("openid") String str5, @Query("source") String str6, @Query("md5sign") String str7);

    @GET("appapi/")
    /* renamed from: d */
    Single<MiGuResponse<List<MiGuVIdeo>>> m9872d(@Query("service") String str, @Query("sdkver") String str2, @Query("signature") String str3, @Query("sdktype") String str4, @Query("hclassid") String str5, @Query("uid") String str6, @Query("token") String str7, @Query("p") int i);

    @GET("appapi/")
    /* renamed from: e */
    Single<MiGuResponse<List<MiGuUserInfo>>> m9871e(@Query("service") String str, @Query("sdkver") String str2, @Query("signature") String str3, @Query("sdktype") String str4, @Query("uid") String str5, @Query("token") String str6);

    @GET("appapi/")
    /* renamed from: f */
    Single<AbstractC2797k0> m9870f(@Query("service") String str, @Query("sdkver") String str2, @Query("signature") String str3, @Query("sdktype") String str4, @Query("uid") String str5, @Query("token") String str6, @Query("device_id") String str7);

    @GET("appapi/")
    /* renamed from: g */
    Single<MiGuResponse<List<MiGuVIdeo>>> m9869g(@Query("service") String str, @Query("sdkver") String str2, @Query("signature") String str3, @Query("sdktype") String str4, @Query("p") int i, @Query("keyword") String str5);
}
