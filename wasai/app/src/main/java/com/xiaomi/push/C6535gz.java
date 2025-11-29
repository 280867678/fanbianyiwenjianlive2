package com.xiaomi.push;

import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.C6529gv;
import com.xiaomi.push.service.C6671av;
import com.xiaomi.push.service.XMPushService;
import java.util.Hashtable;

/* renamed from: com.xiaomi.push.gz */
/* loaded from: classes2.dex */
public class C6535gz {

    /* renamed from: a */
    private static final int f24828a = EnumC6464ew.PING_RTT.m1981a();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.xiaomi.push.gz$a */
    /* loaded from: classes2.dex */
    public static class C6536a {

        /* renamed from: a */
        static Hashtable<Integer, Long> f24829a = new Hashtable<>();
    }

    /* renamed from: a */
    public static void m1679a() {
        m1676a(0, f24828a);
    }

    /* renamed from: a */
    public static void m1677a(int i) {
        C6465ex a = C6532gx.m1688a().m1691a();
        a.m1976a(EnumC6464ew.CHANNEL_STATS_COUNTER.m1981a());
        a.m1966c(i);
        C6532gx.m1688a().m1682a(a);
    }

    /* renamed from: a */
    public static synchronized void m1676a(int i, int i2) {
        synchronized (C6535gz.class) {
            if (i2 < 16777215) {
                C6536a.f24829a.put(Integer.valueOf((i << 24) | i2), Long.valueOf(System.currentTimeMillis()));
            } else {
                AbstractC6188c.m3163d("stats key should less than 16777215");
            }
        }
    }

    /* renamed from: a */
    public static void m1675a(int i, int i2, int i3, String str, int i4) {
        C6465ex a = C6532gx.m1688a().m1691a();
        a.m1977a((byte) i);
        a.m1976a(i2);
        a.m1970b(i3);
        a.m1969b(str);
        a.m1966c(i4);
        C6532gx.m1688a().m1682a(a);
    }

    /* renamed from: a */
    public static synchronized void m1674a(int i, int i2, String str, int i3) {
        synchronized (C6535gz.class) {
            long currentTimeMillis = System.currentTimeMillis();
            int i4 = (i << 24) | i2;
            if (C6536a.f24829a.containsKey(Integer.valueOf(i4))) {
                C6465ex a = C6532gx.m1688a().m1691a();
                a.m1976a(i2);
                a.m1970b((int) (currentTimeMillis - C6536a.f24829a.get(Integer.valueOf(i4)).longValue()));
                a.m1969b(str);
                if (i3 > -1) {
                    a.m1966c(i3);
                }
                C6532gx.m1688a().m1682a(a);
                C6536a.f24829a.remove(Integer.valueOf(i2));
            } else {
                AbstractC6188c.m3163d("stats key not found");
            }
        }
    }

    /* renamed from: a */
    public static void m1673a(XMPushService xMPushService, C6671av.C6673b bVar) {
        new C6526gs(xMPushService, bVar).m1704a();
    }

    /* renamed from: a */
    public static void m1672a(String str, int i, Exception exc) {
        C6465ex a = C6532gx.m1688a().m1691a();
        if (i > 0) {
            a.m1976a(EnumC6464ew.GSLB_REQUEST_SUCCESS.m1981a());
            a.m1969b(str);
            a.m1970b(i);
            C6532gx.m1688a().m1682a(a);
            return;
        }
        try {
            C6529gv.C6530a a2 = C6529gv.m1700a(exc);
            a.m1976a(a2.f24807a.m1981a());
            a.m1965c(a2.f24808a);
            a.m1969b(str);
            C6532gx.m1688a().m1682a(a);
        } catch (NullPointerException unused) {
        }
    }

    /* renamed from: a */
    public static void m1671a(String str, Exception exc) {
        try {
            C6529gv.C6530a b = C6529gv.m1698b(exc);
            C6465ex a = C6532gx.m1688a().m1691a();
            a.m1976a(b.f24807a.m1981a());
            a.m1965c(b.f24808a);
            a.m1969b(str);
            C6532gx.m1688a().m1682a(a);
        } catch (NullPointerException unused) {
        }
    }

    /* renamed from: a */
    public static byte[] m1678a() {
        C6466ey a = C6532gx.m1688a().m1690a();
        if (a != null) {
            return C6581ip.m1017a(a);
        }
        return null;
    }

    /* renamed from: b */
    public static void m1670b() {
        m1674a(0, f24828a, null, -1);
    }

    /* renamed from: b */
    public static void m1669b(String str, Exception exc) {
        try {
            C6529gv.C6530a d = C6529gv.m1696d(exc);
            C6465ex a = C6532gx.m1688a().m1691a();
            a.m1976a(d.f24807a.m1981a());
            a.m1965c(d.f24808a);
            a.m1969b(str);
            C6532gx.m1688a().m1682a(a);
        } catch (NullPointerException unused) {
        }
    }
}
