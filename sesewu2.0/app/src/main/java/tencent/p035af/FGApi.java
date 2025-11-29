package tencent.p035af;

import com.qq.ssw.v2.nidongde.fiftygrey.api.model.FGEncryptResponse;
import com.qq.ssw.v2.nidongde.fiftygrey.api.model.request.FGRequest;
import tencent.p081bu.Retrofit;
import tencent.p113cu.RxJava2CallAdapterFactory;
import tencent.p145du.GsonConverterFactory;
import tencent.p177eu.Body;
import tencent.p177eu.POST;
import tencent.p177eu.Url;
import tencent.p225gf.FGHeaderInterceptor;
import tencent.p331js.RxJavaPlugins;
import tencent.p332jt.OkHttpClient;
import tencent.p455ns.AbstractC3560e;
import tencent.p578rr.Single;
import tencent.p583s1.outline;
import tencent.p624tb.RetrofitClient;
import tencent.p672us.Functions;
import tencent.p703vs.Lambda;

/* renamed from: tencent.af.e */
/* loaded from: classes.dex */
public interface FGApi {

    /* renamed from: a */
    public static final C0889a f5497a = C0889a.f5498a;

    /* compiled from: FGApi.kt */
    /* renamed from: tencent.af.e$a */
    /* loaded from: classes.dex */
    public static final class C0889a {

        /* renamed from: b */
        public static FGApi f5499b;

        /* renamed from: a */
        public static final /* synthetic */ C0889a f5498a = new C0889a();

        /* renamed from: c */
        public static final AbstractC3560e<Retrofit.C1167b> f5500c = RxJavaPlugins.m7682i(C0890a.f5501a);

        /* compiled from: FGApi.kt */
        /* renamed from: tencent.af.e$a$a */
        /* loaded from: classes.dex */
        public static final class C0890a extends Lambda implements Functions<Retrofit.C1167b> {

            /* renamed from: a */
            public static final C0890a f5501a = new C0890a();

            public C0890a() {
                super(0);
            }

            @Override // tencent.p672us.Functions
            /* renamed from: b */
            public Retrofit.C1167b mo62b() {
                Retrofit.C1167b bVar = new Retrofit.C1167b();
                OkHttpClient a0Var = RetrofitClient.f20599b;
                OkHttpClient.C2775b f0 = outline.m3628f0(a0Var, a0Var);
                f0.m7675a(new FGHeaderInterceptor());
                bVar.m9603c(new OkHttpClient(f0));
                bVar.f6255d.add(GsonConverterFactory.m9020c());
                bVar.f6256e.add(RxJava2CallAdapterFactory.m9304b());
                return bVar;
            }
        }
    }

    @POST
    /* renamed from: a */
    Single<FGEncryptResponse> m9884a(@Url String str, @Body FGRequest fGRequest);

    @POST
    /* renamed from: b */
    Single<FGEncryptResponse> m9883b(@Url String str, @Body FGRequest fGRequest);
}
