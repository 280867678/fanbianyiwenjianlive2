package com.blankj.utilcode.util;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.blankj.utilcode.util.g1;
import java.util.Locale;

/* compiled from: LanguageUtils.java */
/* loaded from: classes.dex */
public class g0 {

    /* renamed from: a  reason: collision with root package name */
    private static final String f3577a = "KEY_LOCALE";

    /* renamed from: b  reason: collision with root package name */
    private static final String f3578b = "VALUE_FOLLOW_SYSTEM";

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LanguageUtils.java */
    /* loaded from: classes.dex */
    public static class a implements g1.b<Boolean> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ boolean f3579a;

        a(boolean z) {
            this.f3579a = z;
        }

        public void a(Boolean bool) {
            if (bool.booleanValue()) {
                g0.c(this.f3579a);
            } else {
                i1.t();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LanguageUtils.java */
    /* loaded from: classes.dex */
    public static class b implements Runnable {
        final /* synthetic */ Locale o0;
        final /* synthetic */ int p0;
        final /* synthetic */ g1.b q0;

        b(Locale locale, int i, g1.b bVar) {
            this.o0 = locale;
            this.p0 = i;
            this.q0 = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            g0.a(this.o0, this.p0 + 1, this.q0);
        }
    }

    private g0() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    public static void b(boolean z) {
        b(null, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(boolean z) {
        if (z) {
            i1.t();
            return;
        }
        for (Activity activity : i1.b()) {
            activity.recreate();
        }
    }

    public static Locale d() {
        return a(Resources.getSystem().getConfiguration());
    }

    public static boolean e() {
        return c() != null;
    }

    public static void a() {
        b(false);
    }

    private static void b(Locale locale, boolean z) {
        if (locale == null) {
            i1.i().a(f3577a, f3578b, true);
        } else {
            i1.i().a(f3577a, c(locale), true);
        }
        if (locale == null) {
            locale = a(Resources.getSystem().getConfiguration());
        }
        a(locale, new a(z));
    }

    public static void a(@NonNull Locale locale) {
        if (locale != null) {
            a(locale, false);
            return;
        }
        throw new NullPointerException("Argument 'locale' of type Locale (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static Locale c() {
        String f = i1.i().f(f3577a);
        if (TextUtils.isEmpty(f) || f3578b.equals(f)) {
            return null;
        }
        return b(f);
    }

    public static void a(@NonNull Locale locale, boolean z) {
        if (locale != null) {
            b(locale, z);
            return;
        }
        throw new NullPointerException("Argument 'locale' of type Locale (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static boolean b(@NonNull Locale locale) {
        if (locale != null) {
            Locale c2 = c();
            if (c2 == null) {
                return false;
            }
            return a(locale, c2);
        }
        throw new NullPointerException("Argument 'locale' of type Locale (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static void a(@NonNull Locale locale, @Nullable g1.b<Boolean> bVar) {
        if (locale != null) {
            a(locale, 0, bVar);
            return;
        }
        throw new NullPointerException("Argument 'destLocale' of type Locale (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    private static String c(Locale locale) {
        String language = locale.getLanguage();
        String country = locale.getCountry();
        return language + "$" + country;
    }

    static void a(Locale locale, int i, g1.b<Boolean> bVar) {
        Resources resources = g1.a().getResources();
        Configuration configuration = resources.getConfiguration();
        Locale a2 = a(configuration);
        a(configuration, locale);
        g1.a().getResources().updateConfiguration(configuration, resources.getDisplayMetrics());
        if (bVar != null) {
            if (a(a2, locale)) {
                bVar.a(true);
            } else if (i < 20) {
                i1.a(new b(locale, i, bVar), 16L);
            } else {
                Log.e("LanguageUtils", "appLocal didn't update.");
                bVar.a(false);
            }
        }
    }

    public static Locale b(Context context) {
        return a(context.getResources().getConfiguration());
    }

    public static Locale b() {
        return b(g1.a());
    }

    private static Locale c(String str) {
        if (!a(str)) {
            return null;
        }
        try {
            int indexOf = str.indexOf("$");
            return new Locale(str.substring(0, indexOf), str.substring(indexOf + 1));
        } catch (Exception unused) {
            return null;
        }
    }

    private static Locale b(String str) {
        Locale c2 = c(str);
        if (c2 == null) {
            Log.e("LanguageUtils", "The string of " + str + " is not in the correct format.");
            i1.i().h(f3577a);
        }
        return c2;
    }

    public static Context a(Context context) {
        Locale b2;
        String f = i1.i().f(f3577a);
        if (TextUtils.isEmpty(f) || f3578b.equals(f) || (b2 = b(f)) == null) {
            return context;
        }
        Resources resources = context.getResources();
        Configuration configuration = resources.getConfiguration();
        a(configuration, b2);
        if (Build.VERSION.SDK_INT >= 17) {
            return context.createConfigurationContext(configuration);
        }
        resources.updateConfiguration(configuration, resources.getDisplayMetrics());
        return context;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(Activity activity) {
        Locale locale;
        String f = i1.i().f(f3577a);
        if (!TextUtils.isEmpty(f)) {
            if (f3578b.equals(f)) {
                locale = a(Resources.getSystem().getConfiguration());
            } else {
                locale = b(f);
            }
            if (locale != null) {
                a(activity, locale);
                a(g1.a(), locale);
            }
        }
    }

    private static void a(Context context, Locale locale) {
        Resources resources = context.getResources();
        Configuration configuration = resources.getConfiguration();
        a(configuration, locale);
        resources.updateConfiguration(configuration, resources.getDisplayMetrics());
    }

    private static boolean a(String str) {
        int i = 0;
        for (char c2 : str.toCharArray()) {
            if (c2 == '$') {
                if (i >= 1) {
                    return false;
                }
                i++;
            }
        }
        return i == 1;
    }

    private static boolean a(Locale locale, Locale locale2) {
        return i1.a((CharSequence) locale2.getLanguage(), (CharSequence) locale.getLanguage()) && i1.a((CharSequence) locale2.getCountry(), (CharSequence) locale.getCountry());
    }

    private static Locale a(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 24) {
            return configuration.getLocales().get(0);
        }
        return configuration.locale;
    }

    private static void a(Configuration configuration, Locale locale) {
        if (Build.VERSION.SDK_INT >= 17) {
            configuration.setLocale(locale);
        } else {
            configuration.locale = locale;
        }
    }
}
