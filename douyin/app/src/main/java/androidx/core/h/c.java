package androidx.core.h;

import android.icu.util.ULocale;
import android.os.Build;
import android.util.Log;
import androidx.annotation.Nullable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Locale;

/* compiled from: ICUCompat.java */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private static final String f944a = "ICUCompat";

    /* renamed from: b  reason: collision with root package name */
    private static Method f945b;

    /* renamed from: c  reason: collision with root package name */
    private static Method f946c;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i < 21) {
            try {
                Class<?> cls = Class.forName("libcore.icu.ICU");
                if (cls != null) {
                    f945b = cls.getMethod("getScript", String.class);
                    f946c = cls.getMethod("addLikelySubtags", String.class);
                }
            } catch (Exception e) {
                f945b = null;
                f946c = null;
                Log.w(f944a, e);
            }
        } else if (i < 24) {
            try {
                f946c = Class.forName("libcore.icu.ICU").getMethod("addLikelySubtags", Locale.class);
            } catch (Exception e2) {
                throw new IllegalStateException(e2);
            }
        }
    }

    private c() {
    }

    private static String a(String str) {
        try {
            if (f945b != null) {
                return (String) f945b.invoke(null, str);
            }
        } catch (IllegalAccessException e) {
            Log.w(f944a, e);
        } catch (InvocationTargetException e2) {
            Log.w(f944a, e2);
        }
        return null;
    }

    @Nullable
    public static String b(Locale locale) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 24) {
            return ULocale.addLikelySubtags(ULocale.forLocale(locale)).getScript();
        }
        if (i >= 21) {
            try {
                return ((Locale) f946c.invoke(null, locale)).getScript();
            } catch (IllegalAccessException e) {
                Log.w(f944a, e);
                return locale.getScript();
            } catch (InvocationTargetException e2) {
                Log.w(f944a, e2);
                return locale.getScript();
            }
        } else {
            String a2 = a(locale);
            if (a2 != null) {
                return a(a2);
            }
            return null;
        }
    }

    private static String a(Locale locale) {
        String locale2 = locale.toString();
        try {
            if (f946c != null) {
                return (String) f946c.invoke(null, locale2);
            }
        } catch (IllegalAccessException e) {
            Log.w(f944a, e);
        } catch (InvocationTargetException e2) {
            Log.w(f944a, e2);
        }
        return locale2;
    }
}
