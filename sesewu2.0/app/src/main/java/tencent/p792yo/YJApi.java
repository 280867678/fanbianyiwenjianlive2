package tencent.p792yo;

import com.qq.ssw.v2.nidongde.yaojing.api.response.YJCategory;
import com.qq.ssw.v2.nidongde.yaojing.api.response.YJCategoryVideoResponse;
import com.qq.ssw.v2.nidongde.yaojing.api.response.YJDSPListResponse;
import com.qq.ssw.v2.nidongde.yaojing.api.response.YJGuessResponse;
import com.qq.ssw.v2.nidongde.yaojing.api.response.YJResponse;
import com.qq.ssw.v2.nidongde.yaojing.api.response.YJVideoDetailResponse;
import java.util.List;
import java.util.Map;
import tencent.p081bu.Retrofit;
import tencent.p113cu.RxJava2CallAdapterFactory;
import tencent.p145du.GsonConverterFactory;
import tencent.p177eu.FieldMap;
import tencent.p177eu.FormUrlEncoded;
import tencent.p177eu.POST;
import tencent.p177eu.Path;
import tencent.p331js.RxJavaPlugins;
import tencent.p455ns.AbstractC3560e;
import tencent.p578rr.Single;
import tencent.p583s1.outline;
import tencent.p624tb.RetrofitClient;
import tencent.p672us.Functions;
import tencent.p703vs.C5964j;
import tencent.p703vs.Lambda;

/* renamed from: tencent.yo.i */
/* loaded from: classes.dex */
public interface YJApi {

    /* renamed from: a */
    public static final C7078a f26635a = C7078a.f26636a;

    /* compiled from: YJApi.kt */
    /* renamed from: tencent.yo.i$a */
    /* loaded from: classes.dex */
    public static final class C7078a {

        /* renamed from: b */
        public static YJApi f26637b;

        /* renamed from: a */
        public static final /* synthetic */ C7078a f26636a = new C7078a();

        /* renamed from: c */
        public static final AbstractC3560e<Retrofit.C1167b> f26638c = RxJavaPlugins.m7682i(C7079a.f26639a);

        /* compiled from: YJApi.kt */
        /* renamed from: tencent.yo.i$a$a */
        /* loaded from: classes.dex */
        public static final class C7079a extends Lambda implements Functions<Retrofit.C1167b> {

            /* renamed from: a */
            public static final C7079a f26639a = new C7079a();

            public C7079a() {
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

        /* renamed from: a */
        public final void m494a(String str) {
            C5964j.m2153e(str, "baseUrl");
            Retrofit.C1167b value = f26638c.getValue();
            C5964j.m2154d(value, "<get-retrofitBuilder>(...)");
            Retrofit.C1167b bVar = value;
            bVar.m9605a(str);
            f26637b = (YJApi) bVar.m9604b().m9610b(YJApi.class);
        }
    }

    @POST("/api/v1/index/list/")
    @FormUrlEncoded
    /* renamed from: a */
    Single<YJResponse<YJCategoryVideoResponse>> m499a(@FieldMap Map<String, String> map);

    @POST("/api/v1/detail/vod/{videoId}")
    @FormUrlEncoded
    /* renamed from: b */
    Single<YJResponse<YJVideoDetailResponse>> m498b(@Path("videoId") String str, @FieldMap Map<String, String> map);

    @POST("/api/v1/index/short/")
    @FormUrlEncoded
    /* renamed from: c */
    Single<YJResponse<YJDSPListResponse>> m497c(@FieldMap Map<String, String> map);

    @POST("/api/v1/index/cate/")
    @FormUrlEncoded
    /* renamed from: d */
    Single<YJResponse<List<YJCategory>>> m496d(@FieldMap Map<String, String> map);

    @POST("/api/v1/index/guess")
    @FormUrlEncoded
    /* renamed from: f */
    Single<YJResponse<YJGuessResponse>> m495f(@FieldMap Map<String, String> map);
}
