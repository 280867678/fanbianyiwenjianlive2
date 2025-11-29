package com.xiaomi.push;

import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.C16982gc;
import com.xiaomi.push.service.C17145av;
import com.xiaomi.push.service.XMPushService;
import java.util.Hashtable;

/* renamed from: com.xiaomi.push.gh */
/* loaded from: classes5.dex */
public class C16991gh {

    /* renamed from: a */
    private static final int f53498a = EnumC16944ew.PING_RTT.m20630a();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.xiaomi.push.gh$a */
    /* loaded from: classes5.dex */
    public static class C16992a {

        /* renamed from: a */
        static Hashtable<Integer, Long> f53499a = new Hashtable<>();
    }

    /* renamed from: a */
    public static void m20416a() {
        m20414a(0, f53498a);
    }

    /* renamed from: a */
    public static void m20415a(int i) {
        C16945ex f = C16988gf.m20428a().m20418f();
        f.m20625a(EnumC16944ew.CHANNEL_STATS_COUNTER.m20630a());
        f.m20615c(i);
        C16988gf.m20428a().m20425a(f);
    }

    /* renamed from: a */
    public static synchronized void m20414a(int i, int i2) {
        synchronized (C16991gh.class) {
            if (i2 < 16777215) {
                C16992a.f53499a.put(Integer.valueOf((i << 24) | i2), Long.valueOf(System.currentTimeMillis()));
            } else {
                AbstractC16662c.m22013d("stats key should less than 16777215");
            }
        }
    }

    /* renamed from: a */
    public static void m20413a(int i, int i2, int i3, String str, int i4) {
        C16945ex f = C16988gf.m20428a().m20418f();
        f.m20626a((byte) i);
        f.m20625a(i2);
        f.m20619b(i3);
        f.m20618b(str);
        f.m20615c(i4);
        C16988gf.m20428a().m20425a(f);
    }

    /* renamed from: a */
    public static synchronized void m20412a(int i, int i2, String str, int i3) {
        synchronized (C16991gh.class) {
            long currentTimeMillis = System.currentTimeMillis();
            int i4 = (i << 24) | i2;
            if (C16992a.f53499a.containsKey(Integer.valueOf(i4))) {
                C16945ex f = C16988gf.m20428a().m20418f();
                f.m20625a(i2);
                f.m20619b((int) (currentTimeMillis - C16992a.f53499a.get(Integer.valueOf(i4)).longValue()));
                f.m20618b(str);
                if (i3 > -1) {
                    f.m20615c(i3);
                }
                C16988gf.m20428a().m20425a(f);
                C16992a.f53499a.remove(Integer.valueOf(i2));
            } else {
                AbstractC16662c.m22013d("stats key not found");
            }
        }
    }

    /* renamed from: a */
    public static void m20411a(XMPushService xMPushService, C17145av.C17147b bVar) {
        new C16977fz(xMPushService, bVar).m20463a();
    }

    /* renamed from: a */
    public static void m20410a(String str, int i, Exception exc) {
        C16945ex f = C16988gf.m20428a().m20418f();
        if (i > 0) {
            f.m20625a(EnumC16944ew.GSLB_REQUEST_SUCCESS.m20630a());
            f.m20618b(str);
            f.m20619b(i);
            C16988gf.m20428a().m20425a(f);
            return;
        }
        try {
            C16982gc.C16983a a = C16982gc.m20443a(exc);
            f.m20625a(a.f53458a.m20630a());
            f.m20614c(a.f53459b);
            f.m20618b(str);
            C16988gf.m20428a().m20425a(f);
        } catch (NullPointerException unused) {
        }
    }

    /* renamed from: a */
    public static void m20409a(String str, Exception exc) {
        try {
            C16982gc.C16983a b = C16982gc.m20442b(exc);
            C16945ex f = C16988gf.m20428a().m20418f();
            f.m20625a(b.f53458a.m20630a());
            f.m20614c(b.f53459b);
            f.m20618b(str);
            C16988gf.m20428a().m20425a(f);
        } catch (NullPointerException unused) {
        }
    }

    /* renamed from: b */
    public static void m20408b() {
        m20412a(0, f53498a, null, -1);
    }

    /* renamed from: b */
    public static void m20407b(String str, Exception exc) {
        try {
            C16982gc.C16983a d = C16982gc.m20440d(exc);
            C16945ex f = C16988gf.m20428a().m20418f();
            f.m20625a(d.f53458a.m20630a());
            f.m20614c(d.f53459b);
            f.m20618b(str);
            C16988gf.m20428a().m20425a(f);
        } catch (NullPointerException unused) {
        }
    }

    /* renamed from: c */
    public static byte[] m20406c() {
        C16946ey e = C16988gf.m20428a().m20419e();
        if (e != null) {
            return C17001gp.m20341a(e);
        }
        return null;
    }
}
