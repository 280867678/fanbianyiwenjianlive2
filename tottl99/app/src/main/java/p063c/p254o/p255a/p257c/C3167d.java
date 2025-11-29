package p063c.p254o.p255a.p257c;

import android.content.Context;
import android.os.Build;
import p063c.p254o.p255a.p260f.C3178a;

/* renamed from: c.o.a.c.d */
/* loaded from: classes.dex */
public class C3167d {
    /* renamed from: a */
    public static boolean m14905a(Context context) {
        try {
            return m14906b(context, "android.permission.WRITE_EXTERNAL_STORAGE");
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: b */
    private static boolean m14906b(Context context, String str) {
        if (context == null) {
            return false;
        }
        int m14932a = C3178a.m14932a(context);
        if (Build.VERSION.SDK_INT >= 23) {
            if (m14932a >= 23) {
                if (context.checkSelfPermission(str) != 0) {
                    return false;
                }
            } else if (C3166c.m14903a(context, str) != 0) {
                return false;
            }
        } else if (C3166c.m14903a(context, str) != 0) {
            return false;
        }
        return true;
    }

    /* renamed from: c */
    public static boolean m14907c(Context context) {
        try {
            return m14906b(context, "android.permission.READ_PHONE_STATE");
        } catch (Throwable unused) {
            return false;
        }
    }
}
