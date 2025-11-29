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
    private static final String f3688a = "ICUCompat";

    /* renamed from: b */
    private static Method f3689b;

    /* renamed from: c */
    private static Method f3690c;

    static {
        if (Build.VERSION.SDK_INT < 21) {
            try {
                Class<?> cls = Class.forName("libcore.icu.ICU");
                if (cls != null) {
                    f3689b = cls.getMethod("getScript", String.class);
                    f3690c = cls.getMethod("addLikelySubtags", String.class);
                }
            } catch (Exception e) {
                f3689b = null;
                f3690c = null;
                Log.w(f3688a, e);
            }
        } else if (Build.VERSION.SDK_INT < 24) {
            try {
                f3690c = Class.forName("libcore.icu.ICU").getMethod("addLikelySubtags", Locale.class);
            } catch (Exception e2) {
                throw new IllegalStateException(e2);
            }
        }
    }

    @Nullable
    /* renamed from: a */
    public static String m35405a(Locale locale) {
        if (Build.VERSION.SDK_INT >= 24) {
            return ULocale.addLikelySubtags(ULocale.forLocale(locale)).getScript();
        }
        if (Build.VERSION.SDK_INT >= 21) {
            try {
                return ((Locale) f3690c.invoke(null, locale)).getScript();
            } catch (IllegalAccessException e) {
                Log.w(f3688a, e);
                return locale.getScript();
            } catch (InvocationTargetException e2) {
                Log.w(f3688a, e2);
                return locale.getScript();
            }
        } else {
            String b = m35404b(locale);
            if (b != null) {
                return m35406a(b);
            }
            return null;
        }
    }

    /* renamed from: a */
    private static String m35406a(String str) {
        try {
            if (f3689b != null) {
                return (String) f3689b.invoke(null, str);
            }
        } catch (IllegalAccessException e) {
            Log.w(f3688a, e);
        } catch (InvocationTargetException e2) {
            Log.w(f3688a, e2);
        }
        return null;
    }

    /* renamed from: b */
    private static String m35404b(Locale locale) {
        String locale2 = locale.toString();
        try {
            if (f3690c != null) {
                return (String) f3690c.invoke(null, locale2);
            }
        } catch (IllegalAccessException e) {
            Log.w(f3688a, e);
        } catch (InvocationTargetException e2) {
            Log.w(f3688a, e2);
        }
        return locale2;
    }

    private ICUCompat() {
    }
}
