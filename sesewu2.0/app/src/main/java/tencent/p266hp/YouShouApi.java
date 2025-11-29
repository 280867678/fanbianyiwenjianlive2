package tencent.p266hp;

import com.qq.ssw.v2.nidongde.youshou.api.model.response.YouShouReMenData;
import com.qq.ssw.v2.nidongde.youshou.api.model.response.YouShouResponse;
import com.qq.ssw.v2.nidongde.youshou.api.model.response.YouShouTuiJian;
import com.qq.ssw.v2.nidongde.youshou.api.model.response.YouShouTuiJianVideoBlock;
import com.qq.ssw.v2.nidongde.youshou.api.model.response.YouShouVideo;
import com.qq.ssw.v2.nidongde.youshou.api.model.response.YouShouVideoDetail;
import java.util.List;
import tencent.p081bu.Retrofit;
import tencent.p113cu.RxJava2CallAdapterFactory;
import tencent.p145du.GsonConverterFactory;
import tencent.p177eu.GET;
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

/* renamed from: tencent.hp.e */
/* loaded from: classes.dex */
public interface YouShouApi {

    /* renamed from: a */
    public static final C2342a f10406a = C2342a.f10407a;

    /* compiled from: YouShouApi.kt */
    /* renamed from: tencent.hp.e$a */
    /* loaded from: classes.dex */
    public static final class C2342a {

        /* renamed from: b */
        public static YouShouApi f10408b;

        /* renamed from: a */
        public static final /* synthetic */ C2342a f10407a = new C2342a();

        /* renamed from: c */
        public static final AbstractC3560e<Retrofit.C1167b> f10409c = RxJavaPlugins.m7682i(C2343a.f10410a);

        /* compiled from: YouShouApi.kt */
        /* renamed from: tencent.hp.e$a$a */
        /* loaded from: classes.dex */
        public static final class C2343a extends Lambda implements Functions<Retrofit.C1167b> {

            /* renamed from: a */
            public static final C2343a f10410a = new C2343a();

            public C2343a() {
                super(0);
            }

            @Override // tencent.p672us.Functions
            /* renamed from: b */
            public Retrofit.C1167b mo62b() {
                Retrofit.C1167b bVar = new Retrofit.C1167b();
                OkHttpClient a0Var = RetrofitClient.f20599b;
                OkHttpClient.C2775b f0 = outline.m3628f0(a0Var, a0Var);
                f0.m7675a(new YouShouInterceptor());
                bVar.m9603c(new OkHttpClient(f0));
                bVar.f6255d.add(new GsonConverterFactory(new C4098j()));
                bVar.f6256e.add(RxJava2CallAdapterFactory.m9304b());
                return bVar;
            }
        }
    }

    @GET("/video-data/like-list")
    /* renamed from: a */
    Single<YouShouResponse<List<YouShouVideo>>> m8239a(@Query("token") String str, @Query("name") String str2);

    @GET("/video-data/detail")
    /* renamed from: b */
    Single<YouShouResponse<YouShouVideoDetail>> m8238b(@Query("token") String str, @Query("videoId") String str2);

    @GET("/video-data/special-list")
    /* renamed from: c */
    Single<YouShouResponse<YouShouReMenData>> m8237c(@Query("token") String str, @Query("page") int i, @Query("row") int i2);

    @GET("/video-data/video-home")
    /* renamed from: d */
    Single<YouShouResponse<YouShouTuiJian>> m8236d(@Query("token") String str);

    @GET("/video-data/search-video")
    /* renamed from: e */
    Single<YouShouResponse<YouShouTuiJianVideoBlock>> m8235e(@Query("token") String str, @Query("page") int i, @Query("row") int i2, @Query("search") String str2);

    @GET("/video-data/rank-video")
    /* renamed from: f */
    Single<YouShouResponse<YouShouTuiJianVideoBlock>> m8234f(@Query("token") String str, @Query("page") int i, @Query("row") int i2, @Query("type") int i3, @Query("tid") int i4);
}
