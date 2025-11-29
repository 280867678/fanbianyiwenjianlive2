package tencent.p750xd;

import com.qq.ssw.v2.nidongde.bale.api.model.BLCategory;
import com.qq.ssw.v2.nidongde.bale.api.model.BLCategoryContentRequest;
import com.qq.ssw.v2.nidongde.bale.api.model.BLFirstCategoryContent;
import com.qq.ssw.v2.nidongde.bale.api.model.BLHotWordsResponse;
import com.qq.ssw.v2.nidongde.bale.api.model.BLResponse;
import com.qq.ssw.v2.nidongde.bale.api.model.BLVideo;
import com.qq.ssw.v2.nidongde.bale.api.model.BLVideoDetailRequest;
import com.qq.ssw.v2.nidongde.bale.api.model.BLVideoListResponse;
import java.util.List;
import tencent.p081bu.Retrofit;
import tencent.p113cu.RxJava2CallAdapterFactory;
import tencent.p145du.GsonConverterFactory;
import tencent.p177eu.Body;
import tencent.p177eu.Field;
import tencent.p177eu.FormUrlEncoded;
import tencent.p177eu.GET;
import tencent.p177eu.Headers;
import tencent.p177eu.POST;
import tencent.p177eu.Query;
import tencent.p331js.RxJavaPlugins;
import tencent.p455ns.AbstractC3560e;
import tencent.p578rr.Observable;
import tencent.p583s1.outline;
import tencent.p624tb.RetrofitClient;
import tencent.p672us.Functions;
import tencent.p703vs.C5964j;
import tencent.p703vs.Lambda;

/* renamed from: tencent.xd.i */
/* loaded from: classes.dex */
public interface BLApi {

    /* renamed from: a */
    public static final C6762a f25411a = C6762a.f25412a;

    /* compiled from: BLApi.kt */
    /* renamed from: tencent.xd.i$a */
    /* loaded from: classes.dex */
    public static final class C6762a {

        /* renamed from: b */
        public static BLApi f25413b;

        /* renamed from: a */
        public static final /* synthetic */ C6762a f25412a = new C6762a();

        /* renamed from: c */
        public static final AbstractC3560e<Retrofit.C1167b> f25414c = RxJavaPlugins.m7682i(C6763a.f25415a);

        /* compiled from: BLApi.kt */
        /* renamed from: tencent.xd.i$a$a */
        /* loaded from: classes.dex */
        public static final class C6763a extends Lambda implements Functions<Retrofit.C1167b> {

            /* renamed from: a */
            public static final C6763a f25415a = new C6763a();

            public C6763a() {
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
        public final void m1238a(String str) {
            C5964j.m2153e(str, "baseUrl");
            Retrofit.C1167b value = f25414c.getValue();
            C5964j.m2154d(value, "<get-retrofitBuilder>(...)");
            Retrofit.C1167b bVar = value;
            bVar.m9605a(str);
            f25413b = (BLApi) bVar.m9604b().m9610b(BLApi.class);
        }
    }

    @Headers({"Authorization: Bearer;version: 2.2.3"})
    @POST("/api/v1/video/searchbywords")
    @FormUrlEncoded
    /* renamed from: a */
    Observable<BLResponse<BLVideoListResponse>> m1246a(@Field("keyWords") String str, @Query("page") int i);

    @Headers({"Authorization: Bearer;version: 2.2.3"})
    @GET("/api/v1/video/rank")
    /* renamed from: b */
    Observable<BLResponse<BLVideoListResponse>> m1245b(@Query("type") String str, @Query("page") int i);

    @Headers({"Authorization: Bearer;version: 2.2.3"})
    @GET("/api/v1/video/getsearchkey")
    /* renamed from: c */
    Observable<BLResponse<BLHotWordsResponse>> m1244c();

    @Headers({"Authorization: Bearer;version: 2.2.3"})
    @POST("/api/v1/video/list")
    /* renamed from: d */
    Observable<BLResponse<BLVideoListResponse>> m1243d(@Query("page") int i, @Body BLCategoryContentRequest bLCategoryContentRequest);

    @Headers({"Authorization: Bearer;version: 2.2.3"})
    @GET("/api/v1/video/tag")
    /* renamed from: e */
    Observable<BLResponse<List<BLCategory>>> m1242e();

    @Headers({"Authorization: Bearer;version: 2.2.3"})
    @GET("/api/v1/video/videolist")
    /* renamed from: f */
    Observable<BLResponse<List<BLFirstCategoryContent>>> m1241f(@Query("tag") String str);

    @Headers({"Authorization: Bearer;version: 2.2.3"})
    @POST("/api/v1/video/videoinfo")
    /* renamed from: g */
    Observable<BLResponse<BLVideo>> m1240g(@Body BLVideoDetailRequest bLVideoDetailRequest, @Query("device") int i);

    @Headers({"Authorization: Bearer;version: 2.2.3"})
    @GET("/api/v1/video/sort")
    /* renamed from: h */
    Observable<BLResponse<List<BLCategory>>> m1239h();
}
