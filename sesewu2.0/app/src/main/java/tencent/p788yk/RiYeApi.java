package tencent.p788yk;

import com.qq.ssw.v2.nidongde.riye.api.model.RiYeResponse;
import com.qq.ssw.v2.nidongde.riye.api.model.RiYeTagVideoResponse;
import com.qq.ssw.v2.nidongde.riye.api.model.RiYeUserInfo;
import com.qq.ssw.v2.nidongde.riye.api.model.RiYeVideoDetail;
import com.qq.ssw.v2.nidongde.riye.api.model.RiYeVideoResponse;
import com.qq.ssw.v2.nidongde.riye.api.model.RiYeZhuanTiResponse;
import java.util.concurrent.TimeUnit;
import tencent.p081bu.Retrofit;
import tencent.p113cu.RxJava2CallAdapterFactory;
import tencent.p145du.GsonConverterFactory;
import tencent.p177eu.Field;
import tencent.p177eu.FormUrlEncoded;
import tencent.p177eu.POST;
import tencent.p331js.RxJavaPlugins;
import tencent.p332jt.OkHttpClient;
import tencent.p455ns.AbstractC3560e;
import tencent.p578rr.Single;
import tencent.p583s1.outline;
import tencent.p624tb.RetrofitClient;
import tencent.p672us.Functions;
import tencent.p703vs.Lambda;

/* renamed from: tencent.yk.i */
/* loaded from: classes.dex */
public interface RiYeApi {

    /* renamed from: a */
    public static final C7046a f26581a = C7046a.f26582a;

    /* compiled from: RiYeApi.kt */
    /* renamed from: tencent.yk.i$a */
    /* loaded from: classes.dex */
    public static final class C7046a {

        /* renamed from: b */
        public static RiYeApi f26583b;

        /* renamed from: a */
        public static final /* synthetic */ C7046a f26582a = new C7046a();

        /* renamed from: c */
        public static final AbstractC3560e<Retrofit.C1167b> f26584c = RxJavaPlugins.m7682i(C7047a.f26585a);

        /* compiled from: RiYeApi.kt */
        /* renamed from: tencent.yk.i$a$a */
        /* loaded from: classes.dex */
        public static final class C7047a extends Lambda implements Functions<Retrofit.C1167b> {

            /* renamed from: a */
            public static final C7047a f26585a = new C7047a();

            public C7047a() {
                super(0);
            }

            @Override // tencent.p672us.Functions
            /* renamed from: b */
            public Retrofit.C1167b mo62b() {
                Retrofit.C1167b bVar = new Retrofit.C1167b();
                OkHttpClient a0Var = RetrofitClient.f20599b;
                OkHttpClient.C2775b f0 = outline.m3628f0(a0Var, a0Var);
                TimeUnit timeUnit = TimeUnit.SECONDS;
                f0.m7672d(45L, timeUnit);
                f0.m7673c(45L, timeUnit);
                f0.m7670f(45L, timeUnit);
                f0.m7675a(new RiYeInterceptor());
                bVar.f6255d.add(new GsonConverterFactory(outline.m3619k(bVar, new OkHttpClient(f0))));
                bVar.f6256e.add(RxJava2CallAdapterFactory.m9304b());
                return bVar;
            }
        }
    }

    @POST("/apix/movie/search")
    @FormUrlEncoded
    /* renamed from: a */
    Single<RiYeResponse<RiYeVideoResponse>> m525a(@Field("keywords") String str, @Field("page") int i);

    @POST("/apix/movie/play")
    @FormUrlEncoded
    /* renamed from: b */
    Single<RiYeResponse<RiYeVideoDetail>> m524b(@Field("id") String str);

    @POST("/apix/theme/movie_list")
    @FormUrlEncoded
    /* renamed from: c */
    Single<RiYeResponse<RiYeVideoResponse>> m523c(@Field("theme_id") String str, @Field("page") int i);

    @POST("/apix/theme/index")
    @FormUrlEncoded
    /* renamed from: d */
    Single<RiYeResponse<RiYeZhuanTiResponse>> m522d(@Field("page") int i);

    @POST("/apix/app/init_userinfo")
    @FormUrlEncoded
    /* renamed from: e */
    Single<RiYeResponse<RiYeUserInfo>> m521e(@Field("device_id") String str);

    @POST("/apix/tag/movie_list")
    @FormUrlEncoded
    /* renamed from: f */
    Single<RiYeResponse<RiYeTagVideoResponse>> m520f(@Field("tag_ids") String str, @Field("page") int i);

    @POST("/apix/movie/index")
    @FormUrlEncoded
    /* renamed from: g */
    Single<RiYeResponse<RiYeVideoResponse>> m519g(@Field("type") String str, @Field("sub_category_id") String str2, @Field("page") int i);

    @POST("/apix/movie/guess_like")
    /* renamed from: h */
    Single<RiYeResponse<RiYeVideoResponse>> m518h();
}
