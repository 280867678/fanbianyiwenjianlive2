package tencent.p755xi;

import com.qq.ssw.v2.nidongde.miehuoguan.api.model.MieHuoGuanResponse;
import com.qq.ssw.v2.nidongde.miehuoguan.api.model.MieHuoGuanVideo;
import java.util.List;
import tencent.p081bu.Retrofit;
import tencent.p113cu.RxJava2CallAdapterFactory;
import tencent.p145du.GsonConverterFactory;
import tencent.p177eu.Field;
import tencent.p177eu.FormUrlEncoded;
import tencent.p177eu.POST;
import tencent.p331js.RxJavaPlugins;
import tencent.p332jt.OkHttpClient;
import tencent.p455ns.AbstractC3560e;
import tencent.p468oa.C4098j;
import tencent.p578rr.Single;
import tencent.p583s1.outline;
import tencent.p624tb.RetrofitClient;
import tencent.p672us.Functions;
import tencent.p703vs.Lambda;

/* renamed from: tencent.xi.a */
/* loaded from: classes.dex */
public interface MieHuoGuanApi {

    /* renamed from: a */
    public static final C6785a f25461a = C6785a.f25462a;

    /* compiled from: MieHuoGuanApi.kt */
    /* renamed from: tencent.xi.a$a */
    /* loaded from: classes.dex */
    public static final class C6785a {

        /* renamed from: b */
        public static MieHuoGuanApi f25463b;

        /* renamed from: a */
        public static final /* synthetic */ C6785a f25462a = new C6785a();

        /* renamed from: c */
        public static final AbstractC3560e<Retrofit.C1167b> f25464c = RxJavaPlugins.m7682i(C6786a.f25465a);

        /* compiled from: MieHuoGuanApi.kt */
        /* renamed from: tencent.xi.a$a$a */
        /* loaded from: classes.dex */
        public static final class C6786a extends Lambda implements Functions<Retrofit.C1167b> {

            /* renamed from: a */
            public static final C6786a f25465a = new C6786a();

            public C6786a() {
                super(0);
            }

            @Override // tencent.p672us.Functions
            /* renamed from: b */
            public Retrofit.C1167b mo62b() {
                Retrofit.C1167b bVar = new Retrofit.C1167b();
                OkHttpClient a0Var = RetrofitClient.f20599b;
                OkHttpClient.C2775b f0 = outline.m3628f0(a0Var, a0Var);
                f0.m7675a(new MieHuoGuanInterceptor());
                bVar.m9603c(new OkHttpClient(f0));
                bVar.f6255d.add(new GsonConverterFactory(new C4098j()));
                bVar.f6256e.add(RxJava2CallAdapterFactory.m9304b());
                return bVar;
            }
        }
    }

    @POST("/v1/video/list")
    @FormUrlEncoded
    /* renamed from: a */
    Single<MieHuoGuanResponse<List<MieHuoGuanVideo>>> m1233a(@Field("id") String str, @Field("page") int i);
}
