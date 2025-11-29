package androidx.core.text;

import android.icu.util.ULocale;
import android.os.Build;
import android.util.Log;
import androidx.annotation.Nullable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Locale;

/* renamed from: androidx.core.text.c */
/* loaded from: classes.dex */
public final class ICUCompat {

    /* renamed from: a */
    private static final String f5068a = "ICUCompat";

    /* renamed from: b */
    private static Method f5069b;

    /* renamed from: c */
    private static Method f5070c;

    static {
        if (Build.VERSION.SDK_INT < 21) {
            try {
                Class<?> cls = Class.forName("libcore.icu.ICU");
                if (cls != null) {
                    f5069b = cls.getMethod("getScript", String.class);
                    f5070c = cls.getMethod("addLikelySubtags", String.class);
                }
            } catch (Exception e) {
                f5069b = null;
                f5070c = null;
                Log.w(f5068a, e);
            }
        } else if (Build.VERSION.SDK_INT < 24) {
            try {
                f5070c = Class.forName("libcore.icu.ICU").getMethod("addLikelySubtags", Locale.class);
            } catch (Exception e2) {
                throw new IllegalStateException(e2);
            }
        }
    }

    @Nullable
    /* renamed from: a */
    public static String m39173a(Locale locale) {
        if (Build.VERSION.SDK_INT >= 24) {
            return ULocale.addLikelySubtags(ULocale.forLocale(locale)).getScript();
        }
        if (Build.VERSION.SDK_INT >= 21) {
            try {
                return ((Locale) f5070c.invoke(null, locale)).getScript();
            } catch (IllegalAccessException e) {
                Log.w(f5068a, e);
                return locale.getScript();
            } catch (InvocationTargetException e2) {
                Log.w(f5068a, e2);
                return locale.getScript();
            }
        } else {
            String b = m39172b(locale);
            if (b != null) {
                return m39174a(b);
            }
            return null;
        }
    }

    /* renamed from: a */
    private static String m39174a(String str) {
        try {
            if (f5069b != null) {
                return (String) f5069b.invoke(null, str);
            }
        } catch (IllegalAccessException e) {
            Log.w(f5068a, e);
        } catch (InvocationTargetException e2) {
            Log.w(f5068a, e2);
        }
        return null;
    }

    /* renamed from: b */
    private static String m39172b(Locale locale) {
        String locale2 = locale.toString();
        try {
            if (f5070c != null) {
                return (String) f5070c.invoke(null, locale2);
            }
        } catch (IllegalAccessException e) {
            Log.w(f5068a, e);
        } catch (InvocationTargetException e2) {
            Log.w(f5068a, e2);
        }
        return locale2;
    }

    private ICUCompat() {
    }
}
