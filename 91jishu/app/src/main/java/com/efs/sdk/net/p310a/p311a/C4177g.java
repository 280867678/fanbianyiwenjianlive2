package com.efs.sdk.net.p310a.p311a;

import android.text.TextUtils;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.net.p310a.C4165a;
import com.efs.sdk.net.p310a.C4180b;
import com.efs.sdk.net.p310a.p311a.AbstractC4172f;
import java.io.InputStream;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.efs.sdk.net.a.a.g */
/* loaded from: classes.dex */
public final class C4177g implements AbstractC4172f {

    /* renamed from: a */
    private static AtomicInteger f15422a = new AtomicInteger(0);

    /* renamed from: c */
    private static C4177g f15423c;

    /* renamed from: b */
    private C4167b f15424b = new C4167b();

    private C4177g() {
    }

    /* renamed from: c */
    public static C4177g m12452c() {
        if (f15423c == null) {
            f15423c = new C4177g();
        }
        return f15423c;
    }

    @Override // com.efs.sdk.net.p310a.p311a.AbstractC4172f
    /* renamed from: a */
    public final InputStream mo12454a(String str, String str2, String str3, InputStream inputStream) {
        Log.m12579d("NetTrace-Interceptor", "interpret response stream");
        return C4167b.m12468a(str, str2, str3, inputStream);
    }

    @Override // com.efs.sdk.net.p310a.p311a.AbstractC4172f
    /* renamed from: a */
    public final void mo12457a() {
        Log.m12579d("NetTrace-Interceptor", "data sent");
    }

    @Override // com.efs.sdk.net.p310a.p311a.AbstractC4172f
    /* renamed from: a */
    public final void mo12456a(AbstractC4172f.AbstractC4173a abstractC4173a) {
        Log.m12579d("NetTrace-Interceptor", "request will be sent");
        C4167b c4167b = this.f15424b;
        try {
            String mo12460a = abstractC4173a.mo12460a();
            c4167b.f15413a.put(abstractC4173a.mo12460a(), Long.valueOf(System.currentTimeMillis()));
            Log.m12571i("NetTrace-Interceptor", "save request");
            C4180b m12475a = C4165a.m12476a().m12475a(mo12460a);
            String mo12463b = abstractC4173a.mo12463b();
            if (!TextUtils.isEmpty(mo12463b)) {
                m12475a.f15432d = mo12463b;
            }
            m12475a.f15433e = abstractC4173a.mo12462c();
            m12475a.f15434f = C4167b.m12470a(abstractC4173a);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.efs.sdk.net.p310a.p311a.AbstractC4172f
    /* renamed from: a */
    public final void mo12455a(AbstractC4172f.AbstractC4175c abstractC4175c) {
        Log.m12579d("NetTrace-Interceptor", "response headers received");
        C4167b c4167b = this.f15424b;
        Log.m12571i("NetTrace-Interceptor", "save response");
        String mo12459a = abstractC4175c.mo12459a();
        if (c4167b.f15413a != null) {
            C4165a.m12476a().m12475a(mo12459a).f15435g = abstractC4175c.mo12458b();
        }
    }

    @Override // com.efs.sdk.net.p310a.p311a.AbstractC4172f
    /* renamed from: b */
    public final String mo12453b() {
        Log.m12579d("NetTrace-Interceptor", "next request id");
        return String.valueOf(f15422a.getAndIncrement());
    }
}
