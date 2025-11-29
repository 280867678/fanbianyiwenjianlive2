package tencent.p791yn;

import com.qq.ssw.v2.nidongde.xiaohuangshu.api.model.response.XiaoHuangShuCategoryResponse;
import com.qq.ssw.v2.nidongde.xiaohuangshu.api.model.response.XiaoHuangShuDSPCommonResponse;
import com.qq.ssw.v2.nidongde.xiaohuangshu.api.model.response.XiaoHuangShuFetchVideosByTagResponse;
import com.qq.ssw.v2.nidongde.xiaohuangshu.api.model.response.XiaoHuangShuFetchVideosByUserResponse;
import com.qq.ssw.v2.nidongde.xiaohuangshu.api.model.response.XiaoHuangShuHotWordsResponse;
import com.qq.ssw.v2.nidongde.xiaohuangshu.api.model.response.XiaoHuangShuLoginResponse;
import com.qq.ssw.v2.nidongde.xiaohuangshu.api.model.response.XiaoHuangShuResponse;
import com.qq.ssw.v2.nidongde.xiaohuangshu.api.model.response.XiaoHuangShuVideo;
import tencent.p081bu.Retrofit;
import tencent.p113cu.RxJava2CallAdapterFactory;
import tencent.p145du.GsonConverterFactory;
import tencent.p177eu.Body;
import tencent.p177eu.POST;
import tencent.p331js.RxJavaPlugins;
import tencent.p332jt.AbstractC2790h0;
import tencent.p332jt.OkHttpClient;
import tencent.p455ns.AbstractC3560e;
import tencent.p468oa.C4098j;
import tencent.p578rr.Single;
import tencent.p583s1.outline;
import tencent.p624tb.RetrofitClient;
import tencent.p672us.Functions;
import tencent.p703vs.Lambda;

/* renamed from: tencent.yn.a */
/* loaded from: classes.dex */
public interface XiaoHuangShuApi {

    /* renamed from: a */
    public static final C7068a f26622a = C7068a.f26623a;

    /* compiled from: XiaoHuangShuApi.kt */
    /* renamed from: tencent.yn.a$a */
    /* loaded from: classes.dex */
    public static final class C7068a {

        /* renamed from: b */
        public static XiaoHuangShuApi f26624b;

        /* renamed from: a */
        public static final /* synthetic */ C7068a f26623a = new C7068a();

        /* renamed from: c */
        public static final AbstractC3560e<Retrofit.C1167b> f26625c = RxJavaPlugins.m7682i(C7069a.f26626a);

        /* compiled from: XiaoHuangShuApi.kt */
        /* renamed from: tencent.yn.a$a$a */
        /* loaded from: classes.dex */
        public static final class C7069a extends Lambda implements Functions<Retrofit.C1167b> {

            /* renamed from: a */
            public static final C7069a f26626a = new C7069a();

            public C7069a() {
                super(0);
            }

            @Override // tencent.p672us.Functions
            /* renamed from: b */
            public Retrofit.C1167b mo62b() {
                Retrofit.C1167b bVar = new Retrofit.C1167b();
                OkHttpClient a0Var = RetrofitClient.f20599b;
                OkHttpClient.C2775b f0 = outline.m3628f0(a0Var, a0Var);
                f0.m7675a(new XiaoHuangShuInterceptor());
                bVar.m9603c(new OkHttpClient(f0));
                bVar.f6255d.add(new GsonConverterFactory(new C4098j()));
                bVar.f6256e.add(RxJava2CallAdapterFactory.m9304b());
                return bVar;
            }
        }
    }

    @POST("/v2/user/login-with-guest")
    /* renamed from: a */
    Single<XiaoHuangShuResponse<XiaoHuangShuLoginResponse>> m508a(@Body AbstractC2790h0 h0Var);

    @POST("/v2/search/note-list")
    /* renamed from: b */
    Single<XiaoHuangShuResponse<XiaoHuangShuDSPCommonResponse>> m507b(@Body AbstractC2790h0 h0Var);

    @POST("/v2/member/note-list")
    /* renamed from: c */
    Single<XiaoHuangShuResponse<XiaoHuangShuFetchVideosByUserResponse>> m506c(@Body AbstractC2790h0 h0Var);

    @POST("/v2/home/discover-note")
    /* renamed from: d */
    Single<XiaoHuangShuResponse<XiaoHuangShuDSPCommonResponse>> m505d(@Body AbstractC2790h0 h0Var);

    @POST("/v2/home/discover-category")
    /* renamed from: e */
    Single<XiaoHuangShuResponse<XiaoHuangShuCategoryResponse>> m504e(@Body AbstractC2790h0 h0Var);

    @POST("/v2/vod/slider-view")
    /* renamed from: f */
    Single<XiaoHuangShuResponse<XiaoHuangShuDSPCommonResponse>> m503f(@Body AbstractC2790h0 h0Var);

    @POST("/v2/search/init")
    /* renamed from: g */
    Single<XiaoHuangShuResponse<XiaoHuangShuHotWordsResponse>> m502g(@Body AbstractC2790h0 h0Var);

    @POST("/v2/note/view")
    /* renamed from: h */
    Single<XiaoHuangShuResponse<XiaoHuangShuVideo>> m501h(@Body AbstractC2790h0 h0Var);

    @POST("/v2/note/view-topic")
    /* renamed from: i */
    Single<XiaoHuangShuResponse<XiaoHuangShuFetchVideosByTagResponse>> m500i(@Body AbstractC2790h0 h0Var);
}
