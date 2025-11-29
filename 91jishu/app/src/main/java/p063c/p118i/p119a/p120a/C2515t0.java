package p063c.p118i.p119a.p120a;

import android.os.Build;
import java.util.HashSet;

/* renamed from: c.i.a.a.t0 */
/* loaded from: classes.dex */
public final class C2515t0 {
    @Deprecated

    /* renamed from: a */
    public static final String f10642a;

    /* renamed from: b */
    private static final HashSet<String> f10643b = new HashSet<>();

    /* renamed from: c */
    private static String f10644c = "goog.exo.core";

    static {
        String str = Build.VERSION.RELEASE;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 57);
        sb.append("ExoPlayerLib/2.13.2 (Linux; Android ");
        sb.append(str);
        sb.append(") ");
        sb.append("ExoPlayerLib/2.13.2");
        f10642a = sb.toString();
    }

    /* renamed from: a */
    public static synchronized void m17054a(String str) {
        synchronized (C2515t0.class) {
            if (f10643b.add(str)) {
                String str2 = f10644c;
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 2 + String.valueOf(str).length());
                sb.append(str2);
                sb.append(", ");
                sb.append(str);
                f10644c = sb.toString();
            }
        }
    }

    /* renamed from: b */
    public static synchronized String m17053b() {
        String str;
        synchronized (C2515t0.class) {
            str = f10644c;
        }
        return str;
    }
}
