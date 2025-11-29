package tencent.p063bc;

import com.qq.entity.HeiKeJiV3Data;
import com.qq.entity.Videosource;
import com.qq.ssw.v2.api.model.ADResponse;
import com.qq.ssw.v2.api.model.AccountV2Response;
import com.qq.ssw.v2.api.model.AppApiResponse;
import com.qq.ssw.v2.api.model.AppUpdateInfo;
import com.qq.ssw.v2.api.model.BindInviteCodeResponse;
import com.qq.ssw.v2.api.model.DomainResponse;
import com.qq.ssw.v2.api.model.FuckedApp;
import com.qq.ssw.v2.api.model.InviteConfig;
import com.qq.ssw.v2.api.model.InviteUser;
import com.qq.ssw.v2.api.model.MakeOrderResponse;
import com.qq.ssw.v2.api.model.MsgContent;
import com.qq.ssw.v2.api.model.NiDongDeAppListResponse;
import com.qq.ssw.v2.api.model.OrderStatus;
import com.qq.ssw.v2.api.model.PayConfig;
import com.qq.ssw.v2.api.model.ReportResponse;
import com.qq.ssw.v2.api.model.ResetPasswordResponse;
import java.util.List;
import java.util.Objects;
import tencent.p081bu.Retrofit;
import tencent.p113cu.RxJava2CallAdapterFactory;
import tencent.p145du.GsonConverterFactory;
import tencent.p177eu.Body;
import tencent.p177eu.Multipart;
import tencent.p177eu.POST;
import tencent.p177eu.Part;
import tencent.p177eu.Url;
import tencent.p331js.RxJavaPlugins;
import tencent.p332jt.AbstractC2790h0;
import tencent.p332jt.AbstractC2797k0;
import tencent.p332jt.MultipartBody;
import tencent.p362ks.Schedulers;
import tencent.p455ns.AbstractC3560e;
import tencent.p578rr.Single;
import tencent.p583s1.outline;
import tencent.p609sr.AndroidSchedulers;
import tencent.p672us.Functions;
import tencent.p703vs.C5964j;
import tencent.p703vs.Lambda;

/* renamed from: tencent.bc.d */
/* loaded from: classes.dex */
public interface AppApiService {

    /* renamed from: a */
    public static final C1054a f6004a = C1054a.f6005a;

    /* compiled from: AppApiService.kt */
    /* renamed from: tencent.bc.d$a */
    /* loaded from: classes.dex */
    public static final class C1054a {

        /* renamed from: b */
        public static AppApiService f6006b;

        /* renamed from: a */
        public static final /* synthetic */ C1054a f6005a = new C1054a();

        /* renamed from: c */
        public static final AbstractC3560e<Retrofit.C1167b> f6007c = RxJavaPlugins.m7682i(C1055a.f6008a);

        /* compiled from: AppApiService.kt */
        /* renamed from: tencent.bc.d$a$a */
        /* loaded from: classes.dex */
        public static final class C1055a extends Lambda implements Functions<Retrofit.C1167b> {

            /* renamed from: a */
            public static final C1055a f6008a = new C1055a();

            public C1055a() {
                super(0);
            }

            @Override // tencent.p672us.Functions
            /* renamed from: b */
            public Retrofit.C1167b mo62b() {
                Retrofit.C1167b bVar = new Retrofit.C1167b();
                OKHttpRepo gVar = OKHttpRepo.f6011a;
                bVar.f6255d.add(new GsonConverterFactory(outline.m3619k(bVar, OKHttpRepo.f6014d)));
                bVar.f6256e.add(RxJava2CallAdapterFactory.m9304b());
                return bVar;
            }
        }

        /* renamed from: a */
        public final <T> Single<T> m9673a(Single<T> kVar) {
            C5964j.m2153e(kVar, "<this>");
            C5964j.m2153e(kVar, "upstream");
            Single<T> e = kVar.m3707h(Schedulers.f12965b).m3710e(AndroidSchedulers.m3436a());
            C5964j.m2154d(e, "upstream.subscribeOn(Sch…dSchedulers.mainThread())");
            Objects.requireNonNull(e, "source is null");
            C5964j.m2154d(e, "this.compose(IO2MainTransformer())");
            return e;
        }
    }

