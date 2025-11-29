package com.download.library;

import android.content.Context;
import android.text.TextUtils;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.download.library.e */
/* loaded from: classes.dex */
public final class C4080e {

    /* renamed from: b */
    private static Context f15174b;

    /* renamed from: d */
    private final ConcurrentHashMap<String, C4096k> f15176d = new ConcurrentHashMap<>();

    /* renamed from: a */
    private static final C4080e f15173a = new C4080e();

    /* renamed from: c */
    public static final String f15175c = C4080e.class.getSimpleName();

    private C4080e() {
    }

    /* renamed from: d */
    public static C4080e m13808d() {
        return f15173a;
    }

    /* renamed from: e */
    private synchronized void m13807e(String str) {
        this.f15176d.remove(str);
    }

    /* renamed from: f */
    private void m13806f(C4096k c4096k) {
        Objects.requireNonNull(c4096k.m13761D(), "context can't be null .");
        if (!TextUtils.isEmpty(c4096k.m13661l())) {
            return;
        }
        throw new NullPointerException("url can't be empty .");
    }

    /* renamed from: a */
    public synchronized C4096k m13811a(String str) {
        C4096k m13681b;
        m13681b = C4104o.m13679d().m13681b(str);
        C4096k c4096k = this.f15176d.get(str);
        if (c4096k != null && c4096k.m13754K() == 1004) {
            c4096k.cancel();
            C4083h.m13799e(c4096k);
            m13681b = c4096k;
        }
        m13807e(str);
        return m13681b;
    }

    /* renamed from: b */
    public boolean m13810b(C4096k c4096k) {
        m13806f(c4096k);
        return C4087j.m13780e().m13777h(c4096k);
    }

    /* renamed from: c */
    public boolean m13809c(String str) {
        return C4104o.m13679d().m13680c(str) || this.f15176d.contains(str);
    }

    /* renamed from: g */
    public C4115t m13805g(Context context) {
        if (context != null) {
            f15174b = context.getApplicationContext();
        }
        return C4115t.m13640l(f15174b);
    }

    /* renamed from: h */
    public C4115t m13804h(String str) {
        Context context = f15174b;
        Objects.requireNonNull(context, "Context can't be null . ");
        return C4115t.m13640l(context).m13641k(str);
    }
}
