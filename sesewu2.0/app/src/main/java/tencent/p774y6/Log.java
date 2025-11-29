package tencent.p774y6;

import android.text.TextUtils;
import java.net.UnknownHostException;
import org.checkerframework.dataflow.qual.Pure;

/* renamed from: tencent.y6.u */
/* loaded from: classes.dex */
public final class Log {
    @Pure
    /* renamed from: a */
    public static String m586a(String str, Throwable th) {
        String c = m584c(th);
        if (TextUtils.isEmpty(c)) {
            return str;
        }
        String valueOf = String.valueOf(str);
        String replace = c.replace("\n", "\n  ");
        StringBuilder sb = new StringBuilder(String.valueOf(replace).length() + valueOf.length() + 4);
        sb.append(valueOf);
        sb.append("\n  ");
        sb.append(replace);
        sb.append('\n');
        return sb.toString();
    }

    @Pure
    /* renamed from: b */
    public static void m585b(String str, String str2, Throwable th) {
        android.util.Log.e(str, m586a(str2, th));
    }

    @Pure
    /* renamed from: c */
    public static String m584c(Throwable th) {
        boolean z;
        if (th == null) {
            return null;
        }
        Throwable th2 = th;
        while (true) {
            if (th2 == null) {
                z = false;
                break;
            } else if (th2 instanceof UnknownHostException) {
                z = true;
                break;
            } else {
                th2 = th2.getCause();
            }
        }
        return z ? "UnknownHostException (no network)" : android.util.Log.getStackTraceString(th).trim().replace("\t", "    ");
    }

    @Pure
    /* renamed from: d */
    public static void m583d(String str, String str2, Throwable th) {
        android.util.Log.w(str, m586a(str2, th));
    }
}
