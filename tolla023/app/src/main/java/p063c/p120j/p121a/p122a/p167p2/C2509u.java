package p063c.p120j.p121a.p122a.p167p2;

import android.text.TextUtils;
import android.util.Log;
import java.net.UnknownHostException;
import org.checkerframework.dataflow.qual.Pure;

/* renamed from: c.j.a.a.p2.u */
/* loaded from: classes.dex */
public final class C2509u {

    /* renamed from: a */
    private static int f10532a = 0;

    /* renamed from: b */
    private static boolean f10533b = true;

    @Pure
    /* renamed from: a */
    private static String m18310a(String str, Throwable th) {
        String m18306e = m18306e(th);
        if (!TextUtils.isEmpty(m18306e)) {
            String valueOf = String.valueOf(str);
            String replace = m18306e.replace("\n", "\n  ");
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
    public static void m18309b(String str, String str2) {
        if (f10532a == 0) {
            Log.d(str, str2);
        }
    }

    @Pure
    /* renamed from: c */
    public static void m18308c(String str, String str2) {
        if (f10532a <= 3) {
            Log.e(str, str2);
        }
    }

    @Pure
    /* renamed from: d */
    public static void m18307d(String str, String str2, Throwable th) {
        m18308c(str, m18310a(str2, th));
    }

    @Pure
    /* renamed from: e */
    public static String m18306e(Throwable th) {
        if (th == null) {
            return null;
        }
        return m18304g(th) ? "UnknownHostException (no network)" : !f10533b ? th.getMessage() : Log.getStackTraceString(th).trim().replace("\t", "    ");
    }

    @Pure
    /* renamed from: f */
    public static void m18305f(String str, String str2) {
        if (f10532a <= 1) {
            Log.i(str, str2);
        }
    }

    @Pure
    /* renamed from: g */
    private static boolean m18304g(Throwable th) {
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
    public static void m18303h(String str, String str2) {
        if (f10532a <= 2) {
            Log.w(str, str2);
        }
    }

    @Pure
    /* renamed from: i */
    public static void m18302i(String str, String str2, Throwable th) {
        m18303h(str, m18310a(str2, th));
    }
}
