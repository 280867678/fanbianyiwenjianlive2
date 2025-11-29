package tencent.p071bk;

import com.qq.ssw.v2.nidongde.qiukui.api.model.QiuKuiCategory;
import com.qq.ssw.v2.nidongde.qiukui.api.model.QiuKuiHomeCategoryModel;
import com.qq.ssw.v2.nidongde.qiukui.api.model.QiuKuiHotWordResponse;
import com.qq.ssw.v2.nidongde.qiukui.api.model.QiuKuiResponse;
import com.qq.ssw.v2.nidongde.qiukui.api.model.QiuKuiTuiJianResponse;
import com.qq.ssw.v2.nidongde.qiukui.api.model.QiuKuiVideo;
import java.util.List;
import tencent.p081bu.Retrofit;
import tencent.p113cu.RxJava2CallAdapterFactory;
import tencent.p145du.GsonConverterFactory;
import tencent.p177eu.GET;
import tencent.p177eu.Path;
import tencent.p177eu.Query;
import tencent.p177eu.Url;
import tencent.p331js.RxJavaPlugins;
import tencent.p455ns.AbstractC3560e;
import tencent.p578rr.Observable;
import tencent.p583s1.outline;
import tencent.p624tb.RetrofitClient;
import tencent.p672us.Functions;
import tencent.p703vs.C5964j;
import tencent.p703vs.Lambda;

/* renamed from: tencent.bk.i */
/* loaded from: classes.dex */
public interface QiuKuiApi {

    /* renamed from: a */
    public static final C1104a f6088a = C1104a.f6089a;

    /* compiled from: QiuKuiApi.kt */
    /* renamed from: tencent.bk.i$a */
    /* loaded from: classes.dex */
    public static final class C1104a {

        /* renamed from: b */
        public static QiuKuiApi f6090b;

        /* renamed from: a */
        public static final /* synthetic */ C1104a f6089a = new C1104a();

        /* renamed from: c */
        public static final AbstractC3560e<Retrofit.C1167b> f6091c = RxJavaPlugins.m7682i(C1105a.f6092a);

        /* compiled from: QiuKuiApi.kt */
        /* renamed from: tencent.bk.i$a$a */
        /* loaded from: classes.dex */
        public static final class C1105a extends Lambda implements Functions<Retrofit.C1167b> {

            /* renamed from: a */
            public static final C1105a f6092a = new C1105a();

            public C1105a() {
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
        public final void m9657a(String str) {
            C5964j.m2153e(str, "baseUrl");
            Retrofit.C1167b value = f6091c.getValue();
            C5964j.m2154d(value, "<get-retrofitBuilder>(...)");
            Retrofit.C1167b bVar = value;
            bVar.m9605a(str);
            f6090b = (QiuKuiApi) bVar.m9604b().m9610b(QiuKuiApi.class);
        }
    }

    @GET("/api/videoindex")
    /* renamed from: a */
    Observable<QiuKuiResponse<List<QiuKuiHomeCategoryModel>>> m9664a();

    @GET
    /* renamed from: b */
    Observable<QiuKuiResponse<QiuKuiVideo>> m9663b(@Url String str);

    @GET("/api/videoSearchHot")
    /* renamed from: c */
    Observable<QiuKuiResponse<List<QiuKuiHotWordResponse>>> m9662c();

    @GET("/api/videosort")
    /* renamed from: d */
    Observable<QiuKuiResponse<List<QiuKuiCategory>>> m9661d();

    @GET("/api/videosort/0")
    /* renamed from: e */
    Observable<QiuKuiResponse<QiuKuiTuiJianResponse>> m9660e(@Query("page") int i, @Query("serach") String str);

    @GET("/api/videoexplore")
    /* renamed from: f */
    Observable<QiuKuiResponse<QiuKuiTuiJianResponse>> m9659f(@Query("page") int i);

    @GET("/api/videosort/{categoryId}")
    /* renamed from: g */
    Observable<QiuKuiResponse<QiuKuiTuiJianResponse>> m9658g(@Path("categoryId") String str, @Query("orderby") String str2, @Query("page") int i);
}
