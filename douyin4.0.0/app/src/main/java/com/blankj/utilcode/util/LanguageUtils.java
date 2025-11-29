package com.blankj.utilcode.util;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import androidx.annotation.NonNull;
import java.lang.reflect.Field;
import java.util.Locale;

/* renamed from: com.blankj.utilcode.util.af */
/* loaded from: classes.dex */
public class LanguageUtils {

    /* renamed from: a */
    private static final String f12589a = "KEY_LOCALE";

    /* renamed from: b */
    private static final String f12590b = "VALUE_FOLLOW_SYSTEM";

    private LanguageUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static void m30773a() {
        if (!m30762b()) {
            m30764a(Resources.getSystem().getConfiguration().locale, "", true, false);
        }
    }

    /* renamed from: a */
    public static void m30770a(Class<? extends Activity> cls) {
        m30766a(Resources.getSystem().getConfiguration().locale, cls, true, true);
    }

    /* renamed from: a */
    public static void m30769a(String str) {
        m30764a(Resources.getSystem().getConfiguration().locale, str, true, true);
    }

    /* renamed from: a */
    public static void m30768a(@NonNull Locale locale) {
        if (locale == null) {
            throw new NullPointerException("Argument 'locale' of type Locale (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (!m30760b(locale)) {
            m30764a(locale, "", false, false);
        }
    }

    /* renamed from: a */
    public static void m30767a(@NonNull Locale locale, Class<? extends Activity> cls) {
        if (locale != null) {
            m30766a(locale, cls, false, true);
            return;
        }
        throw new NullPointerException("Argument 'locale' of type Locale (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    public static void m30765a(@NonNull Locale locale, String str) {
        if (locale != null) {
            m30764a(locale, str, false, true);
            return;
        }
        throw new NullPointerException("Argument 'locale' of type Locale (#0 out of 2, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: a */
    private static void m30766a(@NonNull Locale locale, Class<? extends Activity> cls, boolean z, boolean z2) {
        if (locale == null) {
            throw new NullPointerException("Argument 'locale' of type Locale (#0 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (cls == null) {
            m30764a(locale, "", z, z2);
        } else {
            m30764a(locale, cls.getName(), z, z2);
        }
    }

    /* renamed from: a */
    private static void m30764a(@NonNull Locale locale, String str, boolean z, boolean z2) {
        if (locale != null) {
            if (z) {
                UtilsBridge.m29847u().m30413a(f12589a, f12590b);
            } else {
                UtilsBridge.m29847u().m30413a(f12589a, m30758c(locale));
            }
            m30771a(C1973bg.m29992a(), locale);
            if (z2) {
                Intent intent = new Intent();
                if (TextUtils.isEmpty(str)) {
                    str = UtilsBridge.m29884e();
                }
                intent.setComponent(new ComponentName(C1973bg.m29992a(), str));
                intent.addFlags(335577088);
                C1973bg.m29992a().startActivity(intent);
                return;
            }
            return;
        }
        throw new NullPointerException("Argument 'locale' of type Locale (#0 out of 4, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: b */
    public static boolean m30762b() {
        return f12590b.equals(UtilsBridge.m29847u().m30405b(f12589a));
    }

    /* renamed from: c */
    public static boolean m30759c() {
        return !TextUtils.isEmpty(UtilsBridge.m29847u().m30405b(f12589a));
    }

    /* renamed from: b */
    public static boolean m30760b(Locale locale) {
        Locale b;
        String b2 = UtilsBridge.m29847u().m30405b(f12589a);
        if (!TextUtils.isEmpty(b2) && !f12590b.equals(b2) && (b = m30761b(b2)) != null) {
            return m30763a(b, locale);
        }
        return false;
    }

    /* renamed from: d */
    public static Locale m30757d() {
        return C1973bg.m29992a().getResources().getConfiguration().locale;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m30772a(@NonNull Activity activity) {
        if (activity != null) {
            String b = UtilsBridge.m29847u().m30405b(f12589a);
            if (!TextUtils.isEmpty(b)) {
                if (f12590b.equals(b)) {
                    Locale locale = Resources.getSystem().getConfiguration().locale;
                    m30771a(C1973bg.m29992a(), locale);
                    m30771a(activity, locale);
                    return;
                }
                Locale b2 = m30761b(b);
                if (b2 != null) {
                    m30771a(C1973bg.m29992a(), b2);
                    m30771a(activity, b2);
                    return;
                }
                return;
            }
            return;
        }
        throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
    }

    /* renamed from: c */
    private static String m30758c(Locale locale) {
        String language = locale.getLanguage();
        String country = locale.getCountry();
        return language + "$" + country;
    }

    /* renamed from: b */
    private static Locale m30761b(String str) {
        String[] split = str.split("\\$");
        if (split.length == 2) {
            return new Locale(split[0], split[1]);
        }
        Log.e("LanguageUtils", "The string of " + str + " is not in the correct format.");
        return null;
    }

    /* renamed from: a */
    private static void m30771a(Context context, Locale locale) {
        Resources resources = context.getResources();
        Configuration configuration = resources.getConfiguration();
        if (!m30763a(configuration.locale, locale)) {
            DisplayMetrics displayMetrics = resources.getDisplayMetrics();
            if (Build.VERSION.SDK_INT >= 17) {
                configuration.setLocale(locale);
                if (context instanceof Application) {
                    Context createConfigurationContext = context.createConfigurationContext(configuration);
                    try {
                        Field declaredField = ContextWrapper.class.getDeclaredField("mBase");
                        declaredField.setAccessible(true);
                        declaredField.set(context, createConfigurationContext);
                    } catch (Exception unused) {
                    }
                }
            } else {
                configuration.locale = locale;
            }
            resources.updateConfiguration(configuration, displayMetrics);
        }
    }

    /* renamed from: a */
    private static boolean m30763a(Locale locale, Locale locale2) {
        return UtilsBridge.m29928a((CharSequence) locale2.getLanguage(), (CharSequence) locale.getLanguage()) && UtilsBridge.m29928a((CharSequence) locale2.getCountry(), (CharSequence) locale.getCountry());
    }
}
