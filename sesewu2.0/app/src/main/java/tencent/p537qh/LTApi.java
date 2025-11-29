package tencent.p537qh;

import com.qq.ssw.v2.nidongde.lutube.api.model.FuLaoMenuResponse;
import com.qq.ssw.v2.nidongde.lutube.api.model.LTAvActorVideosResponse;
import com.qq.ssw.v2.nidongde.lutube.api.model.LTAvActorsModel;
import com.qq.ssw.v2.nidongde.lutube.api.model.LTCategoriesResponse;
import com.qq.ssw.v2.nidongde.lutube.api.model.LTCommonVideosResponse;
import com.qq.ssw.v2.nidongde.lutube.api.model.LTMenuResponse;
import com.qq.ssw.v2.nidongde.lutube.api.model.LTResponse;
import com.qq.ssw.v2.nidongde.lutube.api.model.LTTokenModel;
import com.qq.ssw.v2.nidongde.lutube.api.model.LTVideoDetail;
import com.qq.ssw.v2.nidongde.lutube.api.model.LTVideoListModel;
import tencent.p081bu.Retrofit;
import tencent.p113cu.RxJava2CallAdapterFactory;
import tencent.p145du.GsonConverterFactory;
import tencent.p177eu.Field;
import tencent.p177eu.FormUrlEncoded;
import tencent.p177eu.GET;
import tencent.p177eu.POST;
import tencent.p177eu.Path;
import tencent.p177eu.Query;
import tencent.p177eu.Url;
import tencent.p331js.RxJavaPlugins;
import tencent.p332jt.AbstractC2797k0;
import tencent.p332jt.OkHttpClient;
import tencent.p455ns.AbstractC3560e;
import tencent.p468oa.C4098j;
import tencent.p578rr.Observable;
import tencent.p583s1.outline;
import tencent.p624tb.RetrofitClient;
import tencent.p672us.Functions;
import tencent.p703vs.Lambda;

/* renamed from: tencent.qh.r */
/* loaded from: classes.dex */
public interface LTApi {

    /* renamed from: a */
    public static final C4641a f18183a = C4641a.f18184a;

    /* compiled from: LTApi.kt */
    /* renamed from: tencent.qh.r$a */
    /* loaded from: classes.dex */
    public static final class C4641a {

        /* renamed from: b */
        public static LTApi f18185b;

        /* renamed from: a */
        public static final /* synthetic */ C4641a f18184a = new C4641a();

        /* renamed from: c */
        public static final AbstractC3560e<Retrofit.C1167b> f18186c = RxJavaPlugins.m7682i(C4642a.f18187a);

        /* compiled from: LTApi.kt */
        /* renamed from: tencent.qh.r$a$a */
        /* loaded from: classes.dex */
        public static final class C4642a extends Lambda implements Functions<Retrofit.C1167b> {

            /* renamed from: a */
            public static final C4642a f18187a = new C4642a();

            public C4642a() {
                super(0);
            }

            @Override // tencent.p672us.Functions
            /* renamed from: b */
            public Retrofit.C1167b mo62b() {
                Retrofit.C1167b bVar = new Retrofit.C1167b();
                OkHttpClient a0Var = RetrofitClient.f20599b;
                OkHttpClient.C2775b f0 = outline.m3628f0(a0Var, a0Var);
                f0.m7675a(new LutubeInterceptor());
                bVar.m9603c(new OkHttpClient(f0));
                bVar.f6255d.add(new GsonConverterFactory(new C4098j()));
                bVar.f6256e.add(RxJava2CallAdapterFactory.m9304b());
                return bVar;
            }
        }
    }

    @POST
    @FormUrlEncoded
    /* renamed from: b */
    Observable<LTResponse<LTVideoDetail>> m4532b(@Url String str, @Field("payload") String str2);

    @POST
    @FormUrlEncoded
    /* renamed from: c */
    Observable<AbstractC2797k0> m4531c(@Url String str, @Field("payload") String str2);

    @GET("/v1/actor/{actorId}")
    /* renamed from: d */
    Observable<LTResponse<LTAvActorVideosResponse>> m4530d(@Path("actorId") String str, @Query("payload") String str2);

    @POST
    @FormUrlEncoded
    /* renamed from: e */
    Observable<LTResponse<LTCommonVideosResponse>> m4529e(@Url String str, @Field("payload") String str2);

    @POST
    @FormUrlEncoded
    /* renamed from: f */
    Observable<LTResponse<LTTokenModel>> m4528f(@Url String str, @Field("payload") String str2);

    @POST
    @FormUrlEncoded
    /* renamed from: g */
    Observable<LTResponse<LTAvActorsModel>> m4527g(@Url String str, @Field("payload") String str2);

    @POST
    @FormUrlEncoded
    /* renamed from: h */
    Observable<LTResponse<LTCategoriesResponse>> m4526h(@Url String str, @Field("payload") String str2);

    @POST
    @FormUrlEncoded
    /* renamed from: i */
    Observable<LTResponse<LTMenuResponse>> m4525i(@Url String str, @Field("payload") String str2);

    @POST
    @FormUrlEncoded
    /* renamed from: j */
    Observable<LTResponse<LTVideoListModel>> m4524j(@Url String str, @Field("payload") String str2);

    @POST
    @FormUrlEncoded
    /* renamed from: k */
    Observable<LTResponse<LTCommonVideosResponse>> m4523k(@Url String str, @Field("payload") String str2);

    @GET("/v1/menu/type")
    /* renamed from: l */
    Observable<LTResponse<FuLaoMenuResponse>> m4522l(@Query("payload") String str);

    @GET
    /* renamed from: m */
    Observable<AbstractC2797k0> m4521m(@Url String str);

    @GET("/v1/video/info/{videoId}")
    /* renamed from: n */
    Observable<LTResponse<LTVideoDetail>> m4520n(@Path("videoId") String str, @Query("payload") String str2);

    @POST
    @FormUrlEncoded
    /* renamed from: o */
    Observable<LTResponse<LTCommonVideosResponse>> m4519o(@Url String str, @Field("payload") String str2);

    @POST
    @FormUrlEncoded
    /* renamed from: p */
    Observable<LTResponse<LTAvActorVideosResponse>> m4518p(@Url String str, @Field("payload") String str2);

    @POST
    @FormUrlEncoded
    /* renamed from: q */
    Observable<AbstractC2797k0> m4517q(@Url String str, @Field("payload") String str2);

    @GET("/v1/videos/menu/{menuType}")
    /* renamed from: r */
    Observable<LTResponse<LTVideoListModel>> m4516r(@Path("menuType") String str, @Query("payload") String str2);

    @GET("/v2/search/{searchType}/{kw}")
    /* renamed from: s */
    Observable<LTResponse<LTCommonVideosResponse>> m4515s(@Path("searchType") String str, @Path("kw") String str2, @Query("payload") String str3);

    @GET("/v1/actors")
    /* renamed from: t */
    Observable<LTResponse<LTAvActorsModel>> m4514t(@Query("payload") String str);
}
