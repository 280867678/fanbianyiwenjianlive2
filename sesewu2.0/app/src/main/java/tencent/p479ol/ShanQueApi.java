package tencent.p479ol;

import com.qq.ssw.v2.nidongde.shanque.api.model.ShanQueVideoResponse;
import tencent.p081bu.Retrofit;
import tencent.p113cu.RxJava2CallAdapterFactory;
import tencent.p145du.GsonConverterFactory;
import tencent.p177eu.GET;
import tencent.p177eu.Url;
import tencent.p331js.RxJavaPlugins;
import tencent.p455ns.AbstractC3560e;
import tencent.p578rr.Single;
import tencent.p583s1.outline;
import tencent.p624tb.RetrofitClient;
import tencent.p672us.Functions;
import tencent.p703vs.Lambda;

/* renamed from: tencent.ol.e */
/* loaded from: classes.dex */
public interface ShanQueApi {

    /* renamed from: a */
    public static final C4185a f16501a = C4185a.f16502a;

    /* compiled from: ShanQueApi.kt */
    /* renamed from: tencent.ol.e$a */
    /* loaded from: classes.dex */
    public static final class C4185a {

        /* renamed from: b */
        public static ShanQueApi f16503b;

        /* renamed from: a */
        public static final /* synthetic */ C4185a f16502a = new C4185a();

        /* renamed from: c */
        public static final AbstractC3560e<Retrofit.C1167b> f16504c = RxJavaPlugins.m7682i(C4186a.f16505a);

        /* compiled from: ShanQueApi.kt */
        /* renamed from: tencent.ol.e$a$a */
        /* loaded from: classes.dex */
        public static final class C4186a extends Lambda implements Functions<Retrofit.C1167b> {

            /* renamed from: a */
            public static final C4186a f16505a = new C4186a();

            public C4186a() {
                super(0);
            }

            @Override // tencent.p672us.Functions
            /* renamed from: b */
            public Retrofit.C1167b mo62b() {
                Retrofit.C1167b bVar = new Retrofit.C1167b();
                bVar.f6255d.add(new GsonConverterFactory(outline.m3619k(bVar, RetrofitClient.f20599b)));
                bVar.f6256e.add(RxJava2CallAdapterFactory.m9304b());
                return bVar;
            }
        }
    }

    @GET
    /* renamed from: a */
    Single<ShanQueVideoResponse> m5306a(@Url String str);

    @GET
    /* renamed from: b */
    Single<ShanQueVideoResponse> m5305b(@Url String str);
}
