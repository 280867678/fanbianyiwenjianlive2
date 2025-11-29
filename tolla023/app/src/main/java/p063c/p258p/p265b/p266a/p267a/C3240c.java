package p063c.p258p.p265b.p266a.p267a;

import android.os.Build;

/* renamed from: c.p.b.a.a.c */
/* loaded from: classes.dex */
public class C3240c {
    /* renamed from: a */
    public static boolean m15789a() {
        if (Build.VERSION.SDK_INT < 29) {
            String str = Build.VERSION.CODENAME;
            return str.length() == 1 && str.charAt(0) >= 'Q' && str.charAt(0) <= 'Z';
        }
        return true;
    }
}
