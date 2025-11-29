package tencent.p129de;

import com.qq.ssw.v2.nidongde.bangbangtang.api.model.response.BangBangSimilarVideoResponse;
import com.qq.ssw.v2.nidongde.bangbangtang.api.model.response.BangBangTangVideoConfigResponse;
import com.qq.ssw.v2.nidongde.bangbangtang.api.model.response.BangBangVideoResponse;
import tencent.p081bu.Retrofit;
import tencent.p113cu.RxJava2CallAdapterFactory;
import tencent.p145du.GsonConverterFactory;
import tencent.p177eu.GET;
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

/* renamed from: tencent.de.d */
/* loaded from: classes.dex */
public interface BangBangTangApi {

    /* renamed from: a */
    public static final C1572a f7807a = C1572a.f7808a;

    /* compiled from: BangBangTangApi.kt */
    /* renamed from: tencent.de.d$a */
    /* loaded from: classes.dex */
    public static final class C1572a {

        /* renamed from: b */
        public static BangBangTangApi f7809b;

        /* renamed from: a */
        public static final /* synthetic */ C1572a f7808a = new C1572a();

        /* renamed from: c */
        public static final AbstractC3560e<Retrofit.C1167b> f7810c = RxJavaPlugins.m7682i(C1573a.f7811a);

        /* compiled from: BangBangTangApi.kt */
        /* renamed from: tencent.de.d$a$a */
        /* loaded from: classes.dex */
        public static final class C1573a extends Lambda implements Functions<Retrofit.C1167b> {

            /* renamed from: a */
            public static final C1573a f7811a = new C1573a();

            public C1573a() {
                super(0);
            }

            @Override // tencent.p672us.Functions
            /* renamed from: b */
            public Retrofit.C1167b mo62b() {
                Retrofit.C1167b bVar = new Retrofit.C1167b();
                OkHttpClient a0Var = RetrofitClient.f20599b;
                OkHttpClient.C2775b f0 = outline.m3628f0(a0Var, a0Var);
                f0.m7675a(new BangBangTangInterceptor());
                bVar.m9603c(new OkHttpClient(f0));
                bVar.f6255d.add(new GsonConverterFactory(new C4098j()));
                bVar.f6256e.add(RxJava2CallAdapterFactory.m9304b());
                return bVar;
            }
        }
    }

    @GET("/film_list")
    /* renamed from: a */
    Single<BangBangSimilarVideoResponse> m9081a(@Query("t") int i, @Query("c") int i2, @Query("k") String str, @Query("l") int i3, @Query("p") int i4, @Query("v") int i5);

    @GET("/film_list")
    /* renamed from: b */
    Single<BangBangTangVideoConfigResponse> m9080b(@Query("t") int i, @Query("c") int i2, @Query("k") String str, @Query("l") int i3, @Query("p") int i4, @Query("v") int i5);

    @GET("/film_list")
    /* renamed from: c */
    Single<BangBangVideoResponse> m9079c(@Query("t") int i, @Query("c") int i2, @Query("k") String str, @Query("l") int i3, @Query("p") int i4, @Query("v") int i5);
}
