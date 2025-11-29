package tencent.p730wo;

import com.qq.ssw.v2.nidongde.yabo.api.model.YaBoHotWordsResponse;
import com.qq.ssw.v2.nidongde.yabo.api.model.YaBoResponse;
import com.qq.ssw.v2.nidongde.yabo.api.model.YaBoSearchResponse;
import com.qq.ssw.v2.nidongde.yabo.api.model.YaBoSecondCategoryAndVideos;
import com.qq.ssw.v2.nidongde.yabo.api.model.YaBoTag;
import com.qq.ssw.v2.nidongde.yabo.api.model.YaBoVideo;
import com.qq.ssw.v2.nidongde.yabo.api.model.YaBoVideosResponse;
import java.util.List;
import java.util.TreeMap;
import tencent.p081bu.Retrofit;
import tencent.p113cu.RxJava2CallAdapterFactory;
import tencent.p145du.GsonConverterFactory;
import tencent.p177eu.GET;
import tencent.p177eu.HeaderMap;
import tencent.p177eu.POST;
import tencent.p177eu.Query;
import tencent.p177eu.Url;
import tencent.p331js.RxJavaPlugins;
import tencent.p455ns.AbstractC3560e;
import tencent.p578rr.Single;
import tencent.p583s1.outline;
import tencent.p624tb.RetrofitClient;
import tencent.p672us.Functions;
import tencent.p703vs.Lambda;

/* renamed from: tencent.wo.i */
/* loaded from: classes.dex */
public interface YaBoApi {

    /* renamed from: a */
    public static final C6277a f23882a = C6277a.f23883a;

    /* compiled from: YaBoApi.kt */
    /* renamed from: tencent.wo.i$a */
    /* loaded from: classes.dex */
    public static final class C6277a {

        /* renamed from: b */
        public static YaBoApi f23884b;

        /* renamed from: a */
        public static final /* synthetic */ C6277a f23883a = new C6277a();

        /* renamed from: c */
        public static final AbstractC3560e<Retrofit.C1167b> f23885c = RxJavaPlugins.m7682i(C6278a.f23886a);

        /* compiled from: YaBoApi.kt */
        /* renamed from: tencent.wo.i$a$a */
        /* loaded from: classes.dex */
        public static final class C6278a extends Lambda implements Functions<Retrofit.C1167b> {

            /* renamed from: a */
            public static final C6278a f23886a = new C6278a();

            public C6278a() {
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

    @POST("/api/v1/video/videolist")
    /* renamed from: a */
    Single<YaBoResponse<List<YaBoSecondCategoryAndVideos>>> m1756a(@HeaderMap TreeMap<String, String> treeMap, @Query("tag") String str, @Query("jwt") String str2, @Query("videoSpaceId") String str3);

    @POST("/api/v1/video/searchbywords")
    /* renamed from: b */
    Single<YaBoResponse<YaBoSearchResponse>> m1755b(@HeaderMap TreeMap<String, String> treeMap, @Query("keyWords") String str, @Query("page") String str2, @Query("jwt") String str3, @Query("videoSpaceId") String str4);

    @POST("/api/v1/video/list")
    /* renamed from: c */
    Single<YaBoResponse<YaBoVideosResponse>> m1754c(@HeaderMap TreeMap<String, String> treeMap, @Query("sortId") String str, @Query("tagId") String str2, @Query("page") String str3, @Query("jwt") String str4, @Query("videoSpaceId") String str5);

    @POST
    /* renamed from: d */
    Single<YaBoResponse<YaBoVideo>> m1753d(@HeaderMap TreeMap<String, String> treeMap, @Url String str);

    @GET("/api/v1/video/tag")
    /* renamed from: e */
    Single<YaBoResponse<List<YaBoTag>>> m1752e(@HeaderMap TreeMap<String, String> treeMap, @Query("jwt") String str, @Query("videoSpaceId") String str2);

    @GET("/api/v1/video/getsearchkey")
    /* renamed from: f */
    Single<YaBoResponse<YaBoHotWordsResponse>> m1751f(@HeaderMap TreeMap<String, String> treeMap);
}
