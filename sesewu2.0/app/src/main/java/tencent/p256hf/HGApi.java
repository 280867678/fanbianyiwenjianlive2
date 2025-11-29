package tencent.p256hf;

import com.qq.ssw.v2.nidongde.p009hg.api.model.HGChannelModel;
import com.qq.ssw.v2.nidongde.p009hg.api.model.HGCollectionContentRequest;
import com.qq.ssw.v2.nidongde.p009hg.api.model.HGResponse;
import com.qq.ssw.v2.nidongde.p009hg.api.model.HGShouYeSectionModel;
import com.qq.ssw.v2.nidongde.p009hg.api.model.HGVideo;
import com.qq.ssw.v2.nidongde.p009hg.api.model.HGVideosListRequest;
import java.util.List;
import java.util.Map;
import tencent.p081bu.Retrofit;
import tencent.p113cu.RxJava2CallAdapterFactory;
import tencent.p145du.GsonConverterFactory;
import tencent.p177eu.Body;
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
import tencent.p703vs.C5964j;
import tencent.p703vs.Lambda;

/* renamed from: tencent.hf.a */
/* loaded from: classes.dex */
public interface HGApi {

    /* renamed from: a */
    public static final C2273a f10264a = C2273a.f10265a;

    /* compiled from: HGApi.kt */
    /* renamed from: tencent.hf.a$a */
    /* loaded from: classes.dex */
    public static final class C2273a {

        /* renamed from: b */
        public static HGApi f10266b;

        /* renamed from: a */
        public static final /* synthetic */ C2273a f10265a = new C2273a();

        /* renamed from: c */
        public static final AbstractC3560e<Retrofit.C1167b> f10267c = RxJavaPlugins.m7682i(C2274a.f10268a);

        /* compiled from: HGApi.kt */
        /* renamed from: tencent.hf.a$a$a */
        /* loaded from: classes.dex */
        public static final class C2274a extends Lambda implements Functions<Retrofit.C1167b> {

            /* renamed from: a */
            public static final C2274a f10268a = new C2274a();

            public C2274a() {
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
        public final void m8272a(String str) {
            C5964j.m2153e(str, "baseUrl");
            Retrofit.C1167b value = f10267c.getValue();
            C5964j.m2154d(value, "<get-retrofitBuilder>(...)");
            Retrofit.C1167b bVar = value;
            bVar.m9605a(str);
            f10266b = (HGApi) bVar.m9604b().m9610b(HGApi.class);
        }
    }

    @GET
    /* renamed from: a */
    Single<HGResponse<List<HGShouYeSectionModel>>> m8277a(@Url String str, @HeaderMap Map<String, String> map);

    @GET("/es/mov/search")
    /* renamed from: b */
    Single<HGResponse<List<HGVideo>>> m8276b(@Query("q") String str, @Query("pageNo") int i, @Query("pageSize") int i2, @HeaderMap Map<String, String> map);

    @POST("/module/movlist2")
    /* renamed from: c */
    Single<HGResponse<List<HGVideo>>> m8275c(@Query("navId") String str, @Query("navCls") String str2, @Query("pageNo") String str3, @Query("pageSize") String str4, @HeaderMap Map<String, String> map, @Body HGCollectionContentRequest hGCollectionContentRequest);

    @GET("/home/defaultchannels")
    /* renamed from: d */
    Single<HGResponse<List<HGChannelModel>>> m8274d(@HeaderMap Map<String, String> map);

    @POST("/home/movlist")
    /* renamed from: e */
    Single<HGResponse<List<HGVideo>>> m8273e(@Query("selectionType") String str, @Query("pageNo") String str2, @Query("pageSize") String str3, @Query("moduleId") String str4, @HeaderMap Map<String, String> map, @Body HGVideosListRequest hGVideosListRequest);
}
