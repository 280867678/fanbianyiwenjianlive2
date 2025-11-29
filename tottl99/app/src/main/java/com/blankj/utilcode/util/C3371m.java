package com.blankj.utilcode.util;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import java.util.Locale;

/* renamed from: com.blankj.utilcode.util.m */
/* loaded from: classes.dex */
public class C3371m {
    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m15457a(Activity activity) {
        String mo12693c = C3358c0.m15416r().mo12693c("KEY_LOCALE");
        if (TextUtils.isEmpty(mo12693c)) {
            return;
        }
        Locale m15458b = "VALUE_FOLLOW_SYSTEM".equals(mo12693c) ? m15458b(Resources.getSystem().getConfiguration()) : m15461e(mo12693c);
        if (m15458b == null) {
            return;
        }
        m15463g(activity, m15458b);
        m15463g(C3347a0.m15347a(), m15458b);
    }

    /* renamed from: b */
    private static Locale m15458b(Configuration configuration) {
        return Build.VERSION.SDK_INT >= 24 ? configuration.getLocales().get(0) : configuration.locale;
    }

    /* renamed from: c */
    private static boolean m15459c(String str) {
        int i = 0;
        for (char c : str.toCharArray()) {
            if (c == '$') {
                if (i >= 1) {
                    return false;
                }
                i++;
            }
        }
        return i == 1;
    }

    /* renamed from: d */
    private static void m15460d(Configuration configuration, Locale locale) {
        if (Build.VERSION.SDK_INT >= 17) {
            configuration.setLocale(locale);
        } else {
            configuration.locale = locale;
        }
    }

    /* renamed from: e */
    private static Locale m15461e(String str) {
        Locale m15462f = m15462f(str);
        if (m15462f == null) {
            Log.e("LanguageUtils", "The string of " + str + " is not in the correct format.");
            C3358c0.m15416r().mo12695f("KEY_LOCALE");
        }
        return m15462f;
    }

    /* renamed from: f */
    private static Locale m15462f(String str) {
        if (!m15459c(str)) {
            return null;
        }
        try {
            int indexOf = str.indexOf("$");
            return new Locale(str.substring(0, indexOf), str.substring(indexOf + 1));
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: g */
    private static void m15463g(Context context, Locale locale) {
        Resources resources = context.getResources();
        Configuration configuration = resources.getConfiguration();
        m15460d(configuration, locale);
        resources.updateConfiguration(configuration, resources.getDisplayMetrics());
    }
}
