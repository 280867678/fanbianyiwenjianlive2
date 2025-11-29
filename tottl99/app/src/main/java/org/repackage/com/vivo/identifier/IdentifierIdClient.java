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
    private static String f28037A = null;

    /* renamed from: B */
    private static volatile IdentifierIdClient f28038B = null;

    /* renamed from: C */
    private static volatile DataBaseOperation f28039C = null;

    /* renamed from: a */
    private static final String f28040a = "VMS_IDLG_SDK_Client";

    /* renamed from: b */
    private static final String f28041b = "content://com.vivo.vms.IdProvider/IdentifierId";

    /* renamed from: c */
    private static final String f28042c = "persist.sys.identifierid.supported";

    /* renamed from: d */
    private static final String f28043d = "appid";

    /* renamed from: e */
    private static final String f28044e = "type";

    /* renamed from: f */
    private static final String f28045f = "OAID";

    /* renamed from: g */
    private static final String f28046g = "VAID";

    /* renamed from: h */
    private static final String f28047h = "AAID";

    /* renamed from: i */
    private static final int f28048i = 0;

    /* renamed from: j */
    private static final int f28049j = 1;

    /* renamed from: k */
    private static final int f28050k = 2;

    /* renamed from: l */
    private static final int f28051l = 4;

    /* renamed from: m */
    private static final int f28052m = 11;

    /* renamed from: n */
    private static final int f28053n = 2000;

    /* renamed from: o */
    private static Context f28054o = null;

    /* renamed from: p */
    private static boolean f28055p = false;

    /* renamed from: q */
    private static IdentifierIdObserver f28056q;

    /* renamed from: r */
    private static IdentifierIdObserver f28057r;

    /* renamed from: s */
    private static IdentifierIdObserver f28058s;

    /* renamed from: t */
    private static Object f28059t = new Object();

    /* renamed from: u */
    private static HandlerThread f28060u;

    /* renamed from: v */
    private static Handler f28061v;

    /* renamed from: w */
    private static String f28062w;

    /* renamed from: x */
    private static String f28063x;

    /* renamed from: y */
    private static String f28064y;

    /* renamed from: z */
    private static String f28065z;

    private IdentifierIdClient() {
    }

    /* renamed from: a */
    public static String m32835a(String str, String str2) {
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
    public static IdentifierIdClient m32836a(Context context) {
        if (f28038B == null) {
            synchronized (IdentifierIdClient.class) {
                f28054o = context.getApplicationContext();
                f28038B = new IdentifierIdClient();
            }
        }
        if (f28039C == null) {
            synchronized (IdentifierIdClient.class) {
                f28054o = context.getApplicationContext();
                m32843g();
                f28039C = new DataBaseOperation(f28054o);
                m32840d();
            }
        }
        return f28038B;
    }

    /* renamed from: a */
    private static void m32837a(Context context, int i, String str) {
        ContentResolver contentResolver;
        Uri parse;
        IdentifierIdObserver identifierIdObserver;
        if (i == 0) {
            f28056q = new IdentifierIdObserver(f28038B, 0, null);
            context.getContentResolver().registerContentObserver(Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/OAID"), true, f28056q);
            return;
        }
        if (i == 1) {
            f28057r = new IdentifierIdObserver(f28038B, 1, str);
            contentResolver = context.getContentResolver();
            parse = Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/VAID_" + str);
            identifierIdObserver = f28057r;
        } else if (i != 2) {
            return;
        } else {
            f28058s = new IdentifierIdObserver(f28038B, 2, str);
            contentResolver = context.getContentResolver();
            parse = Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/AAID_" + str);
            identifierIdObserver = f28058s;
        }
        contentResolver.registerContentObserver(parse, false, identifierIdObserver);
    }

    /* renamed from: b */
    private void m32838b(int i, String str) {
        Message obtainMessage = f28061v.obtainMessage();
        obtainMessage.what = 11;
        Bundle bundle = new Bundle();
        bundle.putInt("type", i);
        if (i == 1 || i == 2) {
            bundle.putString(f28043d, str);
        }
        obtainMessage.setData(bundle);
        f28061v.sendMessage(obtainMessage);
    }

    /* renamed from: d */
    public static void m32840d() {
        f28055p = SdkVersion.MINI_VERSION.equals(m32835a(f28042c, "0"));
    }

    /* renamed from: g */
    private static void m32843g() {
        HandlerThread handlerThread = new HandlerThread("SqlWorkThread");
        f28060u = handlerThread;
        handlerThread.start();
        f28061v = new Handler(f28060u.getLooper()) { // from class: org.repackage.com.vivo.identifier.IdentifierIdClient.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (message.what != 11) {
                    Log.e(IdentifierIdClient.f28040a, "message type valid");
                    return;
                }
                String unused = IdentifierIdClient.f28062w = IdentifierIdClient.f28039C.mo26506a(message.getData().getInt("type"), message.getData().getString(IdentifierIdClient.f28043d));
                synchronized (IdentifierIdClient.f28059t) {
                    IdentifierIdClient.f28059t.notify();
                }
            }
        };
    }

    /* renamed from: a */
    public String mo26507a(String str) {
        if (!mo26509a()) {
            return null;
        }
        String str2 = f28064y;
        if (str2 != null) {
            return str2;
        }
        mo26508a(1, str);
        if (f28057r == null && f28064y != null) {
            m32837a(f28054o, 1, str);
        }
        return f28064y;
    }

    /* renamed from: a */
    public void mo26508a(int i, String str) {
        synchronized (f28059t) {
            m32838b(i, str);
            long uptimeMillis = SystemClock.uptimeMillis();
            try {
                f28059t.wait(2000L);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            if (SystemClock.uptimeMillis() - uptimeMillis < 2000) {
                if (i == 0) {
                    f28063x = f28062w;
                } else if (i != 1) {
                    if (i == 2) {
                        String str2 = f28062w;
                        if (str2 != null) {
                            f28065z = str2;
                            f28062w = null;
                        } else {
                            Log.e(f28040a, "get aaid failed");
                        }
                    } else if (i != 4) {
                    }
                    f28037A = f28062w;
                } else {
                    String str3 = f28062w;
                    if (str3 != null) {
                        f28064y = str3;
                    } else {
                        Log.e(f28040a, "get vaid failed");
                    }
                }
                f28062w = null;
            } else {
                Log.d(f28040a, "query timeout");
            }
        }
    }

    /* renamed from: a */
    public boolean mo26509a() {
        return f28055p;
    }

    /* renamed from: b */
    public String mo26510b() {
        if (!mo26509a()) {
            return null;
        }
        String str = f28063x;
        if (str != null) {
            return str;
        }
        mo26508a(0, (String) null);
        if (f28056q == null) {
            m32837a(f28054o, 0, null);
        }
        return f28063x;
    }

    /* renamed from: b */
    public String mo26511b(String str) {
        if (!mo26509a()) {
            return null;
        }
        String str2 = f28065z;
        if (str2 != null) {
            return str2;
        }
        mo26508a(2, str);
        if (f28058s == null && f28065z != null) {
            m32837a(f28054o, 2, str);
        }
        return f28065z;
    }

    /* renamed from: c */
    public String mo26512c() {
        if (!mo26509a()) {
            return null;
        }
        mo26508a(4, (String) null);
        return f28037A;
    }
}
