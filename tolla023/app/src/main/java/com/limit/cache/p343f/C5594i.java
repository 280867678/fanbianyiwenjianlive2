package com.limit.cache.p343f;

import android.text.TextUtils;
import com.efs.sdk.net.OkHttpInterceptor;
import com.efs.sdk.net.OkHttpListener;
import com.limit.cache.p341d.C5479l;
import com.limit.cache.p346h.C5677p;
import java.net.Proxy;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import p063c.p089d.p090a.p093l.C1474g;
import p451h.AbstractC7921x;
import p451h.C7635a0;
import p451h.C7651c0;
import p451h.C7663e0;
import p475k.C8116u;
import p475k.p479z.p480a.C8137h;

/* renamed from: com.limit.cache.f.i */
/* loaded from: classes.dex */
public class C5594i {

    /* renamed from: a */
    private static AbstractC5582b f23420a;

    /* renamed from: b */
    private static C7635a0.C7636a f23421b;

    static {
        C7635a0.C7636a m1843b = new C7635a0.C7636a().m1844a(C5581a.f23402a).m1837h(OkHttpListener.get()).m1843b(new OkHttpInterceptor());
        TimeUnit timeUnit = TimeUnit.SECONDS;
        f23421b = m1843b.m1839f(30L, timeUnit).m1847O(30L, timeUnit).m1848N(Proxy.NO_PROXY);
    }

    /* renamed from: a */
    public static C7635a0 m7840a() {
        return f23421b.m1842c();
    }

    /* renamed from: b */
    public static AbstractC5582b m7839b() {
        if (f23420a == null) {
            f23420a = (AbstractC5582b) new C8116u.C8118b().m284c(C5479l.m8254h()).m285b(C5589e.m7846f()).m286a(C8137h.m241d()).m280g(m7840a()).m282e().m295b(AbstractC5582b.class);
        }
        return f23420a;
    }

    /* renamed from: c */
    public static AbstractC5582b m7838c(String str) {
        return (AbstractC5582b) new C8116u.C8118b().m284c(str).m285b(C5589e.m7846f()).m286a(C8137h.m241d()).m280g(m7840a()).m282e().m295b(AbstractC5582b.class);
    }

    /* renamed from: d */
    public static /* synthetic */ C7663e0 m7837d(AbstractC7921x.AbstractC7922a abstractC7922a) {
        C7651c0.C7652a m1779i = abstractC7922a.mo762S().m1779i();
        for (Map.Entry<String, String> entry : C5677p.m7639g().entrySet()) {
            m1779i.m1774c(entry.getKey(), entry.getValue());
        }
        return abstractC7922a.mo761a(m1779i.m1776a());
    }

    /* renamed from: e */
    public static void m7836e(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C1474g.m21707b("启动使用的host==", str);
        C5479l.m8240v(str);
        f23420a = (AbstractC5582b) new C8116u.C8118b().m284c(str).m285b(C5589e.m7846f()).m286a(C8137h.m241d()).m280g(m7840a()).m282e().m295b(AbstractC5582b.class);
    }
}
