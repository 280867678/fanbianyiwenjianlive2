package tencent.p261hk;

import com.qq.ssw.v2.nidongde.p012ks.api.model.response.KSResponse;
import com.qq.ssw.v2.nidongde.qiyou.api.model.response.QiYouShouYeContentResponse;
import com.qq.ssw.v2.nidongde.qiyou.api.model.response.QiYouSystemConfig;
import com.qq.ssw.v2.nidongde.qiyou.api.model.response.QiYouVideo;
import java.util.List;
import tencent.p081bu.Retrofit;
import tencent.p113cu.RxJava2CallAdapterFactory;
import tencent.p145du.GsonConverterFactory;
import tencent.p177eu.Field;
import tencent.p177eu.FormUrlEncoded;
import tencent.p177eu.POST;
import tencent.p331js.RxJavaPlugins;
import tencent.p332jt.OkHttpClient;
import tencent.p416mk.QiYouInterceptor;
import tencent.p455ns.AbstractC3560e;
import tencent.p468oa.C4098j;
import tencent.p578rr.Single;
import tencent.p583s1.outline;
import tencent.p624tb.RetrofitClient;
import tencent.p672us.Functions;
import tencent.p703vs.Lambda;

/* renamed from: tencent.hk.a */
/* loaded from: classes.dex */
public interface QiYouApi {

    /* renamed from: a */
    public static final C2318a f10354a = C2318a.f10355a;

    /* compiled from: QiYouApi.kt */
    /* renamed from: tencent.hk.a$a */
    /* loaded from: classes.dex */
    public static final class C2318a {

        /* renamed from: b */
        public static QiYouApi f10356b;

        /* renamed from: a */
        public static final /* synthetic */ C2318a f10355a = new C2318a();

        /* renamed from: c */
        public static final AbstractC3560e<Retrofit.C1167b> f10357c = RxJavaPlugins.m7682i(C2319a.f10358a);

        /* compiled from: QiYouApi.kt */
        /* renamed from: tencent.hk.a$a$a */
        /* loaded from: classes.dex */
        public static final class C2319a extends Lambda implements Functions<Retrofit.C1167b> {

            /* renamed from: a */
            public static final C2319a f10358a = new C2319a();

            public C2319a() {
                super(0);
            }

            @Override // tencent.p672us.Functions
            /* renamed from: b */
            public Retrofit.C1167b mo62b() {
                Retrofit.C1167b bVar = new Retrofit.C1167b();
                OkHttpClient a0Var = RetrofitClient.f20599b;
                OkHttpClient.C2775b f0 = outline.m3628f0(a0Var, a0Var);
                f0.m7675a(new QiYouInterceptor());
                bVar.m9603c(new OkHttpClient(f0));
                bVar.f6255d.add(new GsonConverterFactory(new C4098j()));
                bVar.f6256e.add(RxJava2CallAdapterFactory.m9304b());
                return bVar;
            }
        }
    }

    @POST("/api.php")
    @FormUrlEncoded
    /* renamed from: a */
    Single<KSResponse<List<QiYouVideo>>> m8246a(@Field("timestamp") long j, @Field("data") String str, @Field("sign") String str2);

    @POST("/api.php")
    @FormUrlEncoded
    /* renamed from: b */
    Single<KSResponse<List<QiYouShouYeContentResponse>>> m8245b(@Field("timestamp") long j, @Field("data") String str, @Field("sign") String str2);

    @POST("/api.php")
    @FormUrlEncoded
    /* renamed from: c */
    Single<KSResponse<QiYouSystemConfig>> m8244c(@Field("timestamp") long j, @Field("data") String str, @Field("sign") String str2);
}
