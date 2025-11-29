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
public class C3389m {
    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m14367a(Activity activity) {
        String m14225c = C3376c0.m14408r().m14225c("KEY_LOCALE");
        if (TextUtils.isEmpty(m14225c)) {
            return;
        }
        Locale m14366b = "VALUE_FOLLOW_SYSTEM".equals(m14225c) ? m14366b(Resources.getSystem().getConfiguration()) : m14363e(m14225c);
        if (m14366b == null) {
            return;
        }
        m14361g(activity, m14366b);
        m14361g(C3365a0.m14476a(), m14366b);
    }

    /* renamed from: b */
    private static Locale m14366b(Configuration configuration) {
        return Build.VERSION.SDK_INT >= 24 ? configuration.getLocales().get(0) : configuration.locale;
    }

    /* renamed from: c */
    private static boolean m14365c(String str) {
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
    private static void m14364d(Configuration configuration, Locale locale) {
        if (Build.VERSION.SDK_INT >= 17) {
            configuration.setLocale(locale);
        } else {
            configuration.locale = locale;
        }
    }

    /* renamed from: e */
    private static Locale m14363e(String str) {
        Locale m14362f = m14362f(str);
        if (m14362f == null) {
            Log.e("LanguageUtils", "The string of " + str + " is not in the correct format.");
            C3376c0.m14408r().m14222f("KEY_LOCALE");
        }
        return m14362f;
    }

    /* renamed from: f */
    private static Locale m14362f(String str) {
        if (!m14365c(str)) {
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
    private static void m14361g(Context context, Locale locale) {
        Resources resources = context.getResources();
        Configuration configuration = resources.getConfiguration();
        m14364d(configuration, locale);
        resources.updateConfiguration(configuration, resources.getDisplayMetrics());
    }
}
