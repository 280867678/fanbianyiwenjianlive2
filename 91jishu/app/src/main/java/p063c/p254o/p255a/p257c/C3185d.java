package p063c.p254o.p255a.p257c;

import android.content.Context;
import android.os.Build;
import p063c.p254o.p255a.p260f.C3196a;

/* renamed from: c.o.a.c.d */
/* loaded from: classes.dex */
public class C3185d {
    /* renamed from: a */
    public static boolean m14875a(Context context) {
        try {
            return m14874b(context, "android.permission.WRITE_EXTERNAL_STORAGE");
        } catch (Throwable unused) {
            return false;
        }
    }

    /* renamed from: b */
    private static boolean m14874b(Context context, String str) {
        if (context == null) {
            return false;
        }
        int m14848a = C3196a.m14848a(context);
        if (Build.VERSION.SDK_INT >= 23) {
            if (m14848a >= 23) {
                if (context.checkSelfPermission(str) != 0) {
                    return false;
                }
            } else if (C3184c.m14877a(context, str) != 0) {
                return false;
            }
        } else if (C3184c.m14877a(context, str) != 0) {
            return false;
        }
        return true;
    }

    /* renamed from: c */
    public static boolean m14873c(Context context) {
        try {
            return m14874b(context, "android.permission.READ_PHONE_STATE");
        } catch (Throwable unused) {
            return false;
        }
    }
}
