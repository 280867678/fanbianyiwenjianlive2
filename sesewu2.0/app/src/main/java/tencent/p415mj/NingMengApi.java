package tencent.p415mj;

import com.qq.ssw.v2.nidongde.ningmeng.api.model.request.NMAutoRegisterModel;
import com.qq.ssw.v2.nidongde.ningmeng.api.model.request.NMCommonRequestPageModel;
import com.qq.ssw.v2.nidongde.ningmeng.api.model.request.NMRelevantVideoRequest;
import com.qq.ssw.v2.nidongde.ningmeng.api.model.request.NMRequestChannelVideosModel;
import com.qq.ssw.v2.nidongde.ningmeng.api.model.request.NMRequestVideoByLabel;
import com.qq.ssw.v2.nidongde.ningmeng.api.model.request.NMSearchRequestPageModel;
import com.qq.ssw.v2.nidongde.ningmeng.api.model.request.NMVideoDetailRequest;
import com.qq.ssw.v2.nidongde.ningmeng.api.model.response.NMAutoRegisterResponse;
import com.qq.ssw.v2.nidongde.ningmeng.api.model.response.NMResponse;
import com.qq.ssw.v2.nidongde.ningmeng.api.model.response.NingMengChannel;
import com.qq.ssw.v2.nidongde.ningmeng.api.model.response.NingMengLabel;
import com.qq.ssw.v2.nidongde.ningmeng.api.model.response.NingMengStyle;
import com.qq.ssw.v2.nidongde.ningmeng.api.model.response.NingMengVideo;
import com.qq.ssw.v2.nidongde.ningmeng.api.model.response.NingMengVideoDetail;
import java.util.List;
import tencent.p081bu.Retrofit;
import tencent.p113cu.RxJava2CallAdapterFactory;
import tencent.p145du.GsonConverterFactory;
import tencent.p177eu.Body;
import tencent.p177eu.GET;
import tencent.p177eu.POST;
import tencent.p177eu.Url;
import tencent.p331js.RxJavaPlugins;
import tencent.p332jt.OkHttpClient;
import tencent.p455ns.AbstractC3560e;
import tencent.p578rr.Single;
import tencent.p583s1.outline;
import tencent.p601sj.NingMengHeaderInterceptor;
import tencent.p624tb.RetrofitClient;
import tencent.p672us.Functions;
import tencent.p703vs.Lambda;

/* renamed from: tencent.mj.i */
/* loaded from: classes.dex */
public interface NingMengApi {

    /* renamed from: a */
    public static final C3268a f13895a = C3268a.f13896a;

    /* compiled from: NingMengApi.kt */
    /* renamed from: tencent.mj.i$a */
    /* loaded from: classes.dex */
    public static final class C3268a {

        /* renamed from: b */
        public static NingMengApi f13897b;

        /* renamed from: a */
        public static final /* synthetic */ C3268a f13896a = new C3268a();

        /* renamed from: c */
        public static final AbstractC3560e<Retrofit.C1167b> f13898c = RxJavaPlugins.m7682i(C3269a.f13899a);

        /* compiled from: NingMengApi.kt */
        /* renamed from: tencent.mj.i$a$a */
        /* loaded from: classes.dex */
        public static final class C3269a extends Lambda implements Functions<Retrofit.C1167b> {

            /* renamed from: a */
            public static final C3269a f13899a = new C3269a();

            public C3269a() {
                super(0);
            }

            @Override // tencent.p672us.Functions
            /* renamed from: b */
            public Retrofit.C1167b mo62b() {
                Retrofit.C1167b bVar = new Retrofit.C1167b();
                OkHttpClient a0Var = RetrofitClient.f20599b;
                OkHttpClient.C2775b f0 = outline.m3628f0(a0Var, a0Var);
                f0.m7675a(new NingMengHeaderInterceptor());
                bVar.m9603c(new OkHttpClient(f0));
                bVar.f6255d.add(GsonConverterFactory.m9020c());
                bVar.f6256e.add(RxJava2CallAdapterFactory.m9304b());
                return bVar;
            }
        }
    }

    @POST("/videosite/video/get/search")
    /* renamed from: a */
    Single<NMResponse<List<NingMengVideo>>> m7018a(@Body NMSearchRequestPageModel nMSearchRequestPageModel);

    @GET("/videosite/video-label/get/all")
    /* renamed from: b */
    Single<NMResponse<List<NingMengStyle>>> m7017b();

    @POST("/videosite/video/get/play-info")
    /* renamed from: c */
    Single<NMResponse<NingMengVideoDetail>> m7016c(@Body NMVideoDetailRequest nMVideoDetailRequest);

    @GET("/videosite/video-channel/get/all")
    /* renamed from: d */
    Single<NMResponse<List<NingMengChannel>>> m7015d();

    @POST("/videosite/video/get/find-by-label")
    /* renamed from: e */
    Single<NMResponse<List<NingMengVideo>>> m7014e(@Body NMRequestVideoByLabel nMRequestVideoByLabel);

    @POST("/videosite/video/get/relevant")
    /* renamed from: f */
    Single<NMResponse<List<NingMengVideo>>> m7013f(@Body NMRelevantVideoRequest nMRelevantVideoRequest);

    @POST("/videosite/user/visitor/auto-register")
    /* renamed from: g */
    Single<NMResponse<NMAutoRegisterResponse>> m7012g(@Body NMAutoRegisterModel nMAutoRegisterModel);

    @POST
    /* renamed from: h */
    Single<NMResponse<List<NingMengVideo>>> m7011h(@Url String str, @Body NMCommonRequestPageModel nMCommonRequestPageModel);

    @POST("/videosite/video/get/channel-video")
    /* renamed from: i */
    Single<NMResponse<List<NingMengVideo>>> m7010i(@Body NMRequestChannelVideosModel nMRequestChannelVideosModel);

    @POST("/videosite/video-label/get/hot")
    /* renamed from: j */
    Single<NMResponse<List<NingMengLabel>>> m7009j(@Body NMCommonRequestPageModel nMCommonRequestPageModel);
}
