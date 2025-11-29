package com.efs.sdk.net.p315a.p316a;

import android.text.TextUtils;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.net.p315a.C4238a;
import com.efs.sdk.net.p315a.C4253b;
import com.efs.sdk.net.p315a.p316a.AbstractC4245f;
import java.io.InputStream;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.efs.sdk.net.a.a.g */
/* loaded from: classes.dex */
public final class C4250g implements AbstractC4245f {

    /* renamed from: a */
    private static AtomicInteger f15595a = new AtomicInteger(0);

    /* renamed from: c */
    private static C4250g f15596c;

    /* renamed from: b */
    private C4240b f15597b = new C4240b();

    private C4250g() {
    }

    /* renamed from: c */
    public static C4250g m13363c() {
        if (f15596c == null) {
            f15596c = new C4250g();
        }
        return f15596c;
    }

    @Override // com.efs.sdk.net.p315a.p316a.AbstractC4245f
    /* renamed from: a */
    public final InputStream mo13365a(String str, String str2, String str3, InputStream inputStream) {
        Log.m13490d("NetTrace-Interceptor", "interpret response stream");
        return C4240b.m13379a(str, str2, str3, inputStream);
    }

    @Override // com.efs.sdk.net.p315a.p316a.AbstractC4245f
    /* renamed from: a */
    public final void mo13368a() {
        Log.m13490d("NetTrace-Interceptor", "data sent");
    }

    @Override // com.efs.sdk.net.p315a.p316a.AbstractC4245f
    /* renamed from: a */
    public final void mo13367a(AbstractC4245f.AbstractC4246a abstractC4246a) {
        Log.m13490d("NetTrace-Interceptor", "request will be sent");
        C4240b c4240b = this.f15597b;
        try {
            String mo13371a = abstractC4246a.mo13371a();
            c4240b.f15586a.put(abstractC4246a.mo13371a(), Long.valueOf(System.currentTimeMillis()));
            Log.m13482i("NetTrace-Interceptor", "save request");
            C4253b m13386a = C4238a.m13387a().m13386a(mo13371a);
            String mo13374b = abstractC4246a.mo13374b();
            if (!TextUtils.isEmpty(mo13374b)) {
                m13386a.f15605d = mo13374b;
            }
            m13386a.f15606e = abstractC4246a.mo13373c();
            m13386a.f15607f = C4240b.m13381a(abstractC4246a);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.efs.sdk.net.p315a.p316a.AbstractC4245f
    /* renamed from: a */
    public final void mo13366a(AbstractC4245f.AbstractC4248c abstractC4248c) {
        Log.m13490d("NetTrace-Interceptor", "response headers received");
        C4240b c4240b = this.f15597b;
        Log.m13482i("NetTrace-Interceptor", "save response");
        String mo13370a = abstractC4248c.mo13370a();
        if (c4240b.f15586a != null) {
            C4238a.m13387a().m13386a(mo13370a).f15608g = abstractC4248c.mo13369b();
        }
    }

    @Override // com.efs.sdk.net.p315a.p316a.AbstractC4245f
    /* renamed from: b */
    public final String mo13364b() {
        Log.m13490d("NetTrace-Interceptor", "next request id");
        return String.valueOf(f15595a.getAndIncrement());
    }
}
