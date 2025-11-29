package com.slzhibo.library.utils.language;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.LocaleList;
import java.util.Locale;
import p067e.blankj.utilcode.util.SPUtils;
import org1.greenrobot.eventbus.EventBus;

/* loaded from: classes2.dex */
public class MultiLanguageUtil {
    public static final String SAVE_LANGUAGE = "MultiLanguageSave";
    public static final String TAG = "MultiLanguageUtil";

    /* loaded from: classes2.dex */
    public static class SingletonHolder {
        public static final MultiLanguageUtil INSTANCE = new MultiLanguageUtil();
    }

    @TargetApi(24)
    public static Context createConfigurationResources(Context context) {
        Configuration configuration = context.getResources().getConfiguration();
        configuration.setLocale(getInstance().getLanguageLocale());
        return context.createConfigurationContext(configuration);
    }

    public static MultiLanguageUtil getInstance() {
        return SingletonHolder.INSTANCE;
    }

    private Locale getLanguageLocale() {
        int a = SPUtils.m10252a().m10250a(SAVE_LANGUAGE, 0);
        if (a == 0) {
            return getSysLocale();
        }
        if (a == 1) {
            return Locale.ENGLISH;
        }
        if (a == 2) {
            return Locale.SIMPLIFIED_CHINESE;
        }
        if (a == 3) {
            return Locale.TAIWAN;
        }
        if (a == 5) {
            return Locale.JAPAN;
        }
        if (a == 4) {
            return Locale.KOREA;
        }
        getSystemLanguage(getSysLocale());
        return Locale.SIMPLIFIED_CHINESE;
    }

    private String getSystemLanguage(Locale locale) {
        return locale.getLanguage() + "_" + locale.getCountry();
    }

    public Context attachBaseContext(Context context) {
        if (Build.VERSION.SDK_INT >= 24) {
            return createConfigurationResources(context);
        }
        setConfiguration(context);
        return context;
    }

    public int getLanguageType() {
        int a = SPUtils.m10252a().m10250a(SAVE_LANGUAGE, 0);
        if (a == 2) {
            return 2;
        }
        if (a == 3) {
            return 3;
        }
        if (a == 0) {
            return 0;
        }
        return a;
    }

    public Locale getSysLocale() {
        if (Build.VERSION.SDK_INT < 24) {
            return Locale.getDefault();
        }
        LocaleList localeList = LocaleList.getDefault();
        if (SPUtils.m10252a().m10250a(SAVE_LANGUAGE, 0) == 0 || localeList.size() <= 1) {
            return localeList.get(0);
        }
        return localeList.get(1);
    }

    public void setConfiguration(Context context) {
        Locale languageLocale = getLanguageLocale();
        Configuration configuration = context.getResources().getConfiguration();
        if (Build.VERSION.SDK_INT >= 17) {
            configuration.setLocale(languageLocale);
        } else {
            configuration.locale = languageLocale;
        }
        Resources resources = context.getResources();
        resources.updateConfiguration(configuration, resources.getDisplayMetrics());
    }

    public void updateLanguage(Context context, int i) {
        SPUtils.m10252a().m10241b(SAVE_LANGUAGE, i);
        setConfiguration(context);
        EventBus.m309d().m320a(new OnChangeLanguageEvent(i));
    }

    public MultiLanguageUtil() {
    }
}
