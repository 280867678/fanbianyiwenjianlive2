package com.download.library;

import android.content.Context;
import android.text.TextUtils;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.download.library.e */
/* loaded from: classes.dex */
public final class C3986e {

    /* renamed from: b */
    private static Context f14990b;

    /* renamed from: d */
    private final ConcurrentHashMap<String, C4002k> f14992d = new ConcurrentHashMap<>();

    /* renamed from: a */
    private static final C3986e f14989a = new C3986e();

    /* renamed from: c */
    public static final String f14991c = C3986e.class.getSimpleName();

    private C3986e() {
    }

    /* renamed from: d */
    public static C3986e m17513d() {
        return f14989a;
    }

    /* renamed from: e */
    private synchronized void m17514e(String str) {
        this.f14992d.remove(str);
    }

    /* renamed from: f */
    private void m17515f(C4002k c4002k) {
        Objects.requireNonNull(c4002k.mo14252D(), "context can't be null .");
        if (!TextUtils.isEmpty(c4002k.mo14331m())) {
            return;
        }
        throw new NullPointerException("url can't be empty .");
    }

    /* renamed from: a */
    public synchronized C4002k mo14214a(String str) {
        C4002k mo14315b;
        mo14315b = C4010o.m17644d().mo14315b(str);
        C4002k c4002k = this.f14992d.get(str);
        if (c4002k != null && c4002k.mo14259K() == 1004) {
            c4002k.cancel();
            C3989h.m17524e(c4002k);
            mo14315b = c4002k;
        }
        m17514e(str);
        return mo14315b;
    }

    /* renamed from: b */
    public boolean mo14215b(C4002k c4002k) {
        m17515f(c4002k);
        return C3993j.m17542e().mo14236h(c4002k);
    }

    /* renamed from: c */
    public boolean mo14216c(String str) {
        return C4010o.m17644d().mo14316c(str) || this.f14992d.contains(str);
    }

    /* renamed from: g */
    public C4021t mo14217g(Context context) {
        if (context != null) {
            f14990b = context.getApplicationContext();
        }
        return C4021t.m17675l(f14990b);
    }

    /* renamed from: h */
    public C4021t mo14218h(String str) {
        Context context = f14990b;
        Objects.requireNonNull(context, "Context can't be null . ");
        return C4021t.m17675l(context).mo14349k(str);
    }
}
