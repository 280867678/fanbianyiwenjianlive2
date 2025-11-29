package tencent.p226gg;

import com.qq.ssw.v2.nidongde.p012ks.api.model.response.KSConfigResponse;
import com.qq.ssw.v2.nidongde.p012ks.api.model.response.KSResponse;
import com.qq.ssw.v2.nidongde.p012ks.api.model.response.KSTabResponse;
import com.qq.ssw.v2.nidongde.p012ks.api.model.response.KSUserInfoResponse;
import com.qq.ssw.v2.nidongde.p012ks.api.model.response.KSVideo;
import com.qq.ssw.v2.nidongde.p012ks.api.model.response.KSVideosResponse;
import java.util.List;
import java.util.concurrent.TimeUnit;
import tencent.p081bu.Retrofit;
import tencent.p113cu.RxJava2CallAdapterFactory;
import tencent.p145du.GsonConverterFactory;
import tencent.p177eu.Field;
import tencent.p177eu.FormUrlEncoded;
import tencent.p177eu.POST;
import tencent.p177eu.Url;
import tencent.p331js.RxJavaPlugins;
import tencent.p332jt.OkHttpClient;
import tencent.p455ns.AbstractC3560e;
import tencent.p474og.KSInterceptor;
import tencent.p578rr.Single;
import tencent.p583s1.outline;
import tencent.p624tb.RetrofitClient;
import tencent.p672us.Functions;
import tencent.p703vs.Lambda;

/* renamed from: tencent.gg.i */
/* loaded from: classes.dex */
public interface KSApi {

    /* renamed from: a */
    public static final C2158a f9886a = C2158a.f9887a;

    /* compiled from: KSApi.kt */
    /* renamed from: tencent.gg.i$a */
    /* loaded from: classes.dex */
    public static final class C2158a {

        /* renamed from: b */
        public static KSApi f9888b;

        /* renamed from: a */
        public static final /* synthetic */ C2158a f9887a = new C2158a();

        /* renamed from: c */
        public static final AbstractC3560e<Retrofit.C1167b> f9889c = RxJavaPlugins.m7682i(C2159a.f9890a);

        /* compiled from: KSApi.kt */
        /* renamed from: tencent.gg.i$a$a */
        /* loaded from: classes.dex */
        public static final class C2159a extends Lambda implements Functions<Retrofit.C1167b> {

            /* renamed from: a */
            public static final C2159a f9890a = new C2159a();

            public C2159a() {
                super(0);
            }

            @Override // tencent.p672us.Functions
            /* renamed from: b */
            public Retrofit.C1167b mo62b() {
                Retrofit.C1167b bVar = new Retrofit.C1167b();
                OkHttpClient a0Var = RetrofitClient.f20599b;
                OkHttpClient.C2775b f0 = outline.m3628f0(a0Var, a0Var);
                TimeUnit timeUnit = TimeUnit.SECONDS;
                f0.m7672d(60L, timeUnit);
                f0.m7673c(60L, timeUnit);
                f0.m7670f(60L, timeUnit);
                f0.m7675a(new KSInterceptor());
                bVar.f6255d.add(new GsonConverterFactory(outline.m3619k(bVar, new OkHttpClient(f0))));
                bVar.f6256e.add(RxJava2CallAdapterFactory.m9304b());
                return bVar;
            }
        }
    }

    @POST("/api/home/getConfig")
    @FormUrlEncoded
    /* renamed from: a */
    Single<KSResponse<KSConfigResponse>> m8428a(@Field("timestamp") long j, @Field("data") String str, @Field("sign") String str2, @Field("_ver") String str3);

    @POST("/v2/search/mv")
    @FormUrlEncoded
    /* renamed from: b */
    Single<KSResponse<KSVideosResponse>> m8427b(@Field("timestamp") long j, @Field("data") String str, @Field("sign") String str2, @Field("_ver") String str3);

    @POST("/v2/user/getBaseInfo")
    @FormUrlEncoded
    /* renamed from: c */
    Single<KSResponse<KSUserInfoResponse>> m8426c(@Field("timestamp") long j, @Field("data") String str, @Field("sign") String str2, @Field("_ver") String str3);

    @POST
    @FormUrlEncoded
    /* renamed from: d */
    Single<KSResponse<KSVideo>> m8425d(@Url String str, @Field("timestamp") long j, @Field("data") String str2, @Field("sign") String str3, @Field("_ver") String str4);

    @POST("/v2/mv/getFeature")
    @FormUrlEncoded
    /* renamed from: e */
    Single<KSResponse<List<KSVideo>>> m8424e(@Field("timestamp") long j, @Field("data") String str, @Field("sign") String str2, @Field("_ver") String str3);

    @POST("/v2/mv/listForTag")
    @FormUrlEncoded
    /* renamed from: f */
    Single<KSResponse<List<KSVideo>>> m8423f(@Field("timestamp") long j, @Field("data") String str, @Field("sign") String str2, @Field("_ver") String str3);

    @POST("/v2/ChargeVideo/recommend")
    @FormUrlEncoded
    /* renamed from: g */
    Single<KSResponse<KSVideosResponse>> m8422g(@Field("timestamp") long j, @Field("data") String str, @Field("sign") String str2, @Field("_ver") String str3);

    @POST
    @FormUrlEncoded
    /* renamed from: h */
    Single<KSResponse<KSTabResponse>> m8421h(@Url String str, @Field("timestamp") long j, @Field("data") String str2, @Field("sign") String str3, @Field("_ver") String str4);

    @POST("/api/users/videos")
    @FormUrlEncoded
    /* renamed from: i */
    Single<KSResponse<List<KSVideo>>> m8420i(@Field("timestamp") long j, @Field("data") String str, @Field("sign") String str2, @Field("_ver") String str3);

    @POST("/v2/ChargeVideo/tag")
    @FormUrlEncoded
    /* renamed from: j */
    Single<KSResponse<KSVideosResponse>> m8419j(@Field("timestamp") long j, @Field("data") String str, @Field("sign") String str2, @Field("_ver") String str3);

    @POST("/v2/dailyvideo/list")
    @FormUrlEncoded
    /* renamed from: k */
    Single<KSResponse<KSVideosResponse>> m8418k(@Field("timestamp") long j, @Field("data") String str, @Field("sign") String str2, @Field("_ver") String str3);
}