    @POST("/cli/user/login")
    /* renamed from: a */
    Single<AppApiResponse<AccountV2Response>> m9695a(@Body AbstractC2790h0 h0Var);

    @POST("/cli/pay/make")
    /* renamed from: b */
    Single<AppApiResponse<MakeOrderResponse>> m9694b(@Body AbstractC2790h0 h0Var);

    @POST("/cli/app/adjust")
    /* renamed from: c */
    Single<AppApiResponse<NiDongDeAppListResponse>> m9693c(@Body AbstractC2790h0 h0Var);

    @POST("/cli/user/new")
    /* renamed from: d */
    Single<AppApiResponse<AccountV2Response>> m9692d(@Body AbstractC2790h0 h0Var);

    @POST("/cli/dummy/tick")
    /* renamed from: e */
    Single<AppApiResponse<String>> m9691e(@Body AbstractC2790h0 h0Var);

    @POST
    /* renamed from: f */
    Single<AbstractC2797k0> m9690f(@Url String str, @Body AbstractC2790h0 h0Var);

    @POST("/cli/pay/query")
    /* renamed from: g */
    Single<AppApiResponse<OrderStatus>> m9689g(@Body AbstractC2790h0 h0Var);

    @POST("/cli/invite/list")
    /* renamed from: h */
    Single<AppApiResponse<List<InviteUser>>> m9688h(@Body AbstractC2790h0 h0Var);

    @POST("/cli/sys/domains")
    /* renamed from: i */
    Single<AppApiResponse<DomainResponse>> m9687i(@Body AbstractC2790h0 h0Var);

    @POST("/cli/apk/list")
    /* renamed from: j */
    Single<AppApiResponse<HeiKeJiV3Data>> m9686j(@Body AbstractC2790h0 h0Var);

    @POST("/cli/msg/make")
    /* renamed from: k */
    Single<AppApiResponse<List<MsgContent>>> m9685k(@Body AbstractC2790h0 h0Var);

    @POST
    @Multipart
    /* renamed from: l */
    Single<AppApiResponse<String>> m9684l(@Url String str, @Part MultipartBody.C2810b bVar, @Part("userId") int i);

    @POST("/cli/agent/lastver")
    /* renamed from: m */
    Single<AppApiResponse<AppUpdateInfo>> m9683m(@Body AbstractC2790h0 h0Var);

    @POST("/cli/app/fucked")
    /* renamed from: n */
    Single<AppApiResponse<FuckedApp>> m9682n(@Body AbstractC2790h0 h0Var);

    @POST("/cli/user/modpwd")
    /* renamed from: o */
    Single<AppApiResponse<ResetPasswordResponse>> m9681o(@Body AbstractC2790h0 h0Var);

    @POST("/cli/msg/list")
    /* renamed from: p */
    Single<AppApiResponse<List<MsgContent>>> m9680p(@Body AbstractC2790h0 h0Var);

    @POST("/cli/user/report")
    /* renamed from: q */
    Single<AppApiResponse<ReportResponse>> m9679q(@Body AbstractC2790h0 h0Var);

    @POST("/cli/sys/json")
    /* renamed from: r */
    Single<AppApiResponse<Videosource>> m9678r(@Body AbstractC2790h0 h0Var);

    @POST("/cli/advert/list")
    /* renamed from: s */
    Single<AppApiResponse<ADResponse>> m9677s(@Body AbstractC2790h0 h0Var);

    @POST("/cli/ivt/feed")
    /* renamed from: t */
    Single<AppApiResponse<BindInviteCodeResponse>> m9676t(@Body AbstractC2790h0 h0Var);

    @POST("/cli/pay/param")
    /* renamed from: u */
    Single<AppApiResponse<PayConfig>> m9675u(@Body AbstractC2790h0 h0Var);

    @POST("/cli/invite/param")
    /* renamed from: v */
    Single<AppApiResponse<InviteConfig>> m9674v(@Body AbstractC2790h0 h0Var);
}
