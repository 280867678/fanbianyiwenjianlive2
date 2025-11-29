package d.l.c;

import com.xiaomi.push.service.XMPushService;
import com.xiaomi.push.service.m;
import d.l.a.a.a.c;
import d.l.c.d6;
import java.util.Hashtable;

/* loaded from: classes.dex */
public class i6 {

    /* renamed from: a  reason: collision with root package name */
    private static final int f10360a = h4.PING_RTT.a();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        static Hashtable<Integer, Long> f10361a = new Hashtable<>();
    }

    public static void a() {
        a(0, f10360a);
    }

    public static void a(int i2) {
        i4 a2 = f6.m5691a().m5693a();
        a2.a(h4.CHANNEL_STATS_COUNTER.a());
        a2.c(i2);
        f6.m5691a().a(a2);
    }

    public static synchronized void a(int i2, int i3) {
        synchronized (i6.class) {
            if (i3 < 16777215) {
                a.f10361a.put(Integer.valueOf((i2 << 24) | i3), Long.valueOf(System.currentTimeMillis()));
            } else {
                c.d("stats key should less than 16777215");
            }
        }
    }

    public static void a(int i2, int i3, int i4, String str, int i5) {
        i4 a2 = f6.m5691a().m5693a();
        a2.a((byte) i2);
        a2.a(i3);
        a2.b(i4);
        a2.b(str);
        a2.c(i5);
        f6.m5691a().a(a2);
    }

    public static synchronized void a(int i2, int i3, String str, int i4) {
        synchronized (i6.class) {
            long currentTimeMillis = System.currentTimeMillis();
            int i5 = (i2 << 24) | i3;
            if (a.f10361a.containsKey(Integer.valueOf(i5))) {
                i4 a2 = f6.m5691a().m5693a();
                a2.a(i3);
                a2.b((int) (currentTimeMillis - a.f10361a.get(Integer.valueOf(i5)).longValue()));
                a2.b(str);
                if (i4 > -1) {
                    a2.c(i4);
                }
                f6.m5691a().a(a2);
                a.f10361a.remove(Integer.valueOf(i3));
            } else {
                c.d("stats key not found");
            }
        }
    }

    public static void a(XMPushService xMPushService, m.b bVar) {
        new a6(xMPushService, bVar).a();
    }

    public static void a(String str, int i2, Exception exc) {
        i4 a2 = f6.m5691a().m5693a();
        if (i2 > 0) {
            a2.a(h4.GSLB_REQUEST_SUCCESS.a());
            a2.b(str);
            a2.b(i2);
            f6.m5691a().a(a2);
            return;
        }
        try {
            d6.a a3 = d6.a(exc);
            a2.a(a3.f10149a.a());
            a2.c(a3.f10150b);
            a2.b(str);
            f6.m5691a().a(a2);
        } catch (NullPointerException unused) {
        }
    }

    public static void a(String str, Exception exc) {
        try {
            d6.a b2 = d6.b(exc);
            i4 a2 = f6.m5691a().m5693a();
            a2.a(b2.f10149a.a());
            a2.c(b2.f10150b);
            a2.b(str);
            f6.m5691a().a(a2);
        } catch (NullPointerException unused) {
        }
    }

    /* renamed from: a  reason: collision with other method in class */
    public static byte[] m5743a() {
        j4 a2 = f6.m5691a().m5694a();
        if (a2 != null) {
            return z7.a(a2);
        }
        return null;
    }

    public static void b() {
        a(0, f10360a, null, -1);
    }

    public static void b(String str, Exception exc) {
        try {
            d6.a d2 = d6.d(exc);
            i4 a2 = f6.m5691a().m5693a();
            a2.a(d2.f10149a.a());
            a2.c(d2.f10150b);
            a2.b(str);
            f6.m5691a().a(a2);
        } catch (NullPointerException unused) {
        }
    }
}
