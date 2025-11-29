package org.repackage.com.vivo.identifier;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import com.umeng.commonsdk.statistics.SdkVersion;

/* loaded from: classes2.dex */
public class IdentifierIdClient {

    /* renamed from: A */
    private static String f30886A = null;

    /* renamed from: B */
    private static volatile IdentifierIdClient f30887B = null;

    /* renamed from: C */
    private static volatile DataBaseOperation f30888C = null;

    /* renamed from: a */
    private static final String f30889a = "VMS_IDLG_SDK_Client";

    /* renamed from: b */
    private static final String f30890b = "content://com.vivo.vms.IdProvider/IdentifierId";

    /* renamed from: c */
    private static final String f30891c = "persist.sys.identifierid.supported";

    /* renamed from: d */
    private static final String f30892d = "appid";

    /* renamed from: e */
    private static final String f30893e = "type";

    /* renamed from: f */
    private static final String f30894f = "OAID";

    /* renamed from: g */
    private static final String f30895g = "VAID";

    /* renamed from: h */
    private static final String f30896h = "AAID";

    /* renamed from: i */
    private static final int f30897i = 0;

    /* renamed from: j */
    private static final int f30898j = 1;

    /* renamed from: k */
    private static final int f30899k = 2;

    /* renamed from: l */
    private static final int f30900l = 4;

    /* renamed from: m */
    private static final int f30901m = 11;

    /* renamed from: n */
    private static final int f30902n = 2000;

    /* renamed from: o */
    private static Context f30903o = null;

    /* renamed from: p */
    private static boolean f30904p = false;

    /* renamed from: q */
    private static IdentifierIdObserver f30905q;

    /* renamed from: r */
    private static IdentifierIdObserver f30906r;

    /* renamed from: s */
    private static IdentifierIdObserver f30907s;

    /* renamed from: t */
    private static Object f30908t = new Object();

    /* renamed from: u */
    private static HandlerThread f30909u;

    /* renamed from: v */
    private static Handler f30910v;

    /* renamed from: w */
    private static String f30911w;

    /* renamed from: x */
    private static String f30912x;

    /* renamed from: y */
    private static String f30913y;

    /* renamed from: z */
    private static String f30914z;

    private IdentifierIdClient() {
    }

    /* renamed from: a */
    public static String m55a(String str, String str2) {
        try {
            try {
                Class<?> cls = Class.forName("android.os.SystemProperties");
                return (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, "unknown");
            } catch (Exception e) {
                e.printStackTrace();
                return str2;
            }
        } catch (Throwable unused) {
            return str2;
        }
    }

    /* renamed from: a */
    public static IdentifierIdClient m58a(Context context) {
        if (f30887B == null) {
            synchronized (IdentifierIdClient.class) {
                f30903o = context.getApplicationContext();
                f30887B = new IdentifierIdClient();
            }
        }
        if (f30888C == null) {
            synchronized (IdentifierIdClient.class) {
                f30903o = context.getApplicationContext();
                m46g();
                f30888C = new DataBaseOperation(f30903o);
                m49d();
            }
        }
        return f30887B;
    }

    /* renamed from: a */
    private static void m57a(Context context, int i, String str) {
        ContentResolver contentResolver;
        Uri parse;
        IdentifierIdObserver identifierIdObserver;
        if (i == 0) {
            f30905q = new IdentifierIdObserver(f30887B, 0, null);
            context.getContentResolver().registerContentObserver(Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/OAID"), true, f30905q);
            return;
        }
        if (i == 1) {
            f30906r = new IdentifierIdObserver(f30887B, 1, str);
            contentResolver = context.getContentResolver();
            parse = Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/VAID_" + str);
            identifierIdObserver = f30906r;
        } else if (i != 2) {
            return;
        } else {
            f30907s = new IdentifierIdObserver(f30887B, 2, str);
            contentResolver = context.getContentResolver();
            parse = Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/AAID_" + str);
            identifierIdObserver = f30907s;
        }
        contentResolver.registerContentObserver(parse, false, identifierIdObserver);
    }

    /* renamed from: b */
    private void m53b(int i, String str) {
        Message obtainMessage = f30910v.obtainMessage();
        obtainMessage.what = 11;
        Bundle bundle = new Bundle();
        bundle.putInt("type", i);
        if (i == 1 || i == 2) {
            bundle.putString(f30892d, str);
        }
        obtainMessage.setData(bundle);
        f30910v.sendMessage(obtainMessage);
    }

    /* renamed from: d */
    public static void m49d() {
        f30904p = SdkVersion.MINI_VERSION.equals(m55a(f30891c, "0"));
    }

    /* renamed from: g */
    private static void m46g() {
        HandlerThread handlerThread = new HandlerThread("SqlWorkThread");
        f30909u = handlerThread;
        handlerThread.start();
        f30910v = new Handler(f30909u.getLooper()) { // from class: org.repackage.com.vivo.identifier.IdentifierIdClient.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (message.what != 11) {
                    Log.e(IdentifierIdClient.f30889a, "message type valid");
                    return;
                }
                String unused = IdentifierIdClient.f30911w = IdentifierIdClient.f30888C.m61a(message.getData().getInt("type"), message.getData().getString(IdentifierIdClient.f30892d));
                synchronized (IdentifierIdClient.f30908t) {
                    IdentifierIdClient.f30908t.notify();
                }
            }
        };
    }

    /* renamed from: a */
    public String m56a(String str) {
        if (!m60a()) {
            return null;
        }
        String str2 = f30913y;
        if (str2 != null) {
            return str2;
        }
        m59a(1, str);
        if (f30906r == null && f30913y != null) {
            m57a(f30903o, 1, str);
        }
        return f30913y;
    }

    /* renamed from: a */
    public void m59a(int i, String str) {
        synchronized (f30908t) {
            m53b(i, str);
            long uptimeMillis = SystemClock.uptimeMillis();
            try {
                f30908t.wait(2000L);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            if (SystemClock.uptimeMillis() - uptimeMillis < 2000) {
                if (i == 0) {
                    f30912x = f30911w;
                } else if (i != 1) {
                    if (i == 2) {
                        String str2 = f30911w;
                        if (str2 != null) {
                            f30914z = str2;
                            f30911w = null;
                        } else {
                            Log.e(f30889a, "get aaid failed");
                        }
                    } else if (i != 4) {
                    }
                    f30886A = f30911w;
                } else {
                    String str3 = f30911w;
                    if (str3 != null) {
                        f30913y = str3;
                    } else {
                        Log.e(f30889a, "get vaid failed");
                    }
                }
                f30911w = null;
            } else {
                Log.d(f30889a, "query timeout");
            }
        }
    }

    /* renamed from: a */
    public boolean m60a() {
        return f30904p;
    }

    /* renamed from: b */
    public String m54b() {
        if (!m60a()) {
            return null;
        }
        String str = f30912x;
        if (str != null) {
            return str;
        }
        m59a(0, (String) null);
        if (f30905q == null) {
            m57a(f30903o, 0, null);
        }
        return f30912x;
    }

    /* renamed from: b */
    public String m52b(String str) {
        if (!m60a()) {
            return null;
        }
        String str2 = f30914z;
        if (str2 != null) {
            return str2;
        }
        m59a(2, str);
        if (f30907s == null && f30914z != null) {
            m57a(f30903o, 2, str);
        }
        return f30914z;
    }

    /* renamed from: c */
    public String m51c() {
        if (!m60a()) {
            return null;
        }
        m59a(4, (String) null);
        return f30886A;
    }
}
