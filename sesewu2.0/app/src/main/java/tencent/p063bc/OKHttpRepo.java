package tencent.p063bc;

import java.util.Objects;
import java.util.concurrent.TimeUnit;
import tencent.p332jt.C2782g;
import tencent.p332jt.OkHttpClient;
import tencent.p461o3.AbstractApplicationC3661k;
import tencent.p562rb.OkHttpUtils;
import tencent.p673ut.HttpLoggingInterceptor;
import tencent.p703vs.C5964j;

/* renamed from: tencent.bc.g */
/* loaded from: classes.dex */
public final class OKHttpRepo {

    /* renamed from: a */
    public static final OKHttpRepo f6011a = new OKHttpRepo();

    /* renamed from: b */
    public static final HttpLoggingInterceptor f6012b;

    /* renamed from: c */
    public static final OkHttpClient.C2775b f6013c;

    /* renamed from: d */
    public static final OkHttpClient f6014d;

    static {
        HttpLoggingInterceptor aVar = new HttpLoggingInterceptor(C1053a.f6001a);
        f6012b = aVar;
        aVar.m2986d(HttpLoggingInterceptor.EnumC5687a.BODY);
        OkHttpClient.C2775b bVar = new OkHttpClient.C2775b();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        bVar.m7672d(25L, timeUnit);
        bVar.m7673c(25L, timeUnit);
        bVar.m7670f(25L, timeUnit);
        bVar.f12077w = true;
        bVar.f12064j = new C2782g(AbstractApplicationC3661k.f15444c.getCacheDir(), 10485760L);
        bVar.f12065k = null;
        bVar.m7671e(OkHttpUtils.m3800B());
        bVar.m7675a(aVar);
        bVar.m7675a(new AppApiInterceptor());
        f6013c = bVar;
        Objects.requireNonNull(bVar);
        OkHttpClient a0Var = new OkHttpClient(bVar);
        C5964j.m2154d(a0Var, "apiClientBuilder.build()");
        f6014d = a0Var;
    }
}
