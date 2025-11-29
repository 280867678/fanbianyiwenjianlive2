package p063c.p118i.p119a.p120a.p165p2;

import android.text.TextUtils;
import android.util.Log;
import java.net.UnknownHostException;
import org.checkerframework.dataflow.qual.Pure;

/* renamed from: c.i.a.a.p2.u */
/* loaded from: classes.dex */
public final class C2485u {

    /* renamed from: a */
    private static int f10504a = 0;

    /* renamed from: b */
    private static boolean f10505b = true;

    @Pure
    /* renamed from: a */
    private static String m17303a(String str, Throwable th) {
        String m17299e = m17299e(th);
        if (!TextUtils.isEmpty(m17299e)) {
            String valueOf = String.valueOf(str);
            String replace = m17299e.replace("\n", "\n  ");
            StringBuilder sb = new StringBuilder(valueOf.length() + 4 + String.valueOf(replace).length());
            sb.append(valueOf);
            sb.append("\n  ");
            sb.append(replace);
            sb.append('\n');
            return sb.toString();
        }
        return str;
    }

    @Pure
    /* renamed from: b */
    public static void m17302b(String str, String str2) {
        if (f10504a == 0) {
            Log.d(str, str2);
        }
    }

    @Pure
    /* renamed from: c */
    public static void m17301c(String str, String str2) {
        if (f10504a <= 3) {
            Log.e(str, str2);
        }
    }

    @Pure
    /* renamed from: d */
    public static void m17300d(String str, String str2, Throwable th) {
        m17301c(str, m17303a(str2, th));
    }

    @Pure
    /* renamed from: e */
    public static String m17299e(Throwable th) {
        if (th == null) {
            return null;
        }
        return m17297g(th) ? "UnknownHostException (no network)" : !f10505b ? th.getMessage() : Log.getStackTraceString(th).trim().replace("\t", "    ");
    }

    @Pure
    /* renamed from: f */
    public static void m17298f(String str, String str2) {
        if (f10504a <= 1) {
            Log.i(str, str2);
        }
    }

    @Pure
    /* renamed from: g */
    private static boolean m17297g(Throwable th) {
        while (th != null) {
            if (th instanceof UnknownHostException) {
                return true;
            }
            th = th.getCause();
        }
        return false;
    }

    @Pure
    /* renamed from: h */
    public static void m17296h(String str, String str2) {
        if (f10504a <= 2) {
            Log.w(str, str2);
        }
    }

    @Pure
    /* renamed from: i */
    public static void m17295i(String str, String str2, Throwable th) {
        m17296h(str, m17303a(str2, th));
    }
}
