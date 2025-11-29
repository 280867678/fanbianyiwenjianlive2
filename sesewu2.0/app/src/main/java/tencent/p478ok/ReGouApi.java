package tencent.p478ok;

import com.qq.ssw.v2.nidongde.regou.api.model.request.ReGouActiveUserRequest;
import com.qq.ssw.v2.nidongde.regou.api.model.request.ReGouDSPPlayUrlRequest;
import com.qq.ssw.v2.nidongde.regou.api.model.response.ReGouBaseResponse;
import com.qq.ssw.v2.nidongde.regou.api.model.response.ReGouDSPVideo;
import com.qq.ssw.v2.nidongde.regou.api.model.response.ReGouGuoNeiTuiJianResponse;
import com.qq.ssw.v2.nidongde.regou.api.model.response.ReGouLoginResponse;
import com.qq.ssw.v2.nidongde.regou.api.model.response.ReGouVideoPlayUrlResponse;
import java.util.List;
import tencent.p081bu.Retrofit;
import tencent.p113cu.RxJava2CallAdapterFactory;
import tencent.p145du.GsonConverterFactory;
import tencent.p177eu.Body;
import tencent.p177eu.GET;
import tencent.p177eu.POST;
import tencent.p177eu.Query;
import tencent.p331js.RxJavaPlugins;
import tencent.p332jt.OkHttpClient;
import tencent.p455ns.AbstractC3560e;
import tencent.p468oa.C4098j;
import tencent.p578rr.Single;
import tencent.p583s1.outline;
import tencent.p624tb.RetrofitClient;
import tencent.p672us.Functions;
import tencent.p703vs.Lambda;

/* renamed from: tencent.ok.n */
/* loaded from: classes.dex */
public interface ReGouApi {

    /* renamed from: a */
    public static final C4179a f16492a = C4179a.f16493a;

    /* compiled from: ReGouApi.kt */
    /* renamed from: tencent.ok.n$a */
    /* loaded from: classes.dex */
    public static final class C4179a {

        /* renamed from: b */
        public static ReGouApi f16494b;

        /* renamed from: a */
        public static final /* synthetic */ C4179a f16493a = new C4179a();

        /* renamed from: c */
        public static final AbstractC3560e<Retrofit.C1167b> f16495c = RxJavaPlugins.m7682i(C4180a.f16496a);

        /* compiled from: ReGouApi.kt */
        /* renamed from: tencent.ok.n$a$a */
        /* loaded from: classes.dex */
        public static final class C4180a extends Lambda implements Functions<Retrofit.C1167b> {

            /* renamed from: a */
            public static final C4180a f16496a = new C4180a();

            public C4180a() {
                super(0);
            }

            @Override // tencent.p672us.Functions
            /* renamed from: b */
            public Retrofit.C1167b mo62b() {
                Retrofit.C1167b bVar = new Retrofit.C1167b();
                OkHttpClient a0Var = RetrofitClient.f20599b;
                OkHttpClient.C2775b f0 = outline.m3628f0(a0Var, a0Var);
                f0.m7675a(new ReGouRequestInterceptor());
                bVar.m9603c(new OkHttpClient(f0));
                bVar.f6255d.add(new GsonConverterFactory(new C4098j()));
                bVar.f6256e.add(RxJava2CallAdapterFactory.m9304b());
                return bVar;
            }
        }
    }

    @GET("kankan-search-service/es/listPage")
    /* renamed from: a */
    Single<ReGouBaseResponse<List<ReGouDSPVideo>>> m5315a(@Query("classType") int i, @Query("keyword") String str, @Query("pageIndex") int i2, @Query("pageSize") int i3);

    @GET("kankan-vlog-service/vlog/menu/page/list")
    /* renamed from: b */
    Single<ReGouBaseResponse<ReGouGuoNeiTuiJianResponse>> m5314b(@Query("menuId") int i);

    @POST("kankan-vlog-service/vlog/play/progress")
    /* renamed from: c */
    Single<ReGouBaseResponse<ReGouVideoPlayUrlResponse>> m5313c(@Body ReGouDSPPlayUrlRequest reGouDSPPlayUrlRequest);

    @GET("kankan-vlog-service/vlog/menu/sub")
    /* renamed from: d */
    Single<ReGouBaseResponse<List<ReGouDSPVideo>>> m5312d(@Query("secondMenuId") String str, @Query("page") int i, @Query("size") int i2);

    @POST("kankan-authority-center/authority/active/v2")
    /* renamed from: e */
    Single<ReGouBaseResponse<ReGouLoginResponse>> m5311e(@Body ReGouActiveUserRequest reGouActiveUserRequest);

    @GET("kankan-vlog-service/vlog/menu/getVlogRank")
    /* renamed from: f */
    Single<ReGouBaseResponse<List<ReGouDSPVideo>>> m5310f(@Query("category") int i, @Query("page") int i2, @Query("size") int i3);

    @GET("kankan-vlog-service/vlog/home/user/vlog/list")
    /* renamed from: g */
    Single<ReGouBaseResponse<List<ReGouDSPVideo>>> m5309g(@Query("userAccountId") int i, @Query("vlogType") int i2, @Query("audit") int i3, @Query("page") int i4, @Query("size") int i5);

    @GET("kankan-vlog-service/vlog/home/recommend")
    /* renamed from: h */
    Single<ReGouBaseResponse<List<ReGouDSPVideo>>> m5308h(@Query("page") int i, @Query("size") int i2);

    @GET("kankan-vlog-service/tags/vlog/list")
    /* renamed from: i */
    Single<ReGouBaseResponse<List<ReGouDSPVideo>>> m5307i(@Query("tagsId") int i, @Query("vlogType") int i2, @Query("page") int i3, @Query("size") int i4);
}
