package tencent.p603sl;

import com.qq.ssw.v2.nidongde.p012ks.api.model.response.KSResponse;
import com.qq.ssw.v2.nidongde.p012ks.api.model.response.KSTab;
import com.qq.ssw.v2.nidongde.smt.api.modle.response.SMTFeatureVideosResponse;
import com.qq.ssw.v2.nidongde.smt.api.modle.response.SMTFilterAVResponse;
import com.qq.ssw.v2.nidongde.smt.api.modle.response.SMTHotWordResponse;
import com.qq.ssw.v2.nidongde.smt.api.modle.response.SMTPlayerConfigResponse;
import com.qq.ssw.v2.nidongde.smt.api.modle.response.SMTUserInfo;
import com.qq.ssw.v2.nidongde.smt.api.modle.response.SMTVideoDetailResponse;
import com.qq.ssw.v2.nidongde.smt.api.modle.response.SMTVideosResponse;
import com.qq.ssw.v2.nidongde.smt.api.modle.response.SMTVipVideosResponse;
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
import tencent.p468oa.C4098j;
import tencent.p474og.KSInterceptor;
import tencent.p578rr.Single;
import tencent.p583s1.outline;
import tencent.p624tb.RetrofitClient;
import tencent.p672us.Functions;
import tencent.p703vs.Lambda;

/* renamed from: tencent.sl.h */
/* loaded from: classes.dex */
public interface SMTApi {

    /* renamed from: a */
    public static final C5340a f20345a = C5340a.f20346a;

    /* compiled from: SMTApi.kt */
    /* renamed from: tencent.sl.h$a */
    /* loaded from: classes.dex */
    public static final class C5340a {

        /* renamed from: b */
        public static SMTApi f20347b;

        /* renamed from: a */
        public static final /* synthetic */ C5340a f20346a = new C5340a();

        /* renamed from: c */
        public static final AbstractC3560e<Retrofit.C1167b> f20348c = RxJavaPlugins.m7682i(C5341a.f20349a);

        /* compiled from: SMTApi.kt */
        /* renamed from: tencent.sl.h$a$a */
        /* loaded from: classes.dex */
        public static final class C5341a extends Lambda implements Functions<Retrofit.C1167b> {

            /* renamed from: a */
            public static final C5341a f20349a = new C5341a();

            public C5341a() {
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
                f0.m7675a(new KSInterceptor(true));
                bVar.m9603c(new OkHttpClient(f0));
                bVar.f6255d.add(new GsonConverterFactory(new C4098j()));
                bVar.f6256e.add(RxJava2CallAdapterFactory.m9304b());
                return bVar;
            }
        }
    }

    @POST("/api.php/api/home/getConfig")
    @FormUrlEncoded
    /* renamed from: a */
    Single<KSResponse<SMTPlayerConfigResponse>> m3501a(@Field("timestamp") long j, @Field("data") String str, @Field("sign") String str2, @Field("_ver") String str3);

    @POST("/api.php/api/av/searchAv")
    @FormUrlEncoded
    /* renamed from: b */
    Single<KSResponse<SMTVideosResponse>> m3500b(@Field("timestamp") long j, @Field("data") String str, @Field("sign") String str2, @Field("_ver") String str3);

    @POST("/api.php/api/users/getBaseInfo")
    @FormUrlEncoded
    /* renamed from: c */
    Single<KSResponse<SMTUserInfo>> m3499c(@Field("timestamp") long j, @Field("data") String str, @Field("sign") String str2, @Field("_ver") String str3);

    @POST("/api.php/api/av/feature")
    @FormUrlEncoded
    /* renamed from: d */
    Single<KSResponse<SMTFeatureVideosResponse>> m3498d(@Field("timestamp") long j, @Field("data") String str, @Field("sign") String str2, @Field("_ver") String str3);

    @POST("/api.php/api/av/detail")
    @FormUrlEncoded
    /* renamed from: e */
    Single<KSResponse<SMTVideoDetailResponse>> m3497e(@Field("timestamp") long j, @Field("data") String str, @Field("sign") String str2, @Field("_ver") String str3);

    @POST("/api.php/api/av/searchIndex")
    @FormUrlEncoded
    /* renamed from: f */
    Single<KSResponse<SMTHotWordResponse>> m3496f(@Field("timestamp") long j, @Field("data") String str, @Field("sign") String str2, @Field("_ver") String str3);

    @POST("/api.php/api/av/daily")
    @FormUrlEncoded
    /* renamed from: g */
    Single<KSResponse<SMTVideosResponse>> m3495g(@Field("timestamp") long j, @Field("data") String str, @Field("sign") String str2, @Field("_ver") String str3);

    @POST("/api.php/api/av/detailRecommend")
    @FormUrlEncoded
    /* renamed from: h */
    Single<KSResponse<SMTVideosResponse>> m3494h(@Field("timestamp") long j, @Field("data") String str, @Field("sign") String str2, @Field("_ver") String str3);

    @POST
    @FormUrlEncoded
    /* renamed from: i */
    Single<KSResponse<SMTVideosResponse>> m3493i(@Url String str, @Field("timestamp") long j, @Field("data") String str2, @Field("sign") String str3, @Field("_ver") String str4);

    @POST("/api.php/api/av/vip")
    @FormUrlEncoded
    /* renamed from: j */
    Single<KSResponse<SMTVipVideosResponse>> m3492j(@Field("timestamp") long j, @Field("data") String str, @Field("sign") String str2, @Field("_ver") String str3);

    @POST("/api.php/api/av/filterAv")
    @FormUrlEncoded
    /* renamed from: k */
    Single<KSResponse<SMTFilterAVResponse>> m3491k(@Field("timestamp") long j, @Field("data") String str, @Field("sign") String str2, @Field("_ver") String str3);

    @POST("/api.php/api/av/avByCat")
    @FormUrlEncoded
    /* renamed from: l */
    Single<KSResponse<SMTVideosResponse>> m3490l(@Field("timestamp") long j, @Field("data") String str, @Field("sign") String str2, @Field("_ver") String str3);

    @POST("/api.php/api/av/category")
    @FormUrlEncoded
    /* renamed from: m */
    Single<KSResponse<List<KSTab>>> m3489m(@Field("timestamp") long j, @Field("data") String str, @Field("sign") String str2, @Field("_ver") String str3);
}
