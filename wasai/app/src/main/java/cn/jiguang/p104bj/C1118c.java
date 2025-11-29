package cn.jiguang.p104bj;

import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.p097bc.C1037c;
import cn.jiguang.p113d.C1170a;
import cn.jiguang.p116f.C1180a;
import cn.jiguang.p116f.C1189g;
import cn.jiguang.p116f.C1190h;
import cn.jiguang.p117g.C1192a;
import cn.jiguang.p117g.C1193b;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;

/* renamed from: cn.jiguang.bj.c */
/* loaded from: classes.dex */
public class C1118c {

    /* renamed from: a */
    private static int f5886a;

    /* renamed from: b */
    private static C1118c f5887b;

    /* renamed from: c */
    private final Map<String, Integer> f5888c = new HashMap();

    private C1118c() {
    }

    /* renamed from: a */
    private int m19860a(boolean z) {
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            boolean z2 = false;
            while (networkInterfaces.hasMoreElements()) {
                NetworkInterface nextElement = networkInterfaces.nextElement();
                if (!C1189g.m19422a(nextElement.getName(), "dummy")) {
                    boolean a = C1189g.m19422a(nextElement.getName(), "wlan");
                    if (!z || a) {
                        Enumeration<InetAddress> inetAddresses = nextElement.getInetAddresses();
                        while (inetAddresses.hasMoreElements()) {
                            InetAddress nextElement2 = inetAddresses.nextElement();
                            if (!nextElement2.isLoopbackAddress() && m19861a(nextElement2)) {
                                if (a) {
                                    return 3;
                                }
                                z2 = true;
                            }
                        }
                        continue;
                    }
                }
            }
            return z2 ? 0 : 1;
        } catch (Exception unused) {
            C1037c.m20337g("IpvxHelper", "checkIpvxSupport:");
            return 0;
        }
    }

    /* renamed from: a */
    public static C1118c m19865a() {
        if (f5887b == null) {
            synchronized (C1118c.class) {
                if (f5887b == null) {
                    f5887b = new C1118c();
                }
            }
        }
        return f5887b;
    }

    /* renamed from: a */
    public static void m19864a(int i) {
        if (i <= 3 && i >= 0) {
            f5886a = i;
        }
    }

    /* renamed from: a */
    private static boolean m19861a(InetAddress inetAddress) {
        try {
            if (inetAddress instanceof Inet6Address) {
                if (!inetAddress.getHostAddress().substring(0, 4).equalsIgnoreCase("fe80")) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    /* renamed from: a */
    public int m19863a(Context context) {
        Throwable th;
        int i = 0;
        try {
            String c = C1190h.m19400c(context);
            String str = "";
            boolean equals = "wifi".equals(c);
            if (equals && C1170a.m19581l(context)) {
                str = C1180a.m19469o(context);
            }
            boolean z = !TextUtils.isEmpty(str);
            if (!equals || z) {
                Integer num = this.f5888c.get(c + str);
                if (!(num == null || num.intValue() == 0)) {
                    C1037c.m20344c("IpvxHelper", "net=" + c + " " + str + " get cache support=" + num);
                    return num.intValue();
                }
            }
            if (z) {
                i = ((Integer) C1193b.m19325a(context, C1192a.m19348g(str))).intValue();
                try {
                    C1037c.m20344c("IpvxHelper", "net=" + c + " " + str + " get wifi history support=" + i);
                } catch (Throwable th2) {
                    th = th2;
                    i = i;
                    C1037c.m20337g("IpvxHelper", "getPreferVx e:" + th);
                    return i;
                }
            } else {
                i = 0;
            }
            if (i == 0) {
                i = m19860a(equals);
                C1037c.m20344c("IpvxHelper", "net=" + c + " " + str + " get networkinterface support=" + i);
                if (z) {
                    C1193b.m19321a(context, C1192a.m19348g(str).m19365a((C1192a<Integer>) Integer.valueOf(i)));
                }
            }
            if (!equals || z) {
                this.f5888c.put(c + str, Integer.valueOf(i));
            }
        } catch (Throwable th3) {
            th = th3;
        }
        return i;
    }

    /* renamed from: a */
    public void m19862a(Context context, int i) {
        String c = C1190h.m19400c(context);
        String str = "";
        boolean equals = "wifi".equals(c);
        if (equals && C1170a.m19581l(context)) {
            str = C1180a.m19469o(context);
        }
        boolean z = !TextUtils.isEmpty(str);
        if (!equals || z) {
            this.f5888c.put(c + str, Integer.valueOf(i));
        }
        if (z) {
            C1193b.m19321a(context, C1192a.m19348g(str).m19365a((C1192a<Integer>) Integer.valueOf(i)));
        }
    }

    /* renamed from: b */
    public int m19859b(int i) {
        int i2 = f5886a;
        if (i2 == 2 || i2 == 1) {
            return f5886a;
        }
        switch (i) {
            case 1:
                return 1;
            case 2:
                return 2;
            default:
                return i2;
        }
    }
}
