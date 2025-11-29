package cn.jiguang.p073af;

import android.content.Context;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.SystemClock;
import cn.jiguang.p085ar.C0972a;
import cn.jiguang.p125o.C1232d;
import java.lang.reflect.Method;

/* renamed from: cn.jiguang.af.b */
/* loaded from: classes.dex */
public class C0921b {

    /* renamed from: a */
    private static Context f5218a = null;

    /* renamed from: b */
    private static boolean f5219b = false;

    /* renamed from: c */
    private static C0921b f5220c;

    /* renamed from: d */
    private static C0920a f5221d;

    /* renamed from: e */
    private static Object f5222e = new Object();

    /* renamed from: f */
    private static HandlerThread f5223f = null;

    /* renamed from: g */
    private static Handler f5224g = null;

    /* renamed from: h */
    private static String f5225h = null;

    /* renamed from: i */
    private static String f5226i = null;

    /* renamed from: j */
    private static String f5227j = null;

    /* renamed from: k */
    private static String f5228k = null;

    private C0921b() {
    }

    /* renamed from: a */
    public static C0921b m20850a(Context context) {
        if (f5220c == null) {
            f5220c = new C0921b();
            f5218a = context;
            m20841f();
            f5221d = new C0920a(f5218a);
            m20852a();
        }
        return f5220c;
    }

    /* renamed from: a */
    public static void m20852a() {
        Context context = null;
        try {
            Method method = Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]);
            method.setAccessible(true);
            context = (Context) method.invoke(null, new Object[0]);
        } catch (Exception e) {
            C0972a.m20675e("MeizuIdManager", "ActivityThread:currentApplication --> " + e.toString());
        }
        if (context != null) {
            PackageManager packageManager = context.getPackageManager();
            String h = C1232d.m19086h("rIjLIWp9yd1+l2BByOWYjPjGCBlvF2tDounrABnhodw=");
            if (!(packageManager == null || packageManager.resolveContentProvider(h, 0) == null)) {
                try {
                    Cursor query = context.getContentResolver().query(Uri.parse(C1232d.m19086h("SyfFpc71r1BITMlIo0m1Vt2cR3sdiPGnMd0WMSsF4yU8+J95KN/jHVtZShu2ONYO")), null, null, new String[]{"supported"}, null);
                    if (query != null) {
                        query.moveToFirst();
                        int columnIndex = query.getColumnIndex("value");
                        if (columnIndex >= 0) {
                            f5219b = "0".equals(query.getString(columnIndex));
                        } else {
                            f5219b = false;
                        }
                        query.close();
                    }
                } catch (Throwable unused) {
                    C0972a.m20678b("MeizuIdManager", "mz not support");
                }
                C0972a.m20678b("MeizuIdManager", "check meizu supported:" + f5219b);
            }
        }
        f5219b = false;
        C0972a.m20678b("MeizuIdManager", "check meizu supported:" + f5219b);
    }

    /* renamed from: b */
    private void m20847b(int i) {
        String str;
        Message obtainMessage = f5224g.obtainMessage();
        obtainMessage.what = 11;
        Bundle bundle = new Bundle();
        if (i == 0) {
            str = "ggTIEepvzybHoO4C7/s5eQ==";
        } else if (i == 1) {
            str = "QlAKJNz4iTmDadRoCSAs4A==";
        } else {
            if (i == 2) {
                str = "bRmfYSLDPlLJ9XQro1+/dQ==";
            }
            obtainMessage.setData(bundle);
            f5224g.sendMessage(obtainMessage);
        }
        bundle.putString("type", C1232d.m19086h(str));
        obtainMessage.setData(bundle);
        f5224g.sendMessage(obtainMessage);
    }

    /* renamed from: f */
    private static void m20841f() {
        f5223f = new HandlerThread("jg_mzdb_thread");
        f5223f.start();
        f5224g = new Handler(f5223f.getLooper()) { // from class: cn.jiguang.af.b.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (message.what == 11) {
                    try {
                        String unused = C0921b.f5225h = C0921b.f5221d.m20853a(message.getData().getString("type"));
                    } catch (Throwable th) {
                        String unused2 = C0921b.f5225h = "";
                        C0972a.m20678b("MeizuIdManager", "getID exception, " + th.getMessage());
                    }
                    synchronized (C0921b.f5222e) {
                        C0921b.f5222e.notify();
                    }
                    return;
                }
                C0972a.m20678b("MeizuIdManager", "message type valid");
            }
        };
    }

    /* renamed from: a */
    public String m20849a(String str) {
        if (!m20848b()) {
            return null;
        }
        String str2 = f5227j;
        if (str2 != null) {
            return str2;
        }
        m20851a(1);
        return f5227j;
    }

    /* renamed from: a */
    public void m20851a(int i) {
        String str;
        String str2;
        synchronized (f5222e) {
            m20847b(i);
            long uptimeMillis = SystemClock.uptimeMillis();
            try {
                f5222e.wait(2000L);
            } catch (InterruptedException e) {
                C0972a.m20675e("MeizuIdManager", "lock wait err: " + e.getMessage());
            }
            if (SystemClock.uptimeMillis() - uptimeMillis < 2000) {
                switch (i) {
                    case 0:
                        f5226i = f5225h;
                        f5225h = null;
                        str = "MeizuIdManager";
                        str2 = "query aaid: " + f5226i;
                        break;
                    case 1:
                        if (f5225h != null) {
                            f5227j = f5225h;
                            f5225h = null;
                            str = "MeizuIdManager";
                            str2 = "query aaid: " + f5227j;
                            break;
                        } else {
                            str = "MeizuIdManager";
                            str2 = "get ids-va failed";
                            break;
                        }
                    case 2:
                        if (f5225h != null) {
                            f5228k = f5225h;
                            f5225h = null;
                            str = "MeizuIdManager";
                            str2 = "query aaid: " + f5228k;
                            break;
                        } else {
                            str = "MeizuIdManager";
                            str2 = "get ids-aa failed";
                            break;
                        }
                }
            } else {
                str = "MeizuIdManager";
                str2 = "query timeout";
            }
            C0972a.m20678b(str, str2);
        }
    }

    /* renamed from: b */
    public String m20846b(String str) {
        if (!m20848b()) {
            return null;
        }
        String str2 = f5228k;
        if (str2 != null) {
            return str2;
        }
        m20851a(2);
        return f5228k;
    }

    /* renamed from: b */
    public boolean m20848b() {
        return f5219b;
    }

    /* renamed from: c */
    public String m20845c() {
        if (!m20848b()) {
            return null;
        }
        String str = f5226i;
        if (str != null) {
            return str;
        }
        m20851a(0);
        return f5226i;
    }
}
