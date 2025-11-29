package com.download.library;

import android.content.Context;
import android.text.TextUtils;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.download.library.e */
/* loaded from: classes.dex */
public final class C4007e {

    /* renamed from: b */
    private static Context f15001b;

    /* renamed from: d */
    private final ConcurrentHashMap<String, C4023k> f15003d = new ConcurrentHashMap<>();

    /* renamed from: a */
    private static final C4007e f15000a = new C4007e();

    /* renamed from: c */
    public static final String f15002c = C4007e.class.getSimpleName();

    private C4007e() {
    }

    /* renamed from: d */
    public static C4007e m12897d() {
        return f15000a;
    }

    /* renamed from: e */
    private synchronized void m12896e(String str) {
        this.f15003d.remove(str);
    }

    /* renamed from: f */
    private void m12895f(C4023k c4023k) {
        Objects.requireNonNull(c4023k.m12850D(), "context can't be null .");
        if (!TextUtils.isEmpty(c4023k.m12750m())) {
            return;
        }
        throw new NullPointerException("url can't be empty .");
    }

    /* renamed from: a */
    public synchronized C4023k m12900a(String str) {
        C4023k m12770b;
        m12770b = C4031o.m12768d().m12770b(str);
        C4023k c4023k = this.f15003d.get(str);
        if (c4023k != null && c4023k.m12843K() == 1004) {
            c4023k.cancel();
            C4010h.m12888e(c4023k);
            m12770b = c4023k;
        }
        m12896e(str);
        return m12770b;
    }

    /* renamed from: b */
    public boolean m12899b(C4023k c4023k) {
        m12895f(c4023k);
        return C4014j.m12869e().m12866h(c4023k);
    }

    /* renamed from: c */
    public boolean m12898c(String str) {
        return C4031o.m12768d().m12769c(str) || this.f15003d.contains(str);
    }

    /* renamed from: g */
    public C4042t m12894g(Context context) {
        if (context != null) {
            f15001b = context.getApplicationContext();
        }
        return C4042t.m12729l(f15001b);
    }

    /* renamed from: h */
    public C4042t m12893h(String str) {
        Context context = f15001b;
        Objects.requireNonNull(context, "Context can't be null . ");
        return C4042t.m12729l(context).m12730k(str);
    }
}
