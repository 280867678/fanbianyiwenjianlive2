package com.one.tomato.utils;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.LocaleList;
import android.support.annotation.RequiresApi;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LanguageSwithUtils.kt */
public final class LanguageSwithUtils {
    public static final LanguageSwithUtils INSTANCE = new LanguageSwithUtils();

    private LanguageSwithUtils() {
    }

    public final void changeAppLanguage(Context context, Locale locale, boolean z) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(locale, "locale");
        Resources resources = context.getResources();
        Intrinsics.checkExpressionValueIsNotNull(resources, "resources");
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        Configuration configuration = resources.getConfiguration();
        int i = Build.VERSION.SDK_INT;
        if (i >= 24) {
            configuration.setLocale(locale);
            Intrinsics.checkExpressionValueIsNotNull(configuration, "configuration");
            configuration.setLocales(new LocaleList(locale));
            context.createConfigurationContext(configuration);
        } else if (i >= 17) {
            configuration.setLocale(locale);
        } else {
            configuration.locale = locale;
        }
        resources.updateConfiguration(configuration, displayMetrics);
        if (z) {
            saveLanguageSetting(locale);
        }
    }

    @RequiresApi(24)
    private final Context createConfigurationResources(Context context) {
        Resources resources;
        if (context == null || (resources = context.getResources()) == null) {
            return context;
        }
        Configuration configuration = resources.getConfiguration();
        Locale appLocale = getAppLocale(context);
        String string = PreferencesUtil.getInstance(context).getString("language_lan");
        String string2 = PreferencesUtil.getInstance(context).getString("language_country");
        if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2)) {
            Intrinsics.checkExpressionValueIsNotNull(string, "spLanguage");
            Intrinsics.checkExpressionValueIsNotNull(string2, "spCountry");
            if (!isSameLocal(appLocale, string, string2)) {
                appLocale = new Locale(string, string2);
            }
        }
        configuration.setLocale(appLocale);
        Intrinsics.checkExpressionValueIsNotNull(configuration, "configuration");
        configuration.setLocales(new LocaleList(appLocale));
        Context createConfigurationContext = context.createConfigurationContext(configuration);
        Intrinsics.checkExpressionValueIsNotNull(createConfigurationContext, "context.createConfigurationContext(configuration)");
        return createConfigurationContext;
    }

    public final void setConfiguration(Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Locale appLocale = getAppLocale(context);
        String string = PreferencesUtil.getInstance(context).getString("language_lan");
        String string2 = PreferencesUtil.getInstance(context).getString("language_country");
        if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2)) {
            Intrinsics.checkExpressionValueIsNotNull(string, "spLanguage");
            Intrinsics.checkExpressionValueIsNotNull(string2, "spCountry");
            if (!isSameLocal(appLocale, string, string2)) {
                appLocale = new Locale(string, string2);
            }
        }
        Resources resources = context.getResources();
        Intrinsics.checkExpressionValueIsNotNull(resources, "context.resources");
        Configuration configuration = resources.getConfiguration();
        if (Build.VERSION.SDK_INT >= 17) {
            configuration.setLocale(appLocale);
        } else {
            configuration.locale = appLocale;
        }
        Resources resources2 = context.getResources();
        Intrinsics.checkExpressionValueIsNotNull(resources2, "resources");
        resources2.updateConfiguration(configuration, resources2.getDisplayMetrics());
    }

    public final Context attachBaseContext(Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        if (Build.VERSION.SDK_INT >= 24) {
            return createConfigurationResources(context);
        }
        setConfiguration(context);
        return context;
    }

    public final boolean isSameWithSetting(Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Locale appLocale = getAppLocale(context);
        String str = null;
        String language = appLocale != null ? appLocale.getLanguage() : null;
        if (appLocale != null) {
            str = appLocale.getCountry();
        }
        return Intrinsics.areEqual(language, PreferencesUtil.getInstance(context).getString("language_lan")) && Intrinsics.areEqual(str, PreferencesUtil.getInstance(context).getString("language_country"));
    }

    public final boolean isSameLocal(Locale locale, String str, String str2) {
        Intrinsics.checkParameterIsNotNull(str, "sp_language");
        Intrinsics.checkParameterIsNotNull(str2, "sp_country");
        String str3 = null;
        String language = locale != null ? locale.getLanguage() : null;
        if (locale != null) {
            str3 = locale.getCountry();
        }
        return Intrinsics.areEqual(language, str) && Intrinsics.areEqual(str3, str2);
    }

    public final Locale getAppLocale(Context context) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Resources resources = context.getResources();
        if (resources == null) {
            return null;
        }
        Configuration configuration = resources.getConfiguration();
        if (Build.VERSION.SDK_INT < 24) {
            return configuration.locale;
        }
        Intrinsics.checkExpressionValueIsNotNull(configuration, "configuration");
        return configuration.getLocales().get(0);
    }

    public final void saveLanguageSetting(Locale locale) {
        Intrinsics.checkParameterIsNotNull(locale, "locale");
        PreferencesUtil.getInstance().putString("language_lan", locale.getLanguage());
        PreferencesUtil.getInstance().putString("language_country", locale.getCountry());
    }
}
