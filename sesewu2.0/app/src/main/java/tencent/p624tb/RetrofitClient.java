package tencent.p624tb;

import com.franmontiel.persistentcookiejar.ClearableCookieJar;
import com.franmontiel.persistentcookiejar.PersistentCookieJar;
import com.franmontiel.persistentcookiejar.cache.SetCookieCache;
import com.franmontiel.persistentcookiejar.persistence.SharedPrefsCookiePersistor;
import java.util.concurrent.TimeUnit;
import tencent.p064bd.DefaultUserAgentInterceptor;
import tencent.p332jt.C2782g;
import tencent.p332jt.OkHttpClient;
import tencent.p461o3.AbstractApplicationC3661k;
import tencent.p562rb.OkHttpUtils;
import tencent.p673ut.HttpLoggingInterceptor;

/* renamed from: tencent.tb.a */
/* loaded from: classes.dex */
public class RetrofitClient {

    /* renamed from: b */
    public static OkHttpClient f20599b;

    /* renamed from: c */
    public static HttpLoggingInterceptor f20600c = new HttpLoggingInterceptor(new C5442a());

    /* renamed from: a */
    public static ClearableCookieJar f20598a = new PersistentCookieJar(new SetCookieCache(), new SharedPrefsCookiePersistor(AbstractApplicationC3661k.f15444c));

    /* compiled from: RetrofitClient.java */
    /* renamed from: tencent.tb.a$a */
    /* loaded from: classes.dex */
    public class C5442a implements HttpLoggingInterceptor.AbstractC5688b {
        @Override // tencent.p673ut.HttpLoggingInterceptor.AbstractC5688b
        /* renamed from: a */
        public void mo2985a(String str) {
        }
    }

    static {
        OkHttpClient.C2775b bVar = new OkHttpClient.C2775b(new OkHttpClient());
        TimeUnit timeUnit = TimeUnit.SECONDS;
        bVar.m7672d(25L, timeUnit);
        bVar.m7673c(25L, timeUnit);
        bVar.m7670f(25L, timeUnit);
        bVar.f12077w = true;
        bVar.f12064j = new C2782g(AbstractApplicationC3661k.f15444c.getCacheDir(), 52428800L);
        bVar.f12065k = null;
        bVar.m7671e(OkHttpUtils.m3800B());
        f20600c.m2986d(HttpLoggingInterceptor.EnumC5687a.HEADERS);
        bVar.m7675a(new DefaultUserAgentInterceptor());
        bVar.m7675a(f20600c);
        new OkHttpClient(bVar);
        f20599b = new OkHttpClient(bVar);
    }
}
