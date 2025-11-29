package tencent.p785yh;

import com.qq.ssw.v2.nidongde.madou.api.model.response.MDLoginResponse;
import com.qq.ssw.v2.nidongde.madou.api.model.response.MDNavInfoResponse;
import com.qq.ssw.v2.nidongde.madou.api.model.response.MDResponse;
import com.qq.ssw.v2.nidongde.madou.api.model.response.MDVideo;
import com.qq.ssw.v2.nidongde.madou.api.model.response.MDVideoListResponse;
import com.qq.ssw.v2.nidongde.madou.api.model.response.MDVideoWithCategoryResponse;
import java.util.List;
import tencent.p081bu.Retrofit;
import tencent.p113cu.RxJava2CallAdapterFactory;
import tencent.p145du.GsonConverterFactory;
import tencent.p165ei.MDRequestInterceptor;
import tencent.p177eu.Body;
import tencent.p177eu.POST;
import tencent.p177eu.Url;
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

/* renamed from: tencent.yh.e */
/* loaded from: classes.dex */
public interface MDApi {

    /* renamed from: a */
    public static final C7014a f26534a = C7014a.f26535a;

    /* compiled from: MDApi.kt */
    /* renamed from: tencent.yh.e$a */
    /* loaded from: classes.dex */
    public static final class C7014a {

        /* renamed from: b */
        public static MDApi f26536b;

        /* renamed from: a */
        public static final /* synthetic */ C7014a f26535a = new C7014a();

        /* renamed from: c */
        public static final AbstractC3560e<Retrofit.C1167b> f26537c = RxJavaPlugins.m7682i(C7015a.f26538a);

        /* compiled from: MDApi.kt */
        /* renamed from: tencent.yh.e$a$a */
        /* loaded from: classes.dex */
        public static final class C7015a extends Lambda implements Functions<Retrofit.C1167b> {

            /* renamed from: a */
            public static final C7015a f26538a = new C7015a();

            public C7015a() {
                super(0);
            }

            @Override // tencent.p672us.Functions
            /* renamed from: b */
            public Retrofit.C1167b mo62b() {
                Retrofit.C1167b bVar = new Retrofit.C1167b();
                OkHttpClient a0Var = RetrofitClient.f20599b;
                OkHttpClient.C2775b f0 = outline.m3628f0(a0Var, a0Var);
                f0.m7675a(new MDRequestInterceptor());
                bVar.m9603c(new OkHttpClient(f0));
                bVar.f6255d.add(new GsonConverterFactory(new C4098j()));
                bVar.f6256e.add(RxJava2CallAdapterFactory.m9304b());
                return bVar;
            }
        }
    }

    @POST
    /* renamed from: a */
    Single<MDResponse<MDLoginResponse>> m535a(@Url String str, @Body AbstractC2790h0 h0Var);

    @POST
    /* renamed from: b */
    Single<MDResponse<List<MDVideo>>> m534b(@Url String str, @Body AbstractC2790h0 h0Var);

    @POST
    /* renamed from: c */
    Single<MDResponse<MDVideoWithCategoryResponse>> m533c(@Url String str, @Body AbstractC2790h0 h0Var);

    @POST
    /* renamed from: d */
    Single<MDResponse<List<MDVideo>>> m532d(@Url String str, @Body AbstractC2790h0 h0Var);

    @POST
    /* renamed from: e */
    Single<MDResponse<MDNavInfoResponse>> m531e(@Url String str, @Body AbstractC2790h0 h0Var);

    @POST
    /* renamed from: f */
    Single<MDResponse<MDVideoListResponse>> m530f(@Url String str, @Body AbstractC2790h0 h0Var);
}
