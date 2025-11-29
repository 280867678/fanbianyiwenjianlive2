package p063c.p118i.p119a.p120a;

import android.os.Build;
import java.util.HashSet;

/* renamed from: c.i.a.a.t0 */
/* loaded from: classes.dex */
public final class C2497t0 {
    @Deprecated

    /* renamed from: a */
    public static final String f10636a;

    /* renamed from: b */
    private static final HashSet<String> f10637b = new HashSet<>();

    /* renamed from: c */
    private static String f10638c = "goog.exo.core";

    static {
        String str = Build.VERSION.RELEASE;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 57);
        sb.append("ExoPlayerLib/2.13.2 (Linux; Android ");
        sb.append(str);
        sb.append(") ");
        sb.append("ExoPlayerLib/2.13.2");
        f10636a = sb.toString();
    }

    /* renamed from: a */
    public static synchronized void m12341a(String str) {
        synchronized (C2497t0.class) {
            if (f10637b.add(str)) {
                String str2 = f10638c;
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 2 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(", ");
                sb.append(str);
                f10638c = sb.toString();
            }
        }
    }

    /* renamed from: b */
    public static synchronized String m12342b() {
        String str;
        synchronized (C2497t0.class) {
            str = f10638c;
        }
        return str;
    }
}
