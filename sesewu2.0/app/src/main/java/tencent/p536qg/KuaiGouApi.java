package tencent.p536qg;

import com.qq.ssw.v2.nidongde.kuai_gou.api.model.response.KuaiGouConfig;
import com.qq.ssw.v2.nidongde.kuai_gou.api.model.response.KuaiGouDSPResponse;
import com.qq.ssw.v2.nidongde.kuai_gou.api.model.response.KuaiGouSearchResponse;
import com.qq.ssw.v2.nidongde.kuai_gou.api.model.response.KuaiGouVideosResponse;
import com.qq.ssw.v2.nidongde.kuai_gou.api.model.response.KuaiGouZhiBoActorsResponse;
import com.qq.ssw.v2.nidongde.kuai_gou.api.model.response.KuaiGouZhiBoPlatformResponse;
import tencent.p081bu.Retrofit;
import tencent.p113cu.RxJava2CallAdapterFactory;
import tencent.p145du.GsonConverterFactory;
import tencent.p177eu.GET;
import tencent.p177eu.Url;
import tencent.p331js.RxJavaPlugins;
import tencent.p332jt.OkHttpClient;
import tencent.p455ns.AbstractC3560e;
import tencent.p468oa.C4098j;
import tencent.p578rr.Single;
import tencent.p583s1.outline;
import tencent.p624tb.RetrofitClient;
import tencent.p672us.Functions;
import tencent.p703vs.Lambda;

/* renamed from: tencent.qg.d */
/* loaded from: classes.dex */
public interface KuaiGouApi {

    /* renamed from: a */
    public static final C4622a f18161a = C4622a.f18162a;

    /* compiled from: KuaiGouApi.kt */
    /* renamed from: tencent.qg.d$a */
    /* loaded from: classes.dex */
    public static final class C4622a {

        /* renamed from: b */
        public static KuaiGouApi f18163b;

        /* renamed from: a */
        public static final /* synthetic */ C4622a f18162a = new C4622a();

        /* renamed from: c */
        public static final AbstractC3560e<Retrofit.C1167b> f18164c = RxJavaPlugins.m7682i(C4623a.f18165a);

        /* compiled from: KuaiGouApi.kt */
        /* renamed from: tencent.qg.d$a$a */
        /* loaded from: classes.dex */
        public static final class C4623a extends Lambda implements Functions<Retrofit.C1167b> {

            /* renamed from: a */
            public static final C4623a f18165a = new C4623a();

            public C4623a() {
                super(0);
            }

            @Override // tencent.p672us.Functions
            /* renamed from: b */
            public Retrofit.C1167b mo62b() {
                Retrofit.C1167b bVar = new Retrofit.C1167b();
                OkHttpClient a0Var = RetrofitClient.f20599b;
                OkHttpClient.C2775b f0 = outline.m3628f0(a0Var, a0Var);
                f0.m7675a(new KuaiGouInterceptor());
                f0.f12060f.add(new KuaiGouCacheInterceptor());
                bVar.m9603c(new OkHttpClient(f0));
                bVar.f6255d.add(new GsonConverterFactory(new C4098j()));
                bVar.f6256e.add(RxJava2CallAdapterFactory.m9304b());
                return bVar;
            }
        }
    }

    @GET
    /* renamed from: a */
    Single<KuaiGouSearchResponse> m4538a(@Url String str);

    @GET
    /* renamed from: b */
    Single<KuaiGouZhiBoPlatformResponse> m4537b(@Url String str);

    @GET
    /* renamed from: c */
    Single<KuaiGouVideosResponse> m4536c(@Url String str);

    @GET
    /* renamed from: d */
    Single<KuaiGouConfig> m4535d(@Url String str);

    @GET
    /* renamed from: e */
    Single<KuaiGouZhiBoActorsResponse> m4534e(@Url String str);

    @GET
    /* renamed from: f */
    Single<KuaiGouDSPResponse> m4533f(@Url String str);
}
