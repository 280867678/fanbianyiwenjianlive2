package tencent.p388ln;

import com.qq.ssw.v2.nidongde.xiangjiao.api.XJResponse;
import com.qq.ssw.v2.nidongde.xiangjiao.model.XJCategoryModel;
import com.qq.ssw.v2.nidongde.xiangjiao.model.XJFenLeiListModel;
import com.qq.ssw.v2.nidongde.xiangjiao.model.XJHotListModel;
import com.qq.ssw.v2.nidongde.xiangjiao.model.XJIndexVideoModel;
import com.qq.ssw.v2.nidongde.xiangjiao.model.XJPinDaoContentModel;
import com.qq.ssw.v2.nidongde.xiangjiao.model.XJTuiJianListModel;
import com.qq.ssw.v2.nidongde.xiangjiao.model.XJVideoUrlResponse;
import tencent.p081bu.Retrofit;
import tencent.p113cu.RxJava2CallAdapterFactory;
import tencent.p145du.GsonConverterFactory;
import tencent.p177eu.GET;
import tencent.p177eu.Header;
import tencent.p177eu.Path;
import tencent.p177eu.Query;
import tencent.p177eu.Url;
import tencent.p331js.RxJavaPlugins;
import tencent.p332jt.OkHttpClient;
import tencent.p455ns.AbstractC3560e;
import tencent.p468oa.C4098j;
import tencent.p578rr.Observable;
import tencent.p583s1.outline;
import tencent.p624tb.RetrofitClient;
import tencent.p672us.Functions;
import tencent.p703vs.Lambda;

/* renamed from: tencent.ln.i */
/* loaded from: classes.dex */
public interface XJApi {

    /* renamed from: a */
    public static final C3171a f13512a = C3171a.f13513a;

    /* compiled from: XJApi.kt */
    /* renamed from: tencent.ln.i$a */
    /* loaded from: classes.dex */
    public static final class C3171a {

        /* renamed from: b */
        public static XJApi f13514b;

        /* renamed from: a */
        public static final /* synthetic */ C3171a f13513a = new C3171a();

        /* renamed from: c */
        public static final AbstractC3560e<Retrofit.C1167b> f13515c = RxJavaPlugins.m7682i(C3172a.f13516a);

        /* compiled from: XJApi.kt */
        /* renamed from: tencent.ln.i$a$a */
        /* loaded from: classes.dex */
        public static final class C3172a extends Lambda implements Functions<Retrofit.C1167b> {

            /* renamed from: a */
            public static final C3172a f13516a = new C3172a();

            public C3172a() {
                super(0);
            }

            @Override // tencent.p672us.Functions
            /* renamed from: b */
            public Retrofit.C1167b mo62b() {
                Retrofit.C1167b bVar = new Retrofit.C1167b();
                OkHttpClient a0Var = RetrofitClient.f20599b;
                OkHttpClient.C2775b f0 = outline.m3628f0(a0Var, a0Var);
                f0.m7675a(new XJInterceptor());
                bVar.m9603c(new OkHttpClient(f0));
                bVar.f6255d.add(new GsonConverterFactory(new C4098j()));
                bVar.f6256e.add(RxJava2CallAdapterFactory.m9304b());
                return bVar;
            }
        }
    }

    @GET("/index")
    /* renamed from: a */
    Observable<XJResponse<XJIndexVideoModel>> m7132a();

    @GET
    /* renamed from: b */
    Observable<XJResponse<XJVideoUrlResponse>> m7131b(@Url String str, @Header("X-Forwarded-For") String str2);

    @GET("/special/detail/{spid}")
    /* renamed from: c */
    Observable<XJResponse<XJPinDaoContentModel>> m7130c(@Path("spid") String str);

    @GET
    /* renamed from: d */
    Observable<XJResponse<XJHotListModel>> m7129d(@Url String str);

    @GET("/search")
    /* renamed from: e */
    Observable<XJResponse<XJHotListModel>> m7128e(@Query("page") String str, @Query("wd") String str2);

    @GET("/search")
    /* renamed from: f */
    Observable<XJResponse<XJTuiJianListModel>> m7127f();

    @GET
    /* renamed from: g */
    Observable<XJResponse<XJCategoryModel>> m7126g(@Url String str);

    @GET("/special/listing-0-0-{page}")
    /* renamed from: h */
    Observable<XJResponse<XJFenLeiListModel>> m7125h(@Path("page") String str);
}
