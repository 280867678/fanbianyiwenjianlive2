package tencent.p821zm;

import com.qq.ssw.v2.nidongde.wqsq.api.model.response.WQSQCategory;
import com.qq.ssw.v2.nidongde.wqsq.api.model.response.WQSQCommonVideoResponse;
import com.qq.ssw.v2.nidongde.wqsq.api.model.response.WQSQNavInfo;
import com.qq.ssw.v2.nidongde.wqsq.api.model.response.WQSQRecommendResponse;
import com.qq.ssw.v2.nidongde.wqsq.api.model.response.WQSQResponse;
import java.util.List;
import tencent.p081bu.Retrofit;
import tencent.p113cu.RxJava2CallAdapterFactory;
import tencent.p145du.GsonConverterFactory;
import tencent.p177eu.GET;
import tencent.p177eu.Query;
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

/* renamed from: tencent.zm.e */
/* loaded from: classes.dex */
public interface WQSQApi {

    /* renamed from: a */
    public static final C7269a f27567a = C7269a.f27568a;

    /* compiled from: WQSQApi.kt */
    /* renamed from: tencent.zm.e$a */
    /* loaded from: classes.dex */
    public static final class C7269a {

        /* renamed from: b */
        public static WQSQApi f27569b;

        /* renamed from: a */
        public static final /* synthetic */ C7269a f27568a = new C7269a();

        /* renamed from: c */
        public static final AbstractC3560e<Retrofit.C1167b> f27570c = RxJavaPlugins.m7682i(C7270a.f27571a);

        /* compiled from: WQSQApi.kt */
        /* renamed from: tencent.zm.e$a$a */
        /* loaded from: classes.dex */
        public static final class C7270a extends Lambda implements Functions<Retrofit.C1167b> {

            /* renamed from: a */
            public static final C7270a f27571a = new C7270a();

            public C7270a() {
                super(0);
            }

            @Override // tencent.p672us.Functions
            /* renamed from: b */
            public Retrofit.C1167b mo62b() {
                Retrofit.C1167b bVar = new Retrofit.C1167b();
                OkHttpClient a0Var = RetrofitClient.f20599b;
                OkHttpClient.C2775b f0 = outline.m3628f0(a0Var, a0Var);
                f0.m7675a(new WQSQInterceptor());
                bVar.m9603c(new OkHttpClient(f0));
                bVar.f6255d.add(new GsonConverterFactory(new C4098j()));
                bVar.f6256e.add(RxJava2CallAdapterFactory.m9304b());
                return bVar;
            }
        }
    }

    @GET("/index/cate/search")
    /* renamed from: a */
    Single<WQSQResponse<WQSQCommonVideoResponse>> m68a(@Query("params") String str);

    @GET("/index/album/index")
    /* renamed from: b */
    Single<WQSQResponse<List<WQSQCategory>>> m67b(@Query("params") String str);

    @GET
    /* renamed from: c */
    Single<WQSQResponse<WQSQCommonVideoResponse>> m66c(@Url String str);

    @GET("/index/cate/categorys")
    /* renamed from: d */
    Single<WQSQResponse<List<WQSQNavInfo>>> m65d();

    @GET("/index/cate/recommend")
    /* renamed from: e */
    Single<WQSQResponse<WQSQRecommendResponse>> m64e(@Query("params") String str);

    @GET("/index/cate/rel_video")
    /* renamed from: f */
    Single<WQSQResponse<WQSQCommonVideoResponse>> m63f(@Query("params") String str);
}
