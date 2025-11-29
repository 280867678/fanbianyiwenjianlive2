package com.alipay.sdk.p122h;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import com.alipay.sdk.p113a.C1634a;
import com.alipay.sdk.p115b.C1661b;
import com.alipay.sdk.p119f.C1681b;
import com.alipay.sdk.p119f.p120a.C1677c;
import com.alipay.sdk.p121g.C1685a;
import com.alipay.sdk.p121g.C1687b;
import com.alipay.sdk.util.C1696b;
import com.alipay.sdk.util.C1699e;
import org.json.JSONObject;

/* renamed from: com.alipay.sdk.h.b */
/* loaded from: classes.dex */
public class C1689b {
    /* renamed from: a */
    public static C1688a m32602a(Context context) {
        m32591k(context);
        C1688a a = m32601a(context, C1690c.m32588a(context));
        if (a == null) {
            C1699e.m32535a(C1634a.f11117x, "load_tid null");
        }
        return a;
    }

    /* renamed from: b */
    public static synchronized C1688a m32600b(Context context) {
        synchronized (C1689b.class) {
            C1699e.m32535a(C1634a.f11117x, "load_create_tid");
            m32591k(context);
            C1688a a = m32602a(context);
            if (C1688a.m32605a(a)) {
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    return null;
                }
                try {
                    a = m32590l(context);
                } catch (Throwable unused) {
                }
            }
            return a;
        }
    }

    /* renamed from: c */
    public static synchronized String m32599c(Context context) {
        String a;
        synchronized (C1689b.class) {
            C1688a b = m32600b(context);
            a = C1688a.m32605a(b) ? "" : b.m32606a();
        }
        return a;
    }

    /* renamed from: d */
    public static boolean m32598d(Context context) throws Exception {
        C1699e.m32535a(C1634a.f11117x, "reset_tid");
        if (Looper.myLooper() != Looper.getMainLooper()) {
            m32591k(context);
            m32597e(context);
            C1688a aVar = null;
            try {
                aVar = m32590l(context);
            } catch (Throwable unused) {
            }
            return !C1688a.m32605a(aVar);
        }
        throw new Exception("Must be called on worker thread");
    }

    /* renamed from: e */
    public static void m32597e(Context context) {
        C1690c.m32588a(context).m32578g();
    }

    /* renamed from: f */
    public static String m32596f(Context context) {
        m32591k(context);
        return C1696b.m32548a(context).m32547b();
    }

    /* renamed from: g */
    public static String m32595g(Context context) {
        m32591k(context);
        return C1696b.m32548a(context).m32549a();
    }

    /* renamed from: h */
    public static String m32594h(Context context) {
        m32591k(context);
        C1661b.m32699b();
        return C1661b.m32696c();
    }

    /* renamed from: i */
    public static String m32593i(Context context) {
        m32591k(context);
        C1661b.m32699b();
        return C1661b.m32693d();
    }

    /* renamed from: k */
    private static void m32591k(Context context) {
        if (context != null) {
            C1687b.m32612a().m32611a(context);
        }
    }

    /* renamed from: l */
    private static C1688a m32590l(Context context) throws Exception {
        try {
            C1681b a = new C1677c().m32642a(C1685a.m32631a(), context);
            if (a == null) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(a.m32657b());
            C1690c a2 = C1690c.m32588a(context);
            String optString = jSONObject.optString("tid");
            String string = jSONObject.getString(C1690c.f11473d);
            if (!TextUtils.isEmpty(optString) && !TextUtils.isEmpty(string)) {
                a2.m32587a(optString, string);
            }
            return m32601a(context, a2);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: a */
    private static C1688a m32601a(Context context, C1690c cVar) {
        if (cVar == null || cVar.m32580e()) {
            return null;
        }
        return new C1688a(cVar.m32589a(), cVar.m32584b(), cVar.m32576i().longValue());
    }

    /* renamed from: j */
    public static C1688a m32592j(Context context) {
        C1690c a = C1690c.m32588a(context);
        if (a.m32577h()) {
            return null;
        }
        return new C1688a(a.m32589a(), a.m32584b(), a.m32576i().longValue());
    }
}
