package androidx.core.text;

import android.icu.util.ULocale;
import android.os.Build;
import android.util.Log;
import androidx.annotation.Nullable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Locale;

/* loaded from: classes.dex */
public final class ICUCompat {

    /* renamed from: a */
    public static Method f3467a;

    /* renamed from: b */
    public static Method f3468b;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i < 21) {
            try {
                Class<?> cls = Class.forName("libcore.icu.ICU");
                if (cls != null) {
                    f3467a = cls.getMethod("getScript", String.class);
                    f3468b = cls.getMethod("addLikelySubtags", String.class);
                }
            } catch (Exception e) {
                f3467a = null;
                f3468b = null;
                Log.w("ICUCompat", e);
            }
        } else if (i < 24) {
            try {
                f3468b = Class.forName("libcore.icu.ICU").getMethod("addLikelySubtags", Locale.class);
            } catch (Exception e2) {
                throw new IllegalStateException(e2);
            }
        }
    }

    /* renamed from: a */
    public static String m39817a(String str) {
        try {
            if (f3467a != null) {
                return (String) f3467a.invoke(null, str);
            }
        } catch (IllegalAccessException e) {
            Log.w("ICUCompat", e);
        } catch (InvocationTargetException e2) {
            Log.w("ICUCompat", e2);
        }
        return null;
    }

    @Nullable
    /* renamed from: b */
    public static String m39815b(Locale locale) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 24) {
            return ULocale.addLikelySubtags(ULocale.forLocale(locale)).getScript();
        }
        if (i >= 21) {
            try {
                return ((Locale) f3468b.invoke(null, locale)).getScript();
            } catch (IllegalAccessException e) {
                Log.w("ICUCompat", e);
                return locale.getScript();
            } catch (InvocationTargetException e2) {
                Log.w("ICUCompat", e2);
                return locale.getScript();
            }
        } else {
            String a = m39816a(locale);
            if (a != null) {
                return m39817a(a);
            }
            return null;
        }
    }

    /* renamed from: a */
    public static String m39816a(Locale locale) {
        String locale2 = locale.toString();
        try {
            if (f3468b != null) {
                return (String) f3468b.invoke(null, locale2);
            }
        } catch (IllegalAccessException e) {
            Log.w("ICUCompat", e);
        } catch (InvocationTargetException e2) {
            Log.w("ICUCompat", e2);
        }
        return locale2;
    }
}
