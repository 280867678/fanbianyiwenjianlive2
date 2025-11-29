package a.b.v.k;

import a.b.a.h0;
import android.os.Build;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Locale;

/* compiled from: ICUCompat.java */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private static final String f523a = "ICUCompat";

    /* renamed from: b  reason: collision with root package name */
    private static Method f524b;

    /* renamed from: c  reason: collision with root package name */
    private static Method f525c;

    static {
        if (Build.VERSION.SDK_INT >= 21) {
            try {
                f525c = Class.forName("libcore.icu.ICU").getMethod("addLikelySubtags", Locale.class);
            } catch (Exception e2) {
                throw new IllegalStateException(e2);
            }
        } else {
            try {
                Class<?> cls = Class.forName("libcore.icu.ICU");
                if (cls != null) {
                    f524b = cls.getMethod("getScript", String.class);
                    f525c = cls.getMethod("addLikelySubtags", String.class);
                }
            } catch (Exception e3) {
                f524b = null;
                f525c = null;
                Log.w(f523a, e3);
            }
        }
    }

    private c() {
    }

    private static String a(String str) {
        try {
            if (f524b != null) {
                return (String) f524b.invoke(null, str);
            }
        } catch (IllegalAccessException e2) {
            Log.w(f523a, e2);
        } catch (InvocationTargetException e3) {
            Log.w(f523a, e3);
        }
        return null;
    }

    @h0
    public static String b(Locale locale) {
        if (Build.VERSION.SDK_INT >= 21) {
            try {
                return ((Locale) f525c.invoke(null, locale)).getScript();
            } catch (IllegalAccessException e2) {
                Log.w(f523a, e2);
                return locale.getScript();
            } catch (InvocationTargetException e3) {
                Log.w(f523a, e3);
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
            if (f525c != null) {
                return (String) f525c.invoke(null, locale2);
            }
        } catch (IllegalAccessException e2) {
            Log.w(f523a, e2);
        } catch (InvocationTargetException e3) {
            Log.w(f523a, e3);
        }
        return locale2;
    }
}
