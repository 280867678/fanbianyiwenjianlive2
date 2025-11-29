package tencent.p472oe;

import com.qq.ssw.v2.nidongde.daxiaojie.api.model.response.DXJNavInfo;
import com.qq.ssw.v2.nidongde.daxiaojie.api.model.response.DXJResponse;
import com.qq.ssw.v2.nidongde.daxiaojie.api.model.response.DXJSearchResponse;
import com.qq.ssw.v2.nidongde.daxiaojie.api.model.response.DXJVideo;
import com.qq.ssw.v2.nidongde.daxiaojie.api.model.response.DXJVideoDetailResponse;
import java.util.List;
import tencent.p081bu.Retrofit;
import tencent.p113cu.RxJava2CallAdapterFactory;
import tencent.p145du.GsonConverterFactory;
import tencent.p177eu.Field;
import tencent.p177eu.FormUrlEncoded;
import tencent.p177eu.GET;
import tencent.p177eu.POST;
import tencent.p177eu.Url;
import tencent.p331js.RxJavaPlugins;
import tencent.p332jt.OkHttpClient;
import tencent.p455ns.AbstractC3560e;
import tencent.p468oa.C4098j;
import tencent.p578rr.Single;
import tencent.p583s1.outline;
import tencent.p624tb.RetrofitClient;
import tencent.p672us.Functions;
import tencent.p703vs.Lambda;

/* renamed from: tencent.oe.i */
/* loaded from: classes.dex */
public interface DXJApi {

    /* renamed from: a */
    public static final C4119a f16400a = C4119a.f16401a;

    /* compiled from: DXJApi.kt */
    /* renamed from: tencent.oe.i$a */
    /* loaded from: classes.dex */
    public static final class C4119a {

        /* renamed from: b */
        public static DXJApi f16402b;

        /* renamed from: a */
        public static final /* synthetic */ C4119a f16401a = new C4119a();

        /* renamed from: c */
        public static final AbstractC3560e<Retrofit.C1167b> f16403c = RxJavaPlugins.m7682i(C4120a.f16404a);

        /* compiled from: DXJApi.kt */
        /* renamed from: tencent.oe.i$a$a */
        /* loaded from: classes.dex */
        public static final class C4120a extends Lambda implements Functions<Retrofit.C1167b> {

            /* renamed from: a */
            public static final C4120a f16404a = new C4120a();

            public C4120a() {
                super(0);
            }

            @Override // tencent.p672us.Functions
            /* renamed from: b */
            public Retrofit.C1167b mo62b() {
                Retrofit.C1167b bVar = new Retrofit.C1167b();
                OkHttpClient a0Var = RetrofitClient.f20599b;
                bVar.m9603c(new OkHttpClient(outline.m3628f0(a0Var, a0Var)));
                bVar.f6255d.add(new GsonConverterFactory(new C4098j()));
                bVar.f6256e.add(RxJava2CallAdapterFactory.m9304b());
                return bVar;
            }
        }
    }

    @GET
    /* renamed from: b */
    Single<DXJVideoDetailResponse> m5345b(@Url String str);

    @GET
    /* renamed from: c */
    Single<DXJResponse<List<DXJVideo>>> m5344c(@Url String str);

    @GET
    /* renamed from: d */
    Single<DXJResponse<List<DXJNavInfo>>> m5343d(@Url String str);

    @POST
    @FormUrlEncoded
    /* renamed from: e */
    Single<DXJSearchResponse> m5342e(@Field("p") String str, @Field("pageindex") String str2, @Field("action") String str3, @Url String str4, @Field("pagesize") String str5, @Field("time") String str6);
}
