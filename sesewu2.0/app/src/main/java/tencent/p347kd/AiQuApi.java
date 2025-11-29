package tencent.p347kd;

import com.qq.ssw.v2.nidongde.aiqu.api.model.AiQuCategoryDetailRequest;
import com.qq.ssw.v2.nidongde.aiqu.api.model.AiQuCategoryModel;
import com.qq.ssw.v2.nidongde.aiqu.api.model.AiQuHomeCategoryDetailRequest;
import com.qq.ssw.v2.nidongde.aiqu.api.model.AiQuHomeCategoryModel;
import com.qq.ssw.v2.nidongde.aiqu.api.model.AiQuRandomRequest;
import com.qq.ssw.v2.nidongde.aiqu.api.model.AiQuRandomResponse;
import com.qq.ssw.v2.nidongde.aiqu.api.model.AiQuResponse;
import com.qq.ssw.v2.nidongde.aiqu.api.model.AiQuSearchRequest;
import com.qq.ssw.v2.nidongde.aiqu.api.model.AiQuVideoModel;
import java.util.List;
import tencent.p081bu.Retrofit;
import tencent.p113cu.RxJava2CallAdapterFactory;
import tencent.p145du.GsonConverterFactory;
import tencent.p177eu.Body;
import tencent.p177eu.POST;
import tencent.p331js.RxJavaPlugins;
import tencent.p455ns.AbstractC3560e;
import tencent.p578rr.Observable;
import tencent.p583s1.outline;
import tencent.p624tb.RetrofitClient;
import tencent.p672us.Functions;
import tencent.p703vs.C5964j;
import tencent.p703vs.Lambda;

/* renamed from: tencent.kd.e */
/* loaded from: classes.dex */
public interface AiQuApi {

    /* renamed from: a */
    public static final C2892a f12791a = C2892a.f12792a;

    /* compiled from: AiQuApi.kt */
    /* renamed from: tencent.kd.e$a */
    /* loaded from: classes.dex */
    public static final class C2892a {

        /* renamed from: b */
        public static AiQuApi f12793b;

        /* renamed from: a */
        public static final /* synthetic */ C2892a f12792a = new C2892a();

        /* renamed from: c */
        public static final AbstractC3560e<Retrofit.C1167b> f12794c = RxJavaPlugins.m7682i(C2893a.f12795a);

        /* compiled from: AiQuApi.kt */
        /* renamed from: tencent.kd.e$a$a */
        /* loaded from: classes.dex */
        public static final class C2893a extends Lambda implements Functions<Retrofit.C1167b> {

            /* renamed from: a */
            public static final C2893a f12795a = new C2893a();

            public C2893a() {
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
        public final void m7366a(String str) {
            C5964j.m2153e(str, "baseUrl");
            Retrofit.C1167b value = f12794c.getValue();
            C5964j.m2154d(value, "<get-retrofitBuilder>(...)");
            Retrofit.C1167b bVar = value;
            bVar.m9605a(str);
            f12793b = (AiQuApi) bVar.m9604b().m9610b(AiQuApi.class);
        }
    }

    @POST("/App/Movie/sectionList")
    /* renamed from: a */
    Observable<AiQuResponse<List<AiQuHomeCategoryModel>>> m7372a();

    @POST("/App/Movie/classifyList")
    /* renamed from: d */
    Observable<AiQuResponse<List<AiQuCategoryModel>>> m7371d();

    @POST("/App/Movie/findList")
    /* renamed from: e */
    Observable<AiQuResponse<AiQuRandomResponse>> m7370e(@Body AiQuRandomRequest aiQuRandomRequest);

    @POST("/App/Movie/sectionDetail")
    /* renamed from: f */
    Observable<AiQuResponse<AiQuHomeCategoryModel>> m7369f(@Body AiQuHomeCategoryDetailRequest aiQuHomeCategoryDetailRequest);

    @POST("/App/Movie/movieList")
    /* renamed from: g */
    Observable<AiQuResponse<List<AiQuVideoModel>>> m7368g(@Body AiQuCategoryDetailRequest aiQuCategoryDetailRequest);

    @POST("/App/Movie/movieList")
    /* renamed from: h */
    Observable<AiQuResponse<List<AiQuVideoModel>>> m7367h(@Body AiQuSearchRequest aiQuSearchRequest);
}
