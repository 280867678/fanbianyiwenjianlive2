package cn.jiguang.p079al;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.SystemClock;
import cn.jiguang.p085ar.C0972a;

/* renamed from: cn.jiguang.al.b */
/* loaded from: classes.dex */
public class C0933b {

    /* renamed from: a */
    private static Context f5248a = null;

    /* renamed from: b */
    private static boolean f5249b = false;

    /* renamed from: c */
    private static C0933b f5250c;

    /* renamed from: d */
    private static C0932a f5251d;

    /* renamed from: e */
    private static Object f5252e = new Object();

    /* renamed from: f */
    private static HandlerThread f5253f = null;

    /* renamed from: g */
    private static Handler f5254g = null;

    /* renamed from: h */
    private static String f5255h = null;

    /* renamed from: i */
    private static String f5256i = null;

    /* renamed from: j */
    private static String f5257j = null;

    /* renamed from: k */
    private static String f5258k = null;

    private C0933b() {
    }

    /* renamed from: a */
    public static C0933b m20820a(Context context) {
        if (f5250c == null) {
            f5250c = new C0933b();
            f5248a = context;
            m20810f();
            f5251d = new C0932a(f5248a);
            m20822a();
        }
        return f5250c;
    }

    /* renamed from: a */
    public static String m20818a(String str, String str2) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, "unknown");
        } catch (Throwable unused) {
            return str2;
        }
    }

    /* renamed from: a */
    public static void m20822a() {
        f5249b = "1".equals(m20818a("persist.sys.identifierid.supported", "0"));
    }

    /* renamed from: b */
    private void m20816b(int i, String str) {
        Message obtainMessage = f5254g.obtainMessage();
        obtainMessage.what = 11;
        Bundle bundle = new Bundle();
        bundle.putInt("type", i);
        if (i == 1 || i == 2) {
            bundle.putString("appid", str);
        }
        obtainMessage.setData(bundle);
        f5254g.sendMessage(obtainMessage);
    }

    /* renamed from: f */
    private static void m20810f() {
        f5253f = new HandlerThread("jg_vvdb_thread");
        f5253f.start();
        f5254g = new Handler(f5253f.getLooper()) { // from class: cn.jiguang.al.b.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (message.what == 11) {
                    try {
                        String unused = C0933b.f5255h = C0933b.f5251d.m20823a(message.getData().getInt("type"), message.getData().getString("appid"));
                    } catch (Throwable th) {
                        String unused2 = C0933b.f5255h = "";
                        C0972a.m20675e("VivoIdManager", "vv getIds, exception" + th.getMessage());
                    }
                    synchronized (C0933b.f5252e) {
                        C0933b.f5252e.notify();
                    }
                    return;
                }
                C0972a.m20678b("VivoIdManager", "message type valid");
            }
        };
    }

    /* renamed from: a */
    public String m20819a(String str) {
        if (!m20817b()) {
            return null;
        }
        String str2 = f5257j;
        if (str2 != null) {
            return str2;
        }
        m20821a(1, str);
        return f5257j;
    }

    /* renamed from: a */
    public void m20821a(int i, String str) {
        String str2;
        String str3;
        synchronized (f5252e) {
            m20816b(i, str);
            long uptimeMillis = SystemClock.uptimeMillis();
            try {
                f5252e.wait(2000L);
            } catch (InterruptedException e) {
                C0972a.m20675e("VivoIdManager", "lock wait error: " + e.getMessage());
            }
            if (SystemClock.uptimeMillis() - uptimeMillis < 2000) {
                switch (i) {
                    case 0:
                        f5256i = f5255h;
                        f5255h = null;
                        break;
                    case 1:
                        if (f5255h != null) {
                            f5257j = f5255h;
                            f5255h = null;
                            break;
                        } else {
                            str2 = "VivoIdManager";
                            str3 = "get vaid failed";
                            break;
                        }
                    case 2:
                        if (f5255h != null) {
                            f5258k = f5255h;
                            f5255h = null;
                            break;
                        } else {
                            str2 = "VivoIdManager";
                            str3 = "get aaid failed";
                            break;
                        }
                }
            } else {
                str2 = "VivoIdManager";
                str3 = "query timeout";
            }
            C0972a.m20678b(str2, str3);
        }
    }

    /* renamed from: b */
    public String m20815b(String str) {
        if (!m20817b()) {
            return null;
        }
        String str2 = f5258k;
        if (str2 != null) {
            return str2;
        }
        m20821a(2, str);
        return f5258k;
    }

    /* renamed from: b */
    public boolean m20817b() {
        return f5249b;
    }

    /* renamed from: c */
    public String m20814c() {
        if (!m20817b()) {
            return null;
        }
        String str = f5256i;
        if (str != null) {
            return str;
        }
        m20821a(0, (String) null);
        return f5256i;
    }
}
