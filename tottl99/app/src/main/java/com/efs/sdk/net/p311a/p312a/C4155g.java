package com.efs.sdk.net.p311a.p312a;

import android.text.TextUtils;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.net.p311a.C4143a;
import com.efs.sdk.net.p311a.C4158b;
import com.efs.sdk.net.p311a.p312a.AbstractC4150f;
import java.io.InputStream;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.efs.sdk.net.a.a.g */
/* loaded from: classes.dex */
public final class C4155g implements AbstractC4150f {

    /* renamed from: a */
    private static AtomicInteger f15410a = new AtomicInteger(0);

    /* renamed from: c */
    private static C4155g f15411c;

    /* renamed from: b */
    private C4145b f15412b = new C4145b();

    private C4155g() {
    }

    /* renamed from: c */
    public static C4155g m17989c() {
        if (f15411c == null) {
            f15411c = new C4155g();
        }
        return f15411c;
    }

    @Override // com.efs.sdk.net.p311a.p312a.AbstractC4150f
    /* renamed from: a */
    public final InputStream mo14660a(String str, String str2, String str3, InputStream inputStream) {
        Log.m17856d("NetTrace-Interceptor", "interpret response stream");
        return C4145b.m17973a(str, str2, str3, inputStream);
    }

    @Override // com.efs.sdk.net.p311a.p312a.AbstractC4150f
    /* renamed from: a */
    public final void mo14661a() {
        Log.m17856d("NetTrace-Interceptor", "data sent");
    }

    @Override // com.efs.sdk.net.p311a.p312a.AbstractC4150f
    /* renamed from: a */
    public final void mo14662a(AbstractC4150f.AbstractC4151a abstractC4151a) {
        Log.m17856d("NetTrace-Interceptor", "request will be sent");
        C4145b c4145b = this.f15412b;
        try {
            String mo14626a = abstractC4151a.mo14626a();
            c4145b.f15401a.put(abstractC4151a.mo14626a(), Long.valueOf(System.currentTimeMillis()));
            Log.m17864i("NetTrace-Interceptor", "save request");
            C4158b mo14651a = C4143a.m17965a().mo14651a(mo14626a);
            String mo14627b = abstractC4151a.mo14627b();
            if (!TextUtils.isEmpty(mo14627b)) {
                mo14651a.f15420d = mo14627b;
            }
            mo14651a.f15421e = abstractC4151a.mo14628c();
            mo14651a.f15422f = C4145b.m17971a(abstractC4151a);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.efs.sdk.net.p311a.p312a.AbstractC4150f
    /* renamed from: a */
    public final void mo14663a(AbstractC4150f.AbstractC4153c abstractC4153c) {
        Log.m17856d("NetTrace-Interceptor", "response headers received");
        C4145b c4145b = this.f15412b;
        Log.m17864i("NetTrace-Interceptor", "save response");
        String mo14630a = abstractC4153c.mo14630a();
        if (c4145b.f15401a != null) {
            C4143a.m17965a().mo14651a(mo14630a).f15423g = abstractC4153c.mo14631b();
        }
    }

    @Override // com.efs.sdk.net.p311a.p312a.AbstractC4150f
    /* renamed from: b */
    public final String mo14664b() {
        Log.m17856d("NetTrace-Interceptor", "next request id");
        return String.valueOf(f15410a.getAndIncrement());
    }
}
