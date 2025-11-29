package tencent.p666um;

import com.qq.ssw.v2.nidongde.wowo.api.model.WoWoCategoryListResponse;
import com.qq.ssw.v2.nidongde.wowo.api.model.WoWoDetailResponse;
import com.qq.ssw.v2.nidongde.wowo.api.model.WoWoHomeIndexResponse;
import com.qq.ssw.v2.nidongde.wowo.api.model.WoWoSearchResponse;
import com.qq.ssw.v2.nidongde.wowo.api.model.WoWoSheQuSearchRequest;
import com.qq.ssw.v2.nidongde.wowo.api.model.WoWoVideoDetailRequest;
import tencent.p081bu.Retrofit;
import tencent.p113cu.RxJava2CallAdapterFactory;
import tencent.p145du.GsonConverterFactory;
import tencent.p177eu.Body;
import tencent.p177eu.Header;
import tencent.p177eu.POST;
import tencent.p331js.RxJavaPlugins;
import tencent.p455ns.AbstractC3560e;
import tencent.p468oa.JsonObject;
import tencent.p578rr.Observable;
import tencent.p583s1.outline;
import tencent.p624tb.RetrofitClient;
import tencent.p672us.Functions;
import tencent.p703vs.Lambda;

/* renamed from: tencent.um.i */
/* loaded from: classes.dex */
public interface WoWoApi {

    /* renamed from: a */
    public static final C5640a f21528a = C5640a.f21529a;

    /* compiled from: WoWoApi.kt */
    /* renamed from: tencent.um.i$a */
    /* loaded from: classes.dex */
    public static final class C5640a {

        /* renamed from: b */
        public static WoWoApi f21530b;

        /* renamed from: a */
        public static final /* synthetic */ C5640a f21529a = new C5640a();

        /* renamed from: c */
        public static final AbstractC3560e<Retrofit.C1167b> f21531c = RxJavaPlugins.m7682i(C5641a.f21532a);

        /* compiled from: WoWoApi.kt */
        /* renamed from: tencent.um.i$a$a */
        /* loaded from: classes.dex */
        public static final class C5641a extends Lambda implements Functions<Retrofit.C1167b> {

            /* renamed from: a */
            public static final C5641a f21532a = new C5641a();

            public C5641a() {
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

    @POST("/openapi/getVideoByStarId")
    /* renamed from: a */
    Observable<WoWoCategoryListResponse> m3012a(@Header("token") String str, @Body JsonObject rVar);

    @POST("/openapi/indexInfo")
    /* renamed from: b */
    Observable<WoWoHomeIndexResponse> m3011b();

    @POST("/openapi/selectOPenVideo")
    /* renamed from: c */
    Observable<WoWoSearchResponse> m3010c(@Header("token") String str, @Body WoWoSheQuSearchRequest woWoSheQuSearchRequest);

    @POST("/ying/getVideoDetail")
    /* renamed from: d */
    Observable<WoWoDetailResponse> m3009d(@Header("token") String str, @Body WoWoVideoDetailRequest woWoVideoDetailRequest);
}
