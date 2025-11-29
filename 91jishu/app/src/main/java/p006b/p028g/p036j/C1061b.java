package p006b.p028g.p036j;

import android.icu.util.ULocale;
import android.os.Build;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Locale;

/* renamed from: b.g.j.b */
/* loaded from: classes.dex */
public final class C1061b {

    /* renamed from: a */
    private static Method f5610a;

    /* renamed from: b */
    private static Method f5611b;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 21) {
            if (i >= 24) {
                return;
            }
            try {
                f5611b = Class.forName("libcore.icu.ICU").getMethod("addLikelySubtags", Locale.class);
                return;
            } catch (Exception e) {
                throw new IllegalStateException(e);
            }
        }
        try {
            Class<?> cls = Class.forName("libcore.icu.ICU");
            f5610a = cls.getMethod("getScript", String.class);
            f5611b = cls.getMethod("addLikelySubtags", String.class);
        } catch (Exception e2) {
            f5610a = null;
            f5611b = null;
            Log.w("ICUCompat", e2);
        }
    }

    /* renamed from: a */
    private static String m21880a(Locale locale) {
        String locale2 = locale.toString();
        try {
            Method method = f5611b;
            if (method != null) {
                return (String) method.invoke(null, locale2);
            }
        } catch (IllegalAccessException | InvocationTargetException e) {
            Log.w("ICUCompat", e);
        }
        return locale2;
    }

    /* renamed from: b */
    private static String m21879b(String str) {
        try {
            Method method = f5610a;
            if (method != null) {
                return (String) method.invoke(null, str);
            }
        } catch (IllegalAccessException | InvocationTargetException e) {
            Log.w("ICUCompat", e);
        }
        return null;
    }

    /* renamed from: c */
    public static String m21878c(Locale locale) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 24) {
            return ULocale.addLikelySubtags(ULocale.forLocale(locale)).getScript();
        }
        if (i >= 21) {
            try {
                return ((Locale) f5611b.invoke(null, locale)).getScript();
            } catch (IllegalAccessException | InvocationTargetException e) {
                Log.w("ICUCompat", e);
                return locale.getScript();
            }
        }
        String m21880a = m21880a(locale);
        if (m21880a == null) {
            return null;
        }
        return m21879b(m21880a);
    }
}
