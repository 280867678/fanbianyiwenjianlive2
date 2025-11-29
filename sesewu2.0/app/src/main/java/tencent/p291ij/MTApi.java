package tencent.p291ij;

import com.qq.ssw.v2.nidongde.p014mt.api.model.response.MTV2ActorResponse;
import com.qq.ssw.v2.nidongde.p014mt.api.model.response.MTV2NavInfoResponse;
import com.qq.ssw.v2.nidongde.p014mt.api.model.response.MTV2VideoListResponse;
import tencent.p081bu.Retrofit;
import tencent.p113cu.RxJava2CallAdapterFactory;
import tencent.p145du.GsonConverterFactory;
import tencent.p177eu.Headers;
import tencent.p177eu.POST;
import tencent.p177eu.Url;
import tencent.p331js.RxJavaPlugins;
import tencent.p455ns.AbstractC3560e;
import tencent.p578rr.Single;
import tencent.p583s1.outline;
import tencent.p624tb.RetrofitClient;
import tencent.p672us.Functions;
import tencent.p703vs.Lambda;

/* renamed from: tencent.ij.e */
/* loaded from: classes.dex */
public interface MTApi {

    /* renamed from: a */
    public static final C2458a f10918a = C2458a.f10919a;

    /* compiled from: MTApi.kt */
    /* renamed from: tencent.ij.e$a */
    /* loaded from: classes.dex */
    public static final class C2458a {

        /* renamed from: b */
        public static MTApi f10920b;

        /* renamed from: a */
        public static final /* synthetic */ C2458a f10919a = new C2458a();

        /* renamed from: c */
        public static final AbstractC3560e<Retrofit.C1167b> f10921c = RxJavaPlugins.m7682i(C2459a.f10922a);

        /* compiled from: MTApi.kt */
        /* renamed from: tencent.ij.e$a$a */
        /* loaded from: classes.dex */
        public static final class C2459a extends Lambda implements Functions<Retrofit.C1167b> {

            /* renamed from: a */
            public static final C2459a f10922a = new C2459a();

            public C2459a() {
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

    @Headers({"user-agent: Dart/2.12 (dart:io)", "accesstoken: ", "id:35"})
    @POST
    /* renamed from: a */
    Single<MTV2VideoListResponse> m8108a(@Url String str);

    @Headers({"user-agent: Dart/2.12 (dart:io)", "accesstoken: ", "id:35"})
    @POST
    /* renamed from: b */
    Single<MTV2ActorResponse> m8107b(@Url String str);

    @Headers({"user-agent: Dart/2.12 (dart:io)", "accesstoken: ", "id:35"})
    @POST
    /* renamed from: c */
    Single<MTV2VideoListResponse> m8106c(@Url String str);

    @Headers({"user-agent: Dart/2.12 (dart:io)", "accesstoken: ", "id:35"})
    @POST("/api.php/provide/vod")
    /* renamed from: d */
    Single<MTV2NavInfoResponse> m8105d();
}
