package tencent.p538qi;

import com.qq.ssw.v2.nidongde.maomi.model.MMCollectionContentModel;
import com.qq.ssw.v2.nidongde.maomi.model.MMCollectionModel;
import com.qq.ssw.v2.nidongde.maomi.model.MMIndexVideoModel;
import com.qq.ssw.v2.nidongde.maomi.model.MMNovelModel;
import com.qq.ssw.v2.nidongde.maomi.model.MMResponse;
import com.qq.ssw.v2.nidongde.maomi.model.MMVideoDetailResponse;
import com.qq.ssw.v2.nidongde.maomi.model.MaoMiDSPResponse;
import java.util.List;
import tencent.p081bu.Retrofit;
import tencent.p113cu.RxJava2CallAdapterFactory;
import tencent.p177eu.GET;
import tencent.p177eu.Query;
import tencent.p331js.RxJavaPlugins;
import tencent.p455ns.AbstractC3560e;
import tencent.p578rr.Observable;
import tencent.p578rr.Single;
import tencent.p583s1.outline;
import tencent.p624tb.RetrofitClient;
import tencent.p672us.Functions;
import tencent.p703vs.C5964j;
import tencent.p703vs.Lambda;

/* renamed from: tencent.qi.e */
/* loaded from: classes.dex */
public interface MMApi {

    /* renamed from: a */
    public static final C4647a f18193a = C4647a.f18194a;

    /* compiled from: MMApi.kt */
    /* renamed from: tencent.qi.e$a */
    /* loaded from: classes.dex */
    public static final class C4647a {

        /* renamed from: b */
        public static MMApi f18195b;

        /* renamed from: a */
        public static final /* synthetic */ C4647a f18194a = new C4647a();

        /* renamed from: c */
        public static final AbstractC3560e<Retrofit.C1167b> f18196c = RxJavaPlugins.m7682i(C4648a.f18197a);

        /* compiled from: MMApi.kt */
        /* renamed from: tencent.qi.e$a$a */
        /* loaded from: classes.dex */
        public static final class C4648a extends Lambda implements Functions<Retrofit.C1167b> {

            /* renamed from: a */
            public static final C4648a f18197a = new C4648a();

            public C4648a() {
                super(0);
            }

            @Override // tencent.p672us.Functions
            /* renamed from: b */
            public Retrofit.C1167b mo62b() {
                Retrofit.C1167b bVar = new Retrofit.C1167b();
                bVar.f6255d.add(new MMCovertFactory(outline.m3619k(bVar, RetrofitClient.f20599b)));
                bVar.f6256e.add(RxJava2CallAdapterFactory.m9304b());
                return bVar;
            }
        }

        /* renamed from: a */
        public final void m4506a(String str) {
            C5964j.m2153e(str, "baseUrl");
            Retrofit.C1167b value = f18196c.getValue();
            C5964j.m2154d(value, "<get-retrofitBuilder>(...)");
            Retrofit.C1167b bVar = value;
            bVar.m9605a(str);
            f18195b = (MMApi) bVar.m9604b().m9610b(MMApi.class);
        }
    }

    @GET("/api/v2/video/index")
    /* renamed from: a */
    Observable<MMResponse<List<MMIndexVideoModel>>> m4513a();

    @GET("/api/video/detail")
    /* renamed from: b */
    Observable<MMResponse<MMVideoDetailResponse>> m4512b(@Query("params") String str);

    @GET("/api/v2/special/more")
    /* renamed from: c */
    Observable<MMResponse<List<MMCollectionModel>>> m4511c();

    @GET("/api/v2/original/index")
    /* renamed from: d */
    Single<MMResponse<MaoMiDSPResponse>> m4510d(@Query("params") String str);

    @GET("/api/special/video")
    /* renamed from: e */
    Observable<MMResponse<MMCollectionContentModel>> m4509e(@Query("params") String str);

    @GET("/api/v2/novels/index")
    /* renamed from: f */
    Observable<MMResponse<List<MMNovelModel>>> m4508f(@Query("params") String str);

    @GET("/api/user/index")
    /* renamed from: g */
    Single<MMResponse<MaoMiDSPResponse>> m4507g(@Query("params") String str);
}
