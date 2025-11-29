package tencent.p231gl;

import com.qq.ssw.v2.nidongde.p016sg.api.model.SGVideoDetailResponse;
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

/* renamed from: tencent.gl.d */
/* loaded from: classes.dex */
public interface SGApi {

    /* renamed from: a */
    public static final C2182a f9929a = C2182a.f9930a;

    /* compiled from: SGApi.kt */
    /* renamed from: tencent.gl.d$a */
    /* loaded from: classes.dex */
    public static final class C2182a {

        /* renamed from: b */
        public static SGApi f9931b;

        /* renamed from: a */
        public static final /* synthetic */ C2182a f9930a = new C2182a();

        /* renamed from: c */
        public static final AbstractC3560e<Retrofit.C1167b> f9932c = RxJavaPlugins.m7682i(C2183a.f9933a);

        /* compiled from: SGApi.kt */
        /* renamed from: tencent.gl.d$a$a */
        /* loaded from: classes.dex */
        public static final class C2183a extends Lambda implements Functions<Retrofit.C1167b> {

            /* renamed from: a */
            public static final C2183a f9933a = new C2183a();

            public C2183a() {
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
    /* renamed from: b */
    Single<SGVideoDetailResponse> m8400b(@Url String str);
}
