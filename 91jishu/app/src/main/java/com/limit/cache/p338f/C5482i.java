package com.limit.cache.p338f;

import android.text.TextUtils;
import com.efs.sdk.net.OkHttpInterceptor;
import com.efs.sdk.net.OkHttpListener;
import com.limit.cache.p336d.C5379k;
import com.limit.cache.p340h.C5534k;
import java.net.Proxy;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import p063c.p089d.p090a.p093l.C1459g;
import p446h.AbstractC7557x;
import p446h.C7292a0;
import p446h.C7308c0;
import p446h.C7320e0;
import p469k.C7750u;
import p469k.p473z.p474a.C7771h;

/* renamed from: com.limit.cache.f.i */
/* loaded from: classes.dex */
public class C5482i {

    /* renamed from: a */
    private static AbstractC5470b f23116a;

    /* renamed from: b */
    private static C7292a0.C7293a f23117b;

    static {
        C7292a0.C7293a m1729b = new C7292a0.C7293a().m1730a(C5469a.f23098a).m1724g(OkHttpListener.get()).m1732N(true).m1729b(new OkHttpInterceptor());
        TimeUnit timeUnit = TimeUnit.SECONDS;
        f23117b = m1729b.m1725f(15L, timeUnit).m1733M(15L, timeUnit).m1734L(Proxy.NO_PROXY);
    }

    /* renamed from: a */
    public static C7292a0 m7102a() {
        return f23117b.m1728c();
    }

    /* renamed from: b */
    public static AbstractC5470b m7101b() {
        if (f23116a == null) {
            f23116a = (AbstractC5470b) new C7750u.C7752b().m252c(C5379k.m7462h()).m253b(C5477e.m7108f()).m254a(C7771h.m209d()).m248g(m7102a()).m250e().m263b(AbstractC5470b.class);
        }
        return f23116a;
    }

    /* renamed from: c */
    public static AbstractC5470b m7100c(String str) {
        return (AbstractC5470b) new C7750u.C7752b().m252c(str).m253b(C5477e.m7108f()).m254a(C7771h.m209d()).m248g(m7102a()).m250e().m263b(AbstractC5470b.class);
    }

    /* renamed from: d */
    public static /* synthetic */ C7320e0 m7099d(AbstractC7557x.AbstractC7558a abstractC7558a) {
        C7308c0.C7309a m1665i = abstractC7558a.mo714S().m1665i();
        for (Map.Entry<String, String> entry : C5534k.m6984g().entrySet()) {
            m1665i.m1660c(entry.getKey(), entry.getValue());
        }
        return abstractC7558a.mo713a(m1665i.m1662a());
    }

    /* renamed from: e */
    public static void m7098e(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C1459g.m20686b("启动使用的host==", str);
        C5379k.m7452r(str);
        f23116a = (AbstractC5470b) new C7750u.C7752b().m252c(str).m253b(C5477e.m7108f()).m254a(C7771h.m209d()).m248g(m7102a()).m250e().m263b(AbstractC5470b.class);
    }
}
