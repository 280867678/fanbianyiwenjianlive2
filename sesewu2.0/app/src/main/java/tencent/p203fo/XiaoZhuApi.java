package tencent.p203fo;

import com.qq.ssw.v2.nidongde.xiaozhu.api.model.XiaoZhuChannelContentResponse;
import com.qq.ssw.v2.nidongde.xiaozhu.api.model.XiaoZhuChannelsResponse;
import com.qq.ssw.v2.nidongde.xiaozhu.api.model.XiaoZhuGroupContentResponse;
import com.qq.ssw.v2.nidongde.xiaozhu.api.model.XiaoZhuGroupsResponse;
import tencent.p081bu.Retrofit;
import tencent.p113cu.RxJava2CallAdapterFactory;
import tencent.p145du.GsonConverterFactory;
import tencent.p177eu.GET;
import tencent.p177eu.Path;
import tencent.p177eu.Query;
import tencent.p331js.RxJavaPlugins;
import tencent.p332jt.OkHttpClient;
import tencent.p455ns.AbstractC3560e;
import tencent.p468oa.C4098j;
import tencent.p578rr.Observable;
import tencent.p583s1.outline;
import tencent.p624tb.RetrofitClient;
import tencent.p672us.Functions;
import tencent.p703vs.C5964j;
import tencent.p703vs.Lambda;

/* renamed from: tencent.fo.e */
/* loaded from: classes.dex */
public interface XiaoZhuApi {

    /* renamed from: a */
    public static final C2034a f9366a = C2034a.f9367a;

    /* compiled from: XiaoZhuApi.kt */
    /* renamed from: tencent.fo.e$a */
    /* loaded from: classes.dex */
    public static final class C2034a {

        /* renamed from: b */
        public static XiaoZhuApi f9368b;

        /* renamed from: a */
        public static final /* synthetic */ C2034a f9367a = new C2034a();

        /* renamed from: c */
        public static final AbstractC3560e<Retrofit.C1167b> f9369c = RxJavaPlugins.m7682i(C2035a.f9370a);

        /* compiled from: XiaoZhuApi.kt */
        /* renamed from: tencent.fo.e$a$a */
        /* loaded from: classes.dex */
        public static final class C2035a extends Lambda implements Functions<Retrofit.C1167b> {

            /* renamed from: a */
            public static final C2035a f9370a = new C2035a();

            public C2035a() {
                super(0);
            }

            @Override // tencent.p672us.Functions
            /* renamed from: b */
            public Retrofit.C1167b mo62b() {
                Retrofit.C1167b bVar = new Retrofit.C1167b();
                OkHttpClient a0Var = RetrofitClient.f20599b;
                OkHttpClient.C2775b f0 = outline.m3628f0(a0Var, a0Var);
                f0.m7675a(new XiaoZhuInterceptor());
                bVar.m9603c(new OkHttpClient(f0));
                bVar.f6255d.add(new GsonConverterFactory(new C4098j()));
                bVar.f6256e.add(RxJava2CallAdapterFactory.m9304b());
                return bVar;
            }
        }

        /* renamed from: a */
        public final void m8540a(String str) {
            C5964j.m2153e(str, "baseUrl");
            Retrofit.C1167b value = f9369c.getValue();
            C5964j.m2154d(value, "<get-retrofitBuilder>(...)");
            Retrofit.C1167b bVar = value;
            bVar.m9605a(str);
            f9368b = (XiaoZhuApi) bVar.m9604b().m9610b(XiaoZhuApi.class);
        }
    }

    @GET("/v1/videos")
    /* renamed from: a */
    Observable<XiaoZhuGroupContentResponse> m8546a(@Query("lower") int i, @Query("upper") int i2, @Query("status") String str, @Query("sort_type") String str2, @Query("viewsVip_sort") String str3, @Query("latestVip_sort") String str4);

    @GET("/v1/groups")
    /* renamed from: b */
    Observable<XiaoZhuGroupsResponse> m8545b(@Query("lower") int i, @Query("upper") int i2);

    @GET("/v1/channels")
    /* renamed from: c */
    Observable<XiaoZhuChannelsResponse> m8544c(@Query("lower") int i, @Query("upper") int i2, @Query("status") String str);

    @GET("/v1/groups/{groupid}/videos")
    /* renamed from: d */
    Observable<XiaoZhuGroupContentResponse> m8543d(@Path("groupid") int i, @Query("lower") int i2, @Query("upper") int i3, @Query("status") String str, @Query("sort_type") String str2, @Query("viewsVip_sort") String str3, @Query("latestVip_sort") String str4);

    @GET("/v1/channels/{channelId}/videos")
    /* renamed from: e */
    Observable<XiaoZhuChannelContentResponse> m8542e(@Path("channelId") int i, @Query("lower") int i2, @Query("upper") int i3, @Query("status") String str, @Query("sort_type") String str2);

    @GET("/v1/videos")
    /* renamed from: f */
    Observable<XiaoZhuChannelContentResponse> m8541f(@Query("lower") int i, @Query("upper") int i2, @Query("status") String str, @Query("keyword") String str2);
}
