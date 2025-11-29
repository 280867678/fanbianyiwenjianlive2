package p006b.p028g.p036j;

import android.icu.util.ULocale;
import android.os.Build;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Locale;

/* renamed from: b.g.j.b */
/* loaded from: classes.dex */
public final class C1069b {

    /* renamed from: a */
    private static Method f5595a;

    /* renamed from: b */
    private static Method f5596b;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 21) {
            if (i >= 24) {
                return;
            }
            try {
                f5596b = Class.forName("libcore.icu.ICU").getMethod("addLikelySubtags", Locale.class);
                return;
            } catch (Exception e) {
                throw new IllegalStateException(e);
            }
        }
        try {
            Class<?> cls = Class.forName("libcore.icu.ICU");
            f5595a = cls.getMethod("getScript", String.class);
            f5596b = cls.getMethod("addLikelySubtags", String.class);
        } catch (Exception e2) {
            f5595a = null;
            f5596b = null;
            Log.w("ICUCompat", e2);
        }
    }

    /* renamed from: a */
    private static String m22925a(Locale locale) {
        String locale2 = locale.toString();
        try {
            Method method = f5596b;
            if (method != null) {
                return (String) method.invoke(null, locale2);
            }
        } catch (IllegalAccessException | InvocationTargetException e) {
            Log.w("ICUCompat", e);
        }
        return locale2;
    }

    /* renamed from: b */
    private static String m22924b(String str) {
        try {
            Method method = f5595a;
            if (method != null) {
                return (String) method.invoke(null, str);
            }
        } catch (IllegalAccessException | InvocationTargetException e) {
            Log.w("ICUCompat", e);
        }
        return null;
    }

    /* renamed from: c */
    public static String m22923c(Locale locale) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 24) {
            return ULocale.addLikelySubtags(ULocale.forLocale(locale)).getScript();
        }
        if (i >= 21) {
            try {
                return ((Locale) f5596b.invoke(null, locale)).getScript();
            } catch (IllegalAccessException | InvocationTargetException e) {
                Log.w("ICUCompat", e);
                return locale.getScript();
            }
        }
        String m22925a = m22925a(locale);
        if (m22925a == null) {
            return null;
        }
        return m22924b(m22925a);
    }
}
