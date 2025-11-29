package p063c.p118i.p119a.p120a.p165p2;

import android.text.TextUtils;
import android.util.Log;
import java.net.UnknownHostException;
import org.checkerframework.dataflow.qual.Pure;

/* renamed from: c.i.a.a.p2.u */
/* loaded from: classes.dex */
public final class C2467u {

    /* renamed from: a */
    private static int f10498a = 0;

    /* renamed from: b */
    private static boolean f10499b = true;

    @Pure
    /* renamed from: a */
    private static String m12047a(String str, Throwable th) {
        String m12051e = m12051e(th);
        if (!TextUtils.isEmpty(m12051e)) {
            String valueOf = String.valueOf(str);
            String replace = m12051e.replace("\n", "\n  ");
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
    public static void m12048b(String str, String str2) {
        if (f10498a == 0) {
            Log.d(str, str2);
        }
    }

    @Pure
    /* renamed from: c */
    public static void m12049c(String str, String str2) {
        if (f10498a <= 3) {
            Log.e(str, str2);
        }
    }

    @Pure
    /* renamed from: d */
    public static void m12050d(String str, String str2, Throwable th) {
        m12049c(str, m12047a(str2, th));
    }

    @Pure
    /* renamed from: e */
    public static String m12051e(Throwable th) {
        if (th == null) {
            return null;
        }
        return m12053g(th) ? "UnknownHostException (no network)" : !f10499b ? th.getMessage() : Log.getStackTraceString(th).trim().replace("\t", "    ");
    }

    @Pure
    /* renamed from: f */
    public static void m12052f(String str, String str2) {
        if (f10498a <= 1) {
            Log.i(str, str2);
        }
    }

    @Pure
    /* renamed from: g */
    private static boolean m12053g(Throwable th) {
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
    public static void m12054h(String str, String str2) {
        if (f10498a <= 2) {
            Log.w(str, str2);
        }
    }

    @Pure
    /* renamed from: i */
    public static void m12055i(String str, String str2, Throwable th) {
        m12054h(str, m12047a(str2, th));
    }
}
