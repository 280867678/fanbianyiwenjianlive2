package tencent.p690vf;

import com.qq.ssw.v2.nidongde.p010kh.api.model.KHChannel;
import com.qq.ssw.v2.nidongde.p010kh.api.model.KHCollectionContentResponse;
import com.qq.ssw.v2.nidongde.p010kh.api.model.KHCommonRequest;
import com.qq.ssw.v2.nidongde.p010kh.api.model.KHHeJiCategoryResponse;
import com.qq.ssw.v2.nidongde.p010kh.api.model.KHHotWord;
import com.qq.ssw.v2.nidongde.p010kh.api.model.KHPD;
import com.qq.ssw.v2.nidongde.p010kh.api.model.KHResponse;
import com.qq.ssw.v2.nidongde.p010kh.api.model.KHSearchedVideo;
import com.qq.ssw.v2.nidongde.p010kh.api.model.KHToken;
import com.qq.ssw.v2.nidongde.p010kh.api.model.KHZQLabelContentsResponse;
import com.qq.ssw.v2.nidongde.p010kh.api.model.KHZQLabelsResponse;
import java.util.List;
import java.util.Map;
import tencent.p081bu.Retrofit;
import tencent.p113cu.RxJava2CallAdapterFactory;
import tencent.p177eu.Body;
import tencent.p177eu.GET;
import tencent.p177eu.HeaderMap;
import tencent.p177eu.POST;
import tencent.p177eu.Url;
import tencent.p331js.RxJavaPlugins;
import tencent.p455ns.AbstractC3560e;
import tencent.p578rr.Single;
import tencent.p583s1.outline;
import tencent.p624tb.RetrofitClient;
import tencent.p672us.Functions;
import tencent.p703vs.Lambda;

/* renamed from: tencent.vf.a */
/* loaded from: classes.dex */
public interface KHApi {

    /* renamed from: a */
    public static final C5871a f22597a = C5871a.f22598a;

    /* compiled from: KHApi.kt */
    /* renamed from: tencent.vf.a$a */
    /* loaded from: classes.dex */
    public static final class C5871a {

        /* renamed from: b */
        public static KHApi f22599b;

        /* renamed from: a */
        public static final /* synthetic */ C5871a f22598a = new C5871a();

        /* renamed from: c */
        public static final AbstractC3560e<Retrofit.C1167b> f22600c = RxJavaPlugins.m7682i(C5872a.f22601a);

        /* compiled from: KHApi.kt */
        /* renamed from: tencent.vf.a$a$a */
        /* loaded from: classes.dex */
        public static final class C5872a extends Lambda implements Functions<Retrofit.C1167b> {

            /* renamed from: a */
            public static final C5872a f22601a = new C5872a();

            public C5872a() {
                super(0);
            }

            @Override // tencent.p672us.Functions
            /* renamed from: b */
            public Retrofit.C1167b mo62b() {
                Retrofit.C1167b bVar = new Retrofit.C1167b();
                bVar.f6255d.add(new KHCovertFactory(outline.m3619k(bVar, RetrofitClient.f20599b)));
                bVar.f6256e.add(RxJava2CallAdapterFactory.m9304b());
                return bVar;
            }
        }
    }

    @POST("/appApi/label/getLabelListWithClassifyId")
    /* renamed from: a */
    Single<KHResponse<KHZQLabelContentsResponse>> m2221a(@HeaderMap Map<String, String> map, @Body KHCommonRequest kHCommonRequest);

    @POST("/appApi/index/bossRecommendProductList")
    /* renamed from: b */
    Single<KHResponse<KHCollectionContentResponse>> m2220b(@HeaderMap Map<String, String> map, @Body KHCommonRequest kHCommonRequest);

    @POST("/appApi/subscribe/masterChannel")
    /* renamed from: c */
    Single<KHResponse<List<KHPD>>> m2219c(@HeaderMap Map<String, String> map, @Body KHCommonRequest kHCommonRequest);

    @POST("/appApi/getActorProductList")
    /* renamed from: d */
    Single<KHResponse<KHCollectionContentResponse>> m2218d(@HeaderMap Map<String, String> map, @Body KHCommonRequest kHCommonRequest);

    @POST("/appApi/index/getModuleList")
    /* renamed from: e */
    Single<KHResponse<KHCollectionContentResponse>> m2217e(@HeaderMap Map<String, String> map, @Body KHCommonRequest kHCommonRequest);

    @POST("/appApi/label/getLabelProducList")
    /* renamed from: f */
    Single<KHResponse<KHCollectionContentResponse>> m2216f(@HeaderMap Map<String, String> map, @Body KHCommonRequest kHCommonRequest);

    @POST("/appApi/index/getChannelList")
    /* renamed from: g */
    Single<KHResponse<KHCollectionContentResponse>> m2215g(@HeaderMap Map<String, String> map, @Body KHCommonRequest kHCommonRequest);

    @POST
    /* renamed from: h */
    Single<KHResponse<List<KHSearchedVideo>>> m2214h(@Url String str, @HeaderMap Map<String, String> map, @Body KHCommonRequest kHCommonRequest);

    @GET
    /* renamed from: i */
    Single<KHResponse<List<KHHotWord>>> m2213i(@Url String str, @HeaderMap Map<String, String> map);

    @POST("/appApi/index/groupChannelCompetitiveList")
    /* renamed from: j */
    Single<KHResponse<KHCollectionContentResponse>> m2212j(@HeaderMap Map<String, String> map, @Body KHCommonRequest kHCommonRequest);

    @POST("/appApi/index/channelGroupList")
    /* renamed from: k */
    Single<KHResponse<KHHeJiCategoryResponse>> m2211k(@HeaderMap Map<String, String> map, @Body KHCommonRequest kHCommonRequest);

    @POST("/appApi/label/getLabelClassify")
    /* renamed from: l */
    Single<KHResponse<KHZQLabelsResponse>> m2210l(@HeaderMap Map<String, String> map, @Body KHCommonRequest kHCommonRequest);

    @POST("/appApi/index/getIndexChannelModulList")
    /* renamed from: m */
    Single<KHResponse<List<KHChannel>>> m2209m(@HeaderMap Map<String, String> map, @Body KHCommonRequest kHCommonRequest);

    @POST("/appApi/appLogin/visitorLogin")
    /* renamed from: n */
    Single<KHResponse<KHToken>> m2208n(@HeaderMap Map<String, String> map, @Body KHCommonRequest kHCommonRequest);
}
