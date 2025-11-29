package p063c.p120j.p121a.p122a;

import android.os.Build;
import java.util.HashSet;

/* renamed from: c.j.a.a.t0 */
/* loaded from: classes.dex */
public final class C2539t0 {
    @Deprecated

    /* renamed from: a */
    public static final String f10670a;

    /* renamed from: b */
    private static final HashSet<String> f10671b = new HashSet<>();

    /* renamed from: c */
    private static String f10672c = "goog.exo.core";

    static {
        String str = Build.VERSION.RELEASE;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 57);
        sb.append("ExoPlayerLib/2.13.2 (Linux; Android ");
        sb.append(str);
        sb.append(") ");
        sb.append("ExoPlayerLib/2.13.2");
        f10670a = sb.toString();
    }

    /* renamed from: a */
    public static synchronized void m18061a(String str) {
        synchronized (C2539t0.class) {
            if (f10671b.add(str)) {
                String str2 = f10672c;
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 2 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(", ");
                sb.append(str);
                f10672c = sb.toString();
            }
        }
    }

    /* renamed from: b */
    public static synchronized String m18060b() {
        String str;
        synchronized (C2539t0.class) {
            str = f10672c;
        }
        return str;
    }
}
