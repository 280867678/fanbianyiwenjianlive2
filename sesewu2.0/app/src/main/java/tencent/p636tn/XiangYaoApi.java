package tencent.p636tn;

import com.qq.ssw.v2.nidongde.xiangyao.api.model.XiangYaoRecommendVideosResponse;
import com.qq.ssw.v2.nidongde.xiangyao.api.model.XiangYaoResponse;
import tencent.p081bu.Retrofit;
import tencent.p113cu.RxJava2CallAdapterFactory;
import tencent.p145du.GsonConverterFactory;
import tencent.p177eu.Field;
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

/* renamed from: tencent.tn.a */
/* loaded from: classes.dex */
public interface XiangYaoApi {

    /* renamed from: a */
    public static final C5520a f20847a = C5520a.f20848a;

    /* compiled from: XiangYaoApi.kt */
    /* renamed from: tencent.tn.a$a */
    /* loaded from: classes.dex */
    public static final class C5520a {

        /* renamed from: b */
        public static XiangYaoApi f20849b;

        /* renamed from: a */
        public static final /* synthetic */ C5520a f20848a = new C5520a();

        /* renamed from: c */
        public static final AbstractC3560e<Retrofit.C1167b> f20850c = RxJavaPlugins.m7682i(C5521a.f20851a);

        /* compiled from: XiangYaoApi.kt */
        /* renamed from: tencent.tn.a$a$a */
        /* loaded from: classes.dex */
        public static final class C5521a extends Lambda implements Functions<Retrofit.C1167b> {

            /* renamed from: a */
            public static final C5521a f20851a = new C5521a();

            public C5521a() {
                super(0);
            }

            @Override // tencent.p672us.Functions
            /* renamed from: b */
            public Retrofit.C1167b mo62b() {
                Retrofit.C1167b bVar = new Retrofit.C1167b();
                OkHttpClient a0Var = RetrofitClient.f20599b;
                OkHttpClient.C2775b f0 = outline.m3628f0(a0Var, a0Var);
                f0.m7675a(new XiangYaoInterceptor());
                bVar.m9603c(new OkHttpClient(f0));
                bVar.f6255d.add(new GsonConverterFactory(new C4098j()));
                bVar.f6256e.add(RxJava2CallAdapterFactory.m9304b());
                return bVar;
            }
        }
    }

    @POST("/api/getRecommendVideos")
    @FormUrlEncoded
    /* renamed from: a */
    Single<XiangYaoResponse<XiangYaoRecommendVideosResponse>> m3295a(@Field("deviceId") String str, @Field("page") int i, @Field("versionCode") String str2);

    @POST("/api/video/getGreateVideos")
    @FormUrlEncoded
    /* renamed from: b */
    Single<XiangYaoResponse<XiangYaoRecommendVideosResponse>> m3294b(@Field("deviceId") String str, @Field("page") int i, @Field("versionCode") String str2);

    @POST("/api/user/getUserVideo")
    @FormUrlEncoded
    /* renamed from: c */
    Single<XiangYaoResponse<XiangYaoRecommendVideosResponse>> m3293c(@Field("deviceId") String str, @Field("page") int i, @Field("userId") String str2, @Field("versionCode") String str3);

    @POST("/api/video/videoSearch")
    @FormUrlEncoded
    /* renamed from: d */
    Single<XiangYaoResponse<XiangYaoRecommendVideosResponse>> m3292d(@Field("deviceId") String str, @Field("keyword") String str2, @Field("page") int i, @Field("versionCode") String str3);

    @POST("/api/video/getVideoByTag")
    @FormUrlEncoded
    /* renamed from: e */
    Single<XiangYaoResponse<XiangYaoRecommendVideosResponse>> m3291e(@Field("deviceId") String str, @Field("page") int i, @Field("tagId") String str2, @Field("versionCode") String str3);
}
