package p063c.p258p.p259a.p261c;

import android.content.Context;
import android.os.Build;
import p063c.p258p.p259a.p264f.C3225a;

/* renamed from: c.p.a.c.d */
/* loaded from: classes.dex */
public class C3214d {
    /* renamed from: a */
    public static boolean m15862a(Context context) {
        try {
            return m15861b(context, "android.permission.WRITE_EXTERNAL_STORAGE");
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: b */
    private static boolean m15861b(Context context, String str) {
        if (context == null) {
            return false;
        }
        int m15835a = C3225a.m15835a(context);
        if (Build.VERSION.SDK_INT >= 23) {
            if (m15835a >= 23) {
                if (context.checkSelfPermission(str) != 0) {
                    return false;
                }
            } else if (C3213c.m15864a(context, str) != 0) {
                return false;
            }
        } else if (C3213c.m15864a(context, str) != 0) {
            return false;
        }
        return true;
    }

    /* renamed from: c */
    public static boolean m15860c(Context context) {
        try {
            return m15861b(context, "android.permission.READ_PHONE_STATE");
        } catch (Throwable unused) {
            return false;
        }
    }
}
