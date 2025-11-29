package p063c.p254o.p261b.p262a.p263a;

import android.os.Build;

/* renamed from: c.o.b.a.a.c */
/* loaded from: classes.dex */
public class C3211c {
    /* renamed from: a */
    public static boolean m14802a() {
        if (Build.VERSION.SDK_INT < 29) {
            String str = Build.VERSION.CODENAME;
            return str.length() == 1 && str.charAt(0) >= 'Q' && str.charAt(0) <= 'Z';
        }
        return true;
    }
}
