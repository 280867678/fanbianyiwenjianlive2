package tencent.p037ah;

import com.qq.ssw.v2.nidongde.lailiao.api.model.LaiLiaoHotWord;
import com.qq.ssw.v2.nidongde.lailiao.api.model.LaiLiaoLoginResponse;
import com.qq.ssw.v2.nidongde.lailiao.api.model.LaiLiaoResponse;
import com.qq.ssw.v2.nidongde.lailiao.api.model.LaiLiaoVideo;
import tencent.p081bu.Retrofit;
import tencent.p113cu.RxJava2CallAdapterFactory;
import tencent.p145du.GsonConverterFactory;
import tencent.p177eu.Field;
import tencent.p177eu.FormUrlEncoded;
import tencent.p177eu.GET;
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

/* renamed from: tencent.ah.a */
/* loaded from: classes.dex */
public interface LaiLiaoApi {

    /* renamed from: a */
    public static final C0896a f5511a = C0896a.f5512a;

    /* compiled from: LaiLiaoApi.kt */
    /* renamed from: tencent.ah.a$a */
    /* loaded from: classes.dex */
    public static final class C0896a {

        /* renamed from: b */
        public static LaiLiaoApi f5513b;

        /* renamed from: a */
        public static final /* synthetic */ C0896a f5512a = new C0896a();

        /* renamed from: c */
        public static final AbstractC3560e<Retrofit.C1167b> f5514c = RxJavaPlugins.m7682i(C0897a.f5515a);

        /* compiled from: LaiLiaoApi.kt */
        /* renamed from: tencent.ah.a$a$a */
        /* loaded from: classes.dex */
        public static final class C0897a extends Lambda implements Functions<Retrofit.C1167b> {

            /* renamed from: a */
            public static final C0897a f5515a = new C0897a();

            public C0897a() {
                super(0);
            }

            @Override // tencent.p672us.Functions
            /* renamed from: b */
            public Retrofit.C1167b mo62b() {
                Retrofit.C1167b bVar = new Retrofit.C1167b();
                OkHttpClient a0Var = RetrofitClient.f20599b;
                OkHttpClient.C2775b f0 = outline.m3628f0(a0Var, a0Var);
                f0.m7675a(new LaiLiaoInterceptor());
                bVar.m9603c(new OkHttpClient(f0));
                bVar.f6255d.add(new GsonConverterFactory(new C4098j()));
                bVar.f6256e.add(RxJava2CallAdapterFactory.m9304b());
                return bVar;
            }
        }
    }

    @GET("/api/public/")
    /* renamed from: a */
    Single<LaiLiaoResponse<LaiLiaoLoginResponse>> m9880a(@Query("service") String str, @Query("source") String str2, @Query("mobileid") String str3, @Query("pushid") String str4, @Query("key") String str5);

    @POST("/api/public/")
    @FormUrlEncoded
    /* renamed from: b */
    Single<LaiLiaoResponse<LaiLiaoVideo>> m9879b(@Query("service") String str, @Field("uid") String str2, @Field("token") String str3, @Field("key") String str4, @Query("p") int i);

    @GET("/api/public/")
    /* renamed from: c */
    Single<LaiLiaoResponse<LaiLiaoVideo>> m9878c(@Query("service") String str, @Query("uid") String str2, @Query("token") String str3, @Query("p") int i);

    @POST("/api/public/")
    @FormUrlEncoded
    /* renamed from: d */
    Single<LaiLiaoResponse<LaiLiaoHotWord>> m9877d(@Query("service") String str, @Field("number") int i);
}
