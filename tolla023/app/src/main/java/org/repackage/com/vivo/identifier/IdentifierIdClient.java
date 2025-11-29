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
    private static String f31784A = null;

    /* renamed from: B */
    private static volatile IdentifierIdClient f31785B = null;

    /* renamed from: C */
    private static volatile DataBaseOperation f31786C = null;

    /* renamed from: a */
    private static final String f31787a = "VMS_IDLG_SDK_Client";

    /* renamed from: b */
    private static final String f31788b = "content://com.vivo.vms.IdProvider/IdentifierId";

    /* renamed from: c */
    private static final String f31789c = "persist.sys.identifierid.supported";

    /* renamed from: d */
    private static final String f31790d = "appid";

    /* renamed from: e */
    private static final String f31791e = "type";

    /* renamed from: f */
    private static final String f31792f = "OAID";

    /* renamed from: g */
    private static final String f31793g = "VAID";

    /* renamed from: h */
    private static final String f31794h = "AAID";

    /* renamed from: i */
    private static final int f31795i = 0;

    /* renamed from: j */
    private static final int f31796j = 1;

    /* renamed from: k */
    private static final int f31797k = 2;

    /* renamed from: l */
    private static final int f31798l = 4;

    /* renamed from: m */
    private static final int f31799m = 11;

    /* renamed from: n */
    private static final int f31800n = 2000;

    /* renamed from: o */
    private static Context f31801o = null;

    /* renamed from: p */
    private static boolean f31802p = false;

    /* renamed from: q */
    private static IdentifierIdObserver f31803q;

    /* renamed from: r */
    private static IdentifierIdObserver f31804r;

    /* renamed from: s */
    private static IdentifierIdObserver f31805s;

    /* renamed from: t */
    private static Object f31806t = new Object();

    /* renamed from: u */
    private static HandlerThread f31807u;

    /* renamed from: v */
    private static Handler f31808v;

    /* renamed from: w */
    private static String f31809w;

    /* renamed from: x */
    private static String f31810x;

    /* renamed from: y */
    private static String f31811y;

    /* renamed from: z */
    private static String f31812z;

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
        if (f31785B == null) {
            synchronized (IdentifierIdClient.class) {
                f31801o = context.getApplicationContext();
                f31785B = new IdentifierIdClient();
            }
        }
        if (f31786C == null) {
            synchronized (IdentifierIdClient.class) {
                f31801o = context.getApplicationContext();
                m46g();
                f31786C = new DataBaseOperation(f31801o);
                m49d();
            }
        }
        return f31785B;
    }

    /* renamed from: a */
    private static void m57a(Context context, int i, String str) {
        ContentResolver contentResolver;
        Uri parse;
        IdentifierIdObserver identifierIdObserver;
        if (i == 0) {
            f31803q = new IdentifierIdObserver(f31785B, 0, null);
            context.getContentResolver().registerContentObserver(Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/OAID"), true, f31803q);
            return;
        }
        if (i == 1) {
            f31804r = new IdentifierIdObserver(f31785B, 1, str);
            contentResolver = context.getContentResolver();
            parse = Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/VAID_" + str);
            identifierIdObserver = f31804r;
        } else if (i != 2) {
            return;
        } else {
            f31805s = new IdentifierIdObserver(f31785B, 2, str);
            contentResolver = context.getContentResolver();
            parse = Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/AAID_" + str);
            identifierIdObserver = f31805s;
        }
        contentResolver.registerContentObserver(parse, false, identifierIdObserver);
    }

    /* renamed from: b */
    private void m53b(int i, String str) {
        Message obtainMessage = f31808v.obtainMessage();
        obtainMessage.what = 11;
        Bundle bundle = new Bundle();
        bundle.putInt("type", i);
        if (i == 1 || i == 2) {
            bundle.putString(f31790d, str);
        }
        obtainMessage.setData(bundle);
        f31808v.sendMessage(obtainMessage);
    }

    /* renamed from: d */
    public static void m49d() {
        f31802p = SdkVersion.MINI_VERSION.equals(m55a(f31789c, "0"));
    }

    /* renamed from: g */
    private static void m46g() {
        HandlerThread handlerThread = new HandlerThread("SqlWorkThread");
        f31807u = handlerThread;
        handlerThread.start();
        f31808v = new Handler(f31807u.getLooper()) { // from class: org.repackage.com.vivo.identifier.IdentifierIdClient.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (message.what != 11) {
                    Log.e(IdentifierIdClient.f31787a, "message type valid");
                    return;
                }
                String unused = IdentifierIdClient.f31809w = IdentifierIdClient.f31786C.m61a(message.getData().getInt("type"), message.getData().getString(IdentifierIdClient.f31790d));
                synchronized (IdentifierIdClient.f31806t) {
                    IdentifierIdClient.f31806t.notify();
                }
            }
        };
    }

    /* renamed from: a */
    public String m56a(String str) {
        if (!m60a()) {
            return null;
        }
        String str2 = f31811y;
        if (str2 != null) {
            return str2;
        }
        m59a(1, str);
        if (f31804r == null && f31811y != null) {
            m57a(f31801o, 1, str);
        }
        return f31811y;
    }

    /* renamed from: a */
    public void m59a(int i, String str) {
        synchronized (f31806t) {
            m53b(i, str);
            long uptimeMillis = SystemClock.uptimeMillis();
            try {
                f31806t.wait(2000L);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            if (SystemClock.uptimeMillis() - uptimeMillis < 2000) {
                if (i == 0) {
                    f31810x = f31809w;
                } else if (i != 1) {
                    if (i == 2) {
                        String str2 = f31809w;
                        if (str2 != null) {
                            f31812z = str2;
                            f31809w = null;
                        } else {
                            Log.e(f31787a, "get aaid failed");
                        }
                    } else if (i != 4) {
                    }
                    f31784A = f31809w;
                } else {
                    String str3 = f31809w;
                    if (str3 != null) {
                        f31811y = str3;
                    } else {
                        Log.e(f31787a, "get vaid failed");
                    }
                }
                f31809w = null;
            } else {
                Log.d(f31787a, "query timeout");
            }
        }
    }

    /* renamed from: a */
    public boolean m60a() {
        return f31802p;
    }

    /* renamed from: b */
    public String m54b() {
        if (!m60a()) {
            return null;
        }
        String str = f31810x;
        if (str != null) {
            return str;
        }
        m59a(0, (String) null);
        if (f31803q == null) {
            m57a(f31801o, 0, null);
        }
        return f31810x;
    }

    /* renamed from: b */
    public String m52b(String str) {
        if (!m60a()) {
            return null;
        }
        String str2 = f31812z;
        if (str2 != null) {
            return str2;
        }
        m59a(2, str);
        if (f31805s == null && f31812z != null) {
            m57a(f31801o, 2, str);
        }
        return f31812z;
    }

    /* renamed from: c */
    public String m51c() {
        if (!m60a()) {
            return null;
        }
        m59a(4, (String) null);
        return f31784A;
    }
}
