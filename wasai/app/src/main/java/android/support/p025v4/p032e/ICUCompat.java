package android.support.p025v4.p032e;

import android.os.Build;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Locale;

/* renamed from: android.support.v4.e.a */
/* loaded from: classes.dex */
public final class ICUCompat {

    /* renamed from: a */
    private static Method f2002a;

    /* renamed from: b */
    private static Method f2003b;

    static {
        if (Build.VERSION.SDK_INT >= 21) {
            try {
                f2003b = Class.forName("libcore.icu.ICU").getMethod("addLikelySubtags", Locale.class);
            } catch (Exception e) {
                throw new IllegalStateException(e);
            }
        } else {
            try {
                Class<?> cls = Class.forName("libcore.icu.ICU");
                if (cls != null) {
                    f2002a = cls.getMethod("getScript", String.class);
                    f2003b = cls.getMethod("addLikelySubtags", String.class);
                }
            } catch (Exception e2) {
                f2002a = null;
                f2003b = null;
                Log.w("ICUCompat", e2);
            }
        }
    }

    /* renamed from: a */
    public static String m24348a(Locale locale) {
        if (Build.VERSION.SDK_INT >= 21) {
            try {
                return ((Locale) f2003b.invoke(null, locale)).getScript();
            } catch (IllegalAccessException e) {
                Log.w("ICUCompat", e);
                return locale.getScript();
            } catch (InvocationTargetException e2) {
                Log.w("ICUCompat", e2);
                return locale.getScript();
            }
        } else {
            String b = m24347b(locale);
            if (b != null) {
                return m24349a(b);
            }
            return null;
        }
    }

    /* renamed from: a */
    private static String m24349a(String str) {
        try {
            if (f2002a != null) {
                return (String) f2002a.invoke(null, str);
            }
        } catch (IllegalAccessException e) {
            Log.w("ICUCompat", e);
        } catch (InvocationTargetException e2) {
            Log.w("ICUCompat", e2);
        }
        return null;
    }

    /* renamed from: b */
    private static String m24347b(Locale locale) {
        String locale2 = locale.toString();
        try {
            if (f2003b != null) {
                return (String) f2003b.invoke(null, locale2);
            }
        } catch (IllegalAccessException e) {
            Log.w("ICUCompat", e);
        } catch (InvocationTargetException e2) {
            Log.w("ICUCompat", e2);
        }
        return locale2;
    }
}
