package tencent.p694vj;

import com.qq.ssw.v2.nidongde.papa51.api.model.PaPa51Response;
import com.qq.ssw.v2.nidongde.papa51.api.model.PaPaDSPResponse;
import com.qq.ssw.v2.nidongde.papa51.api.model.PaPaHotWordsResponse;
import com.qq.ssw.v2.nidongde.papa51.api.model.PaPaMainTabVideoResponse;
import com.qq.ssw.v2.nidongde.papa51.api.model.PaPaNavResponse;
import com.qq.ssw.v2.nidongde.papa51.api.model.PaPaRandUserResponse;
import com.qq.ssw.v2.nidongde.papa51.api.model.PaPaToken;
import com.qq.ssw.v2.nidongde.papa51.api.model.PaPaUserInfo;
import com.qq.ssw.v2.nidongde.papa51.api.model.PaPaVideoDetail;
import com.qq.ssw.v2.nidongde.papa51.api.model.PaPaVideosResponse;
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

/* renamed from: tencent.vj.i */
/* loaded from: classes.dex */
public interface PaPa51Api {

    /* renamed from: a */
    public static final C5905a f22663a = C5905a.f22664a;

    /* compiled from: PaPa51Api.kt */
    /* renamed from: tencent.vj.i$a */
    /* loaded from: classes.dex */
    public static final class C5905a {

        /* renamed from: b */
        public static PaPa51Api f22665b;

        /* renamed from: a */
        public static final /* synthetic */ C5905a f22664a = new C5905a();

        /* renamed from: c */
        public static final AbstractC3560e<Retrofit.C1167b> f22666c = RxJavaPlugins.m7682i(C5906a.f22667a);

        /* compiled from: PaPa51Api.kt */
        /* renamed from: tencent.vj.i$a$a */
        /* loaded from: classes.dex */
        public static final class C5906a extends Lambda implements Functions<Retrofit.C1167b> {

            /* renamed from: a */
            public static final C5906a f22667a = new C5906a();

            public C5906a() {
                super(0);
            }

            @Override // tencent.p672us.Functions
            /* renamed from: b */
            public Retrofit.C1167b mo62b() {
                Retrofit.C1167b bVar = new Retrofit.C1167b();
                OkHttpClient a0Var = RetrofitClient.f20599b;
                OkHttpClient.C2775b f0 = outline.m3628f0(a0Var, a0Var);
                f0.m7675a(new PaPa51Interceptor());
                bVar.m9603c(new OkHttpClient(f0));
                bVar.f6255d.add(new GsonConverterFactory(new C4098j()));
                bVar.f6256e.add(RxJava2CallAdapterFactory.m9304b());
                return bVar;
            }
        }
    }

    @POST("api/user/getRandUser")
    @FormUrlEncoded
    /* renamed from: a */
    Single<PaPa51Response<PaPaRandUserResponse>> m2198a(@Query("channel_apk") String str, @Query("platform") String str2, @Query("version") String str3, @Field("device_code") String str4);

    @GET("api/Auth/getToken")
    /* renamed from: b */
    Single<PaPa51Response<PaPaToken>> m2197b(@Query("channel_apk") String str, @Query("platform") String str2, @Query("version") String str3, @Header("channel_apk") String str4, @Header("platform") String str5, @Header("version") String str6);

    @GET("api/video/getnewPlateVideo")
    /* renamed from: c */
    Single<PaPa51Response<List<PaPaMainTabVideoResponse>>> m2196c(@Query("channel_apk") String str, @Query("limit") int i, @Query("page") int i2, @Query("platform") String str2, @Query("vc_id") int i3, @Query("version") String str3);

    @GET("api/Web/getHotSearch")
    /* renamed from: d */
    Single<PaPa51Response<PaPaHotWordsResponse>> m2195d(@Query("channel_apk") String str, @Query("platform") String str2, @Query("version") String str3);

    @GET("api/user/getInfo")
    /* renamed from: e */
    Single<PaPa51Response<PaPaUserInfo>> m2194e(@Query("channel_apk") String str, @Query("platform") String str2, @Query("version") String str3);

    @GET("api/video/getVideoInfo")
    /* renamed from: f */
    Single<PaPa51Response<PaPaVideoDetail>> m2193f(@Query("channel_apk") String str, @Query("platform") String str2, @Query("v_id") String str3, @Query("version") String str4);

    @GET("api/video/getSortVideoList")
    /* renamed from: g */
    Single<PaPa51Response<PaPaDSPResponse>> m2192g(@Query("channel_apk") String str, @Query("limit") int i, @Query("page") int i2, @Query("platform") String str2, @Query("sort") String str3, @Query("type") String str4, @Query("version") String str5);

    @GET("api/video/getVideoClassTreePlate")
    /* renamed from: h */
    Single<PaPa51Response<PaPaNavResponse>> m2191h(@Query("channel_apk") String str, @Query("platform") String str2, @Query("version") String str3);

    @POST("api/user/randUserLogin")
    @FormUrlEncoded
    /* renamed from: i */
    Single<PaPa51Response<List<String>>> m2190i(@Query("channel_apk") String str, @Query("platform") String str2, @Query("version") String str3, @Field("u_name") String str4, @Field("u_password") int i, @Field("channel_apk") String str5, @Field("u_device_code") String str6);

    @GET("api/video/getVideoList")
    /* renamed from: j */
    Single<PaPa51Response<PaPaVideosResponse>> m2189j(@Query("channel_apk") String str, @Query("limit") int i, @Query("page") int i2, @Query("platform") String str2, @Query("v_label_name") String str3, @Query("v_title") String str4, @Query("vc_id") String str5, @Query("vc_ids") String str6, @Query("version") String str7);

    @GET("api/video/getPlateAllVideo")
    /* renamed from: k */
    Single<PaPa51Response<PaPaVideosResponse>> m2188k(@Query("best_see_type") int i, @Query("channel_apk") String str, @Query("limit") int i2, @Query("na_id") int i3, @Query("pa_id") String str2, @Query("page") int i4, @Query("platform") String str3, @Query("publish_time_type") int i5, @Query("vc_id") String str4, @Query("version") String str5, @Query("video_time_type") int i6);
}
