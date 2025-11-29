package tencent.p264hn;

import com.qq.ssw.v2.nidongde.xfb.api.model.XFBVideosResponse;
import java.util.Map;
import java.util.Objects;
import tencent.p081bu.Retrofit;
import tencent.p113cu.RxJava2CallAdapterFactory;
import tencent.p145du.GsonConverterFactory;
import tencent.p177eu.GET;
import tencent.p177eu.HeaderMap;
import tencent.p177eu.Url;
import tencent.p331js.RxJavaPlugins;
import tencent.p332jt.OkHttpClient;
import tencent.p455ns.AbstractC3560e;
import tencent.p468oa.C4098j;
import tencent.p578rr.Observable;
import tencent.p624tb.RetrofitClient;
import tencent.p672us.Functions;
import tencent.p703vs.Lambda;

/* renamed from: tencent.hn.a */
/* loaded from: classes.dex */
public interface XFBApi {

    /* renamed from: a */
    public static final C2328a f10377a = C2328a.f10378a;

    /* compiled from: XFBApi.kt */
    /* renamed from: tencent.hn.a$a */
    /* loaded from: classes.dex */
    public static final class C2328a {

        /* renamed from: b */
        public static XFBApi f10379b;

        /* renamed from: a */
        public static final /* synthetic */ C2328a f10378a = new C2328a();

        /* renamed from: c */
        public static final AbstractC3560e<Retrofit.C1167b> f10380c = RxJavaPlugins.m7682i(C2329a.f10381a);

        /* compiled from: XFBApi.kt */
        /* renamed from: tencent.hn.a$a$a */
        /* loaded from: classes.dex */
        public static final class C2329a extends Lambda implements Functions<Retrofit.C1167b> {

            /* renamed from: a */
            public static final C2329a f10381a = new C2329a();

            public C2329a() {
                super(0);
            }

            @Override // tencent.p672us.Functions
            /* renamed from: b */
            public Retrofit.C1167b mo62b() {
                Retrofit.C1167b bVar = new Retrofit.C1167b();
                OkHttpClient a0Var = RetrofitClient.f20599b;
                Objects.requireNonNull(a0Var);
                OkHttpClient.C2775b bVar2 = new OkHttpClient.C2775b(a0Var);
                bVar2.m7674b(null);
                bVar.m9603c(new OkHttpClient(bVar2));
                bVar.f6255d.add(new GsonConverterFactory(new C4098j()));
                bVar.f6256e.add(RxJava2CallAdapterFactory.m9304b());
                return bVar;
            }
        }
    }

    @GET
    /* renamed from: a */
    Observable<XFBVideosResponse> m8242a(@Url String str, @HeaderMap Map<String, String> map);

    @GET
    /* renamed from: b */
    Observable<XFBVideosResponse> m8241b(@Url String str, @HeaderMap Map<String, String> map);
}
