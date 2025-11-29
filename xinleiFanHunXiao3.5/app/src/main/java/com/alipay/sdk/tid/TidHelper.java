package com.alipay.sdk.tid;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import com.alipay.sdk.cons.C1001a;
import com.alipay.sdk.data.C1007c;
import com.alipay.sdk.packet.C1019b;
import com.alipay.sdk.packet.impl.C1025c;
import com.alipay.sdk.sys.C1031a;
import com.alipay.sdk.sys.C1033b;
import com.alipay.sdk.util.C1037a;
import com.alipay.sdk.util.C1040c;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class TidHelper {
    public static Tid loadTID(Context context) {
        m2081a(context);
        Tid a = m2080a(context, C1035b.m2073a(context));
        if (a == null) {
            C1040c.m2033a(C1001a.f431x, "load_tid null");
        }
        return a;
    }

    public static synchronized Tid loadOrCreateTID(Context context) {
        synchronized (TidHelper.class) {
            C1040c.m2033a(C1001a.f431x, "load_create_tid");
            m2081a(context);
            Tid loadTID = loadTID(context);
            if (Tid.isEmpty(loadTID)) {
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    return null;
                }
                try {
                    loadTID = m2079b(context);
                } catch (Throwable unused) {
                }
            }
            return loadTID;
        }
    }

    public static synchronized String getTIDValue(Context context) {
        String tid;
        synchronized (TidHelper.class) {
            Tid loadOrCreateTID = loadOrCreateTID(context);
            tid = Tid.isEmpty(loadOrCreateTID) ? "" : loadOrCreateTID.getTid();
        }
        return tid;
    }

    public static boolean resetTID(Context context) throws Exception {
        C1040c.m2033a(C1001a.f431x, "reset_tid");
        if (Looper.myLooper() != Looper.getMainLooper()) {
            m2081a(context);
            clearTID(context);
            Tid tid = null;
            try {
                tid = m2079b(context);
            } catch (Throwable unused) {
            }
            return !Tid.isEmpty(tid);
        }
        throw new Exception("Must be called on worker thread");
    }

    public static void clearTID(Context context) {
        C1035b.m2073a(context).m2063g();
    }

    public static String getIMEI(Context context) {
        m2081a(context);
        return C1037a.m2043a(context).m2042b();
    }

    public static String getIMSI(Context context) {
        m2081a(context);
        return C1037a.m2043a(context).m2044a();
    }

    public static String getVirtualImei(Context context) {
        m2081a(context);
        C1007c.m2180b();
        return C1007c.m2177c();
    }

    public static String getVirtualImsi(Context context) {
        m2081a(context);
        C1007c.m2180b();
        return C1007c.m2174d();
    }

    /* renamed from: a */
    private static void m2081a(Context context) {
        if (context != null) {
            C1033b.m2087a().m2086a(context);
        }
    }

    /* renamed from: b */
    private static Tid m2079b(Context context) throws Exception {
        try {
            C1019b a = new C1025c().m2124a(C1031a.m2104a(), context);
            if (a != null) {
                JSONObject jSONObject = new JSONObject(a.m2138b());
                C1035b a2 = C1035b.m2073a(context);
                String optString = jSONObject.optString("tid");
                String string = jSONObject.getString(C1035b.f598e);
                if (!TextUtils.isEmpty(optString) && !TextUtils.isEmpty(string)) {
                    a2.m2072a(optString, string);
                }
                return m2080a(context, a2);
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    /* renamed from: a */
    private static Tid m2080a(Context context, C1035b bVar) {
        if (bVar == null || bVar.m2065e()) {
            return null;
        }
        return new Tid(bVar.m2074a(), bVar.m2069b(), bVar.m2061i().longValue());
    }

    public static Tid loadLocalTid(Context context) {
        C1035b a = C1035b.m2073a(context);
        if (a.m2062h()) {
            return null;
        }
        return new Tid(a.m2074a(), a.m2069b(), a.m2061i().longValue());
    }
}
