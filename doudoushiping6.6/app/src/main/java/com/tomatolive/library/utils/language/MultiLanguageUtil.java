package com.tomatolive.library.utils.language;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.LocaleList;
import com.blankj.utilcode.util.C3639ar;
import io.fabric.sdk.android.services.p462b.AbstractC17582d;
import java.util.Locale;
import org.greenrobot.eventbus.C21094c;

/* loaded from: classes3.dex */
public class MultiLanguageUtil {
    public static final String SAVE_LANGUAGE = "MultiLanguageSave";
    private static final String TAG = "MultiLanguageUtil";

    private MultiLanguageUtil() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes3.dex */
    public static class SingletonHolder {
        private static final MultiLanguageUtil INSTANCE = new MultiLanguageUtil();

        private SingletonHolder() {
        }
    }

    public static MultiLanguageUtil getInstance() {
        return SingletonHolder.INSTANCE;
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

    private Locale getLanguageLocale() {
        int c = C3639ar.m59096a().m59070c(SAVE_LANGUAGE, 0);
        if (c == 0) {
            return getSysLocale();
        }
        if (c == 1) {
            return Locale.ENGLISH;
        }
        if (c == 2) {
            return Locale.SIMPLIFIED_CHINESE;
        }
        if (c == 3) {
            return Locale.TAIWAN;
        }
        if (c == 5) {
            return Locale.JAPAN;
        }
        if (c == 4) {
            return Locale.KOREA;
        }
        getSystemLanguage(getSysLocale());
        return Locale.SIMPLIFIED_CHINESE;
    }

    private String getSystemLanguage(Locale locale) {
        return locale.getLanguage() + AbstractC17582d.f55805a + locale.getCountry();
    }

    public Locale getSysLocale() {
        if (Build.VERSION.SDK_INT < 24) {
            return Locale.getDefault();
        }
        LocaleList localeList = LocaleList.getDefault();
        if (C3639ar.m59096a().m59070c(SAVE_LANGUAGE, 0) == 0 || localeList.size() <= 1) {
            return localeList.get(0);
        }
        return localeList.get(1);
    }

    public void updateLanguage(Context context, int i) {
        C3639ar.m59096a().m59077b(SAVE_LANGUAGE, i);
        setConfiguration(context);
        C21094c.m2907a().m2886d(new OnChangeLanguageEvent(i));
    }

    public int getLanguageType() {
        int c = C3639ar.m59096a().m59070c(SAVE_LANGUAGE, 0);
        if (c == 2) {
            return 2;
        }
        if (c == 3) {
            return 3;
        }
        if (c == 0) {
            return 0;
        }
        return c;
    }

    public Context attachBaseContext(Context context) {
        if (Build.VERSION.SDK_INT >= 24) {
            return createConfigurationResources(context);
        }
        setConfiguration(context);
        return context;
    }

    @TargetApi(24)
    private static Context createConfigurationResources(Context context) {
        Configuration configuration = context.getResources().getConfiguration();
        configuration.setLocale(getInstance().getLanguageLocale());
        return context.createConfigurationContext(configuration);
    }
}
