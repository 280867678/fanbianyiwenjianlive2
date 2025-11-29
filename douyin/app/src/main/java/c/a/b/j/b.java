package c.a.b.j;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import c.a.b.h.f.c;
import c.a.b.i.a;
import com.alipay.sdk.util.e;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class b {
    private static void a(Context context) {
        if (context != null) {
            c.a.b.i.b.d().a(context);
        }
    }

    private static a b(Context context) throws Exception {
        try {
            c.a.b.h.b a2 = new c().a(a.d(), context);
            if (a2 != null) {
                JSONObject jSONObject = new JSONObject(a2.b());
                c a3 = c.a(context);
                String optString = jSONObject.optString("tid");
                String string = jSONObject.getString(c.j);
                if (!TextUtils.isEmpty(optString) && !TextUtils.isEmpty(string)) {
                    a3.a(optString, string);
                }
                return a(context, a3);
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public static void c(Context context) {
        c.a(context).g();
    }

    public static String d(Context context) {
        a(context);
        return com.alipay.sdk.util.b.a(context).b();
    }

    public static String e(Context context) {
        a(context);
        return com.alipay.sdk.util.b.a(context).a();
    }

    public static synchronized String f(Context context) {
        String a2;
        synchronized (b.class) {
            a j = j(context);
            a2 = a.a(j) ? "" : j.a();
        }
        return a2;
    }

    public static String g(Context context) {
        a(context);
        c.a.b.d.b.b();
        return c.a.b.d.b.c();
    }

    public static String h(Context context) {
        a(context);
        c.a.b.d.b.b();
        return c.a.b.d.b.d();
    }

    public static a i(Context context) {
        c a2 = c.a(context);
        if (a2.h()) {
            return null;
        }
        return new a(a2.a(), a2.b(), a2.i().longValue());
    }

    public static synchronized a j(Context context) {
        synchronized (b.class) {
            e.a(c.a.b.c.a.x, "load_create_tid");
            a(context);
            a k = k(context);
            if (a.a(k)) {
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    return null;
                }
                try {
                    k = b(context);
                } catch (Throwable unused) {
                }
            }
            return k;
        }
    }

    public static a k(Context context) {
        a(context);
        a a2 = a(context, c.a(context));
        if (a2 == null) {
            e.a(c.a.b.c.a.x, "load_tid null");
        }
        return a2;
    }

    public static boolean l(Context context) throws Exception {
        e.a(c.a.b.c.a.x, "reset_tid");
        if (Looper.myLooper() != Looper.getMainLooper()) {
            a(context);
            c(context);
            a aVar = null;
            try {
                aVar = b(context);
            } catch (Throwable unused) {
            }
            return !a.a(aVar);
        }
        throw new Exception("Must be called on worker thread");
    }

    private static a a(Context context, c cVar) {
        if (cVar == null || cVar.e()) {
            return null;
        }
        return new a(cVar.a(), cVar.b(), cVar.i().longValue());
    }
}
