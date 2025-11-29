package com.alipay.sdk.p087h;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import com.alipay.sdk.p078a.C2719a;
import com.alipay.sdk.p080b.C2749c;
import com.alipay.sdk.p084f.C2769b;
import com.alipay.sdk.p084f.p085a.C2765c;
import com.alipay.sdk.p086g.C2773a;
import com.alipay.sdk.p086g.C2775b;
import com.alipay.sdk.util.C2785b;
import com.alipay.sdk.util.C2788e;
import org.json.JSONObject;

/* renamed from: com.alipay.sdk.h.b */
/* loaded from: classes2.dex */
public class C2777b {
    /* renamed from: a */
    public static C2776a m66652a(Context context) {
        m66641k(context);
        C2776a a = m66651a(context, C2779d.m66634a(context));
        if (a == null) {
            C2788e.m66579a(C2719a.f5359x, "load_tid null");
        }
        return a;
    }

    /* renamed from: b */
    public static synchronized C2776a m66650b(Context context) {
        synchronized (C2777b.class) {
            C2788e.m66579a(C2719a.f5359x, "load_create_tid");
            m66641k(context);
            C2776a a = m66652a(context);
            if (C2776a.m66655a(a)) {
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    return null;
                }
                try {
                    a = m66640l(context);
                } catch (Throwable unused) {
                }
            }
            return a;
        }
    }

    /* renamed from: c */
    public static synchronized String m66649c(Context context) {
        String a;
        synchronized (C2777b.class) {
            C2776a b = m66650b(context);
            a = C2776a.m66655a(b) ? "" : b.m66656a();
        }
        return a;
    }

    /* renamed from: d */
    public static boolean m66648d(Context context) throws Exception {
        C2788e.m66579a(C2719a.f5359x, "reset_tid");
        if (Looper.myLooper() != Looper.getMainLooper()) {
            m66641k(context);
            m66647e(context);
            C2776a aVar = null;
            try {
                aVar = m66640l(context);
            } catch (Throwable unused) {
            }
            return !C2776a.m66655a(aVar);
        }
        throw new Exception("Must be called on worker thread");
    }

    /* renamed from: e */
    public static void m66647e(Context context) {
        C2779d.m66634a(context).m66624g();
    }

    /* renamed from: f */
    public static String m66646f(Context context) {
        m66641k(context);
        return C2785b.m66592a(context).m66591b();
    }

    /* renamed from: g */
    public static String m66645g(Context context) {
        m66641k(context);
        return C2785b.m66592a(context).m66593a();
    }

    /* renamed from: h */
    public static String m66644h(Context context) {
        m66641k(context);
        C2749c.m66750b();
        return C2749c.m66747c();
    }

    /* renamed from: i */
    public static String m66643i(Context context) {
        m66641k(context);
        C2749c.m66750b();
        return C2749c.m66744d();
    }

    /* renamed from: k */
    private static void m66641k(Context context) {
        if (context != null) {
            C2775b.m66662a().m66661a(context);
        }
    }

    /* renamed from: l */
    private static C2776a m66640l(Context context) throws Exception {
        try {
            C2769b a = new C2765c().m66690a(C2773a.m66679a(), context);
            if (a != null) {
                JSONObject jSONObject = new JSONObject(a.m66705b());
                C2779d a2 = C2779d.m66634a(context);
                String optString = jSONObject.optString("tid");
                String string = jSONObject.getString(C2779d.f5700e);
                if (!TextUtils.isEmpty(optString) && !TextUtils.isEmpty(string)) {
                    a2.m66633a(optString, string);
                }
                return m66651a(context, a2);
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    /* renamed from: a */
    private static C2776a m66651a(Context context, C2779d dVar) {
        if (dVar == null || dVar.m66626e()) {
            return null;
        }
        return new C2776a(dVar.m66635a(), dVar.m66630b(), dVar.m66622i().longValue());
    }

    /* renamed from: j */
    public static C2776a m66642j(Context context) {
        C2779d a = C2779d.m66634a(context);
        if (a.m66623h()) {
            return null;
        }
        return new C2776a(a.m66635a(), a.m66630b(), a.m66622i().longValue());
    }
}
