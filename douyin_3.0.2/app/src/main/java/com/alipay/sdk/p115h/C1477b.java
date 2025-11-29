package com.alipay.sdk.p115h;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import com.alipay.sdk.p106a.C1422a;
import com.alipay.sdk.p108b.C1449b;
import com.alipay.sdk.p112f.C1469b;
import com.alipay.sdk.p112f.p113a.C1465c;
import com.alipay.sdk.p114g.C1473a;
import com.alipay.sdk.p114g.C1475b;
import com.alipay.sdk.util.C1484b;
import com.alipay.sdk.util.C1487e;
import org.json.JSONObject;

/* renamed from: com.alipay.sdk.h.b */
/* loaded from: classes.dex */
public class C1477b {
    /* renamed from: a */
    public static C1476a m28758a(Context context) {
        m28747k(context);
        C1476a a = m28757a(context, C1478c.m28744a(context));
        if (a == null) {
            C1487e.m28691a(C1422a.f9587x, "load_tid null");
        }
        return a;
    }

    /* renamed from: b */
    public static synchronized C1476a m28756b(Context context) {
        synchronized (C1477b.class) {
            C1487e.m28691a(C1422a.f9587x, "load_create_tid");
            m28747k(context);
            C1476a a = m28758a(context);
            if (C1476a.m28761a(a)) {
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    return null;
                }
                try {
                    a = m28746l(context);
                } catch (Throwable unused) {
                }
            }
            return a;
        }
    }

    /* renamed from: c */
    public static synchronized String m28755c(Context context) {
        String a;
        synchronized (C1477b.class) {
            C1476a b = m28756b(context);
            a = C1476a.m28761a(b) ? "" : b.m28762a();
        }
        return a;
    }

    /* renamed from: d */
    public static boolean m28754d(Context context) throws Exception {
        C1487e.m28691a(C1422a.f9587x, "reset_tid");
        if (Looper.myLooper() != Looper.getMainLooper()) {
            m28747k(context);
            m28753e(context);
            C1476a aVar = null;
            try {
                aVar = m28746l(context);
            } catch (Throwable unused) {
            }
            return !C1476a.m28761a(aVar);
        }
        throw new Exception("Must be called on worker thread");
    }

    /* renamed from: e */
    public static void m28753e(Context context) {
        C1478c.m28744a(context).m28734g();
    }

    /* renamed from: f */
    public static String m28752f(Context context) {
        m28747k(context);
        return C1484b.m28704a(context).m28703b();
    }

    /* renamed from: g */
    public static String m28751g(Context context) {
        m28747k(context);
        return C1484b.m28704a(context).m28705a();
    }

    /* renamed from: h */
    public static String m28750h(Context context) {
        m28747k(context);
        C1449b.m28855b();
        return C1449b.m28852c();
    }

    /* renamed from: i */
    public static String m28749i(Context context) {
        m28747k(context);
        C1449b.m28855b();
        return C1449b.m28849d();
    }

    /* renamed from: k */
    private static void m28747k(Context context) {
        if (context != null) {
            C1475b.m28768a().m28767a(context);
        }
    }

    /* renamed from: l */
    private static C1476a m28746l(Context context) throws Exception {
        try {
            C1469b a = new C1465c().m28798a(C1473a.m28787a(), context);
            if (a == null) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(a.m28813b());
            C1478c a2 = C1478c.m28744a(context);
            String optString = jSONObject.optString("tid");
            String string = jSONObject.getString(C1478c.f9943d);
            if (!TextUtils.isEmpty(optString) && !TextUtils.isEmpty(string)) {
                a2.m28743a(optString, string);
            }
            return m28757a(context, a2);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: a */
    private static C1476a m28757a(Context context, C1478c cVar) {
        if (cVar == null || cVar.m28736e()) {
            return null;
        }
        return new C1476a(cVar.m28745a(), cVar.m28740b(), cVar.m28732i().longValue());
    }

    /* renamed from: j */
    public static C1476a m28748j(Context context) {
        C1478c a = C1478c.m28744a(context);
        if (a.m28733h()) {
            return null;
        }
        return new C1476a(a.m28745a(), a.m28740b(), a.m28732i().longValue());
    }
}
