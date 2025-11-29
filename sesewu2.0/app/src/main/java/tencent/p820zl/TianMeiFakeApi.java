package tencent.p820zl;

import com.qq.ssw.v2.nidongde.tianmei_fake.api.model.response.TianMeiFakeCommonVideosResponse;
import com.qq.ssw.v2.nidongde.tianmei_fake.api.model.response.TianMeiFakeFenLeiResponse;
import com.qq.ssw.v2.nidongde.tianmei_fake.api.model.response.TianMeiFakeRecommendVideosResponse;
import com.qq.ssw.v2.nidongde.tianmei_fake.api.model.response.TianMeiFakeResponse;
import com.qq.ssw.v2.nidongde.tianmei_fake.api.model.response.TianMeiFakeVideoDetailResponse;
import com.qq.ssw.v2.nidongde.tianmei_fake.api.model.response.TianMeiFakeZhuanTiResponse;
import com.qq.ssw.v2.nidongde.tianmei_fake.api.model.response.TianMeiLoginResponse;
import com.qq.ssw.v2.nidongde.tianmei_fake.api.model.response.TianMeiUserInfoResponse;
import com.qq.ssw.v2.nidongde.tianmei_fake.api.model.response.TianMeiVideoDetailRecommendResponse;
import java.util.Map;
import tencent.p081bu.Retrofit;
import tencent.p113cu.RxJava2CallAdapterFactory;
import tencent.p145du.GsonConverterFactory;
import tencent.p177eu.FieldMap;
import tencent.p177eu.FormUrlEncoded;
import tencent.p177eu.Headers;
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

/* renamed from: tencent.zl.i */
/* loaded from: classes.dex */
public interface TianMeiFakeApi {

    /* renamed from: a */
    public static final C7263a f27558a = C7263a.f27559a;

    /* compiled from: TianMeiFakeApi.kt */
    /* renamed from: tencent.zl.i$a */
    /* loaded from: classes.dex */
    public static final class C7263a {

        /* renamed from: b */
        public static TianMeiFakeApi f27560b;

        /* renamed from: a */
        public static final /* synthetic */ C7263a f27559a = new C7263a();

        /* renamed from: c */
        public static final AbstractC3560e<Retrofit.C1167b> f27561c = RxJavaPlugins.m7682i(C7264a.f27562a);

        /* compiled from: TianMeiFakeApi.kt */
        /* renamed from: tencent.zl.i$a$a */
        /* loaded from: classes.dex */
        public static final class C7264a extends Lambda implements Functions<Retrofit.C1167b> {

            /* renamed from: a */
            public static final C7264a f27562a = new C7264a();

            public C7264a() {
                super(0);
            }

            @Override // tencent.p672us.Functions
            /* renamed from: b */
            public Retrofit.C1167b mo62b() {
                Retrofit.C1167b bVar = new Retrofit.C1167b();
                OkHttpClient a0Var = RetrofitClient.f20599b;
                OkHttpClient.C2775b f0 = outline.m3628f0(a0Var, a0Var);
                f0.m7675a(new TianMeiFakeInterceptor());
                bVar.m9603c(new OkHttpClient(f0));
                bVar.f6255d.add(new GsonConverterFactory(new C4098j()));
                bVar.f6256e.add(RxJava2CallAdapterFactory.m9304b());
                return bVar;
            }
        }
    }

    @POST("/index/Get/videoInfo")
    @FormUrlEncoded
    /* renamed from: b */
    Single<TianMeiFakeResponse<TianMeiFakeVideoDetailResponse>> m79b(@FieldMap Map<String, String> map);

    @POST("/index/Get/search")
    @FormUrlEncoded
    /* renamed from: c */
    Single<TianMeiFakeResponse<TianMeiVideoDetailRecommendResponse>> m78c(@FieldMap Map<String, String> map);

    @Headers({"content-type: application/x-www-form-urlencoded; charset=utf-8"})
    @POST("/index/Login/doLogin111")
    @FormUrlEncoded
    /* renamed from: e */
    Single<TianMeiFakeResponse<TianMeiLoginResponse>> m77e(@FieldMap Map<String, String> map);

    @POST("/index/Get/recommendList")
    @FormUrlEncoded
    /* renamed from: f */
    Single<TianMeiFakeResponse<TianMeiVideoDetailRecommendResponse>> m76f(@FieldMap Map<String, String> map);

    @POST("/index/Get/cateList")
    @FormUrlEncoded
    /* renamed from: g */
    Single<TianMeiFakeResponse<TianMeiFakeFenLeiResponse>> m75g(@FieldMap Map<String, String> map);

    @POST("/index/Get/filmCateVideo")
    @FormUrlEncoded
    /* renamed from: h */
    Single<TianMeiFakeResponse<TianMeiFakeCommonVideosResponse>> m74h(@FieldMap Map<String, String> map);

    @POST("/index/Get/filmCateList")
    @FormUrlEncoded
    /* renamed from: i */
    Single<TianMeiFakeResponse<TianMeiFakeFenLeiResponse>> m73i(@FieldMap Map<String, String> map);

    @POST("/index/User/ucenter")
    @FormUrlEncoded
    /* renamed from: j */
    Single<TianMeiFakeResponse<TianMeiUserInfoResponse>> m72j(@FieldMap Map<String, String> map);

    @POST("/index/Get/videoList1")
    @FormUrlEncoded
    /* renamed from: k */
    Single<TianMeiFakeResponse<TianMeiFakeRecommendVideosResponse>> m71k(@FieldMap Map<String, String> map);

    @POST("/index/Get/cateVideo")
    @FormUrlEncoded
    /* renamed from: l */
    Single<TianMeiFakeResponse<TianMeiFakeCommonVideosResponse>> m70l(@FieldMap Map<String, String> map);

    @POST("/index/Get/filmCateList")
    @FormUrlEncoded
    /* renamed from: m */
    Single<TianMeiFakeResponse<TianMeiFakeZhuanTiResponse>> m69m(@FieldMap Map<String, String> map);
}
