package tencent.p358ko;

import com.qq.ssw.v2.nidongde.xiongmao.api.model.response.XiongMaoAVRecommendResponse;
import com.qq.ssw.v2.nidongde.xiongmao.api.model.response.XiongMaoDailyVideoResponse;
import com.qq.ssw.v2.nidongde.xiongmao.api.model.response.XiongMaoFetchTokenResponse;
import com.qq.ssw.v2.nidongde.xiongmao.api.model.response.XiongMaoHotWordsResponse;
import com.qq.ssw.v2.nidongde.xiongmao.api.model.response.XiongMaoResponse;
import com.qq.ssw.v2.nidongde.xiongmao.api.model.response.XiongMaoVideo;
import com.qq.ssw.v2.nidongde.xiongmao.api.model.response.XiongMaoVideoClassifyResponse;
import java.util.List;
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

/* renamed from: tencent.ko.a */
/* loaded from: classes.dex */
public interface XiongMaoApi {

    /* renamed from: a */
    public static final C2979a f12943a = C2979a.f12944a;

    /* compiled from: XiongMaoApi.kt */
    /* renamed from: tencent.ko.a$a */
    /* loaded from: classes.dex */
    public static final class C2979a {

        /* renamed from: b */
        public static XiongMaoApi f12945b;

        /* renamed from: a */
        public static final /* synthetic */ C2979a f12944a = new C2979a();

        /* renamed from: c */
        public static final AbstractC3560e<Retrofit.C1167b> f12946c = RxJavaPlugins.m7682i(C2980a.f12947a);

        /* compiled from: XiongMaoApi.kt */
        /* renamed from: tencent.ko.a$a$a */
        /* loaded from: classes.dex */
        public static final class C2980a extends Lambda implements Functions<Retrofit.C1167b> {

            /* renamed from: a */
            public static final C2980a f12947a = new C2980a();

            public C2980a() {
                super(0);
            }

            @Override // tencent.p672us.Functions
            /* renamed from: b */
            public Retrofit.C1167b mo62b() {
                Retrofit.C1167b bVar = new Retrofit.C1167b();
                OkHttpClient a0Var = RetrofitClient.f20599b;
                OkHttpClient.C2775b f0 = outline.m3628f0(a0Var, a0Var);
                f0.m7675a(new XiongMaoInterceptor());
                bVar.m9603c(new OkHttpClient(f0));
                bVar.f6255d.add(new GsonConverterFactory(new C4098j()));
                bVar.f6256e.add(RxJava2CallAdapterFactory.m9304b());
                return bVar;
            }
        }
    }

    @POST("/api/video/mini_video_list")
    @FormUrlEncoded
    /* renamed from: a */
    Single<XiongMaoResponse<List<XiongMaoDailyVideoResponse>>> m7336a(@Field("page") int i, @Field("day") int i2);

    @POST("/api/video/video_list")
    @FormUrlEncoded
    /* renamed from: b */
    Single<XiongMaoResponse<List<XiongMaoVideo>>> m7335b(@Field("page") int i);

    @POST("/api/user/my_video_list")
    @FormUrlEncoded
    /* renamed from: c */
    Single<XiongMaoResponse<List<XiongMaoVideo>>> m7334c(@Field("user_id") String str, @Field("type") int i, @Field("page") int i2);

    @POST("/api/video/video_list")
    @FormUrlEncoded
    /* renamed from: d */
    Single<XiongMaoResponse<List<XiongMaoVideo>>> m7333d(@Field("page") int i, @Field("class_id") String str);

    @POST("/api/login/thirdInfoRegister")
    @FormUrlEncoded
    /* renamed from: e */
    Single<XiongMaoResponse<XiongMaoFetchTokenResponse>> m7332e(@Field("unionid") String str, @Field("unionid_1") String str2, @Field("downfrom") String str3, @Field("model") String str4, @Field("device") String str5, @Field("isPhone") boolean z, @Field("phoneType") int i, @Field("isSimCardReady") boolean z2, @Field("sDKVersionCode") int i2, @Field("androidID") String str6, @Field("uniqueDeviceId") String str7, @Field("appPackageName") String str8, @Field("appSignatures") String str9, @Field("isSimulator") boolean z3, @Field("isRoot") boolean z4, @Field("uuid") String str10, @Field("name") String str11);

    @POST("/api/home/home_list")
    @FormUrlEncoded
    /* renamed from: f */
    Single<XiongMaoResponse<XiongMaoAVRecommendResponse>> m7331f(@Field("type") int i);

    @POST("/api/home/search_means")
    @FormUrlEncoded
    /* renamed from: g */
    Single<XiongMaoResponse<XiongMaoHotWordsResponse>> m7330g(@Field("type") int i);

    @POST("/api/home/video_list")
    @FormUrlEncoded
    /* renamed from: h */
    Single<XiongMaoResponse<List<XiongMaoVideo>>> m7329h(@Field("type") String str, @Field("class_id") String str2, @Field("page") int i);

    @POST("/api/home/search_list")
    @FormUrlEncoded
    /* renamed from: i */
    Single<XiongMaoResponse<List<XiongMaoVideo>>> m7328i(@Field("page") int i, @Field("type") int i2, @Field("content") String str);

    @POST("/api/home/video_ph")
    @FormUrlEncoded
    /* renamed from: j */
    Single<XiongMaoResponse<List<XiongMaoVideo>>> m7327j(@Field("page") int i);

    @POST("/api/home/video_classify")
    @FormUrlEncoded
    /* renamed from: k */
    Single<XiongMaoResponse<XiongMaoVideoClassifyResponse>> m7326k(@Field("type") int i, @Field("num") int i2, @Field("page") int i3);
}
